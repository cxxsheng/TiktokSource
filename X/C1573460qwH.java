package X;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.IUserAdProfilePresenter;
import com.ss.android.ugc.aweme.profile.presenter.UserAdProfilePresenterImpl;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdFeedServiceDefault;
import com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0qwH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1573460qwH extends BaseBulletActivityDelegate {
    public final C1554520qRj a;
    public C1569520qpv b;
    public C1573470qwI c;

    public C1573460qwH(C1554520qRj c1554520qRj) {
        this.a = c1554520qRj;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onDestroy(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onPause(Activity activity) {
        C1569520qpv c1569520qpv;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1573470qwI c1573470qwI = this.c;
        if (c1573470qwI != null && (c1569520qpv = c1573470qwI.LIZ) != null && c1569520qpv.LIZLLL > 0 && !TiktokSkinHelper.isNightMode()) {
            StatusBarUtil.LJ(c1573470qwI.LIZIZ, false);
        }
        C1573470qwI c1573470qwI2 = this.c;
        if (c1573470qwI2 != null) {
            c1573470qwI2.LIZJ = true;
            C556160Lkp.LIZ.LIZIZ(c1573470qwI2.LIZLLL);
        }
    }

    @Subscribe
    public final void followStatusChange(FollowStatus status) {
        String secUid;
        C1554520qRj c1554520qRj;
        C1558850qYi c1558850qYi;
        Aweme aweme;
        User author;
        C1558850qYi c1558850qYi2;
        Aweme aweme2;
        User author2;
        Intrinsics.checkNotNullParameter(status, "status");
        String secUserId = status.getSecUserId();
        C1554520qRj c1554520qRj2 = this.a;
        if (c1554520qRj2 != null && (c1558850qYi2 = c1554520qRj2.LIZ) != null && (aweme2 = c1558850qYi2.LIZ) != null && (author2 = aweme2.getAuthor()) != null) {
            secUid = author2.getSecUid();
        } else {
            secUid = null;
        }
        if (Intrinsics.areEqual(secUserId, secUid) && (c1554520qRj = this.a) != null && (c1558850qYi = c1554520qRj.LIZ) != null && (aweme = c1558850qYi.LIZ) != null && (author = aweme.getAuthor()) != null) {
            author.setFollowStatus(status.getFollowStatus());
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onResume(final Activity activity) {
        C1558850qYi c1558850qYi;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        IUserAdProfilePresenter iUserAdProfilePresenterLIZIZ;
        C1569520qpv c1569520qpv;
        View view;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1573470qwI c1573470qwI = this.c;
        if (c1573470qwI != null && (c1569520qpv = c1573470qwI.LIZ) != null && (view = c1569520qpv.LJII) != null) {
            c1573470qwI.LIZJ(view);
        }
        C1573470qwI c1573470qwI2 = this.c;
        if (c1573470qwI2 != null) {
            c1573470qwI2.LIZLLL();
        }
        C1573470qwI c1573470qwI3 = this.c;
        if (c1573470qwI3 != null) {
            c1573470qwI3.LIZJ = false;
            c1573470qwI3.LIZLLL();
            C556160Lkp.LIZ.LJJIII(c1573470qwI3.LIZLLL);
        }
        C1554520qRj c1554520qRj = this.a;
        if (c1554520qRj != null && (c1558850qYi = c1554520qRj.LIZ) != null && (aweme = c1558850qYi.LIZ) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getRealUserProfileAdType() > 0) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUserAdProfilePresenter.class, false);
            if (serviceFromMap != null) {
                iUserAdProfilePresenterLIZIZ = (IUserAdProfilePresenter) serviceFromMap;
            } else {
                iUserAdProfilePresenterLIZIZ = UserAdProfilePresenterImpl.LIZIZ();
            }
            iUserAdProfilePresenterLIZIZ.LIZ(aweme.getAuthorUid(), aweme.getSecAuthorUid(), new InterfaceC19385710m4() { // from class: X.0qwL
                @Override // X.InterfaceC19385710m4
                public final void LIZ(int i, User user) {
                    C1573460qwH c1573460qwH;
                    C1569520qpv c1569520qpv2;
                    if (user == null || (c1569520qpv2 = (c1573460qwH = this.LIZ).b) == null) {
                        return;
                    }
                    c1569520qpv2.LIZJ = i;
                    if (c1573460qwH.c != null) {
                        C1573470qwI.LIZIZ(user, activity.findViewById(R.id.content), c1569520qpv2);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onCreate(final Activity activity, Bundle bundle) throws Throwable {
        C1569520qpv c1569520qpvLIZIZ;
        C1558850qYi c1558850qYi;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(activity, "activity");
        IRewardedAdFeedService iRewardedAdFeedServiceLIZ = RewardedAdFeedServiceDefault.LIZ();
        Bundle extras = activity.getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        iRewardedAdFeedServiceLIZ.onEnterWebPage(activity, extras);
        C1554520qRj c1554520qRj = this.a;
        if (c1554520qRj != null && (c1558850qYi = c1554520qRj.LIZ) != null && (aweme = c1558850qYi.LIZ) != null) {
            String str = c1554520qRj.LJ.LIZIZ;
            if (str == null) {
                str = "";
            }
            c1569520qpvLIZIZ = C1569530qpw.LIZIZ(activity, aweme, str);
        } else {
            c1569520qpvLIZIZ = null;
        }
        this.b = c1569520qpvLIZIZ;
        C1573470qwI c1573470qwI = new C1573470qwI(this.b, activity);
        this.c = c1573470qwI;
        View viewFindViewById = activity.findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        c1573470qwI.LIZ(viewFindViewById, new Runnable() { // from class: X.0eZo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                activity.finish();
            }
        });
        EventBusWrapper.register(this);
    }
}
