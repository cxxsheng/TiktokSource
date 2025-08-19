package X;

import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.046Y, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C046Y {
    public static void LIZ(View itemView, final int i) {
        final boolean z = true;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        itemView.setOutlineProvider(new ViewOutlineProvider() { // from class: X.046X
            /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x004c A[PHI: r4
              0x004c: PHI (r4v1 int) = (r4v0 int), (r4v3 int) binds: [B:25:0x0049, B:8:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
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
                    int r0 = r2
                    float r8 = X.C085A.LIZIZ(r0)
                    int r2 = (int) r8
                    boolean r1 = r1
                    if (r1 != 0) goto L48
                    boolean r0 = r3
                    if (r0 != 0) goto L48
                    int r4 = -r2
                L1b:
                    boolean r0 = r4
                    if (r0 != 0) goto L4c
                    int r5 = -r2
                L20:
                    boolean r0 = r4
                    if (r0 != 0) goto L43
                    boolean r0 = r5
                    if (r0 != 0) goto L43
                    int r6 = r10.getWidth()
                    int r6 = r6 + r2
                L2d:
                    boolean r0 = r3
                    if (r0 != 0) goto L3e
                    boolean r0 = r5
                    if (r0 != 0) goto L3e
                    int r7 = r10.getHeight()
                    int r7 = r7 + r2
                L3a:
                    r3.setRoundRect(r4, r5, r6, r7, r8)
                    return
                L3e:
                    int r7 = r10.getHeight()
                    goto L3a
                L43:
                    int r6 = r10.getWidth()
                    goto L2d
                L48:
                    r4 = 0
                    if (r1 != 0) goto L4c
                    goto L1b
                L4c:
                    r5 = 0
                    goto L20
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C046X.getOutline(android.view.View, android.graphics.Outline):void");
            }
        });
        itemView.setClipToOutline(true);
    }
}
