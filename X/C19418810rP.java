package X;

import Y.AObjectS170S0100000_33;
import Y.AObjectS91S0200000_38;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.StoryFlowService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.presenter.RecommendMateVideoButtonWaterFallPresenter$bindNegativeButton$2;
import com.ss.android.ugc.aweme.feed.presenter.RecommendMateVideoNegativeButtonText;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.mate.add.MateButton;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.ApplyMateEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS115S0400000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.10rP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19418810rP extends AbstractC1078480e3v {
    public final Class<? extends QUIModule> n;
    public InterfaceC19374710kI<C19358110hc, C19357310hU, InterfaceC19371610jn> o;
    public InterfaceC19374710kI<C19360110hw, C19345910fe, InterfaceC19367210j5> p;
    public Boolean q;

    @Override // X.AbstractC1078480e3v
    public final void unBind() {
        EventBusWrapper.unregister(this);
    }

    public final boolean Y() {
        Boolean boolValueOf;
        User author;
        if (SettingsManager.getInstance().getBooleanValue("hide_follow_btn_switch", true)) {
            if (Intrinsics.areEqual(this.g.f, "homepage_hot") || Intrinsics.areEqual(this.g.f, "homepage_familiar")) {
                Aweme aweme = this.j;
                if (aweme != null && (author = aweme.getAuthor()) != null) {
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

    public final void X() {
        Context context;
        C1078470e3u c1078470e3u;
        Fragment fragment;
        Aweme aweme;
        User author;
        int i;
        Fragment fragment2 = this.g.d;
        if (fragment2 != null && (context = fragment2.getContext()) != null && (fragment = (c1078470e3u = this.g).d) != null && (aweme = c1078470e3u.c) != null && (author = aweme.getAuthor()) != null) {
            Z(context, this.g.c);
            MateButton mateButton = (MateButton) getQuery().find(R.id.bph).viewNullable();
            if (mateButton != null) {
                InterfaceC19374710kI<C19360110hw, C19345910fe, InterfaceC19367210j5> interfaceC19374710kILIZ = C19369010jN.LIZ(new C19368510jI(context, fragment), new ALambdaS115S0400000_38(this, mateButton, context, author, 8));
                this.p = interfaceC19374710kILIZ;
                if (interfaceC19374710kILIZ != null) {
                    ((AbstractC19374510kG) interfaceC19374710kILIZ).LIZIZ(new C19360110hw(author));
                }
            }
            DmtTextView dmtTextView = (DmtTextView) getQuery().find(R.id.b1w).viewNullable();
            if (dmtTextView != null) {
                dmtTextView.setText((String) RecommendMateVideoNegativeButtonText.LIZ.getValue());
                InterfaceC19339010eX interfaceC19339010eXRecommendService = RelationService.INSTANCE.recommendService();
                C19368510jI c19368510jI = new C19368510jI(context, fragment);
                ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(this, 248);
                Aweme aweme2 = this.g.c;
                if (aweme2 != null) {
                    i = aweme2.recallType;
                } else {
                    i = -1;
                }
                C19370510jc c19370510jcLJI = interfaceC19339010eXRecommendService.LJI(c19368510jI, new C19357310hU(16, aLambdaS869S0100000_38, "50010000", Integer.valueOf(i), 16), dmtTextView, new InterfaceC19357510hW() { // from class: X.10rQ
                    @Override // X.InterfaceC19357510hW
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC19357510hW
                    public final void LIZIZ(Throwable tr) {
                        Intrinsics.checkNotNullParameter(tr, "tr");
                    }

                    @Override // X.InterfaceC19357510hW
                    public final void LIZJ(boolean z, boolean z2) {
                        if (z2) {
                            C19418810rP c19418810rP = this.LIZ;
                            C1078470e3u c1078470e3u2 = c19418810rP.g;
                            Aweme aweme3 = c1078470e3u2.c;
                            if (aweme3 != null) {
                                aweme3.showAddMateBtn = false;
                            }
                            c19418810rP.b0(c1078470e3u2);
                        }
                    }
                }, new RecommendMateVideoButtonWaterFallPresenter$bindNegativeButton$2(this));
                this.o = c19370510jcLJI;
                if (c19370510jcLJI != null) {
                    c19370510jcLJI.LIZIZ(new C19358110hc(author));
                }
            }
        }
    }

    public C19418810rP(Class<? extends QUIModule> moduleClass) {
        Intrinsics.checkNotNullParameter(moduleClass, "moduleClass");
        this.n = moduleClass;
    }

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        super.T(c1078470e3u);
        EventBusWrapper.register(this);
        X();
        RelationService.INSTANCE.getRelationUtils().init();
    }

    public final boolean a0(C1078470e3u params) {
        String aid;
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme aweme = params.c;
        boolean z = false;
        if (aweme != null && aweme.showAddMateBtn) {
            z = true;
        }
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        EventBusWrapper.post(new C1383990m0g(z, aid));
        return z;
    }

    public final void b0(C1078470e3u c1078470e3u) {
        if (a0(c1078470e3u)) {
            getQContext().getUiManager().setVisibility(this.n, 0);
        } else {
            getQContext().getUiManager().setVisibility(this.n, 8);
        }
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
            Aweme aweme = this.g.c;
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            if (Intrinsics.areEqual(strLIZLLL, authorUid)) {
                C1078470e3u c1078470e3u = this.g;
                Aweme aweme2 = c1078470e3u.c;
                if (aweme2 != null) {
                    aweme2.showAddMateBtn = false;
                }
                b0(c1078470e3u);
                return;
            }
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        QArchLiveData<Pair<Integer, Integer>> qArchLiveDataQG;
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
            qLiveData7.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.10rS
                @Override // X.AbstractC1321470kNq
                public final void LIZ(Boolean bool) {
                    String aid;
                    if (bool.booleanValue()) {
                        C19418810rP c19418810rP = this.a;
                        String str = c19418810rP.g.f;
                        Aweme aweme = c19418810rP.j;
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        if (!C19419910ra.LIZ(str, aid)) {
                            C19418810rP c19418810rP2 = this.a;
                            if (c19418810rP2.a0(c19418810rP2.g)) {
                                c19418810rP2.getQContext().getUiManager().setVisibility(c19418810rP2.n, 0);
                            }
                        }
                    }
                }
            });
        }
        C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new ALambdaS897S0100000_13(fragment, 163)), new AObjectS170S0100000_33(this, 205));
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM != null && (qLiveData6 = feedItemFragmentVM.s) != null) {
            qLiveData6.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.10rU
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
                        this.a.getQuery().find(R.id._4qj_res_0x7f0ac743).visibility(8);
                        return;
                    }
                    C19418810rP c19418810rP = this.a;
                    if (c19418810rP.j == null || c19418810rP.g.LIZ() != 0) {
                        return;
                    }
                    if (!C19420010rb.LIZ() && !TextUtils.equals(this.a.h, "homepage_familiar")) {
                        C19418810rP c19418810rP2 = this.a;
                        String str = c19418810rP2.g.f;
                        Aweme aweme = c19418810rP2.j;
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        if (!C19419910ra.LIZ(str, aid)) {
                            return;
                        }
                    }
                    C19418810rP c19418810rP3 = this.a;
                    if (!c19418810rP3.a0(c19418810rP3.g)) {
                        return;
                    }
                    c19418810rP3.getQContext().getUiManager().setVisibility(c19418810rP3.n, 0);
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM2 = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM2 != null && (qLiveData5 = feedItemFragmentVM2.K4) != null) {
            qLiveData5.observe(fragment, new AbstractC1321470kNq<C1690660tzJ>() { // from class: X.10rX
                @Override // X.AbstractC1321470kNq
                public final void LIZ(C1690660tzJ data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    this.a.getClass();
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM3 = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM3 != null && (qLiveData4 = feedItemFragmentVM3.e) != null) {
            qLiveData4.observe(fragment, new AbstractC1321470kNq<Integer>() { // from class: X.10rW
                @Override // X.AbstractC1321470kNq
                public final void LIZ(Integer num) {
                    int iIntValue = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("holderOnResume: data=");
                    sb.append(iIntValue);
                    C19419810rZ.LIZ(StringBuilderCache.release(sb));
                    this.a.getClass();
                    C19418810rP c19418810rP = this.a;
                    c19418810rP.b0(c19418810rP.g);
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM4 = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM4 != null && (qLiveData3 = feedItemFragmentVM4.L4) != null) {
            qLiveData3.observe(fragment, new AbstractC1321470kNq<C1690660tzJ>() { // from class: X.10rY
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
            qLiveData2.observe(fragment, new AbstractC1321470kNq<Integer>() { // from class: X.10rT
                @Override // X.AbstractC1321470kNq
                public final void LIZ(Integer num) {
                    int iIntValue = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("holderOnPause: data=");
                    sb.append(iIntValue);
                    C19419810rZ.LIZ(StringBuilderCache.release(sb));
                    C19418810rP c19418810rP = this.a;
                    c19418810rP.b0(c19418810rP.g);
                    this.a.getClass();
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM6 = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM6 != null && (qLiveData = feedItemFragmentVM6.b) != null) {
            qLiveData.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.10rV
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
                        this.a.getQuery().find(R.id._4qj_res_0x7f0ac743).visibility(8);
                        return;
                    }
                    if (this.a.j == null) {
                        return;
                    }
                    if (!C19420010rb.LIZ() && !TextUtils.equals(this.a.h, "homepage_familiar")) {
                        C19418810rP c19418810rP = this.a;
                        String str = c19418810rP.g.f;
                        Aweme aweme = c19418810rP.j;
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        if (!C19419910ra.LIZ(str, aid)) {
                            return;
                        }
                    }
                    C19418810rP c19418810rP2 = this.a;
                    c19418810rP2.b0(c19418810rP2.g);
                }
            });
        }
        InterfaceC987503mo interfaceC987503mo = this.k;
        if (interfaceC987503mo != null && (qArchLiveDataQG = interfaceC987503mo.QG()) != null) {
            qArchLiveDataQG.observe(fragment, new C514180JzJ(new ALambdaS917S0100000_33(this, 289)), false);
        }
        EventBusWrapper.safeRegisterOnCreate(this, fragment);
    }

    public final void Z(Context context, Aweme aweme) {
        ViewGroup.LayoutParams layoutParams;
        if (aweme == null) {
            return;
        }
        Pair<Integer, Integer> flowContentSize = StoryFlowService.INSTANCE.getFlowContentSize(context, aweme);
        int iIntValue = flowContentSize.getFirst().intValue();
        flowContentSize.getSecond().intValue();
        if (iIntValue == 0) {
            return;
        }
        View view = this.e;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.width = iIntValue;
        }
        View view2 = this.e;
        if (view2 != null) {
            view2.requestLayout();
        }
    }

    @Override // X.AbstractC1078480e3v, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        C1078470e3u c1078470e3u;
        Fragment fragment;
        MutableLiveData mutableLiveDataE91;
        super.mustBind(qModel, qUIManager);
        if (!(qModel instanceof C1078470e3u) || (c1078470e3u = (C1078470e3u) qModel) == null || (fragment = this.f) == null) {
            return;
        }
        Aweme aweme = c1078470e3u.c;
        if (this.k == null) {
            V(fragment);
        }
        InterfaceC987503mo interfaceC987503mo = this.k;
        if (interfaceC987503mo != null && (mutableLiveDataE91 = interfaceC987503mo.e91()) != null) {
            mutableLiveDataE91.observe(fragment, new AObjectS91S0200000_38(this, aweme, 0));
        }
    }
}
