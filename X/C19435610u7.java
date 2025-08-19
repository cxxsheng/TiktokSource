package X;

import Y.ATListenerS644S0100000_38;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.feed.model.AuthorSecretInfo;
import com.ss.android.ugc.aweme.feed.model.FilterDetail;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10u7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19435610u7 {
    public final View LIZ;
    public final FollowUserButton LIZIZ;
    public final C19442610vF LIZJ;

    public C19435610u7(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.LIZ = root;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.jbj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FollowUserButton followUserButton = (FollowUserButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZIZ = followUserButton;
        C19442610vF c19442610vF = new C19442610vF((InterfaceC1382030lxW) followUserButton, (InterfaceC19442910vI) new C19321610bj() { // from class: X.10u6
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZ() {
                return 21;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZIZ() {
                return -1;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZLLL() {
                return -1;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterFrom() {
                return "reflow";
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getPreviousPage() {
                return "";
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final void LJ(int i, User user) throws Resources.NotFoundException {
                String str;
                Intrinsics.checkNotNullParameter(user, "user");
                this.LIZ.LIZIZ.LJIIIZ(i, user.getFollowerStatus());
                if (i == 0) {
                    str = "follow_cancel";
                } else {
                    str = "follow";
                }
                FollowUserEvent followUserEvent = new FollowUserEvent(str);
                followUserEvent.LIZJ = "reflow";
                String uid = user.getUid();
                followUserEvent.LJJJLL = uid;
                followUserEvent.LLFII = uid;
                if (user.getFollowerStatus() == 1) {
                    followUserEvent.LJJZ = "mutual";
                } else {
                    followUserEvent.LJJZ = "single";
                }
                followUserEvent.post();
            }
        }, false);
        c19442610vF.r = new InterfaceC19443410vN() { // from class: X.10u8
            @Override // X.InterfaceC19443410vN
            public final void onFollowFail(Exception exc) {
            }

            @Override // X.InterfaceC19443410vN
            public final void onFollowSuccess(FollowStatus followStatus) {
            }
        };
        this.LIZJ = c19442610vF;
    }

    public final void LIZ(FilterDetail filterDetail) {
        User author;
        Activity activity;
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(filterDetail, "filterDetail");
        Context context = this.LIZ.getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (viewFindViewById = activity.findViewById(R.id.ka__res_0x7f0a4648)) != null) {
            viewFindViewById.setVisibility(8);
        }
        AuthorSecretInfo authorSecretInfo = filterDetail.authorSecretInfo;
        if (authorSecretInfo != null && (author = authorSecretInfo.getAuthor()) != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.LIZIZ, new ATListenerS644S0100000_38(this, 9));
            this.LIZIZ.setTextSize(15.0f);
            Typeface typefaceCreate = Typeface.create("PingFang SC", 1);
            Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
            this.LIZIZ.getTextView().setTypeface(typefaceCreate);
            this.LIZJ.LJ(author);
            this.LIZIZ.setTheme(2);
            FrescoHelper.LIZJ((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.iv_avatar), author.getAvatarThumb());
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.user_name)).setText(author.getNickname());
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.tv_title)).setText(filterDetail.notice);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.xpe)).setText(filterDetail.detailMsg);
        }
    }
}
