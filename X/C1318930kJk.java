package X;

import com.ss.android.ugc.aweme.compliance.api.model.TimingCloseType;

/* renamed from: X.0kJk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1318930kJk {
    public static final TimingCloseType LIZ(int i) {
        TimingCloseType timingCloseType = TimingCloseType.NOT_OPEN;
        if (i == timingCloseType.ordinal()) {
            return timingCloseType;
        }
        TimingCloseType timingCloseType2 = TimingCloseType.PLAY_OVER;
        if (i == timingCloseType2.ordinal()) {
            return timingCloseType2;
        }
        TimingCloseType timingCloseType3 = TimingCloseType.STABLE_TIME;
        if (i == timingCloseType3.ordinal()) {
            return timingCloseType3;
        }
        TimingCloseType timingCloseType4 = TimingCloseType.CUSTOM_TIME;
        timingCloseType4.ordinal();
        return timingCloseType4;
    }
}
