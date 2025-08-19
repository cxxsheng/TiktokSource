package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.utils.CoCreatorUtils;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.ugc.aweme.EpisodeHighlight;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09CJ, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09CJ {
    public static void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1670090tS8.LIZ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p48), (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p49), null, view, null);
    }

    public static int LIZIZ(QModel qModel) {
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        List<EpisodeHighlight> list;
        if (qModel != null && (qModel instanceof VideoItemParams)) {
            Aweme aweme = ((VideoItemParams) qModel).getAweme();
            if (CoCreatorUtils.LJI(aweme) != -1 || !aweme.isCopyRightLongVideo() || C1692520u2J.LIZIZ.LJ(aweme) || (lVideoBriefStruct = aweme.lvideoBrief) == null || (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) == null || (list = episodeInfoStructNew.highlights) == null || list.size() < 3) {
                return 8;
            }
            return 0;
        }
        return 8;
    }
}
