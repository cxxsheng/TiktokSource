package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NRD, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NRD {
    public static C0NRE LIZ(C0NRB dto) {
        boolean zBooleanValue;
        String strLIZ;
        Boolean boolLIZIZ;
        Intrinsics.checkNotNullParameter(dto, "dto");
        C0NRE c0nre = new C0NRE();
        c0nre.a = dto.LIZLLL();
        String strLJ = dto.LJ();
        Intrinsics.checkNotNullParameter(strLJ, "<set-?>");
        c0nre.b = strLJ;
        c0nre.c = dto.LJFF();
        c0nre.d = dto.LIZIZ();
        c0nre.e = dto.LIZJ();
        C0NRA c0nraLIZ = dto.LIZ();
        if (c0nraLIZ != null && (boolLIZIZ = c0nraLIZ.LIZIZ()) != null) {
            zBooleanValue = boolLIZIZ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        c0nre.g = zBooleanValue;
        try {
            Gson gson = new Gson();
            C0NRA c0nraLIZ2 = dto.LIZ();
            if (c0nraLIZ2 != null) {
                strLIZ = c0nraLIZ2.LIZ();
            } else {
                strLIZ = null;
            }
            return c0nre;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.rep.vo.WindowV2SortTypeVO$Companion", "transFromStoreV2SortTypeDTO", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere("e");
            return c0nre;
        }
    }
}
