package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.external.ShowFeedDiversionBottomBarScene;
import com.ss.android.ugc.aweme.luckytimer.MusicLuckyTimerServiceWrapperImpl;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12YL, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12YL {
    public static boolean LIZ;
    public static boolean LIZIZ;

    public static boolean LIZ(String enterFrom) {
        long jLongValue;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Lazy<MusicLuckyTimerServiceWrapperImpl> lazy = MusicLuckyTimerServiceWrapperImpl.LIZIZ;
        MusicLuckyTimerServiceWrapperImpl musicLuckyTimerServiceWrapperImplLIZ = C12Y4.LIZ();
        boolean zAreEqual = Intrinsics.areEqual(enterFrom, ShowFeedDiversionBottomBarScene.EXCITATION.getValue());
        Long lLJII = musicLuckyTimerServiceWrapperImplLIZ.LIZ().LJII();
        if (lLJII != null) {
            jLongValue = lLJII.longValue();
        } else {
            jLongValue = 0;
        }
        long jLongValue2 = Long.valueOf(jLongValue).longValue();
        if (zAreEqual && jLongValue2 > 0) {
            z = true;
        } else {
            z = false;
        }
        int i = C12YM.LIZ[musicLuckyTimerServiceWrapperImplLIZ.LIZ().LIZLLL().ordinal()];
        if (i != 1 && i != 2) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!GuideUseLunaUtils.LJIL(false) && z && z2) {
            return true;
        }
        return false;
    }

    public static SpannableString LIZIZ(Context context) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<MusicLuckyTimerServiceWrapperImpl> lazy = MusicLuckyTimerServiceWrapperImpl.LIZIZ;
        Long lLJII = C12Y4.LIZ().LIZ().LJII();
        if (lLJII != null) {
            jLongValue = lLJII.longValue();
        } else {
            jLongValue = 0;
        }
        long jLongValue2 = Long.valueOf(jLongValue).longValue();
        Drawable drawable = ResourcesCompat.getDrawable(context.getResources(), R.drawable.__res_0x7f080e4d, null);
        if (drawable == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("下载汽水音乐");
            sb.append("  ");
            sb.append(jLongValue2);
            return new SpannableString(StringBuilderCache.release(sb));
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        ImageSpan imageSpan = new ImageSpan(drawable, 2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("下载汽水音乐   ");
        sb2.append(jLongValue2);
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060796)), 6, spannableString.length(), 17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(15, true), 6, spannableString.length(), 17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, imageSpan, 7, 8, 17);
        return spannableString;
    }
}
