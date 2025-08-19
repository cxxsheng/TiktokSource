package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.multicomponent.ab.FeedFormsDescTagBgColorOptimize;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vtt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816580Vtt {
    public static void LIZ(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        C1670090tS8.LIZ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pbb), (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pbc), null, view, null);
        if (FeedFormsDescTagBgColorOptimize.LIZ() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zxk)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f08154d);
        }
    }

    public static int LIZIZ(QModel qModel) {
        VideoItemParams videoItemParams;
        VideoItemParams videoItemParams2;
        Aweme aweme = null;
        if (C8244033v.LIZ() && (qModel instanceof VideoItemParams) && (videoItemParams2 = (VideoItemParams) qModel) != null && C8339037m.LIZ(videoItemParams2)) {
            return 8;
        }
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            aweme = videoItemParams.getAweme();
        }
        if (!C21629519e6.LJJIJIL(aweme) || C21629519e6.LJJJZ(aweme)) {
            return 8;
        }
        return 0;
    }
}
