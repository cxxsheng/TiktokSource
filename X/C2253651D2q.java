package X;

import Y.AObjectS112S1100000_44;
import Y.AObjectS177S0100000_40;
import Y.AObjectS338S0200000_33;
import Y.AObjectS347S0200000_48;
import Y.AObjectS512S0100000_33;
import Y.AObjectS525S0100000_48;
import Y.AObjectS78S0400000_48;
import Y.ARunnableS47S0101000_44;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.desc.VideoDescConstants$Status;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.RelationLabelHelper;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.TagReverseType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.ab.TagReverseConfig;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.recommend.event.UpdateSource;
import com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager;
import com.ss.android.ugc.aweme.feed.tag.ab.FeedTagPresenterLeak;
import com.ss.android.ugc.aweme.feed.tag.component.CommonTagComponentFactory;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.1D2q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253651D2q extends FeedKtAsyncPresenter implements C14FU {
    public C2253701D2v q;
    public AObjectS177S0100000_40 r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4685t;
    public AObjectS112S1100000_44 u;
    public final C2253661D2r v = new C2253661D2r();
    public final CommonFeedTagManager w = new CommonFeedTagManager(this);
    public final AtomicBoolean x = new AtomicBoolean(false);
    public final AtomicBoolean y = new AtomicBoolean(false);

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public void onDiscoveryFeedTagChangeEvent(C1D3H c1d3h) {
    }

    public final TagLayout LJJJJZ() {
        View viewLJJIJL;
        AsyncQuery asyncQuery = this.b;
        if (asyncQuery == null || (viewLJJIJL = asyncQuery.LJIIJ(R.id._4jo_res_0x7f0ac62f).LJJIJL()) == null || !(viewLJJIJL instanceof TagLayout)) {
            return null;
        }
        return (TagLayout) viewLJJIJL;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        this.y.set(true);
        this.f4685t = false;
        this.b.LJJ(new AObjectS347S0200000_48(this, (TagLayout) this.b.LJIIJ(R.id._4jo_res_0x7f0ac62f).LJJIJL(), 2));
        C2253641D2p.LIZIZ.LJJJJLL(this.k.getAweme(), this.a, this.k.getEventType(), "force_show");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        this.y.set(false);
        this.b.LJJ(new AObjectS347S0200000_48(this, (TagLayout) this.b.LJIIJ(R.id._4jo_res_0x7f0ac62f).LJJIJL(), 3));
        this.x.set(false);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        this.k.LLD(null);
        this.w.LJIIIZ(this.k);
        if (!SettingsManager.getInstance().getBooleanValue("tag_layout_unbind_opt_downgrade", false)) {
            this.b.LJJ(new AObjectS525S0100000_48(this, 2));
        }
        EventBusWrapper.unregister(this);
        if (this.q != null) {
            ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener(this.q);
        }
        AObjectS112S1100000_44 aObjectS112S1100000_44 = this.u;
        if (aObjectS112S1100000_44 != null) {
            C556160Lkp.LIZ.LJJJJIZL(aObjectS112S1100000_44);
        }
        AObjectS177S0100000_40 aObjectS177S0100000_40 = this.r;
        if (aObjectS177S0100000_40 != null) {
            C556160Lkp.LIZ.LJI(aObjectS177S0100000_40);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJJLL() {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2253651D2q.LJJJJLL():boolean");
    }

    public final void setModuleVisibility(int i) {
        QExecutor.INSTANCE.LIZIZ().post(new ARunnableS47S0101000_44(this, i, 3));
    }

    public static boolean LJJJLIIL(Aweme aweme) {
        if (aweme != null && aweme.getRelationLabel() != null && aweme.getAuthor() != null && "special_follow".equals(aweme.getRelationLabel().labelType) && aweme.getAuthor().getSpecialFollowStatus() != 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        if (qModel != null) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.LJJJJIZL() && !C19452010wl.LIZIZ.LIZLLL().LJ()) {
                this.b.LJIIJ(R.id._4jo_res_0x7f0ac62f).LJIIL();
            }
            videoItemParams.LLD(this.w);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onFamiliarRecommendRelationChangeEvent(C1023840cdn c1023840cdn) {
        VideoItemParams videoItemParams;
        if (c1023840cdn != null && !TextUtils.isEmpty(c1023840cdn.LIZJ) && (videoItemParams = this.k) != null && videoItemParams.getAweme() != null && !TextUtils.isEmpty(this.k.getAweme().getAid()) && c1023840cdn.LIZJ.equals(this.k.getAweme().getAid())) {
            if (!LJJJLL(TagReverseType.TAG_REVERSE_ID, "reverse_exp_recommend_guide")) {
                if (C21629519e6.LJJJJLL(this.k.getAweme()) && TextUtils.equals(this.k.getEventType(), "homepage_familiar")) {
                    C2253641D2p.LIZIZ.LJIILLIIL(this.k.getAweme(), this.k.getEventType());
                }
                LJJJJLI(this.k);
            }
            C1318760kJT c1318760kJT = this.j;
            if (c1318760kJT != null) {
                c1318760kJT.bl1(Boolean.TRUE, "social_tag_show_or_hide");
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onFamiliarSelfRecommendStatusChangeEvent(C19450610wX c19450610wX) {
        VideoItemParams videoItemParams;
        if (c19450610wX != null && !TextUtils.isEmpty(c19450610wX.LIZ) && (videoItemParams = this.k) != null && videoItemParams.getAweme() != null && !TextUtils.isEmpty(this.k.getAweme().getAid()) && c19450610wX.LIZ.equals(this.k.getAweme().getAid())) {
            if (!LJJJLL(TagReverseType.TAG_REVERSE_ID, "reverse_exp_recommend_guide")) {
                if (C21629519e6.LJJJJLL(this.k.getAweme()) && TextUtils.equals(this.k.getEventType(), "homepage_familiar")) {
                    C2253641D2p.LIZIZ.LJIILLIIL(this.k.getAweme(), this.k.getEventType());
                }
                LJJJJLI(this.k);
            }
            C1318760kJT c1318760kJT = this.j;
            if (c1318760kJT != null) {
                c1318760kJT.bl1(Boolean.TRUE, "social_tag_show_or_hide");
            }
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public void onFamiliarUnFollowBtnClick(C19422910s4 event) {
        TagLayout tagLayout = (TagLayout) this.b.LJIIJ(R.id._4jo_res_0x7f0ac62f).LJJIJL();
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        CommonFeedTagManager commonFeedTagManager = this.w;
        commonFeedTagManager.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator it = ((ArrayList) CommonTagComponentFactory.LIZ()).iterator();
        while (it.hasNext()) {
            ((C14FR) it.next()).LIZLLL(commonFeedTagManager, event);
        }
        if (tagLayout != null && awemeLJJIJLIJ != null && TextUtils.equals(awemeLJJIJLIJ.getAuthorUid(), event.LIZ)) {
            tagLayout.LJIILL();
        }
    }

    @Subscribe
    public void onFollowBtnDisplay(C1383990m0g c1383990m0g) {
        String str;
        this.s = c1383990m0g.LIZ;
        boolean zLJJJLL = LJJJLL(TagReverseType.TAG_REVERSE_ID, "reverse_exp_follow_btn");
        if (zLJJJLL) {
            this.s = false;
        }
        if (C21629519e6.LJIJI(this.k.getAweme()) && this.k.LJJJJIZL() && (str = c1383990m0g.LIZIZ) != null && str.equals(this.k.getAweme().getAid())) {
            if (c1383990m0g.LIZ && !zLJJJLL) {
                this.b.LJIIJ(R.id._4jo_res_0x7f0ac62f).LJJIJLIJ(0);
            } else {
                this.b.LJIIJ(R.id._4jo_res_0x7f0ac62f).LJIIL();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        VideoItemParams videoItemParams;
        Fragment fragment2;
        this.w.getClass();
        final TagLayout tagLayout = (TagLayout) this.b.LJIIJ(R.id._4jo_res_0x7f0ac62f).LJJIJIL();
        if (((Boolean) FeedTagPresenterLeak.LIZ.getValue()).booleanValue() && (videoItemParams = this.k) != null && (fragment2 = videoItemParams.fragment) != null) {
            fragment2.getLifecycle().addObserver(new C815230Vri(this));
        }
        ((C1655810t56) this.a.vmOfFragment(C1655810t56.class, fragment)).e.observe(fragment, new C1670670tT4(this, tagLayout));
        final C1025120cfr c1025120cfr = (C1025120cfr) fragment;
        ((FeedItemFragmentVM) this.a.vmOfFragment(FeedItemFragmentVM.class, fragment)).f10067t.observe(fragment, new AbstractC1321470kNq<FollowStatus>() { // from class: X.14Fb
            @Override // X.AbstractC1321470kNq
            public final void LIZ(FollowStatus followStatus) {
                Aweme aweme;
                AwemeRawAd awemeRawAdLIZIZ;
                FollowStatus status = followStatus;
                CommonFeedTagManager commonFeedTagManager = this.c.w;
                commonFeedTagManager.getClass();
                Intrinsics.checkNotNullParameter(status, "status");
                Iterator it = ((ArrayList) CommonTagComponentFactory.LIZ()).iterator();
                while (it.hasNext()) {
                    ((C14FR) it.next()).LJ(commonFeedTagManager, status);
                }
                if (tagLayout != null && this.c.k.getAweme() != null && this.c.k.getAweme().getAuthor() != null && TextUtils.equals(this.c.k.getAweme().getAuthor().getUid(), status.getUserId())) {
                    if (status.getFollowStatus() == 0 && ((this.c.k.getAweme().getRelationLabel() != null && (RelationService.INSTANCE.tagService().LIZIZ(this.c.k.getAweme()) || ((aweme = this.c.k.getAweme()) != null && aweme.isAd() && aweme.getRelationLabel().getType() == 100000 && ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.c.k.getAweme())) == null || awemeRawAdLIZIZ.getFollowLibraId() != 100)))) || RelationService.INSTANCE.tagService().LIZLLL(this.c.k))) {
                        C2253651D2q c2253651D2q = this.c;
                        c2253651D2q.LJJJJLI(c2253651D2q.k);
                    }
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.c.k.getAweme());
                    if (awemeRawAdLIZIZ2 != null && awemeRawAdLIZIZ2.isHardAd()) {
                        if (awemeRawAdLIZIZ2.getFollowLibraId() == 4 || awemeRawAdLIZIZ2.getFollowLibraId() == 5) {
                            if (status.getFollowStatus() == 1) {
                                if (this.c.LJJIJLIJ().getRelationLabel() == null) {
                                    RelationDynamicLabel relationDynamicLabel = new RelationDynamicLabel();
                                    relationDynamicLabel.setLabelInfo("你的关注");
                                    relationDynamicLabel.setType(0);
                                    if (!this.c.LJJJLL(TagReverseType.TAG_REVERSE_ID, "reverse_exp_ad_follow")) {
                                        this.c.k.LJJZZI(true);
                                    }
                                    this.c.k.getAweme().setRelationLabel(relationDynamicLabel);
                                    C2253651D2q c2253651D2q2 = this.c;
                                    c2253651D2q2.LJJJJLI(c2253651D2q2.k);
                                    ((FeedItemFragmentVM) this.c.a.vmOfFragment(FeedItemFragmentVM.class, c1025120cfr)).u.postValue(Boolean.TRUE);
                                    return;
                                }
                                return;
                            }
                            if (status.getFollowStatus() != 0) {
                                return;
                            }
                            this.c.k.getAweme().setRelationLabel(null);
                            C2253651D2q c2253651D2q3 = this.c;
                            c2253651D2q3.LJJJJLI(c2253651D2q3.k);
                            ((FeedItemFragmentVM) this.c.a.vmOfFragment(FeedItemFragmentVM.class, c1025120cfr)).u.postValue(Boolean.FALSE);
                        }
                    }
                }
            }
        });
        ((FeedItemFragmentVM) this.a.vmOfFragment(FeedItemFragmentVM.class, fragment)).L5.observe(fragment, new AbstractC1321470kNq<Pair<VideoDescConstants$Status, Integer>>() { // from class: X.14FW
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Pair<VideoDescConstants$Status, Integer> pair) {
                Pair<VideoDescConstants$Status, Integer> pair2 = pair;
                if (pair2.getFirst() == VideoDescConstants$Status.EXPAND_START) {
                    this.a.setModuleVisibility(4);
                } else {
                    if (pair2.getFirst() != VideoDescConstants$Status.COLLAPSE_START) {
                        return;
                    }
                    this.a.setModuleVisibility(0);
                }
            }
        });
        ((C1655810t56) this.a.vmOfFragment(C1655810t56.class, this.k.feedItemFragment)).o.observe(fragment, new AbstractC1321470kNq<androidx.core.util.Pair<String, Integer>>() { // from class: X.0kj1
            @Override // X.AbstractC1321470kNq
            public final void LIZ(androidx.core.util.Pair<String, Integer> pair) {
                String str;
                Integer num;
                androidx.core.util.Pair<String, Integer> pair2 = pair;
                if (this.b.k.getAweme() != null && this.b.k.getAweme().getAid() != null && (str = pair2.first) != null && str.equals(this.b.k.getAweme().getAid()) && (num = pair2.second) != null && num.intValue() == 1) {
                    this.b.LJJL("like", tagLayout);
                }
            }
        });
        ((FeedItemFragmentVM) this.a.vmOfFragment(FeedItemFragmentVM.class, fragment)).e.observe(fragment, new AbstractC1321470kNq<Integer>() { // from class: X.14Fc
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Integer num) {
                VideoItemParams videoItemParams2 = this.a.k;
                if (videoItemParams2 != null && TextUtils.equals(videoItemParams2.getEventType(), "homepage_hot")) {
                    C2253651D2q c2253651D2q = this.a;
                    if (c2253651D2q.s) {
                        c2253651D2q.setModuleVisibility(0);
                    }
                }
            }
        });
        ((FeedItemFragmentVM) this.a.vmOfFragment(FeedItemFragmentVM.class, fragment)).p.observe(fragment, new AbstractC1321470kNq<String>() { // from class: X.0kj3
            @Override // X.AbstractC1321470kNq
            public final void LIZ(String str) {
                VideoItemParams videoItemParams2 = this.b.k;
                if (videoItemParams2 != null && videoItemParams2.getAweme() != null && !C21629519e6.LJJLI(this.b.k.getAweme())) {
                    this.b.LJJL("play_finish", tagLayout);
                    if (!C21629519e6.LJJJJI(this.b.k.getAweme())) {
                        C2253641D2p.LIZIZ.LJJJJLL(this.b.k.getAweme(), this.b.a, this.b.k.getEventType(), "play_finish");
                    }
                }
            }
        });
        ((C1655810t56) this.a.vmOfFragment(C1655810t56.class, fragment)).A.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.0kj4
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                if (bool.booleanValue() && C21629519e6.LJJJJI(this.a.k.getAweme())) {
                    C2253641D2p.LIZIZ.LJJJJLL(this.a.k.getAweme(), this.a.a, this.a.k.getEventType(), "play_finish");
                }
            }
        });
        ((FeedItemFragmentVM) this.a.vmOfFragment(FeedItemFragmentVM.class, fragment)).v2.observe(fragment, new AbstractC1321470kNq<Pair<Float, String>>() { // from class: X.0kj2
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Pair<Float, String> pair) {
                VideoItemParams videoItemParams2;
                int iIntValue;
                Pair<Float, String> pair2 = pair;
                C2253651D2q c2253651D2q = this.b;
                if (!c2253651D2q.f4685t && (videoItemParams2 = c2253651D2q.k) != null && videoItemParams2.getAweme() != null && !TextUtils.isEmpty(this.b.k.getAweme().getAid()) && this.b.k.getAweme().getAid().equals(pair2.getSecond()) && this.b.y.get() && pair2.getFirst() != null && pair2.getSecond() != null && !C21629519e6.LJJLI(this.b.k.getAweme())) {
                    if (this.b.k.getAweme().duration == null) {
                        iIntValue = 0;
                    } else {
                        iIntValue = this.b.k.getAweme().duration.intValue();
                    }
                    float fFloatValue = (iIntValue * pair2.getFirst().floatValue()) / 100.0f;
                    this.b.LJJL("play_x_second", tagLayout);
                    C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
                    if (fFloatValue >= c2253641D2p.LJIIZILJ()) {
                        C2253651D2q c2253651D2q2 = this.b;
                        c2253651D2q2.f4685t = true;
                        c2253641D2p.LJJJJLL(c2253651D2q2.k.getAweme(), this.b.a, this.b.k.getEventType(), "play_x_second");
                    }
                }
            }
        });
        ((C1655810t56) this.a.vmOfFragment(C1655810t56.class, fragment)).s.observe(fragment, new AbstractC1321470kNq<C1075890dzk>() { // from class: X.0tT5
            @Override // X.AbstractC1321470kNq
            public final void LIZ(C1075890dzk c1075890dzk) {
                C1075890dzk c1075890dzk2 = c1075890dzk;
                VideoItemParams videoItemParams2 = this.b.k;
                if (videoItemParams2 != null && videoItemParams2.getAweme() != null && !TextUtils.isEmpty(this.b.k.getAweme().getAid()) && C21629519e6.LJJLI(this.b.k.getAweme()) && this.b.y.get() && C2253641D2p.LIZIZ.LJJIZ(this.b.k.getAweme(), this.b.k.getEventType())) {
                    if (c1075890dzk2.LIZ.equals("on_page_selected")) {
                        this.b.b.LJJ(new AObjectS338S0200000_33(tagLayout, this, 2));
                    } else {
                        if (!c1075890dzk2.LIZ.equals("on_page_unselected")) {
                            return;
                        }
                        this.b.b.LJJ(new AObjectS512S0100000_33(tagLayout, 8));
                    }
                }
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onAwemePermissionChangedEvent(C1672530tW4 c1672530tW4) {
        boolean z;
        this.b.LJIIJ(R.id._4jo_res_0x7f0ac62f).LJJIJL();
        Aweme aweme = c1672530tW4.LIZIZ;
        Aweme aweme2 = this.k.getAweme();
        if (aweme == null || aweme2 == null || !TextUtils.equals(aweme.getAid(), aweme2.getAid())) {
            return;
        }
        RelationDynamicLabel relationLabel = aweme2.getRelationLabel();
        if (relationLabel == null || relationLabel.getType() == 98) {
            List<RelationDynamicLabel> list = aweme2.relationLabels;
            if ((list != null && list.size() > 0) || (C14F4.LJFF(aweme) && !C14F4.LJI(aweme2, "relation_privacy"))) {
                if (relationLabel == null) {
                    return;
                }
            } else {
                if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIIL(aweme)) {
                    return;
                }
                this.w.getClass();
                Iterator it = ((ArrayList) CommonTagComponentFactory.LIZ()).iterator();
                loop0: while (true) {
                    z = false;
                    while (it.hasNext()) {
                        C14FR c14fr = (C14FR) it.next();
                        if (z || c14fr.LIZIZ(c1672530tW4)) {
                            z = true;
                        }
                    }
                }
                if (z) {
                    LJJJJLI(this.k);
                    return;
                }
                ALog.i("FeedTagPresenter", "Permission Changed");
                if (relationLabel == null) {
                    return;
                }
                aweme2.setRelationLabel(null);
                AwemeService.LJIJI().LLIIIZ(aweme2);
                LJJJJLI(this.k);
                return;
            }
        }
        if (relationLabel.getType() == 104 && !PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
            LJJJJLI(this.k);
        }
        if (relationLabel.getType() == 75 && !PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
            LJJJJLI(this.k);
        }
    }

    @Subscribe
    public void onFriendsRecommendShowGuideTagEvent(C1D37 c1d37) {
        VideoItemParams videoItemParams;
        String str;
        TagLayout tagLayout;
        if (c1d37 != null && !TextUtils.isEmpty(c1d37.LIZ) && (videoItemParams = this.k) != null && videoItemParams.getAweme() != null && !TextUtils.isEmpty(this.k.getAweme().getAid()) && c1d37.LIZ.equals(this.k.getAweme().getAid())) {
            C14FT c14ft = (C14FT) this.w.LIZIZ.getValue();
            if (c14ft.LIZIZ()) {
                str = c14ft.LIZ;
            } else {
                str = "";
            }
            if (str.equals("unread_mention")) {
                return;
            }
            Aweme aweme = this.k.getAweme();
            String eventType = this.k.getEventType();
            TagReverseType tagReverseType = TagReverseType.TAG_REVERSE_ID;
            if (!LJJJLL(tagReverseType, "reverse_exp_recommend_guide") && !C419901dS.LIZIZ(tagReverseType, "reverse_exp_recommend_guide_tag", eventType, aweme)) {
                if (c1d37.LIZIZ && (tagLayout = (TagLayout) this.b.LJIIJ(R.id._4jo_res_0x7f0ac62f).LJJIJL()) != null && tagLayout.getRelationLabelTypeIfShown() == 5) {
                    C2253641D2p.LIZIZ.LJJJJZ(this.k.getAweme(), this.k.getEventType(), c1d37.LIZJ, "other tag conflict");
                    return;
                }
                TagLayout tagLayout2 = (TagLayout) this.b.LJIIJ(R.id._4jo_res_0x7f0ac62f).LJJIJL();
                if (tagLayout2 != null) {
                    this.b.LJJ(new AObjectS78S0400000_48(this, c1d37, tagLayout2, aweme, 2));
                    return;
                }
                return;
            }
            C2253641D2p.LIZIZ.LJJJJZ(this.k.getAweme(), this.k.getEventType(), c1d37.LIZJ, "reverse exp");
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onFriendLikeUsersListUpdateEvent(C2253691D2u c2253691D2u) {
        VideoItemParams videoItemParams;
        UpdateSource updateSource;
        if (c2253691D2u != null && !StringUtils.isEmpty(c2253691D2u.LIZ) && (videoItemParams = this.k) != null && videoItemParams.getAweme() != null && !TextUtils.isEmpty(this.k.getAweme().getAid()) && c2253691D2u.LIZ.equals(this.k.getAweme().getAid())) {
            if (c2253691D2u.LIZLLL == UpdateSource.DISAPPEAR) {
                LJJJJLI(this.k);
                return;
            }
            C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
            if (c2253641D2p.LJJIJL(this.k.getAweme())) {
                c2253641D2p.LJII(this.k.getAweme());
            }
            if (RelationLabelHelper.LIZLLL(this.k.getAweme()) && (updateSource = c2253691D2u.LIZLLL) != UpdateSource.SELF_RECOMMEND_CHANGED && updateSource != UpdateSource.DIGG_UPDATE && updateSource != UpdateSource.AUTH_CHANGED) {
                RelationDynamicLabel relationLabel = this.k.getAweme().getRelationLabel();
                if (relationLabel != null && relationLabel.getExtra() != null && c2253691D2u.LIZJ != null && c2253691D2u.LIZIZ != null && c2253641D2p.LJJJJJ(this.k.getAweme())) {
                    boolean zLJJIL = c2253641D2p.LJJIL(this.k.getAweme());
                    relationLabel.getExtra().setCount(c2253691D2u.LIZJ.intValue());
                    relationLabel.setUserList(c2253641D2p.LIZIZ(c2253691D2u.LIZIZ));
                    C1D34 c1d34 = new C1D34();
                    c1d34.LIZ = this.k.getAweme();
                    c1d34.LIZIZ = Boolean.valueOf(zLJJIL);
                    c1d34.LIZJ = "friend_watch_list_update";
                    String eventType = this.k.getEventType();
                    Intrinsics.checkNotNullParameter(eventType, "<set-?>");
                    c1d34.LIZLLL = eventType;
                    c2253641D2p.LJJLI(c1d34, false);
                }
                if (c2253641D2p.LJJIJL(this.k.getAweme())) {
                    c2253641D2p.LJII(this.k.getAweme());
                }
                C1318760kJT c1318760kJT = this.j;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(Boolean.TRUE, "social_tag_show_or_hide");
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0247  */
    /* JADX WARN: Type inference failed for: r0v118, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r1v26, types: [X.1D2v] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLI(final com.ss.android.ugc.aweme.feed.model.VideoItemParams r19) {
        /*
            Method dump skipped, instructions count: 1562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2253651D2q.LJJJJLI(com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }

    public final boolean LJJJLL(TagReverseType tagReverseType, Object obj) {
        C784120Uid c784120Uid = TagReverseConfig.LIZ;
        return TagReverseConfig.LIZ(tagReverseType, obj, this.k.getEventType(), this.k.getAweme());
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJ(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        TagLayout tagLayout = (TagLayout) this.b.LJIIJ(R.id._4jo_res_0x7f0ac62f).LJJIJL();
        if (tagLayout != null) {
            tagLayout.setEventType(videoItemParams.getEventType());
            tagLayout.setFeedParam(videoItemParams.LJJ());
            tagLayout.setVideoItemParams(videoItemParams);
            tagLayout.setEnableReverseExp(true);
        }
    }

    public final boolean LJJJZ(Aweme aweme, String str) {
        if ((aweme.getRelationLabel() == null || !aweme.getRelationLabel().isValid() || !RelationLabelHelper.LIZ(aweme.getRelationLabel()) || (!str.equals("homepage_fresh") && !str.equals("homepage_hot"))) && !LJJJJLL()) {
            return false;
        }
        return true;
    }

    public final void LJJL(final String str, final TagLayout tagLayout) {
        C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
        if (c2253641D2p.LJL(this.k.getAweme()) || !c2253641D2p.LJJIZ(this.k.getAweme(), this.k.getEventType()) || this.x.get()) {
            return;
        }
        this.x.set(true);
        this.b.LJJ(new Function0() { // from class: X.1D3B
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TagLayout tagLayout2 = tagLayout;
                String str2 = str;
                if (tagLayout2 != null) {
                    tagLayout2.LJIILLIIL(str2);
                    return null;
                }
                return null;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Aweme aweme;
        String str;
        final LifecycleOwner fragment;
        Intrinsics.checkNotNullParameter(view, "view");
        if (qModel != null) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.LJJJJIZL() && !C19452010wl.LIZIZ.LIZLLL().LJ()) {
                this.b.LJIIJ(R.id._4jo_res_0x7f0ac62f).LJIIL();
            }
            this.w.LJIIIIZZ(videoItemParams);
            TagLayout tagLayout = (TagLayout) this.b.LJIIJ(R.id._4jo_res_0x7f0ac62f).LJJIJL();
            if (tagLayout != null) {
                tagLayout.setBusinessManager(this.v);
                this.v.LIZ = this.a;
                tagLayout.setDataCenter(this.j);
                LJJJJLI(videoItemParams);
            }
            EventBusWrapper.register(this);
            if (C1115400f1T.LIZIZ() && (qModel instanceof VideoItemParams) && (aweme = videoItemParams.getAweme()) != null && aweme.getAuthor() != null && aweme.getRelationLabel() != null) {
                final String authorUid = aweme.getAuthorUid();
                if (aweme.getRelationLabel() != null) {
                    str = aweme.getRelationLabel().labelType;
                } else {
                    str = "";
                }
                this.u = new AObjectS112S1100000_44(this, str, 1);
                if (ViewLeakFixV3.LIZ()) {
                    fragment = this.k.feedItemFragment;
                } else if (this.a.getFragment() != null) {
                    fragment = this.a.getFragment();
                } else {
                    fragment = (LifecycleOwner) this.a.activityNullable();
                }
                C556160Lkp.LIZ.LJJJI(C08CP.LIZ(new Function1() { // from class: X.08CR
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        String str2 = authorUid;
                        LifecycleOwner lifecycleOwner = fragment;
                        C0LWJ c0lwj = (C0LWJ) obj;
                        c0lwj.getClass();
                        c0lwj.LIZIZ = new String[]{str2};
                        c0lwj.LIZ = lifecycleOwner;
                        return null;
                    }
                }), this.u);
            }
            if (this.r == null) {
                this.r = new AObjectS177S0100000_40(this, 45);
            }
            C556160Lkp.LIZ.LIZJ(this.r);
        }
    }
}
