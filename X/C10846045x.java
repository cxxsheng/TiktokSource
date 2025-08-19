package X;

import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.045x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10846045x {
    public static final void LIZ(View itemView, final boolean z, final boolean z2, final boolean z3, final boolean z4) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        itemView.setOutlineProvider(new ViewOutlineProvider() { // from class: X.045w
            public final /* synthetic */ int LIZ = 4;

            /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x005a A[PHI: r4
              0x005a: PHI (r4v1 int) = (r4v0 int), (r4v3 int) binds: [B:25:0x0057, B:8:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // android.view.ViewOutlineProvider
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void getOutline(android.view.View r10, android.graphics.Outline r11) {
                /*
                    r9 = this;
                    java.lang.String r0 = "view"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    java.lang.String r0 = "outline"
                    r3 = r11
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    int r0 = r9.LIZ
                    float r2 = (float) r0
                    android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
                    android.util.DisplayMetrics r1 = r0.getDisplayMetrics()
                    r0 = 1
                    float r0 = android.util.TypedValue.applyDimension(r0, r2, r1)
                    int r2 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
                    float r8 = (float) r2
                    boolean r1 = r2
                    if (r1 != 0) goto L56
                    boolean r0 = r3
                    if (r0 != 0) goto L56
                    int r4 = -r2
                L29:
                    boolean r0 = r4
                    if (r0 != 0) goto L5a
                    int r5 = -r2
                L2e:
                    boolean r0 = r4
                    if (r0 != 0) goto L51
                    boolean r0 = r5
                    if (r0 != 0) goto L51
                    int r6 = r10.getWidth()
                    int r6 = r6 + r2
                L3b:
                    boolean r0 = r3
                    if (r0 != 0) goto L4c
                    boolean r0 = r5
                    if (r0 != 0) goto L4c
                    int r7 = r10.getHeight()
                    int r7 = r7 + r2
                L48:
                    r3.setRoundRect(r4, r5, r6, r7, r8)
                    return
                L4c:
                    int r7 = r10.getHeight()
                    goto L48
                L51:
                    int r6 = r10.getWidth()
                    goto L3b
                L56:
                    r4 = 0
                    if (r1 != 0) goto L5a
                    goto L29
                L5a:
                    r5 = 0
                    goto L2e
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C10845045w.getOutline(android.view.View, android.graphics.Outline):void");
            }
        });
        itemView.setClipToOutline(true);
    }
}
