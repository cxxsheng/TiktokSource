package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

@ABKey("fps_degradation")
/* renamed from: X.0jXH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288880jXH {
    public static C1288900jXJ LIZIZ;
    public static String LIZJ;
    public static Boolean LIZLLL;

    @Group(isDefault = true, value = "default")
    public static final C1288900jXJ LIZ = new C1288900jXJ();
    public static int LJ = -1;

    public static C1288900jXJ LIZ() {
        C1288900jXJ c1288900jXJ;
        C1288900jXJ c1288900jXJ2 = LIZIZ;
        if (c1288900jXJ2 != null) {
            Intrinsics.checkNotNull(c1288900jXJ2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.experiment.FpsDegradationConfig");
            return c1288900jXJ2;
        }
        try {
            c1288900jXJ = (C1288900jXJ) ABManager.getInstance().getValue(true, "fps_degradation", 31744, C1288900jXJ.class);
            if (c1288900jXJ == null) {
                c1288900jXJ = LIZ;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.fps3", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
            c1288900jXJ = LIZ;
        }
        LIZIZ = c1288900jXJ;
        Intrinsics.checkNotNull(c1288900jXJ);
        return c1288900jXJ;
    }

    public static int LIZIZ() {
        Integer numValueOf;
        int i = LJ;
        if (i != -1) {
            return i;
        }
        C1288890jXI c1288890jXILIZJ = LIZ().LIZJ();
        if (c1288890jXILIZJ != null) {
            numValueOf = Integer.valueOf(c1288890jXILIZJ.LIZ());
        } else {
            numValueOf = null;
        }
        int iLJI = C0G0D.LJI(numValueOf);
        LJ = iLJI;
        return iLJI;
    }

    public static String LIZJ() {
        String strLIZJ;
        String str = LIZJ;
        if (str != null) {
            Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }
        C1288890jXI c1288890jXILIZJ = LIZ().LIZJ();
        if (c1288890jXILIZJ == null || (strLIZJ = c1288890jXILIZJ.LIZJ()) == null) {
            strLIZJ = "";
        }
        LIZJ = strLIZJ;
        Intrinsics.checkNotNull(strLIZJ, "null cannot be cast to non-null type kotlin.String");
        return strLIZJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL() {
        /*
            java.lang.Boolean r0 = X.C1288880jXH.LIZLLL
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Boolean"
            if (r0 == 0) goto Le
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            boolean r0 = r0.booleanValue()
            return r0
        Le:
            X.0jXJ r0 = LIZ()
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L41
            X.0jXJ r0 = LIZ()
            X.0jXI r0 = r0.LIZJ()
            if (r0 == 0) goto L3f
            boolean r0 = r0.LIZIZ()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L2a:
            boolean r0 = X.C0G0D.LIZLLL(r0)
            if (r0 == 0) goto L41
            r0 = 1
        L31:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            X.C1288880jXH.LIZLLL = r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            boolean r0 = r0.booleanValue()
            return r0
        L3f:
            r0 = 0
            goto L2a
        L41:
            r0 = 0
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1288880jXH.LIZLLL():boolean");
    }
}
