package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IN4, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IN4 implements InterfaceC1575020qyn {
    public final String LIZ;
    public final InterfaceC1575040qyp LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x031d A[PHI: r10
      0x031d: PHI (r10v4 boolean) = (r10v3 boolean), (r10v23 boolean), (r10v3 boolean) binds: [B:109:0x0283, B:128:0x0305, B:113:0x028f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0857 A[PHI: r5 r11
      0x0857: PHI (r5v5 'view' android.view.View) = 
      (r5v2 'view' android.view.View)
      (r5v7 'view' android.view.View)
      (r5v7 'view' android.view.View)
      (r5v7 'view' android.view.View)
     binds: [B:260:0x0665, B:239:0x05c0, B:241:0x05c6, B:307:0x0840] A[DONT_GENERATE, DONT_INLINE]
      0x0857: PHI (r11v14 boolean) = (r11v8 boolean), (r11v15 boolean), (r11v15 boolean), (r11v15 boolean) binds: [B:260:0x0665, B:239:0x05c0, B:241:0x05c6, B:307:0x0840] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x085a  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x086f  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x088d  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0896  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0933  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x08cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v12, types: [android.view.ViewGroup$LayoutParams, android.widget.RelativeLayout$LayoutParams] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    @Override // X.InterfaceC1575020qyn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r30, com.bytedance.ies.android.loki_api.model.LokiLayoutParams r31, X.InterfaceC1574920qyd r32) {
        /*
            Method dump skipped, instructions count: 2358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1IN4.LIZ(android.view.View, com.bytedance.ies.android.loki_api.model.LokiLayoutParams, X.0qyd):void");
    }

    public C1IN4(InterfaceC1575040qyp layoutViewProvider) {
        Intrinsics.checkNotNullParameter(layoutViewProvider, "layoutViewProvider");
        this.LIZIZ = layoutViewProvider;
        this.LIZ = "relative_layout";
    }

    public final void LIZIZ(View view, InterfaceC1574920qyd interfaceC1574920qyd, View.OnLayoutChangeListener onLayoutChangeListener) {
        C1574880qyZ c1574880qyZLIZ = C12ZD.LIZLLL.LIZ();
        if (c1574880qyZLIZ != null && c1574880qyZLIZ.LJIIIIZZ()) {
            while (view != null) {
                view.addOnLayoutChangeListener(onLayoutChangeListener);
                interfaceC1574920qyd.saveLayoutChangeListener(view, onLayoutChangeListener);
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    parent = null;
                }
                view = (View) parent;
            }
            return;
        }
        view.addOnLayoutChangeListener(onLayoutChangeListener);
        interfaceC1574920qyd.saveLayoutChangeListener(view, onLayoutChangeListener);
    }
}
