package X;

import Y.ACListenerS16S0200000_2;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.article.ArticleDetailParams;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.08kI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2245908kI extends AbstractC2377509De {
    @Override // X.AbstractC2377409Dd
    public final void U() {
        View view = getQuery().find(R.id.a40).view();
        SmartAvatarImageView smartAvatarImageView = (SmartAvatarImageView) getQuery().find(R.id.a4x).view();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 935));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartAvatarImageView, new ACListenerS16S0200000_2(smartAvatarImageView, this, 936));
    }

    public final void X(String str) {
        Aweme aweme;
        User author;
        ArticleDetailParams articleDetailParams;
        C2177108Yc c2177108Yc = this.a;
        if (c2177108Yc != null && (aweme = c2177108Yc.b) != null && (author = aweme.getAuthor()) != null) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(QPresenterKt.getContext(this), "//user/profile");
            smartRouteBuildRoute.withParam("uid", author.getUid());
            smartRouteBuildRoute.withParam("sec_user_id", author.getSecUid());
            smartRouteBuildRoute.withParam("enter_from", "long_graphic");
            smartRouteBuildRoute.open();
            C1068830doM c1068830doM = C1068830doM.LIZ;
            C2177108Yc c2177108Yc2 = this.a;
            Aweme aweme2 = null;
            if (c2177108Yc2 != null) {
                articleDetailParams = c2177108Yc2.a;
            } else {
                articleDetailParams = null;
            }
            String uid = author.getUid();
            if (uid == null) {
                uid = "";
            }
            C2177108Yc c2177108Yc3 = this.a;
            if (c2177108Yc3 != null) {
                aweme2 = c2177108Yc3.b;
            }
            c1068830doM.LIZIZ(articleDetailParams, uid, aweme2, str);
        }
    }
}
