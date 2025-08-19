package X;

import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CopyrightStatus;

/* renamed from: X.1Alv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193281Alv {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(C2194581Ao1 c2194581Ao1) {
        if (c2194581Ao1 != null) {
            C2195311ApC c2195311ApC = CopyrightStatus.Companion;
            Long dspStatus = null;
            if (c2194581Ao1 instanceof C2194521Anv) {
                dspStatus = c2194581Ao1.getDspStatus();
            }
            c2195311ApC.getClass();
            if (C2195311ApC.LIZ(dspStatus) == CopyrightStatus.DSP_STATUS_PREVIEW) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ(C2194521Anv c2194521Anv) {
        if (c2194521Anv != null) {
            C2195311ApC c2195311ApC = CopyrightStatus.Companion;
            Long dspStatus = c2194521Anv.getDspStatus();
            c2195311ApC.getClass();
            CopyrightStatus copyrightStatusLIZ = C2195311ApC.LIZ(dspStatus);
            if (copyrightStatusLIZ == CopyrightStatus.DSP_STATUS_UNPLAYABLE || copyrightStatusLIZ == CopyrightStatus.LUNA_STATUS_INVISIBLE_NOT_OPERATE) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZJ(C2194581Ao1 c2194581Ao1) {
        C2194521Anv c2194521Anv;
        CopyrightStatus copyrightStatus;
        if (c2194581Ao1 == null) {
            return false;
        }
        boolean z = c2194581Ao1 instanceof C2194521Anv;
        Long dspStatus = null;
        if (!z || (c2194521Anv = (C2194521Anv) c2194581Ao1) == null || (copyrightStatus = c2194521Anv.LJIJ) == null || copyrightStatus.canPlay()) {
            C2195311ApC c2195311ApC = CopyrightStatus.Companion;
            if (z) {
                dspStatus = c2194581Ao1.getDspStatus();
            }
            c2195311ApC.getClass();
            if (C2195311ApC.LIZ(dspStatus) != CopyrightStatus.DSP_STATUS_PREVIEW) {
                return false;
            }
        }
        return true;
    }
}
