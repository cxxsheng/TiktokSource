package X;

import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import org.json.JSONObject;

/* renamed from: X.11YT, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11YT {
    public static boolean LIZ(int i) {
        C11XA c11xaLJII = C11MF.LIZ.LJII(i);
        if (c11xaLJII != null && C11YS.LJIILJJIL(c11xaLJII.LIZ)) {
            JSONObject jSONObjectLJIIIZ = C11X4.LJIIIZ();
            if (jSONObjectLJIIIZ != null) {
                if (jSONObjectLJIIIZ.optInt("pause_optimise_pretend_download_percent_switch", 0) == 1 && jSONObjectLJIIIZ.optInt("pause_optimise_switch", 0) == 1) {
                    return true;
                }
                return false;
            }
            if (C11X4.LJIILIIL(c11xaLJII).optInt("pause_optimise_pretend_download_percent_switch", 0) == 1 && C11X4.LJIILIIL(c11xaLJII).optInt("pause_optimise_switch", 0) == 1) {
                return true;
            }
            return false;
        }
        if (DownloadSetting.obtain(i).optInt("pause_optimise_pretend_download_percent_switch", 0) == 1 && DownloadSetting.obtain(i).optInt("pause_optimise_switch", 0) == 1) {
            return true;
        }
        return false;
    }

    public static long LIZIZ(int i, long j, long j2) {
        if (!LIZ(i)) {
            return j;
        }
        if (j <= 0) {
            return 0L;
        }
        if (j2 <= 0) {
            return j;
        }
        return (j2 * LIZJ(i, (int) ((j * 100) / j2), j2)) / 100;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x013f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x014d A[LOOP:0: B:71:0x014b->B:72:0x014d, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZJ(int r14, int r15, long r16) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11YT.LIZJ(int, int, long):int");
    }
}
