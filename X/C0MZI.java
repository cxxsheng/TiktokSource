package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.utils.MediaViewSizeHelper;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0MZI, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MZI {
    public static int LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;
    public static final float LIZLLL;

    static {
        UExKt.dp(168);
        LIZIZ = ScreenUtils.getScreenWidth();
        LIZJ = (int) (((ScreenUtils.getScreenWidth() * 4.0f) / 3) + 0.5d);
        C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070690);
        LIZLLL = C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f07064a);
    }

    public static Pair LIZIZ(ExchangeMediaContent exchangeMediaContent) {
        if (exchangeMediaContent instanceof ExchangeVideoContent) {
            ExchangeVideoContent exchangeVideoContent = (ExchangeVideoContent) exchangeMediaContent;
            if (exchangeVideoContent.getRealWidth() > 0 && exchangeVideoContent.getRealWidth() > 0) {
                return new Pair(Integer.valueOf(exchangeVideoContent.getRealWidth()), Integer.valueOf(exchangeVideoContent.getRealHeight()));
            }
            return new Pair(Integer.valueOf(exchangeVideoContent.getWidth()), Integer.valueOf(exchangeVideoContent.getHeight()));
        }
        if (exchangeMediaContent instanceof StoryVideoContent) {
            StoryVideoContent storyVideoContent = (StoryVideoContent) exchangeMediaContent;
            return new Pair(Integer.valueOf(storyVideoContent.getWidth()), Integer.valueOf(storyVideoContent.getHeight()));
        }
        if (exchangeMediaContent instanceof StoryPictureContent) {
            StoryPictureContent storyPictureContent = (StoryPictureContent) exchangeMediaContent;
            return new Pair(Integer.valueOf(storyPictureContent.getWidth()), Integer.valueOf(storyPictureContent.getHeight()));
        }
        return new Pair(0, 0);
    }

    public static boolean LIZLLL(int i, int i2, int i3) {
        int i4 = LIZIZ;
        Pair pairLIZ = LIZ(i, i2, i4, i3);
        if (((Number) pairLIZ.getFirst()).intValue() < i4 || ((Number) pairLIZ.getSecond()).intValue() < i4 / 2) {
            return false;
        }
        return true;
    }

    public static void LJ(int i, int i2, View view) {
        if (view == null) {
            return;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Pair pairLIZJ = LIZJ(i, i2, context);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = ((Number) pairLIZJ.getFirst()).intValue();
            layoutParams.height = ((Number) pairLIZJ.getSecond()).intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public static Pair LIZJ(int i, int i2, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Pair pairLIZ = C572360MQd.LIZ(MediaViewSizeHelper.LJI(i, i2, false));
        int iIntValue = ((Number) pairLIZ.getFirst()).intValue();
        int iIntValue2 = ((Number) pairLIZ.getSecond()).intValue();
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iIntValue, RangesKt___RangesKt.coerceAtMost(C1743720vMt.LIZ(0, context, false), (int) (ScreenUtils.getScreenWidth(context) - UExKt.dp(166))));
        return new Pair(Integer.valueOf(iCoerceAtMost), Integer.valueOf((int) (iIntValue2 * (iCoerceAtMost / iIntValue))));
    }

    public static Pair LIZ(int i, int i2, int i3, int i4) {
        if (i3 <= 0) {
            C559630LqQ.LJFF("target width can;t be zero.!", false, false, false, 14);
        }
        if (i > 0 && i2 > 0) {
            float f = i2 / i;
            int i5 = (int) (i3 * f);
            if (i5 > i4) {
                i3 = (int) (i4 / f);
            } else {
                i4 = i5;
            }
            return new Pair(Integer.valueOf(i3), Integer.valueOf(i4));
        }
        return new Pair(Integer.valueOf(i3), Integer.valueOf(i3));
    }

    public static void LJFF(View view, int i, int i2, int i3) {
        if (view != null) {
            Pair pairLIZ = LIZ(i, i2, i3, UserPublishActiveness.INVALID_VALUE);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = ((Number) pairLIZ.getFirst()).intValue();
                layoutParams.height = ((Number) pairLIZ.getSecond()).intValue();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        }
    }
}
