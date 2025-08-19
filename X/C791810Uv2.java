package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uv2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791810Uv2 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZIZ(VideoItemParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.LJJJLZIJ()) {
            return 8;
        }
        Aweme aweme = model.getAweme();
        if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIILL(aweme) && !C21629519e6.LJJJJLL(aweme)) {
            return 8;
        }
        return C815020VrN.LIZIZ(model);
    }

    @JvmStatic
    public static final View LIZ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLIZ = C14L0.LIZ(context, R.layout.__res_0x7f0d090c);
        C807040VeV c807040VeV = C807040VeV.LIZ;
        FeedRightMenu feedRightMenu = FeedRightMenu.SHARE;
        C807250Veq c807250VeqLIZLLL = C2265751DfW.LIZIZ.LIZLLL((FragmentActivity) context);
        c807040VeV.getClass();
        C807040VeV.LIZ(feedRightMenu, viewLIZ, viewGroup, c807250VeqLIZLLL);
        return viewLIZ;
    }
}
