package X;

import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.ScreenSize;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0e0v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1076620e0v {
    public static final ScreenSize LIZ;

    static {
        ScreenSize screenSize;
        int iPx2dp = UnitUtils.px2dp(UIUtils.getScreenWidth(C1740710vI2.LIZJ()));
        if (iPx2dp <= 360) {
            screenSize = ScreenSize.SMALL;
        } else if (iPx2dp <= 390) {
            screenSize = ScreenSize.MEDIA;
        } else {
            screenSize = ScreenSize.LARGE;
        }
        LIZ = screenSize;
    }

    public static final Integer LIZ(Integer num) {
        int iIntValue;
        if (num != null && num.intValue() >= 0) {
            if (ABIMExperienceOptPart1.LIZ()) {
                if (num.intValue() <= 5) {
                    iIntValue = RangesKt___RangesKt.coerceAtLeast(num.intValue(), 1) + 2;
                } else if (num.intValue() <= 10) {
                    iIntValue = (num.intValue() - 4) + 7;
                } else if (num.intValue() <= 20) {
                    iIntValue = ((num.intValue() - 10) / 3) + 13;
                } else if (num.intValue() <= 40) {
                    iIntValue = ((num.intValue() - 20) / 5) + 16;
                } else {
                    iIntValue = 20;
                }
                return Integer.valueOf(iIntValue);
            }
            return Integer.valueOf(LIZ.getWaveSize(num.intValue()));
        }
        return null;
    }
}
