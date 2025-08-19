package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.avatar_entrance.ab.FeedCommonAvatarEntranceExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletCenterFeedColumnExp;
import com.ss.ugc.aweme.AiSearchStruct;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Veg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807150Veg {
    public static int LIZ(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        AiSearchStruct aiSearchStruct;
        String eventType = null;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        if (PlayletCenterFeedColumnExp.LIZ()) {
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            }
            if (C1020003s3.LIZ(eventType, "playlet")) {
                return 8;
            }
        }
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || (((aiSearchStruct = aweme.aiSearchStruct) == null || !aiSearchStruct.showAiEntrance) && true)) {
            return 8;
        }
        return 0;
    }

    public static View LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getComponent(new X2CItemFeed())).getView(context, R.layout.__res_0x7f0d08f5);
        if (FeedCommonAvatarEntranceExp.LIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ab__res_0x7f0a06f1);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aca);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(C299240BhP.LIZLLL(0, 638982179, null, TuplesKt.to(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 536870911), Float.valueOf(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), null, null));
            }
        }
        C807040VeV c807040VeV = C807040VeV.LIZ;
        Intrinsics.checkNotNull(view);
        FeedRightMenu feedRightMenu = FeedRightMenu.AI_SEARCH;
        c807040VeV.getClass();
        C807040VeV.LIZ(feedRightMenu, view, null, null);
        return view;
    }
}
