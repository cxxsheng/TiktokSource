package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.FeedCommentHotAreaExperiment;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UwX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C792740UwX {
    public static final int LIZ = UnitUtils.dp2px(6.0d);
    public static final int LIZIZ = UnitUtils.dp2px(5.5d);
    public static final int LIZJ = UnitUtils.dp2px(10.0d);

    @JvmStatic
    public static final int LIZJ(VideoItemParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.LJJJLZIJ() || FamiliarFeedService.INSTANCE.shouldHideCommentIcon(model.getAweme()) || Intrinsics.areEqual("homepage_pad_kids", model.LJJ().getEventType())) {
            return 8;
        }
        return C815020VrN.LIZIZ(model);
    }

    @JvmStatic
    public static final Drawable LIZ(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!C814680Vqp.LIZ(aweme)) {
            return ContextCompat.getDrawable(context, R.drawable.__res_0x7f08149e);
        }
        if (C192240102p.LIZ(aweme)) {
            return ContextCompat.getDrawable(context, R.drawable.__res_0x7f0813fb);
        }
        return ContextCompat.getDrawable(context, R.drawable.__res_0x7f084216);
    }

    @JvmStatic
    public static final View LIZIZ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLIZ = C14L0.LIZ(context, R.layout.__res_0x7f0d08f8);
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.eez) == null) {
            viewLIZ = C462270Hxm.LIZ(C792740UwX.class.getName(), viewLIZ, context, R.layout.__res_0x7f0d08f8);
            Intrinsics.checkNotNullExpressionValue(viewLIZ, "reportAndFix(...)");
        }
        C807040VeV c807040VeV = C807040VeV.LIZ;
        FeedRightMenu feedRightMenu = FeedRightMenu.COMMENT;
        C807250Veq c807250VeqLIZLLL = C2265751DfW.LIZIZ.LIZLLL((FragmentActivity) context);
        c807040VeV.getClass();
        C807040VeV.LIZ(feedRightMenu, viewLIZ, viewGroup, c807250VeqLIZLLL);
        if (FeedCommentHotAreaExperiment.LIZ()) {
            int i = LIZIZ;
            viewLIZ.setPadding(i, LIZ, i, LIZJ);
        }
        return viewLIZ;
    }
}
