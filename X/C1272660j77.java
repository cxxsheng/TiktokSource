package X;

import com.bytedance.keva.Keva;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.libcore.dataappend.ScalpelDataAppend;

/* renamed from: X.0j77, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272660j77 {
    public static long LIZ = 1;
    public static final /* synthetic */ int LIZIZ = 0;

    public static void LIZ() {
        ScalpelDataAppend.LJII.getClass();
        Keva keva = ScalpelDataAppend.LJIIIIZZ.getValue().LIZIZ;
        if (keva == null) {
            return;
        }
        long j = keva.getLong("app_last_version", -1L);
        long jLIZ = SAppContext.LIZ.LIZ();
        if (j != jLIZ) {
            keva.storeLong("app_last_version", jLIZ);
        } else {
            LIZ = keva.getLong("app_cold_start_num", 0L) + 1;
        }
        keva.storeLong("app_cold_start_num", LIZ);
    }
}
