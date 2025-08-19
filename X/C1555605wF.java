package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdkapi.distribution.EXTERNAL_CONFIG_TYPE;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05wF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1555605wF extends AbstractC1555705wG<LayerContext> {
    @Override // X.AbstractC1555705wG
    public final boolean LIZ(ElementType elementType, LayerContext layerContext) {
        MiddlewareRoomContext middlewareRoomContext;
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
        C078C value;
        Intrinsics.checkNotNullParameter(elementType, "elementType");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        if (!(layerContext instanceof MiddlewareBaseLayerContext) || (middlewareRoomContext = ((MiddlewareBaseLayerContext) layerContext).LJI) == null || (interfaceC1162704ZyIl1 = middlewareRoomContext.Il1()) == null || (value = interfaceC1162704ZyIl1.getValue()) == null || !value.f6(EXTERNAL_CONFIG_TYPE.Component, elementType.getTag())) {
            return false;
        }
        return true;
    }
}
