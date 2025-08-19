package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.066n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15958066n extends C067E<C1567305y8> {
    @Override // X.C06LK
    public final Class<? extends Widget> LIZIZ() {
        return null;
    }

    @Override // X.C06LK
    public final boolean loadAsync() {
        return false;
    }

    @Override // X.C067E, X.C06LK
    public final InterfaceC15965066u<? extends LayerContext> widgetFactory() {
        return new InterfaceC15965066u<C1567305y8>() { // from class: X.066o
            @Override // X.InterfaceC15965066u
            public final Widget LIZ(LayerContext layerContext) {
                Fragment first;
                InterfaceC1162704Zy<InterfaceC1144304Sw<Pair<Fragment, FragmentManager>>> interfaceC1162704ZyLl1;
                InterfaceC1144304Sw<Pair<Fragment, FragmentManager>> value;
                Pair<Fragment, FragmentManager> pair;
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                IGiftServiceExternal iGiftServiceExternal = (IGiftServiceExternal) ServiceManager.LJIIJ(IGiftServiceExternal.class);
                Context context = layerContext2.LIZ;
                RoomContext roomContextLIZIZ = layerContext2.LIZIZ();
                if (roomContextLIZIZ != null && (interfaceC1162704ZyLl1 = roomContextLIZIZ.Ll1()) != null && (value = interfaceC1162704ZyLl1.getValue()) != null && (pair = value.get()) != null) {
                    first = pair.getFirst();
                } else {
                    first = null;
                }
                return iGiftServiceExternal.getGiftWidget(context, first, layerContext2.getDataCenter(), R.id.ysf).LLZLI();
            }
        };
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_3;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return layerContext2.getElementList().getGift();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return new ElementConstraint(-1.0f, -1.0f);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double audienceLandscapePriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 1.1d;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double audiencePortraitPriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 1.1d;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(LayerContext layerContext) {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        RoomContext roomContextLIZIZ;
        InterfaceC1162204Zt<Room> room;
        Room value;
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        RoomContext roomContextLIZIZ2 = layerContext2.LIZIZ();
        if (roomContextLIZIZ2 == null || (interfaceC1702306eoIsAnchor = roomContextLIZIZ2.isAnchor()) == null || !interfaceC1702306eoIsAnchor.getValue().booleanValue() || ((roomContextLIZIZ = layerContext2.LIZIZ()) != null && (room = roomContextLIZIZ.getRoom()) != null && (value = room.getValue()) != null && !value.isMediaRoom())) {
            return true;
        }
        return false;
    }
}
