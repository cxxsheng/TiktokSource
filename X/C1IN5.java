package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IN5, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IN5 implements InterfaceC1575020qyn {
    public final String LIZ;
    public final InterfaceC1575040qyp LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04b6 A[PHI: r5
      0x04b6: PHI (r5v29 char) = (r5v10 char), (r5v10 char), (r5v35 char) binds: [B:129:0x030e, B:131:0x0314, B:202:0x04a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0865 A[PHI: r10
      0x0865: PHI (r10v15 boolean) = (r10v6 boolean), (r10v16 boolean), (r10v16 boolean), (r10v16 boolean) binds: [B:260:0x0673, B:239:0x05ce, B:241:0x05d4, B:307:0x084e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0868  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x087d  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x089b  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x08a4  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0943  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x08d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v12, types: [android.view.ViewGroup$LayoutParams, android.widget.RelativeLayout$LayoutParams] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    @Override // X.InterfaceC1575020qyn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final android.view.View r30, com.bytedance.ies.android.loki_api.model.LokiLayoutParams r31, X.InterfaceC1574920qyd r32) {
        /*
            Method dump skipped, instructions count: 2374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1IN5.LIZ(android.view.View, com.bytedance.ies.android.loki_api.model.LokiLayoutParams, X.0qyd):void");
    }

    public C1IN5(InterfaceC1575040qyp layoutViewProvider) {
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
