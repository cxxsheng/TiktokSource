package X;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.FlowFeedInteractUtils;
import com.ss.android.ugc.aweme.flowfeed.view.c;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserStateFeedModel;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0dvQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1073210dvQ extends AbstractC1073130dvI<UserStateFeedModel, C1073560dvz> {

    /* renamed from: m, reason: collision with root package name */
    public final C1073570dw0 f2906m;
    public String n;
    public String o;

    @Override // X.AbstractC1073130dvI
    public final String getEventType() {
        return this.n;
    }

    @Override // X.AbstractC1073130dvI
    public final Fragment getFragment() {
        return this.f2906m;
    }

    @Override // X.C2244551CmQ, X.InterfaceC868510XvS
    public final C0G80 getModel() {
        return this.mModel;
    }

    @Override // X.AbstractC1073130dvI, X.C2244551CmQ, X.InterfaceC868510XvS
    public final AbstractC1023460cdB getModel() {
        return (AbstractC1023460cdB) this.mModel;
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        K k;
        int size;
        boolean z;
        super.onSuccess();
        if (!"personal_homepage".equals(this.n)) {
            C1289380jY5.LJI("profile", "dongtai", null);
        }
        if (this.mModel != 0 && (k = this.mView) != 0 && ((c) k).isViewValid()) {
            int listQueryType = ((AbstractC1023460cdB) this.mModel).getListQueryType();
            if (listQueryType != 1) {
                if (listQueryType == 4) {
                    C1073560dvz c1073560dvz = (C1073560dvz) this.mView;
                    List items = ((AbstractC1023460cdB) this.mModel).getItems();
                    if (((AbstractC1023460cdB) this.mModel).isHasMore() && !((AbstractC1023460cdB) this.mModel).isNewDataEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C14F5.LIZLLL(1, c1073560dvz.o);
                    if (c1073560dvz.isViewValid()) {
                        T t2 = c1073560dvz.d;
                        if (t2 != 0) {
                            t2.LLLLZI(items);
                            if (z && c1073560dvz.d.isShowFooter()) {
                                c1073560dvz.d.resetShowFooter(false);
                            }
                        }
                        c1073560dvz.i = z;
                        T t3 = c1073560dvz.d;
                        if (t3 != 0) {
                            t3.setShowFooter(true);
                            if (z) {
                                c1073560dvz.d.resetLoadMoreState();
                                return;
                            } else {
                                c1073560dvz.d.LLLLLLLLLL();
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (((AbstractC1023460cdB) this.mModel).isDataEmpty()) {
                ((c) this.mView).LJIIJJI(3);
                return;
            }
            List<FollowFeed> items2 = ((AbstractC1023460cdB) this.mModel).getItems();
            C1073560dvz c1073560dvz2 = (C1073560dvz) this.mView;
            boolean zIsHasMore = ((AbstractC1023460cdB) this.mModel).isHasMore();
            C14F5.LIZLLL(1, c1073560dvz2.o);
            InterfaceC20123613hn interfaceC20123613hnLIZJ = C14F6.LIZJ(1, c1073560dvz2.o);
            if (Lists.isEmpty(items2)) {
                size = 0;
            } else {
                size = items2.size();
            }
            interfaceC20123613hnLIZJ.LJII(size);
            if (!c1073560dvz2.isViewValid()) {
                return;
            }
            DmtStatusView dmtStatusView = c1073560dvz2.c;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
                c1073560dvz2.c.setVisibility(8);
            }
            c1073560dvz2.b.setVisibility(0);
            if (c1073560dvz2.d != 0 && c1073560dvz2.LJIILL(items2)) {
                c1073560dvz2.d.setData(items2);
            }
            T t4 = c1073560dvz2.d;
            if (t4 != 0 && t4.isShowFooter()) {
                c1073560dvz2.d.resetShowFooter(false);
            }
            c1073560dvz2.i = zIsHasMore;
            T t5 = c1073560dvz2.d;
            if (t5 == 0) {
                return;
            }
            t5.setShowFooter(true);
            if (zIsHasMore) {
                c1073560dvz2.d.resetLoadMoreState();
            } else {
                c1073560dvz2.d.LLLLLLLLLL();
            }
        }
    }

    public C1073210dvQ(C1073570dw0 c1073570dw0) {
        this.f2906m = c1073570dw0;
    }

    @Override // X.AbstractC1073130dvI, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        super.onFailed(exc);
        if (!"personal_homepage".equals(this.n)) {
            C1289380jY5.LIZIZ(C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), exc), "profile", "dongtai", null);
        }
    }

    public final boolean LJJJLIIL(User user) {
        if (!"personal_homepage".equals(this.n) && !TextUtils.equals(this.o, AccountProxyService.userService().getCurUserId()) && user != null && !TextUtils.equals(this.o, user.getUid())) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1073130dvI, X.InterfaceC1073240dvT
    @Subscribe
    public void onEvent(C1073220dvR c1073220dvR) {
        String str;
        if (c1073220dvR == null) {
            return;
        }
        int i = c1073220dvR.LIZIZ;
        if (i == 1) {
            if (hashCode() == 0) {
                InterfaceC1067380dm1 interfaceC1067380dm1LJFF = C1093580eSH.LIZIZ.LJFF();
                String str2 = this.f2906m.s;
                if (this.h) {
                    str = "click_repost_button";
                } else {
                    str = "click_comment";
                }
                interfaceC1067380dm1LJFF.LJIIIZ(str2, null, "list", str, true, false);
                ICommentInputManager iCommentInputManager = this.f;
                if (iCommentInputManager != null) {
                    iCommentInputManager.K7(null);
                    throw null;
                }
                throw null;
            }
            throw null;
        }
        if (i == 2) {
            ((c) this.mView).LIZJ(c1073220dvR.LIZ);
        }
        this.i = true;
    }

    @Override // X.AbstractC1073130dvI
    @Subscribe
    public void onVideoEvent(C21629419e5 c21629419e5) {
        K k = this.mView;
        if (k != 0 && ((c) k).isViewValid()) {
            int i = c21629419e5.LIZ;
            if (i != 2) {
                if (i != 13) {
                    if (i != 15) {
                        if (i == 21) {
                            Object obj = c21629419e5.LIZIZ;
                            if (obj instanceof Aweme) {
                                Aweme aweme = (Aweme) obj;
                                ((c) this.mView).LJIIIIZZ(c21629419e5.LIZLLL, aweme);
                                ((c) this.mView).LJIIL(c21629419e5.LJFF, aweme, c21629419e5.LIZLLL, !c21629419e5.LJIIIZ);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    C1073570dw0 c1073570dw0 = this.f2906m;
                    if (c1073570dw0 == null || !c1073570dw0.HV()) {
                        return;
                    }
                    Aweme aweme2 = (Aweme) c21629419e5.LIZIZ;
                    c cVar = (c) this.mView;
                    cVar.getClass();
                    if (aweme2 == null || aweme2.getAwemeType() != 0) {
                        return;
                    }
                    Object followFeed = new FollowFeed(aweme2);
                    C108N.LIZLLL(1);
                    if (cVar.c.getVisibility() == 0) {
                        cVar.c.setVisibility(8);
                    }
                    cVar.d.LLLLLZ(0, followFeed);
                    return;
                }
                ((c) this.mView).LIZ((String) c21629419e5.LIZIZ);
                return;
            }
            C1073570dw0 c1073570dw02 = this.f2906m;
            if (c1073570dw02 == null || !c1073570dw02.HV()) {
                return;
            }
            String str = (String) c21629419e5.LIZIZ;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ((c) this.mView).LIZJ(str);
        }
    }

    @Override // X.AbstractC1073130dvI, X.InterfaceC868510XvS
    public final void LJI(View view, View view2, Aweme aweme, User user) {
        if (LJJJLIIL(user)) {
            FlowFeedInteractUtils flowFeedInteractUtils = FlowFeedInteractUtils.LIZ;
            Activity activityLJJJJLL = LJJJJLL();
            String str = this.f2906m.s;
            flowFeedInteractUtils.getClass();
            if (FlowFeedInteractUtils.LIZIZ(aweme, user, (FragmentActivity) activityLJJJJLL, str) && !C877450YNo.LJIIIZ(user)) {
                FollowStatisticsServiceImpl.LJJI().LJII(aweme, this.f2906m.s);
                FollowStatisticsServiceImpl.LJJI().LJFF(aweme, user, "head", this.f2906m.s);
            }
        }
    }

    @Override // X.AbstractC1073130dvI, X.InterfaceC868510XvS
    public final void LJIILIIL(View view, View view2, Aweme aweme, User user) {
        if (LJJJLIIL(user)) {
            FlowFeedInteractUtils flowFeedInteractUtils = FlowFeedInteractUtils.LIZ;
            Activity activityLJJJJLL = LJJJJLL();
            String str = this.f2906m.s;
            flowFeedInteractUtils.getClass();
            if (FlowFeedInteractUtils.LIZJ(aweme, user, (FragmentActivity) activityLJJJJLL, str)) {
                FollowStatisticsServiceImpl.LJJI().LJII(aweme, this.f2906m.s);
                FollowStatisticsServiceImpl.LJJI().LJFF(aweme, user, "name", this.f2906m.s);
            }
        }
    }
}
