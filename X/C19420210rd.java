package X;

import Y.AObjectS144S0100000_4;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.ApplyMateEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.10rd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19420210rd extends AbstractC1076190e0E {
    public InterfaceC19374710kI<C19358110hc, C19357310hU, InterfaceC19371610jn> r;
    public InterfaceC19374710kI<C19360110hw, C19345910fe, InterfaceC19367210j5> s;

    public final boolean LJJJJLL() {
        Boolean boolValueOf;
        FragmentActivity activity;
        Intent intent;
        Fragment fragment = LJJIZ().fragment;
        if (fragment != null && (activity = fragment.getActivity()) != null && (intent = activity.getIntent()) != null) {
            boolValueOf = Boolean.valueOf(intent.getBooleanExtra("story_feed_can_show_btn", false));
        } else {
            boolValueOf = null;
        }
        return C0G0D.LIZLLL(boolValueOf);
    }

    public final boolean LJJJJZ() {
        Boolean boolValueOf;
        User author;
        if (SettingsManager.getInstance().getBooleanValue("hide_follow_btn_switch", true)) {
            if (Intrinsics.areEqual(LJJIZ().getEventType(), "homepage_hot") || Intrinsics.areEqual(LJJIZ().getEventType(), "homepage_familiar")) {
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null && (author = awemeLJJIJLIJ.getAuthor()) != null) {
                    boolValueOf = Boolean.valueOf(author.hideRecFollowButton);
                } else {
                    boolValueOf = null;
                }
                if (C0G0D.LIZLLL(boolValueOf)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLI() {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19420210rd.LJJJJLI():void");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        LJJJJLI();
        RelationService.INSTANCE.getRelationUtils().init();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void onHolderResumeP(C1690660tzJ data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.onHolderResumeP(data);
    }

    public final void LJJJLL(VideoItemParams videoItemParams) {
        if (shouldShow(videoItemParams)) {
            RelationLog.i("story_tab_data_rec", "tryShowOrHideModule show");
            C816770VuC.LIZJ(this, 0);
        } else {
            RelationLog.i("story_tab_data_rec", "tryShowOrHideModule hide");
            C816770VuC.LIZJ(this, 8);
        }
    }

    public final boolean LJJJLIIL(String str) {
        if (str == null) {
            str = this.h;
        }
        if ((!Intrinsics.areEqual(str, "others_homepage") && !Intrinsics.areEqual(str, "close_friends_moment")) || !LJJJJLL()) {
            return false;
        }
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null || awemeLJJIJLIJ.isStrangerStory != 1) {
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (privacyPermissionService.LJJIJIIJIL(LJJIJLIJ()) || privacyPermissionService.LJIJI(LJJIJLIJ())) {
                return false;
            }
        }
        return true;
    }

    @Override // X.AbstractC1076190e0E, X.InterfaceC816740Vu9
    public final boolean handleModuleVisibility(int i) {
        String nickname;
        String aid;
        User author;
        if (i == 0) {
            boolean zLJJJJZ = LJJJJZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleModuleVisibility: nickname=");
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            String aid2 = null;
            if (awemeLJJIJLIJ != null && (author = awemeLJJIJLIJ.getAuthor()) != null) {
                nickname = author.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            sb.append(", isForceHide=");
            sb.append(zLJJJJZ);
            C19419810rZ.LIZ(StringBuilderCache.release(sb));
            if (zLJJJJZ) {
                getQuery().LJIIL();
                return true;
            }
            if (!getQuery().LJIIZILJ() && !LJJJJZ()) {
                LJJJJLI();
                String eventType = LJJIZ().getEventType();
                Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                if (awemeLJJIJLIJ2 != null) {
                    aid = awemeLJJIJLIJ2.getAid();
                } else {
                    aid = null;
                }
                Aweme awemeLJJJJI = LJJIZ().LJJJJI();
                if (awemeLJJJJI != null) {
                    aid2 = awemeLJJJJI.getAid();
                }
                C19419910ra.LIZIZ(0, eventType, aid, aid2);
            }
        }
        return false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onApplyMateEvent(ApplyMateEvent event) {
        String authorUid;
        Intrinsics.checkNotNullParameter(event, "event");
        List<C19311410a5> listLIZ = event.LIZ();
        if ((listLIZ instanceof Collection) && listLIZ.isEmpty()) {
            return;
        }
        Iterator<T> it = listLIZ.iterator();
        while (it.hasNext()) {
            String strLIZLLL = ((C19311410a5) it.next()).LIZLLL();
            Aweme aweme = LJJIZ().getAweme();
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            if (Intrinsics.areEqual(strLIZLLL, authorUid)) {
                Aweme aweme2 = LJJIZ().getAweme();
                if (aweme2 != null) {
                    aweme2.showAddMateBtn = false;
                }
                LJJJLL(LJJIZ());
                return;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Integer> qLiveData2;
        QLiveData<C1690660tzJ> qLiveData3;
        QLiveData<Integer> qLiveData4;
        QLiveData<C1690660tzJ> qLiveData5;
        QLiveData<Boolean> qLiveData6;
        QLiveData<Boolean> qLiveData7;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1655810t56 c1655810t56 = (C1655810t56) getQContext().asyncVmOfFragment(C1655810t56.class, fragment);
        if (c1655810t56 != null && (qLiveData7 = c1655810t56.a) != null) {
            qLiveData7.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.10rg
                @Override // X.AbstractC1321470kNq
                public final void LIZ(Boolean bool) {
                    String aid;
                    if (bool.booleanValue()) {
                        String eventType = this.a.LJJIZ().getEventType();
                        Aweme awemeLJJIJLIJ = this.a.LJJIJLIJ();
                        if (awemeLJJIJLIJ != null) {
                            aid = awemeLJJIJLIJ.getAid();
                        } else {
                            aid = null;
                        }
                        if (!C19419910ra.LIZ(eventType, aid)) {
                            C19420210rd c19420210rd = this.a;
                            C816770VuC.LIZLLL(c19420210rd, c19420210rd.LJJIZ());
                        }
                    }
                }
            });
        }
        C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new ALambdaS897S0100000_13(fragment, 162)), new AObjectS144S0100000_4(this, 72));
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM != null && (qLiveData6 = feedItemFragmentVM.s) != null) {
            qLiveData6.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.10rf
                @Override // X.AbstractC1321470kNq
                public final void LIZ(Boolean bool) {
                    String aid;
                    boolean zBooleanValue = bool.booleanValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("feedViewPagerPageSelected: data=");
                    sb.append(zBooleanValue);
                    C19419810rZ.LIZ(StringBuilderCache.release(sb));
                    this.a.getClass();
                    if (!zBooleanValue) {
                        this.a.getQuery().LJIIJ(R.id._4qj_res_0x7f0ac743).LJJIJLIJ(8);
                        return;
                    }
                    if (this.a.LJJIJLIJ() == null || this.a.LJJIZ().LJIJ() != 0) {
                        return;
                    }
                    if (!C19420010rb.LIZ() && !TextUtils.equals(this.a.h, "homepage_familiar")) {
                        String eventType = this.a.LJJIZ().getEventType();
                        Aweme awemeLJJIJLIJ = this.a.LJJIJLIJ();
                        if (awemeLJJIJLIJ != null) {
                            aid = awemeLJJIJLIJ.getAid();
                        } else {
                            aid = null;
                        }
                        if (!C19419910ra.LIZ(eventType, aid)) {
                            return;
                        }
                    }
                    C19420210rd c19420210rd = this.a;
                    C816770VuC.LIZLLL(c19420210rd, c19420210rd.LJJIZ());
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM2 = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM2 != null && (qLiveData5 = feedItemFragmentVM2.K4) != null) {
            qLiveData5.observe(fragment, new AbstractC1321470kNq<C1690660tzJ>() { // from class: X.10rk
                @Override // X.AbstractC1321470kNq
                public final void LIZ(C1690660tzJ data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    this.a.getClass();
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM3 = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM3 != null && (qLiveData4 = feedItemFragmentVM3.e) != null) {
            qLiveData4.observe(fragment, new AbstractC1321470kNq<Integer>() { // from class: X.10ri
                @Override // X.AbstractC1321470kNq
                public final void LIZ(Integer num) {
                    int iIntValue = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("holderOnResume: data=");
                    sb.append(iIntValue);
                    C19419810rZ.LIZ(StringBuilderCache.release(sb));
                    this.a.getClass();
                    C19420210rd c19420210rd = this.a;
                    c19420210rd.LJJJLL(c19420210rd.LJJIZ());
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM4 = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM4 != null && (qLiveData3 = feedItemFragmentVM4.L4) != null) {
            qLiveData3.observe(fragment, new AbstractC1321470kNq<C1690660tzJ>() { // from class: X.10rc
                @Override // X.AbstractC1321470kNq
                public final void LIZ(C1690660tzJ c1690660tzJ) {
                    C1690660tzJ data = c1690660tzJ;
                    Intrinsics.checkNotNullParameter(data, "data");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onHandlePauseP: fromType=");
                    sb.append(data.LIZ);
                    C19419810rZ.LIZ(StringBuilderCache.release(sb));
                    this.a.getClass();
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM5 = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM5 != null && (qLiveData2 = feedItemFragmentVM5.f) != null) {
            qLiveData2.observe(fragment, new AbstractC1321470kNq<Integer>() { // from class: X.10rh
                @Override // X.AbstractC1321470kNq
                public final void LIZ(Integer num) {
                    int iIntValue = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("holderOnPause: data=");
                    sb.append(iIntValue);
                    C19419810rZ.LIZ(StringBuilderCache.release(sb));
                    C19420210rd c19420210rd = this.a;
                    c19420210rd.LJJJLL(c19420210rd.LJJIZ());
                    this.a.getClass();
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM6 = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM6 != null && (qLiveData = feedItemFragmentVM6.b) != null) {
            qLiveData.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.10re
                @Override // X.AbstractC1321470kNq
                public final void LIZ(Boolean bool) {
                    String aid;
                    boolean zBooleanValue = bool.booleanValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pageSelectedLiveData: data=");
                    sb.append(zBooleanValue);
                    C19419810rZ.LIZ(StringBuilderCache.release(sb));
                    this.a.getClass();
                    this.a.getClass();
                    if (!zBooleanValue) {
                        this.a.getQuery().LJIIJ(R.id._4qj_res_0x7f0ac743).LJJIJLIJ(8);
                        return;
                    }
                    if (this.a.LJJIJLIJ() == null) {
                        return;
                    }
                    if (!C19420010rb.LIZ() && !TextUtils.equals(this.a.h, "homepage_familiar")) {
                        String eventType = this.a.LJJIZ().getEventType();
                        Aweme awemeLJJIJLIJ = this.a.LJJIJLIJ();
                        if (awemeLJJIJLIJ != null) {
                            aid = awemeLJJIJLIJ.getAid();
                        } else {
                            aid = null;
                        }
                        if (!C19419910ra.LIZ(eventType, aid)) {
                            return;
                        }
                    }
                    C19420210rd c19420210rd = this.a;
                    c19420210rd.LJJJLL(c19420210rd.LJJIZ());
                }
            });
        }
        EventBusWrapper.safeRegisterOnCreate(this, fragment);
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        String authorUid;
        String aid;
        User author;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        String eventType = videoItemParams.getEventType();
        boolean z = false;
        if ((Intrinsics.areEqual(eventType, "others_homepage") || Intrinsics.areEqual(eventType, "close_friends_moment")) && !LJJJLIIL(eventType)) {
            return false;
        }
        Aweme aweme = videoItemParams.getAweme();
        if (C21629519e6.LJJJJLL(aweme)) {
            return false;
        }
        InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
        String nickname = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        String str = "";
        if (interfaceC19380410lDLIZ.LIZIZ("", authorUid)) {
            return false;
        }
        if (BottomActionReverseConfig.LIZIZ(aweme, this.q.LIZ(videoItemParams), eventType, "not_following_friend_btn")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shouldShow: nickname=");
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (awemeLJJIJLIJ != null && (author = awemeLJJIJLIJ.getAuthor()) != null) {
                nickname = author.getNickname();
            }
            sb.append(nickname);
            sb.append(", 命中框架反转实验");
            C19419810rZ.LIZ(StringBuilderCache.release(sb));
            return false;
        }
        if (aweme != null && aweme.showAddMateBtn) {
            z = true;
        }
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 != null && (aid = aweme2.getAid()) != null) {
            str = aid;
        }
        EventBusWrapper.post(new C1383990m0g(z, str));
        return z;
    }
}
