package X;

import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.ies.sdk.widgets.Widget;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.06Fv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1620006Fv extends C067E<C1567305y8> {
    public static final /* synthetic */ int LIZJ = 0;

    @Override // X.C06LK
    public final Class<? extends Widget> LIZIZ() {
        return null;
    }

    @Override // X.C06LK
    public final boolean loadAsync() {
        return true;
    }

    @Override // X.C067E, X.C06LK
    public final InterfaceC15965066u<? extends C1567305y8> widgetFactory() {
        return new InterfaceC15965066u<C1567305y8>() { // from class: X.06Fx
            @Override // X.InterfaceC15965066u
            public final Widget LIZ(LayerContext layerContext) {
                InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
                C078C value;
                Map<String, C04QR> mapDc;
                C04QR c04qr;
                C778470UYw c778470UYwCreate;
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                C1620306Fy c1620306Fy = new C1620306Fy();
                this.LIZ.getClass();
                RoomContext roomContextLIZIZ = layerContext2.LIZIZ();
                if (roomContextLIZIZ != null && (interfaceC1162704ZyIl1 = roomContextLIZIZ.Il1()) != null && (value = interfaceC1162704ZyIl1.getValue()) != null && (mapDc = value.dc(null)) != null && (c04qr = mapDc.get("external_left_back")) != null && (c778470UYwCreate = c04qr.create()) != null) {
                    c1620306Fy.a = c778470UYwCreate;
                    c778470UYwCreate.getClass();
                    c778470UYwCreate.getClass();
                }
                return c1620306Fy;
            }
        };
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_2;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(LayerContext layerContext) {
        C1567305y8 layerContext2 = (C1567305y8) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return C1619906Fu.LIZ(layerContext2);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double audiencePortraitPriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 0.1d;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        layerContext2.getElementList().getClass();
        return MiddlewareBaseLayerContext.MiddlewareElements.l;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    public final ElementConstraint LJIJI(LayerContext layerContext) {
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
        C078C value;
        RoomContext roomContextLIZIZ;
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl12;
        C078C value2;
        C1119704Jk c1119704JkKc;
        float fLJIIJJI;
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl13;
        C078C value3;
        C1119704Jk c1119704JkKc2;
        C1567305y8 layerContext2 = (C1567305y8) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        Ref.FloatRef floatRef = new Ref.FloatRef();
        if ((LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG.getValue().getEnable() && FoldScreenUtils.LJ()) || LiveInitSettingKeys.get_LIVE_PLAYER_LAYOUT_V1_ENABLE()) {
            if (C1503405np.LIZIZ && C1503405np.LIZJ && C1503405np.LIZJ()) {
                floatRef.element = UtilityKotlinExtentionsKt.LJIIJJI(C1503405np.LIZ(layerContext2.LIZ));
            }
            if (OrientationUtils.isUIPhysicalLandscape() && (!PadConfigUtils.LIZLLL() || C04R7.LIZ.getValue().booleanValue())) {
                floatRef.element = 0.0f;
            }
        }
        RoomContext roomContextLIZIZ2 = layerContext2.LIZIZ();
        if (roomContextLIZIZ2 != null && (interfaceC1162704ZyIl1 = roomContextLIZIZ2.Il1()) != null && (value = interfaceC1162704ZyIl1.getValue()) != null && value.Yb() && (roomContextLIZIZ = layerContext2.LIZIZ()) != null && (interfaceC1162704ZyIl12 = roomContextLIZIZ.Il1()) != null && (value2 = interfaceC1162704ZyIl12.getValue()) != null && (c1119704JkKc = value2.kc(null, true)) != null && c1119704JkKc.LIZ > 0) {
            RoomContext roomContextLIZIZ3 = layerContext2.LIZIZ();
            if (roomContextLIZIZ3 != null && (interfaceC1162704ZyIl13 = roomContextLIZIZ3.Il1()) != null && (value3 = interfaceC1162704ZyIl13.getValue()) != null && (c1119704JkKc2 = value3.kc(null, true)) != null) {
                fLJIIJJI = UtilityKotlinExtentionsKt.LJIIJJI(c1119704JkKc2.LIZ);
            } else {
                fLJIIJJI = floatRef.element;
            }
            floatRef.element = fLJIIJJI;
        }
        return LJIJ(new ALambdaS476S0200000_3(layerContext2, floatRef, 146));
    }
}
