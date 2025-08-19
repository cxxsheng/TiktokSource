package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_impl.cache.FontUserSetting;
import kotlin.NoWhenBranchMatchedException;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0thz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679920thz {
    public static final /* synthetic */ int LIZ = 0;

    public static FeedFontMode LIZ() {
        FeedFontMode feedFontMode;
        FontMode fontMode = FontUserSetting.LJIIIIZZ;
        switch (C19307610Yt.LIZ[fontMode.ordinal()]) {
            case 1:
            case 2:
                feedFontMode = FeedFontMode.SCALE_130;
                break;
            case 3:
            case 4:
                feedFontMode = FeedFontMode.SCALE_115;
                break;
            case 5:
            case 6:
            case 7:
                feedFontMode = FeedFontMode.SCALE_100;
                break;
            case 8:
                float fontScale = fontMode.getFontScale();
                if (fontScale == 1.15f) {
                    feedFontMode = FeedFontMode.SCALE_115;
                    break;
                } else if (fontScale == 1.3f) {
                    feedFontMode = FeedFontMode.SCALE_130;
                    break;
                } else {
                    feedFontMode = FeedFontMode.SCALE_100;
                    break;
                }
            case 9:
                feedFontMode = FeedFontMode.SCALE_100;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (feedFontMode == FeedFontMode.SCALE_130 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().widthPixels < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 360, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            return FeedFontMode.SCALE_115;
        }
        return feedFontMode;
    }
}
