package X;

import Y.ACListenerS40S0100000_2;
import Y.AConsumerS125S0100000_38;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.screen.bean.LiveRequestScene;
import com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsAwemeListFragment$tryRefreshMediaMixList$2;
import com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsFragmentTab;
import com.ss.android.ugc.aweme.feedliveshare.screen.model.FlsAwemeModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.10Kx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19271610Kx extends AmeBaseFragment implements C0XH9<Aweme>, InterfaceC1512505pI, AnonymousClass0582, InterfaceC19265010Ij {
    public static final FlsFragmentTab u = FlsFragmentTab.Recommend;
    public static final AwemeListPanelParams v = new AwemeListPanelParams(new User(), AwemeListPanelParams.TargetUserType.Audience, 0L, AwemeListPanelParams.ShareFeedStatus.WATCHING, null, 0, false, 112);
    public static final C10L0 w = new C10KT() { // from class: X.10L0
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
    public static final C19271810Kz x = new C10L2() { // from class: X.10Kz
        @Override // X.C10L2
        public final void onMediaItemClick(MixStruct mixStruct) {
        }
    };
    public static final C10L1 y = new InterfaceC1256904pA() { // from class: X.10L1
        @Override // X.InterfaceC1256904pA
        public final void onClickBack() {
        }

        @Override // X.InterfaceC1256904pA
        public final void onClickClose() {
        }
    };
    public final FlsFragmentTab c;
    public final AwemeListPanelParams d;
    public final C10KT e;
    public final C10L2 f;
    public final InterfaceC1256904pA g;
    public final boolean h;
    public final InterfaceC1250104o4 j;
    public DmtStatusView k;
    public DmtStatusView.Builder l;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f3898m;
    public C19271910La n;
    public C148M o;
    public FlsAwemeModel p;
    public ConstraintLayout q;
    public ImageView r;
    public DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f3899t;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feedliveshare/screen/fragment/FlsAwemeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FlsAwemeListFragment";
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Aweme> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
    }

    public C19271610Kx() {
        this(u, v, w, x, y);
    }

    @Override // X.InterfaceC19265010Ij
    public final void dw() {
        RecyclerView recyclerView = this.f3898m;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Disposable disposable = this.f3899t;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        C19271910La c19271910La;
        if (isViewValid() && (c19271910La = this.n) != null) {
            c19271910La.showLoadMoreLoading();
        }
    }

    @Override // X.InterfaceC19265010Ij
    public final void zw() {
        RecyclerView recyclerView = this.f3898m;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
    }

    @Override // X.C0XH9
    public final void showLoading() {
        C19271910La c19271910La;
        DmtStatusView dmtStatusView;
        if (isViewValid() && (c19271910La = this.n) != null && c19271910La.getItemCount() == 0 && (dmtStatusView = this.k) != null) {
            dmtStatusView.showLoading();
        }
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        FlsAwemeModel flsAwemeModel;
        C148M c148m;
        if (isViewValid() && (flsAwemeModel = this.p) != null && flsAwemeModel.isHasMore() && (c148m = this.o) != null) {
            c148m.sendRequest(4, Integer.valueOf(LiveRequestScene.PANEL.getValue()));
        }
    }

    public final boolean tryRefreshList() {
        boolean zIsLoading;
        DmtStatusView dmtStatusView;
        if (!isViewValid()) {
            return false;
        }
        if (!NetworkStateManager.getInstance().LIZ()) {
            DmtToast.makeNegativeToast(getContext(), R.string.network_unavailable).show();
            DmtStatusView dmtStatusView2 = this.k;
            if (dmtStatusView2 != null) {
                dmtStatusView2.showError();
            }
            return false;
        }
        C19271910La c19271910La = this.n;
        if (c19271910La != null && c19271910La.getItemCount() == 0 && (dmtStatusView = this.k) != null) {
            dmtStatusView.showLoading();
        }
        C148M c148m = this.o;
        if (c148m != null) {
            zIsLoading = c148m.isLoading();
        } else {
            zIsLoading = false;
        }
        C148M c148m2 = this.o;
        if (c148m2 != null) {
            c148m2.sendRequest(1, Integer.valueOf(LiveRequestScene.PANEL.getValue()));
        }
        if (this.c == FlsFragmentTab.Publish) {
            String uid = this.d.LIZ.getUid();
            String str = "";
            if (uid == null) {
                uid = "";
            }
            String secUid = this.d.LIZ.getSecUid();
            if (secUid != null) {
                str = secUid;
            }
            Disposable disposable = this.f3899t;
            if (disposable != null) {
                disposable.dispose();
            }
            this.f3899t = C10LV.LIZ(uid, str, this.d.LIZJ, 0L, 24).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 350), 65), new AConsumerS125S0100000_38((Function1) FlsAwemeListFragment$tryRefreshMediaMixList$2.INSTANCE, 65));
        }
        return zIsLoading;
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        Context context;
        Context context2;
        if (!isViewValid()) {
            return;
        }
        FlsFragmentTab flsFragmentTab = this.c;
        if (flsFragmentTab == FlsFragmentTab.Favorite) {
            if (isViewValid() && (context2 = getContext()) != null) {
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context2);
                Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
                DmtTextView dmtTextViewCreateStatusTextView = createStatusTextView(context2, R.string.__res_0x7f115413);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewCreateStatusTextView, new ACListenerS40S0100000_2(this, 2190));
                builderCreateDefaultBuilder.setErrorView(dmtTextViewCreateStatusTextView);
                if (Intrinsics.areEqual(this.d.LIZ.getUid(), AccountProxyService.userService().getCurUserId())) {
                    Integer cache = C818910Vxe.LIZ.LJIILLIIL().getCache();
                    if (cache != null && cache.intValue() == 0) {
                        builderCreateDefaultBuilder.setEmptyView(uV(this, R.string.__res_0x7f11312a, R.string.__res_0x7f1130ed));
                    } else {
                        builderCreateDefaultBuilder.setEmptyView(uV(this, R.string.__res_0x7f11312a, R.string.__res_0x7f1130ee));
                    }
                } else if (!this.d.LIZ.isShowFavoriteList()) {
                    builderCreateDefaultBuilder.setEmptyView(uV(this, R.string.__res_0x7f113129, R.string.__res_0x7f113128));
                } else {
                    User user = this.d.LIZ;
                    if (user.isBlock) {
                        builderCreateDefaultBuilder.setEmptyView(uV(this, R.string.__res_0x7f11312a, R.string.__res_0x7f113119));
                    } else if (user.isBlocked()) {
                        builderCreateDefaultBuilder.setEmptyView(uV(this, R.string.__res_0x7f11312a, R.string.__res_0x7f11311b));
                    } else {
                        builderCreateDefaultBuilder.setEmptyView(uV(this, R.string.__res_0x7f11312a, R.string.__res_0x7f113132));
                    }
                }
                DmtStatusView dmtStatusView = this.k;
                if (dmtStatusView != null) {
                    dmtStatusView.reset();
                    dmtStatusView.setBuilder(builderCreateDefaultBuilder);
                }
            }
        } else if (flsFragmentTab == FlsFragmentTab.Publish && isViewValid() && (context = getContext()) != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder2 = DmtStatusView.Builder.createDefaultBuilder(context);
            Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder2, "createDefaultBuilder(...)");
            DmtTextView dmtTextViewCreateStatusTextView2 = createStatusTextView(context, R.string.__res_0x7f115413);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewCreateStatusTextView2, new ACListenerS40S0100000_2(this, 2192));
            builderCreateDefaultBuilder2.setErrorView(dmtTextViewCreateStatusTextView2);
            if (Intrinsics.areEqual(this.d.LIZ.getUid(), AccountProxyService.userService().getCurUserId())) {
                builderCreateDefaultBuilder2.setEmptyView(createStatusTextView(context, R.string.__res_0x7f11311e));
            } else if (C10W6.LJIJJ(this.d.LIZ)) {
                builderCreateDefaultBuilder2.setEmptyView(uV(this, R.string.__res_0x7f11312e, R.string.__res_0x7f11312d));
            } else {
                User user2 = this.d.LIZ;
                if (user2.isBlock) {
                    builderCreateDefaultBuilder2.setEmptyView(uV(this, R.string.__res_0x7f11312a, R.string.__res_0x7f11311c));
                } else if (user2.isBlocked()) {
                    builderCreateDefaultBuilder2.setEmptyView(uV(this, R.string.__res_0x7f11312a, R.string.__res_0x7f11311a));
                } else {
                    builderCreateDefaultBuilder2.setEmptyView(uV(this, R.string.__res_0x7f11312a, R.string.__res_0x7f113133));
                }
            }
            DmtStatusView dmtStatusView2 = this.k;
            if (dmtStatusView2 != null) {
                dmtStatusView2.reset();
                dmtStatusView2.setBuilder(builderCreateDefaultBuilder2);
            }
        }
        DmtStatusView dmtStatusView3 = this.k;
        if (dmtStatusView3 != null) {
            dmtStatusView3.showEmpty();
        }
    }

    @Override // X.AnonymousClass0582
    public final void onMediaItemClick(MixStruct mixStruct) {
        this.f.onMediaItemClick(mixStruct);
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        DmtStatusView dmtStatusView;
        if (isViewValid() && (dmtStatusView = this.k) != null) {
            dmtStatusView.showError();
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z && !this.h) {
            C19273010Ll.LJI(this.d, this.c);
        }
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, kotlin.Unit] */
    @Override // X.AnonymousClass0582
    public final void onAwemeItemClick(Aweme aweme) {
        AwemeListPanelParams.ShareFeedStreamType shareFeedStreamType;
        Long longOrNull;
        String roomId;
        int i = C0G6W.LIZ[this.c.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    shareFeedStreamType = AwemeListPanelParams.ShareFeedStreamType.UNKNOWN;
                } else {
                    shareFeedStreamType = AwemeListPanelParams.ShareFeedStreamType.LIVE;
                }
            } else {
                shareFeedStreamType = AwemeListPanelParams.ShareFeedStreamType.FAVORITE;
            }
        } else {
            shareFeedStreamType = AwemeListPanelParams.ShareFeedStreamType.PUBLISH;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            C10KT c10kt = this.e;
            C10LS c10ls = new C10LS();
            c10ls.LIZJ(shareFeedStreamType);
            c10ls.LIZIZ(aweme);
            c10ls.LJ = this.p;
            Intrinsics.checkNotNullParameter(this.d.LJIIL, "<set-?>");
            c10ls.LJI = this.d.LIZ.getUid();
            c10ls.LJFF = this.d.LIZ.getUid();
            AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
            if (anonymousClass1478 != null && (roomId = anonymousClass1478.getRoomId()) != null) {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(roomId);
            } else {
                longOrNull = null;
            }
            c10ls.LJIIJJI = longOrNull;
            c10kt.LIZIZ(c10ls);
            this.g.onClickClose();
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public final DmtTextView createStatusTextView(Context context, int i) {
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060098));
        dmtTextView.setText(i);
        return dmtTextView;
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) {
        DmtStatusView dmtStatusView = this.k;
        if (dmtStatusView != null) {
            dmtStatusView.reset(true);
        }
        C19271910La c19271910La = this.n;
        if (c19271910La != null) {
            c19271910La.resetLoadMoreState();
        }
        C19271910La c19271910La2 = this.n;
        if (c19271910La2 != null) {
            c19271910La2.setData(list);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    @Override // X.C0XH9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoadMoreResult(java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r4, boolean r5) {
        /*
            r3 = this;
            boolean r0 = r3.isViewValid()
            if (r0 != 0) goto L7
            return
        L7:
            X.10La r0 = r3.n
            r1 = 1
            if (r0 == 0) goto L73
            r0.resetLoadMoreState()
            r0.LLLLZI(r4)
            int r0 = r0.getBasicItemCount()
            if (r0 != 0) goto L48
            if (r5 != 0) goto L48
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r3.k
            if (r0 == 0) goto L48
            boolean r0 = r0.isLoading()
            if (r0 != r1) goto L48
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r3.k
            if (r0 == 0) goto L2b
            r0.showEmpty()
        L2b:
            X.10La r2 = r3.n
            if (r2 == 0) goto L39
            r0 = 2131833105(0x7f113111, float:1.9299283E38)
            java.lang.String r0 = X.C817760Vvn.LJFF(r0)
            r2.LLLLLIL(r0)
        L39:
            X.10La r0 = r3.n
            if (r0 == 0) goto L40
            r0.LLLLLLLLLL()
        L40:
            X.10La r0 = r3.n
            if (r0 == 0) goto L47
            r0.setShowFooter(r1)
        L47:
            return
        L48:
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r4)
            if (r0 == 0) goto L66
            if (r5 == 0) goto L66
            com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams r0 = r3.d
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.LIZ
            boolean r0 = r0.isBlocked()
            if (r0 != 0) goto L66
            com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams r0 = r3.d
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.LIZ
            boolean r0 = r0.isBlock
            if (r0 != 0) goto L66
            r3.loadMore()
            return
        L66:
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r4)
            if (r0 != 0) goto L73
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r3.k
            if (r0 == 0) goto L73
            r0.reset(r1)
        L73:
            if (r5 != 0) goto L47
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19271610Kx.onLoadMoreResult(java.util.List, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0175  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r10, android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19271610Kx.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d11bc, (ViewGroup) null);
    }

    public static View uV(C19271610Kx c19271610Kx, int i, int i2) {
        Context context = c19271610Kx.getContext();
        if (context == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        DmtTextView dmtTextView = new DmtTextView(context);
        dmtTextView.setText(i);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.ConstTextInverse));
        dmtTextView.setTextSize(1, 17.0f);
        dmtTextView.setGravity(1);
        dmtTextView.setPadding(0, 0, 0, UnitUtils.dp2px(12.0d));
        linearLayout.addView(dmtTextView);
        DmtTextView dmtTextView2 = new DmtTextView(context);
        dmtTextView2.setText(i2);
        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060098));
        dmtTextView2.setTextSize(1, 14.0f);
        dmtTextView2.setGravity(1);
        linearLayout.addView(dmtTextView2);
        linearLayout.setPadding(UnitUtils.dp2px(32.0d), 0, UnitUtils.dp2px(32.0d), 0);
        return linearLayout;
    }

    public /* synthetic */ C19271610Kx(FlsFragmentTab flsFragmentTab, AwemeListPanelParams awemeListPanelParams, C10KT c10kt, C10L2 c10l2, InterfaceC1256904pA interfaceC1256904pA) {
        this(flsFragmentTab, awemeListPanelParams, c10kt, c10l2, interfaceC1256904pA, false, null);
    }

    public C19271610Kx(FlsFragmentTab fragmentTab, AwemeListPanelParams params, C10KT listener, C10L2 mediaListener, InterfaceC1256904pA operationListener, boolean z, InterfaceC1250104o4 interfaceC1250104o4) {
        Intrinsics.checkNotNullParameter(fragmentTab, "fragmentTab");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(mediaListener, "mediaListener");
        Intrinsics.checkNotNullParameter(operationListener, "operationListener");
        this.c = fragmentTab;
        this.d = params;
        this.e = listener;
        this.f = mediaListener;
        this.g = operationListener;
        this.h = z;
        this.j = interfaceC1250104o4;
    }
}
