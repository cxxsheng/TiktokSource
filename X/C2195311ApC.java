package X;

import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CopyrightStatus;

/* renamed from: X.1ApC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2195311ApC {
    public static CopyrightStatus LIZ(Long l) {
        CopyrightStatus copyrightStatus = CopyrightStatus.DSP_STATUS_NORMAL;
        long dspStatus = copyrightStatus.getDspStatus();
        if (l != null && l.longValue() == dspStatus) {
            return copyrightStatus;
        }
        CopyrightStatus copyrightStatus2 = CopyrightStatus.DSP_STATUS_PREVIEW;
        long dspStatus2 = copyrightStatus2.getDspStatus();
        if (l != null && l.longValue() == dspStatus2) {
            return copyrightStatus2;
        }
        CopyrightStatus copyrightStatus3 = CopyrightStatus.DSP_STATUS_UNPLAYABLE;
        long dspStatus3 = copyrightStatus3.getDspStatus();
        if (l != null && l.longValue() == dspStatus3) {
            return copyrightStatus3;
        }
        CopyrightStatus copyrightStatus4 = CopyrightStatus.DSP_STATUS_INVISIBLE;
        long dspStatus4 = copyrightStatus4.getDspStatus();
        if (l != null && l.longValue() == dspStatus4) {
            return copyrightStatus4;
        }
        CopyrightStatus copyrightStatus5 = CopyrightStatus.LUNA_STATUS_INVISIBLE_NOT_OPERATE;
        long dspStatus5 = copyrightStatus5.getDspStatus();
        if (l != null && l.longValue() == dspStatus5) {
            return copyrightStatus5;
        }
        CopyrightStatus copyrightStatus6 = CopyrightStatus.LUNA_STATUS_OFFLINE_PURCHASED_DIGITAL;
        long dspStatus6 = copyrightStatus6.getDspStatus();
        if (l != null && l.longValue() == dspStatus6) {
            return copyrightStatus6;
        }
        return CopyrightStatus.DSP_STATUS_RIGHTS_UNDEFINED;
    }
}
