package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.14VR, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14VR {
    public static final C14VR LIZ = new C14VR();
    public static List<C966080b8d> LIZIZ;
    public static List<C966080b8d> LIZJ;

    public final synchronized List<C966080b8d> LIZ() {
        List<C966080b8d> listLIZ;
        listLIZ = C1BSC.LIZ();
        LIZIZ = listLIZ;
        return listLIZ;
    }

    public final synchronized List<C966080b8d> LIZIZ() {
        ArrayList arrayList;
        boolean z;
        arrayList = new ArrayList();
        arrayList.add(new C966080b8d("homepage_right_search", null));
        String strLIZIZ = C1BTA.LIZIZ.LIZIZ();
        if (strLIZIZ != null) {
            if (strLIZIZ.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                strLIZIZ = null;
            }
            if (strLIZIZ != null) {
                arrayList.add(new C966080b8d(strLIZIZ, null));
            }
        }
        LIZJ = arrayList;
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0022 A[Catch: all -> 0x002a, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x0004, B:11:0x0014, B:12:0x0018, B:13:0x001d, B:14:0x001e, B:15:0x0022), top: B:21:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZJ(com.ss.android.ugc.aweme.homepage.cta.model.TopCornerLocation.Position r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            r2 = -1
            if (r4 == 0) goto L22
            int[] r1 = X.C14VS.LIZ     // Catch: java.lang.Throwable -> L2a
            int r0 = r4.ordinal()     // Catch: java.lang.Throwable -> L2a
            r1 = r1[r0]     // Catch: java.lang.Throwable -> L2a
            if (r1 == r2) goto L22
            r0 = 1
            if (r1 == r0) goto L1e
            r0 = 2
            if (r1 != r0) goto L18
            r3.LIZIZ()     // Catch: java.lang.Throwable -> L2a
            goto L28
        L18:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Throwable -> L2a
            r0.<init>()     // Catch: java.lang.Throwable -> L2a
            throw r0     // Catch: java.lang.Throwable -> L2a
        L1e:
            r3.LIZ()     // Catch: java.lang.Throwable -> L2a
            goto L28
        L22:
            r3.LIZ()     // Catch: java.lang.Throwable -> L2a
            r3.LIZIZ()     // Catch: java.lang.Throwable -> L2a
        L28:
            monitor-exit(r3)
            return
        L2a:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C14VR.LIZJ(com.ss.android.ugc.aweme.homepage.cta.model.TopCornerLocation$Position):void");
    }
}
