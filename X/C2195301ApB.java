package X;

import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CopyrightStatus;

/* renamed from: X.1ApB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2195301ApB {
    public static final /* synthetic */ int LIZ = 0;

    public static CopyrightStatus LIZ(int i) {
        if (i != 0) {
            if (i != 10) {
                if (i != 20) {
                    if (i != 30) {
                        if (i != 40) {
                            return CopyrightStatus.DSP_STATUS_RIGHTS_UNDEFINED;
                        }
                        return CopyrightStatus.LUNA_STATUS_OFFLINE_PURCHASED_DIGITAL;
                    }
                    return CopyrightStatus.LUNA_STATUS_INVISIBLE_NOT_OPERATE;
                }
                return CopyrightStatus.DSP_STATUS_INVISIBLE;
            }
            return CopyrightStatus.DSP_STATUS_UNPLAYABLE;
        }
        return CopyrightStatus.DSP_STATUS_NORMAL;
    }
}
