package X;

import Y.AConsumerS133S0100000_46;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.MobEventParamsKey;
import com.ss.android.ugc.aweme.feed.playlettab.PlayletTabFullFeedFragmentV2;
import com.ss.android.ugc.aweme.metrics.StayTimeEvent;
import com.ss.android.ugc.aweme.payment.request.ApplyCouponScene;
import com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterLogger;
import com.ss.android.ugc.aweme.playlet.model.PlayletTabLandingParam;
import com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager;
import com.ss.android.ugc.aweme.playlet.push.PlayletCustomPushUtil;
import com.ss.android.ugc.aweme.playlet.service.PlayletAppWidgetGuideServiceImpl;
import com.ss.android.ugc.aweme.playlet.service.PlayletTabService;
import com.ss.android.ugc.aweme.playlet.setting.PlayletFreeWatchSettings;
import com.ss.android.ugc.aweme.playlet.setting.PlayletPageStatusBarImmersiveExperiment;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabDataPreload;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabLogger;
import com.ss.android.ugc.aweme.playlet.widget.IPlayletAppWidgetGuideService;
import com.ss.android.ugc.aweme.playlet.widget.PlayletAppWidgetGuideSource;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS158S1100000_33;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.1B22, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B22 extends PlayletTabFullFeedFragmentV2 implements InterfaceC1972907hM {
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f4597O;
    public int P;
    public View Q;
    public final CleanModeCommand R;
    public final C1B27 S;
    public Disposable T;
    public boolean U;
    public int V;
    public InterfaceC1297420jl3 W;

    @Override // com.ss.android.ugc.aweme.feed.playlettab.PlayletTabFullFeedFragmentV2, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/playlet/tab/PlayletTabFullFeedFragment";
    }

    @Override // com.ss.android.ugc.aweme.feed.playlettab.PlayletTabFullFeedFragmentV2, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PlayletTabFullFeedFragment";
    }

    @Override // com.ss.android.ugc.aweme.feed.playlettab.PlayletTabFullFeedFragmentV2, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        InterfaceC1297420jl3 interfaceC1297420jl3 = this.W;
        if (interfaceC1297420jl3 != null) {
            interfaceC1297420jl3.onPause();
        }
        this.f4597O = true;
    }

    @Override // com.ss.android.ugc.aweme.feed.playlettab.PlayletTabFullFeedFragmentV2, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        Map<String, String> map = PlayletTabLogger.LIZ;
        MutableLiveData<Boolean> mutableLiveData = PlayletTabLogger.LJFF;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1B27] */
    public C1B22() {
        CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "PlayletTabFullFeedFragment");
        cleanModeCommand.LIZ();
        cleanModeCommand.LIZLLL();
        this.R = cleanModeCommand;
        this.S = new IAccountService.ILoginOrLogoutListener() { // from class: X.1B27
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "PlayletTabFullFeedFragment";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                this.a.aW();
                ((ArrayList) C1678740tg5.LIZ).clear();
            }
        };
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.playlettab.PlayletTabFullFeedFragmentV2, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        AccountProxyService.get().removeLoginOrLogoutListener(this.S);
        this.P = 0;
        InterfaceC1297420jl3 interfaceC1297420jl3 = this.W;
        if (interfaceC1297420jl3 != null) {
            interfaceC1297420jl3.LIZ();
        }
        this.W = null;
    }

    @Override // X.C1B2O
    public final void AV() {
        if (getUserVisibleHint() && this.c != -1) {
            final long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
            if (jCurrentTimeMillis > 0) {
                if (Intrinsics.areEqual("nearby", this.d)) {
                    this.d = "homepage_fresh";
                }
                Worker.postWorker(new Runnable() { // from class: X.1B2M
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws NumberFormatException {
                        int i;
                        String from;
                        MobClickHelper.onEvent(this.a.getContext(), "stay_time", this.a.d, jCurrentTimeMillis, 0L);
                        C1B22 c1b22 = this.a;
                        long j = jCurrentTimeMillis;
                        c1b22.getClass();
                        StayTimeEvent stayTimeEvent = new StayTimeEvent();
                        stayTimeEvent.LJJJJZ = String.valueOf(j);
                        stayTimeEvent.LIZJ = PlayletTabLogger.LIZ().get("enter_from");
                        stayTimeEvent.LJJLI = PlayletTabLogger.LIZ().get("tab_name");
                        stayTimeEvent.LJJLIIIJ = c1b22.h;
                        stayTimeEvent.LJJLIIIIJ = PlayletTabLogger.LIZ().get("enter_from");
                        stayTimeEvent.LIZJ = PlayletTabLogger.LIZ().get("enter_from");
                        String str = PlayletTabLogger.LIZ().get("rank_num");
                        if (str != null) {
                            i = Integer.parseInt(str);
                        } else {
                            i = -1;
                        }
                        stayTimeEvent.LJJLIIIJLLLLLLLZ = i;
                        stayTimeEvent.LJJLIIJ = PlayletTabLogger.LIZ().get("enter_way");
                        HashMap map = new HashMap();
                        PlayletTabLandingParam playletTabLandingParamLJJI = PlayletTabService.LJJIJIIJI().LJJI();
                        if (playletTabLandingParamLJJI != null) {
                            from = playletTabLandingParamLJJI.getFrom();
                        } else {
                            from = null;
                        }
                        String str2 = "";
                        if (from == null) {
                            from = "";
                        }
                        map.put("first_page_openway", from);
                        String str3 = PlayletTabLogger.LIZ().get("first_page_openway_ofday");
                        if (str3 != null) {
                            str2 = str3;
                        }
                        map.put("first_page_openway_ofday", str2);
                        stayTimeEvent.LJJLIIIJLJLI = map;
                        if (C20191713sm.LIZJ()) {
                            stayTimeEvent.LJJLIIIJILLIZJL = C20191713sm.LIZ;
                            stayTimeEvent.LJJLIIIJJI = MobEventParamsKey.EnterMethod.getValue();
                            stayTimeEvent.LJJLIIIJJIZ = C20191713sm.LIZJ;
                        }
                        stayTimeEvent.post();
                    }
                });
            }
            this.c = -1L;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.playlettab.PlayletTabFullFeedFragmentV2, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        String str;
        super.onResume();
        String str2 = "";
        if (this.f4597O) {
            if (!C20191713sm.LIZJ() || (str = C20191713sm.LIZ) == null) {
                str = "";
            }
            PlayletTabLogger.LIZ().get("enter_from");
            PlayletCenterLogger.LIZIZ("homepage_playlet_tab", str);
        }
        MutableLiveData<Boolean> mutableLiveData = PlayletTabLogger.LJFF;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        InterfaceC1297420jl3 interfaceC1297420jl3 = this.W;
        if (interfaceC1297420jl3 != null) {
            interfaceC1297420jl3.onResume();
        }
        if (this.N) {
            ColdStartManager coldStartManager = ColdStartManager.LIZ;
            String str3 = this.f10004J;
            if (str3 != null) {
                str2 = str3;
            }
            coldStartManager.LJIIIZ(str2, "homepage_playlet_stream", "homepage_stream_resume", true);
        }
    }

    @Override // X.C1B2O
    public final void zV() {
        super.zV();
        if (!this.U && AccountProxyService.userService().isLogin() && ((Boolean) PlayletFreeWatchSettings.LIZ.getValue()).booleanValue()) {
            String strLJJIJ = PlayletTabService.LJJIJIIJI().LJJIJ();
            Disposable disposableSubscribe = null;
            if (!((ArrayList) C1678740tg5.LIZ).contains(strLJJIJ) && strLJJIJ != null) {
                this.U = true;
                Disposable disposable = this.T;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.T = null;
                PlayletTabDataPreload playletTabDataPreload = PlayletTabDataPreload.LIZ;
                Observable observableLIZJ = PlayletTabDataPreload.LIZJ("homepage_playlet_stream", strLJJIJ);
                if (observableLIZJ != null) {
                    disposableSubscribe = observableLIZJ.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS158S1100000_33(this, strLJJIJ, 8), 116), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 729), 116));
                }
                this.T = disposableSubscribe;
            }
        }
    }

    public final void cW(boolean z) {
        if (z) {
            CleanModeServiceImpl.LJJIIJZLJL().toggleCleanMode(this, "homepage_playlet_stream", this.R);
        } else {
            CleanModeServiceImpl.LJJIIJZLJL().toggleCleanMode(this, "homepage_playlet_stream", this.R.LJ());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.playlettab.PlayletTabFullFeedFragmentV2, X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            dW(c1690660tzJ);
        } else {
            C822060W6n.LIZIZ(C1B22.class.getSimpleName());
            dW(c1690660tzJ);
        }
    }

    public final void dW(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        boolean zPush = SceneContextTracker.push(this, "handleResumeP", "fragment");
        super.handleResumeP(params);
        SceneContextTracker.pop(zPush);
        IPlayletAppWidgetGuideService iPlayletAppWidgetGuideServiceLJ = PlayletAppWidgetGuideServiceImpl.LJ();
        if (iPlayletAppWidgetGuideServiceLJ != null) {
            PlayletAppWidgetGuideSource playletAppWidgetGuideSource = PlayletAppWidgetGuideSource.ENTER_PAGE_WITH_UNLOCK_FEED_ADS;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("homepage_playlet_tab_");
            sb.append(playletAppWidgetGuideSource.getValue());
            iPlayletAppWidgetGuideServiceLJ.LIZIZ(playletAppWidgetGuideSource, StringBuilderCache.release(sb), null);
        }
    }

    @Subscribe
    public final void onRefreshTabFeed(C854630XXu refreshEvent) {
        String str;
        Intrinsics.checkNotNullParameter(refreshEvent, "refreshEvent");
        if (refreshEvent.LIZ) {
            Map<String, String> map = PlayletTabLogger.LIZ;
            int i = refreshEvent.LIZIZ;
            if (i == 1) {
                str = "bottom_bar";
            } else if (i == 2) {
                str = "click_playlet_tab";
            } else {
                str = "other";
            }
            PlayletTabLogger.LJI = str;
        }
        this.P = 0;
    }

    public final void eW(boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        View view = this.Q;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        int iLIZ = 0;
        if (((Boolean) PlayletPageStatusBarImmersiveExperiment.LIZ.getValue()).booleanValue()) {
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.topMargin = 0 - C1345300l0H.LIZ();
            }
        } else if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (z) {
                iLIZ = 0 - C1345300l0H.LIZ();
            }
            marginLayoutParams.topMargin = iLIZ;
        }
        View view2 = this.Q;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.playlettab.PlayletTabFullFeedFragmentV2, X.C140Z, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Intent intent;
        C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ("homepage_playlet_stream");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1297660jlRLIZIZ.LJ == 0) {
            c1297660jlRLIZIZ.LJ = jCurrentTimeMillis;
        }
        super.onCreate(bundle);
        AccountProxyService.get().addLoginOrLogoutListener(this.S);
        PlayletCustomPushUtil playletCustomPushUtil = PlayletCustomPushUtil.LIZ;
        FragmentActivity activity = getActivity();
        Intent intent2 = null;
        if (activity != null) {
            intent = activity.getIntent();
        } else {
            intent = null;
        }
        playletCustomPushUtil.getClass();
        if (PlayletCustomPushUtil.LIZ(intent)) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                intent2 = activity2.getIntent();
            }
            PlayletCustomPushUtil.LJFF(intent2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00ba  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPlayerControllerRenderFirstFrameEvent(X.C1681590tkg r12) {
        /*
            r11 = this;
            java.lang.String r6 = "homepage_playlet_stream"
            r5 = 0
            r4 = 1
            if (r12 == 0) goto Lb7
            java.lang.String r0 = r12.LIZIZ
            if (r0 == 0) goto Lb7
            boolean r0 = r0.equals(r6)
            if (r0 != r4) goto Lb7
            boolean r0 = r11.N
            if (r0 != 0) goto Lb7
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.playlet.exp.PlayletTabSingleFirstFrameOptExperiment.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.1B0b r0 = (X.C2202021B0b) r0
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L2a
            X.0joB r0 = new X.0joB
            r0.<init>()
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
        L2a:
            long r1 = com.ss.android.ugc.aweme.playlet.tab.PlayletTabLogger.LIZIZ
            r9 = 0
            int r0 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r0 <= 0) goto L79
            X.0jlR r8 = X.C1297240jkl.LIZIZ(r6)
            com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent r0 = r12.LIZJ
            if (r0 == 0) goto L40
            long r2 = r0.getCurrentTimeMillis()
        L3e:
            monitor-enter(r8)
            goto L45
        L40:
            long r2 = java.lang.System.currentTimeMillis()
            goto L3e
        L45:
            long r0 = r8.LJIIJJI     // Catch: java.lang.Throwable -> L4e
            int r7 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r7 != 0) goto L51
            r8.LJIIJJI = r2     // Catch: java.lang.Throwable -> L4e
            goto L51
        L4e:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        L51:
            monitor-exit(r8)
            X.0jlR r2 = X.C1297240jkl.LIZIZ(r6)
            com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent r0 = r12.LIZJ
            if (r0 == 0) goto Lbc
            long r0 = r0.getCurrentTimeMillis()
        L5e:
            r2.LJFF(r0)
            X.0jlR r0 = X.C1297240jkl.LIZIZ(r6)
            long r0 = r0.LJIIIZ
            int r2 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r2 < 0) goto L79
            X.0jlR r0 = X.C1297240jkl.LIZIZ(r6)
            r0.LIZ()
            X.0jlR r0 = X.C1297240jkl.LIZIZ(r6)
            r0.LIZIZ()
        L79:
            r2 = 0
            if (r12 == 0) goto Lba
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r12.LIZ
            if (r0 == 0) goto Lba
            java.lang.String r1 = r0.getSeriesId()
            if (r1 == 0) goto Lba
            int r0 = r1.length()
            if (r0 == 0) goto Lba
            boolean r0 = com.ss.android.ugc.aweme.playlet.exp.PlayletColdStartExp.LIZ()
            if (r0 == 0) goto La2
            boolean r0 = com.ss.android.ugc.aweme.playlet.exp.PlayletColdStartExp.LIZIZ()
            if (r0 == 0) goto La2
            java.lang.String r0 = com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager.LJIIIIZZ
            if (r0 != 0) goto Lb8
            X.08E7 r0 = com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager.LJ
            if (r0 == 0) goto La2
            java.lang.String r2 = r0.LIZIZ
        La2:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 == 0) goto Lba
        La8:
            com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager r2 = com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager.LIZ
            java.lang.String r1 = r11.f10004J
            if (r1 != 0) goto Lb0
            java.lang.String r1 = ""
        Lb0:
            java.lang.String r0 = "homepage_stream_first_frame"
            r2.LJIIIZ(r1, r6, r0, r5)
            r11.N = r4
        Lb7:
            return
        Lb8:
            r2 = r0
            goto La2
        Lba:
            r5 = 1
            goto La8
        Lbc:
            long r0 = java.lang.System.currentTimeMillis()
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1B22.onPlayerControllerRenderFirstFrameEvent(X.0tkg):void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPlayletTabDataRefreshEvent(C1B28 event) {
        Intent intent;
        VerticalViewPager viewPager;
        Object orNull;
        String aid;
        Aweme aweme;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(event, "event");
        PlayletCustomPushUtil playletCustomPushUtil = PlayletCustomPushUtil.LIZ;
        FragmentActivity activity = getActivity();
        Intent intent2 = null;
        if (activity != null) {
            intent = activity.getIntent();
        } else {
            intent = null;
        }
        playletCustomPushUtil.getClass();
        if (PlayletCustomPushUtil.LIZ(intent)) {
            String str = event.LIZIZ;
            if (str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                orNull = CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0);
            } else {
                orNull = null;
            }
            IFeedViewHolder viewHolder = getViewHolder();
            if (viewHolder != null && (aweme = viewHolder.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(orNull, aid)) {
                return;
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                intent2 = activity2.getIntent();
            }
            PlayletCustomPushUtil.LJFF(intent2);
        }
        if (!event.LIZ.isEmpty()) {
            C1009220cGD c1009220cGDWV = WV();
            if (c1009220cGDWV != null) {
                c1009220cGDWV.insertItemList(event.LIZ, 0);
            }
            C1009220cGD c1009220cGDWV2 = WV();
            if (c1009220cGDWV2 != null && (viewPager = c1009220cGDWV2.getViewPager()) != null) {
                viewPager.setCurrentItem(0);
            }
        }
        nf(false);
    }

    @Override // com.ss.android.ugc.aweme.feed.playlettab.PlayletTabFullFeedFragmentV2, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        InterfaceC202373140i adapter;
        Intrinsics.checkNotNullParameter(view, "view");
        C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ("homepage_playlet_stream");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1297660jlRLIZIZ.LJI == 0) {
            c1297660jlRLIZIZ.LJI = jCurrentTimeMillis;
        }
        super.onViewCreated(view, bundle);
        this.Q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._00y_res_0x7f0aafb6);
        C1009220cGD c1009220cGDWV = WV();
        if (c1009220cGDWV != null && (adapter = c1009220cGDWV.getAdapter()) != null) {
            adapter.LJIIJ(new InterfaceC1673940tYL() { // from class: X.1B23
                @Override // X.InterfaceC1673940tYL
                public final void notifyDataSetChanged() {
                    int count;
                    String str;
                    InterfaceC202373140i adapter2;
                    C1009220cGD c1009220cGDWV2 = this.LIZ.WV();
                    if (c1009220cGDWV2 != null && (adapter2 = c1009220cGDWV2.getAdapter()) != null) {
                        count = adapter2.getCount();
                    } else {
                        count = 0;
                    }
                    int i = count - this.LIZ.P;
                    if (!C20191713sm.LIZJ() || (str = C20191713sm.LIZ) == null) {
                        str = "";
                    }
                    C21575419Oz.LIZJ(i, this.LIZ.P, count, "homepage_playlet_stream", str);
                    this.LIZ.P = count;
                }
            });
        }
        VerticalViewPager verticalViewPager = this.w;
        if (verticalViewPager != null) {
            verticalViewPager.LJFF(new ViewPager.OnPageChangeListener() { // from class: X.1AaT
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    IPlayletAppWidgetGuideService iPlayletAppWidgetGuideServiceLJ;
                    C1B22 c1b22 = this.a;
                    int i2 = c1b22.V + 1;
                    c1b22.V = i2;
                    if (i2 > 3 && (iPlayletAppWidgetGuideServiceLJ = PlayletAppWidgetGuideServiceImpl.LJ()) != null) {
                        PlayletAppWidgetGuideSource playletAppWidgetGuideSource = PlayletAppWidgetGuideSource.HOMEPAGE_PLAYLET_TAB_VV_EXCEEDS_X;
                        iPlayletAppWidgetGuideServiceLJ.LIZIZ(playletAppWidgetGuideSource, playletAppWidgetGuideSource.getValue(), null);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.playlettab.PlayletTabFullFeedFragmentV2, X.C140Z, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        InterfaceC1297420jl3 interfaceC1297420jl3LJIILL;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ("homepage_playlet_stream");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1297660jlRLIZIZ.LJFF == 0) {
            c1297660jlRLIZIZ.LJFF = jCurrentTimeMillis;
        }
        Context context = getContext();
        if (context != null) {
            interfaceC1297420jl3LJIILL = C1693260u3V.LIZIZ.LJIILL(null, null, context);
        } else {
            interfaceC1297420jl3LJIILL = null;
        }
        this.W = interfaceC1297420jl3LJIILL;
        if (interfaceC1297420jl3LJIILL != null) {
            interfaceC1297420jl3LJIILL.LIZIZ(ApplyCouponScene.SeriesTabEnter, Boolean.FALSE, null);
        }
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // X.InterfaceC1972907hM
    public final ReplaceResult replaceItems(List<? extends Aweme> newItemList, int i, int i2, InterfaceC999670c0o interfaceC999670c0o) {
        C1008760cFT c1008760cFT;
        Intrinsics.checkNotNullParameter(newItemList, "newItemList");
        T t2 = this.r;
        if (t2 != 0 && (c1008760cFT = (C1008760cFT) t2.getModel()) != null) {
            return c1008760cFT.replaceItems(newItemList, i, i2, interfaceC999670c0o);
        }
        return null;
    }
}
