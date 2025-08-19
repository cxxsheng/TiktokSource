package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardPendantGuideView;
import kotlin.jvm.JvmStatic;

/* renamed from: X.19AV, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19AV {
    @JvmStatic
    public static FeedAdRewardPendantGuideView LIZ(int i, Context context) throws Throwable {
        int i2;
        if (context == null) {
            return null;
        }
        if (i != 3 && i != 4) {
            i2 = R.layout.__res_0x7f0d1f79;
        } else {
            i2 = R.layout.__res_0x7f0d1f7a;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i2, null, false);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof FeedAdRewardPendantGuideView)) {
            return null;
        }
        return (FeedAdRewardPendantGuideView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
