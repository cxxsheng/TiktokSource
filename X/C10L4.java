package X;

import Y.ACListenerS41S0100000_3;
import Y.ACListenerS70S0100000_33;
import Y.AConsumerS125S0100000_38;
import Y.AObserverS399S0200000_38;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedVoipShareServiceImpl;
import com.ss.android.ugc.aweme.feedliveshare.screen.api.IFeedLiveShareProfileApi;
import com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsFragmentTab;
import com.ss.android.ugc.aweme.feedliveshare.screen.widget.FlsBottomSheetViewPager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.UserResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import t.TimonTransmit;

/* renamed from: X.10L4, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10L4 extends AmeBaseFragment implements ViewPager.OnPageChangeListener {
    public static final AwemeListPanelParams G = new AwemeListPanelParams(new User(), AwemeListPanelParams.TargetUserType.Audience, 0L, AwemeListPanelParams.ShareFeedStatus.WATCHING, null, 0, false, 112);
    public static final C10LE H = new C10KT() { // from class: X.10LE
        @Override // X.C10KT
        public final void LIZ() {
        }

        @Override // X.C10KT
        public final void LIZIZ(C10LS c10ls) {
        }

        @Override // X.C10KT
        public final void LIZJ() {
        }

        @Override // X.C10KT
        public final void showLoading() {
        }
    };
    public static final C10LG I = new C10LF() { // from class: X.10LG
        @Override // X.C10LF
        public final void LIZ() {
        }

        @Override // X.C10LF
        public final void LIZIZ() {
        }

        @Override // X.C10LF
        public final void dismissAllowingStateLoss() {
        }
    };

    /* renamed from: J, reason: collision with root package name */
    public static final C10LC f3900J = new InterfaceC1250104o4() { // from class: X.10LC
        @Override // X.InterfaceC1250104o4
        public final void LIZ() {
        }

        @Override // X.InterfaceC1250104o4
        public final void LIZIZ(FlsFragmentTab tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
        }

        @Override // X.InterfaceC1250104o4
        public final void onClickBack() {
        }
    };
    public boolean A;
    public boolean B;
    public boolean C;
    public final C10LI D;
    public final C10LJ E;
    public final C10L6 F;
    public final AwemeListPanelParams c;
    public final C10KT d;
    public final C10LF e;
    public final C0R1U f;
    public final String g;
    public final List<Fragment> h;
    public final List<FlsFragmentTab> j;
    public View k;
    public SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public DmtTextView f3901m;
    public View n;
    public View o;
    public View p;
    public DmtTabLayout q;
    public LinearLayout r;
    public DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public FlsBottomSheetViewPager f3902t;
    public C10LM u;
    public Fragment v;
    public View w;
    public C19265210Il x;
    public final CompositeDisposable y;
    public boolean z;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feedliveshare/screen/fragment/FlsProfileAwemeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FlsProfileAwemeListFragment";
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    public C10L4() {
        this(G, H, I, null, "");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.y.dispose();
    }

    public final void initSearchView() {
        boolean z = this.B;
        C10LD c10ld = FeedVoipShareServiceImpl.LIZLLL;
        if (c10ld != null && c10ld.LIZ() && this.z) {
            LinearLayout linearLayout = this.r;
            if (linearLayout != null) {
                C2193408bp.LIZ(linearLayout);
            }
            DmtTabLayout dmtTabLayout = this.q;
            if (dmtTabLayout != null) {
                ViewGroup.LayoutParams layoutParams = dmtTabLayout.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTabLayout, layoutParams);
                return;
            }
            return;
        }
        if (z) {
            LinearLayout linearLayout2 = this.r;
            if (linearLayout2 != null) {
                C2193408bp.LIZIZ(linearLayout2);
            }
            LinearLayout linearLayout3 = this.r;
            if (linearLayout3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new ACListenerS41S0100000_3(this, 330));
            }
            View view = this.k;
            if (view != null) {
                C2193408bp.LIZ(view);
            }
        } else {
            LinearLayout linearLayout4 = this.r;
            if (linearLayout4 != null) {
                C2193408bp.LIZ(linearLayout4);
            }
            View view2 = this.k;
            if (view2 != null) {
                C2193408bp.LIZIZ(view2);
            }
        }
        if (this.z) {
            AwemeListPanelParams awemeListPanelParams = this.c;
            if (awemeListPanelParams.LIZIZ != AwemeListPanelParams.TargetUserType.Audience || awemeListPanelParams.LIZLLL != AwemeListPanelParams.ShareFeedStatus.WATCHING) {
                this.e.LIZ();
            } else {
                this.e.LIZ();
            }
        } else {
            this.e.LIZ();
        }
        if (this.f != null) {
            View view3 = this.n;
            if (view3 != null) {
                C2193408bp.LIZIZ(view3);
            }
            View view4 = this.n;
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS41S0100000_3(this, 331));
            }
        } else {
            View view5 = this.n;
            if (view5 != null) {
                C2193408bp.LIZ(view5);
            }
            View view6 = this.n;
            if (view6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, null);
            }
        }
        if (!z && this.z && !Intrinsics.areEqual(this.g, "search") && !this.A) {
            View view7 = this.o;
            if (view7 != null) {
                C2193408bp.LIZIZ(view7);
            }
            View view8 = this.k;
            if (view8 != null) {
                C2193408bp.LIZ(view8);
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        Iterator it = ((ArrayList) this.h).iterator();
        while (it.hasNext()) {
            ActivityResultCaller activityResultCaller = (Fragment) it.next();
            if (activityResultCaller instanceof InterfaceC19265010Ij) {
                ((InterfaceC19265010Ij) activityResultCaller).zw();
            }
        }
        ActivityResultCaller activityResultCaller2 = (Fragment) ((ArrayList) this.h).get(i);
        if (activityResultCaller2 instanceof InterfaceC19265010Ij) {
            ((InterfaceC19265010Ij) activityResultCaller2).dw();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0216, code lost:
    
        if (r0 == null) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0218, code lost:
    
        r0.setVisibility(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x021b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01ff, code lost:
    
        if (r0 == null) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0201, code lost:
    
        r0.setText(X.C817760Vvn.LJFF(com.ss.android.ugc.aweme.R.string.__res_0x7f113114));
        r0.c.setVisibility(8);
        r0.d.setVisibility(0);
        r0 = r0.d;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void vV(com.ss.android.ugc.aweme.profile.model.User r13) {
        /*
            Method dump skipped, instructions count: 981
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10L4.vV(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    public final void uV(Fragment fragment, String str) {
        Fragment fragment2 = this.v;
        if (fragment2 != null) {
            fragment2.setUserVisibleHint(false);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.__res_0x7f010167, 0, 0, R.anim.__res_0x7f010168);
        fragmentTransactionBeginTransaction.add(R.id.hkp, fragment, "");
        fragmentTransactionBeginTransaction.addToBackStack(str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public final void wV(Aweme aweme, String str) {
        Long longOrNull;
        String roomId;
        C10KT c10kt = this.d;
        C10LS c10ls = new C10LS();
        c10ls.LIZJ(AwemeListPanelParams.ShareFeedStreamType.LONG_VIDEO);
        if (aweme != null) {
            c10ls.LIZIZ(aweme);
        }
        c10ls.LJIIIZ = str;
        c10ls.LIZJ = new FeedShareAwemeSimpleInfo(Long.valueOf(Long.parseLong(str)), 128);
        Intrinsics.checkNotNullParameter(this.c.LJIIL, "<set-?>");
        c10ls.LJI = this.c.LIZ.getUid();
        c10ls.LJFF = this.c.LIZ.getUid();
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null && (roomId = anonymousClass1478.getRoomId()) != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(roomId);
        } else {
            longOrNull = null;
        }
        c10ls.LJIIJJI = longOrNull;
        c10kt.LIZIZ(c10ls);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        QLiveData<C23477091s> qLiveDataLc0;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.z = TextUtils.equals(AccountProxyService.userService().getCurUserId(), this.c.LIZ.getUid());
        this.A = Intrinsics.areEqual(this.c.LJIIL, "matchAvatar");
        if (this.z && this.c.LJIIIIZZ) {
            z = true;
        } else {
            z = false;
        }
        this.B = z;
        this.p = view;
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._32__res_0x7f0ac2f9);
        this.l = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mj__res_0x7f0a54c7);
        this.f3901m = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1oa_res_0x7f0ab403);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        this.r = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wpz);
        this.s = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wp0);
        this.q = (DmtTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wn6);
        this.f3902t = (FlsBottomSheetViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.viewpager);
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qnm);
        View view2 = this.k;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS70S0100000_33(this, 8));
        }
        DmtTextView dmtTextView = this.s;
        if (dmtTextView != null) {
            dmtTextView.setText(C10LK.LIZLLL());
        }
        FlsBottomSheetViewPager flsBottomSheetViewPager = this.f3902t;
        if (flsBottomSheetViewPager != null) {
            flsBottomSheetViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.10L9
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    C10L4 c10l4 = this.a;
                    c10l4.getClass();
                    AwemeListPanelParams awemeListPanelParams = c10l4.c;
                    FlsFragmentTab flsFragmentTab = (FlsFragmentTab) CollectionsKt___CollectionsKt.getOrNull(c10l4.j, i);
                    if (flsFragmentTab == null) {
                        flsFragmentTab = FlsFragmentTab.None;
                    }
                    C19273010Ll.LJI(awemeListPanelParams, flsFragmentTab);
                    this.a.C = true;
                }
            });
        }
        this.y.add(Observable.merge(new ObservableSource() { // from class: X.10L7
            @Override // io.reactivex.ObservableSource
            public final void subscribe(Observer<? super ObservableSource<? extends UserResponse>> it) {
                String uid;
                Observable<UserResponse> profileUserSelf;
                String secUid;
                User user;
                String uid2;
                String secUid2;
                User user2;
                Intrinsics.checkNotNullParameter(it, "it");
                C10L4 c10l4 = this.a;
                String str = "";
                if (!c10l4.z) {
                    IFeedLiveShareProfileApi iFeedLiveShareProfileApi = C414110G5m.LIZ;
                    AwemeListPanelParams awemeListPanelParams = c10l4.c;
                    if (awemeListPanelParams == null || (user2 = awemeListPanelParams.LIZ) == null || (uid2 = user2.getUid()) == null) {
                        uid2 = "";
                    }
                    User user3 = c10l4.c.LIZ;
                    if (user3 != null && (secUid2 = user3.getSecUid()) != null) {
                        str = secUid2;
                    }
                    profileUserSelf = C414110G5m.LIZ.getProfileUserOther(uid2, str, "together");
                } else {
                    IFeedLiveShareProfileApi iFeedLiveShareProfileApi2 = C414110G5m.LIZ;
                    AwemeListPanelParams awemeListPanelParams2 = c10l4.c;
                    if (awemeListPanelParams2 == null || (user = awemeListPanelParams2.LIZ) == null || (uid = user.getUid()) == null) {
                        uid = "";
                    }
                    User user4 = c10l4.c.LIZ;
                    if (user4 != null && (secUid = user4.getSecUid()) != null) {
                        str = secUid;
                    }
                    profileUserSelf = C414110G5m.LIZ.getProfileUserSelf(uid, str, "together");
                }
                it.onNext(profileUserSelf);
                it.onComplete();
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 352), 66), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 353), 66)));
        InterfaceC23475091q interfaceC23475091qLJIILIIL = IRelatedVideoService.Companion.get().LJIILIIL(getActivity(), "livesdk_co_play");
        if (interfaceC23475091qLJIILIIL != null && (qLiveDataLc0 = interfaceC23475091qLJIILIIL.Lc0()) != null) {
            qLiveDataLc0.observe(this, new AObserverS399S0200000_38(this, interfaceC23475091qLJIILIIL, 0));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d11b7, viewGroup, false);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.10L6] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.10LI] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.10LJ] */
    public C10L4(AwemeListPanelParams params, C10KT listener, C10LF profileListener, C19271510Kw c19271510Kw, String sourceFrom) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(profileListener, "profileListener");
        Intrinsics.checkNotNullParameter(sourceFrom, "sourceFrom");
        this.c = params;
        this.d = listener;
        this.e = profileListener;
        this.f = c19271510Kw;
        this.g = sourceFrom;
        this.h = new ArrayList();
        this.j = new ArrayList();
        this.y = new CompositeDisposable();
        this.C = true;
        this.D = new C10L2() { // from class: X.10LI
            @Override // X.C10L2
            public final void onMediaItemClick(MixStruct mixStruct) {
                if (mixStruct != null) {
                    C10L4 c10l4 = this.LIZ;
                    if (c10l4.x == null) {
                        C19265210Il c19265210Il = new C19265210Il(true, mixStruct, c10l4.c.LJ, c10l4.d, c10l4.E);
                        c10l4.x = c19265210Il;
                        FragmentTransaction fragmentTransactionBeginTransaction = c10l4.getChildFragmentManager().beginTransaction();
                        fragmentTransactionBeginTransaction.add(R.id.qnm, c19265210Il, "");
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                        View view = c10l4.w;
                        if (view != null) {
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationX", view.getWidth(), 0.0f);
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                            animatorSet.setDuration(300L);
                            animatorSet.start();
                        }
                    }
                }
            }
        };
        this.E = new InterfaceC1256904pA() { // from class: X.10LJ
            @Override // X.InterfaceC1256904pA
            public final void onClickClose() {
                this.LIZ.e.dismissAllowingStateLoss();
            }

            @Override // X.InterfaceC1256904pA
            public final void onClickBack() {
                View view;
                final C10L4 c10l4 = this.LIZ;
                if (c10l4.x != null && (view = c10l4.w) != null) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationX", 0.0f, view.getWidth());
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                    animatorSet.setDuration(300L);
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.10LZ
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            C10L4 c10l42 = c10l4;
                            C19265210Il c19265210Il = c10l42.x;
                            if (c19265210Il != null) {
                                FragmentTransaction fragmentTransactionBeginTransaction = c10l42.getChildFragmentManager().beginTransaction();
                                fragmentTransactionBeginTransaction.remove(c19265210Il);
                                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                            }
                            c10l4.x = null;
                        }
                    });
                    animatorSet.start();
                }
            }
        };
        this.F = new InterfaceC1250104o4() { // from class: X.10L6
            @Override // X.InterfaceC1250104o4
            public final void LIZ() {
                this.LIZ.e.LIZIZ();
            }

            @Override // X.InterfaceC1250104o4
            public final void onClickBack() {
                this.LIZ.getChildFragmentManager().popBackStack();
            }

            @Override // X.InterfaceC1250104o4
            public final void LIZIZ(FlsFragmentTab tab) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                Intrinsics.checkNotNullParameter(tab, "tab");
                if (C0G74.LIZ[tab.ordinal()] == 1) {
                    C10KT c10kt = this.LIZ.d;
                    C10LS c10ls = new C10LS();
                    C10L4 c10l4 = this.LIZ;
                    c10ls.LIZJ(AwemeListPanelParams.ShareFeedStreamType.RECOMMEND);
                    c10ls.LJIIJJI = c10l4.c.LIZJ;
                    c10kt.LIZIZ(c10ls);
                    this.LIZ.e.dismissAllowingStateLoss();
                    return;
                }
                C10L4 c10l42 = this.LIZ;
                String strLJ = C10LK.LJ(tab);
                c10l42.getClass();
                C19271610Kx c19271610Kx = new C19271610Kx(tab, c10l42.c, c10l42.d, c10l42.D, c10l42.E, true, c10l42.F);
                View view = c10l42.p;
                if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hkp)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.bringToFront();
                }
                FragmentTransaction fragmentTransactionBeginTransaction = c10l42.getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.__res_0x7f010167, 0, 0, R.anim.__res_0x7f010168);
                fragmentTransactionBeginTransaction.add(R.id.hkp, c19271610Kx, "");
                fragmentTransactionBeginTransaction.addToBackStack(strLJ);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        };
    }
}
