package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.tetris.portrait.ClearScreenWaterTetris;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06GD, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06GD extends TetrisDescriptor<C1567305y8> {
    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.TetrisElementAttribute
    public final Tetris LIZ() {
        return new ClearScreenWaterTetris();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final LayerIndex LJIIZILJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return LayerIndex.INDEX_5;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final ElementType LJIILLIIL(LayerContext layerContext) {
        MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        return layerContext2.getElementList().getClearScreenWater();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
    public final double audiencePortraitPriority(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return 3.9d;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
    public final boolean LJIILL(LayerContext layerContext) {
        C1567205y7 layerContext2 = (C1567205y7) layerContext;
        Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
        if (!C06AF.LIZ(layerContext2) && C1618306Fe.LJIIJ(layerContext2)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        if (r0.LIZ != false) goto L10;
     */
    @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.live.core.tetris.layer.view.ElementConstraint LJIJI(com.bytedance.android.live.core.tetris.layer.LayerContext r4) {
        /*
            r3 = this;
            java.lang.String r0 = "layerContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.06GE r0 = new com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean>() { // from class: X.06GE
                static {
                    /*
                        X.06GE r0 = new X.06GE
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.06GE) X.06GE.LIZ X.06GE
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C06GE.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        java.lang.String r2 = "Pad清屏模式关闭按钮适配"
                        java.lang.Boolean r1 = java.lang.Boolean.TRUE
                        java.lang.String r0 = "live_pad_clearscreen_close_adapter"
                        r3.<init>(r0, r2, r1, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C06GE.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L19
            boolean r0 = com.bytedance.android.livesdk.padutils.PadConfigUtils.LIZJ()
            if (r0 != 0) goto L27
        L19:
            X.071L r0 = X.C071K.LIZJ
            X.071K r0 = r0.LIZ()
            X.04Y6 r0 = r0.LIZ
            if (r0 == 0) goto L3d
            boolean r0 = r0.LIZ
            if (r0 == 0) goto L44
        L27:
            android.content.Context r0 = r4.LIZ
            int r0 = X.C1503405np.LIZ(r0)
            float r0 = (float) r0
            float r2 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIJJI(r0)
            kotlin.jvm.internal.ALambdaS4S0000001_3 r1 = new kotlin.jvm.internal.ALambdaS4S0000001_3
            r0 = 1
            r1.<init>(r2, r0)
            com.bytedance.android.live.core.tetris.layer.view.ElementConstraint r0 = r3.LJIJ(r1)
            return r0
        L3d:
            java.lang.String r1 = "ImmersiveStatusBarMgr"
            java.lang.String r0 = "Config not initialized, returning default false"
            com.bytedance.android.live.core.log.ALogger.e(r1, r0)
        L44:
            com.bytedance.android.live.core.tetris.layer.view.ElementConstraint r0 = X.C15961066q.LIZ()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C06GD.LJIJI(com.bytedance.android.live.core.tetris.layer.LayerContext):com.bytedance.android.live.core.tetris.layer.view.ElementConstraint");
    }
}
