package X;

import Y.ACListenerS62S0100000_25;
import Y.AObjectS21S0000000_12;
import android.animation.Animator;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.lynx.BulletTaskTabFragment;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.model.PageLoadReason;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.FlavorUtils;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageAnchorManager;
import com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageBackEventOpt;
import com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageOptimize;
import com.ss.android.ugc.aweme.goldbooster.taskpage.bottom.TaskPageBackEventOps;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.ug.report.FrameTabReporter;
import com.ss.android.ugc.campaign.log.UGAllLinksManager;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0g20, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1154170g20 extends AmeBaseFragment implements InterfaceC1154280g2B, InterfaceC1142870fjm {
    public static final /* synthetic */ int z = 0;
    public C1154190g22 d;
    public Fragment e;
    public ImageView f;
    public InterfaceC1144260fm1 g;
    public C1318760kJT h;

    /* renamed from: m, reason: collision with root package name */
    public Animator.AnimatorListener f2959m;
    public View o;
    public Runnable p;
    public TaskPageBackEventOps s;
    public final String c = "money_growth_open_time_millis";
    public final AtomicBoolean j = new AtomicBoolean(true);
    public String k = "";
    public Map<String, String> l = null;
    public String n = "";
    public C1154510g2Y q = null;
    public boolean r = true;

    /* renamed from: t, reason: collision with root package name */
    public String f2960t = "";
    public Boolean u = Boolean.TRUE;
    public Boolean v = Boolean.FALSE;
    public boolean w = false;
    public boolean x = false;
    public boolean y = true;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/goldbooster/taskpage/TaskPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TaskPageFragment";
    }

    @Override // X.InterfaceC1142870fjm
    public final boolean isShow() {
        return this.x;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        if (!isHidden()) {
            vV(false);
        }
    }

    @Override // X.InterfaceC1142870fjm
    public final boolean bi() {
        TaskPageBackEventOps taskPageBackEventOps = this.s;
        if (taskPageBackEventOps != null && ((C1154210g24) TaskPageBackEventOpt.LIZIZ.getValue()).LIZJ() && taskPageBackEventOps.LIZLLL) {
            return true;
        }
        return false;
    }

    public C1154170g20() {
        FragmentActivity activity = getActivity();
        new WeakReference(activity);
        if (activity != null) {
            this.s = new TaskPageBackEventOps(activity, this);
        }
    }

    @Override // X.InterfaceC1142870fjm
    public final String getContainerId() {
        InterfaceC1155450g44 luckyCatView;
        View realView;
        ActivityResultCaller activityResultCaller = this.e;
        if ((activityResultCaller instanceof InterfaceC1154250g28) && (activityResultCaller instanceof InterfaceC1154240g27) && (luckyCatView = ((InterfaceC1154240g27) activityResultCaller).getLuckyCatView()) != null && (realView = luckyCatView.getRealView()) != null && (realView instanceof BulletContainerView)) {
            String sessionId = ((BulletCardView) realView).getSessionId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("containerId = ");
            sb.append(sessionId);
            ALog.d("TaskPageFragment", StringBuilderCache.release(sb));
            return sessionId;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        View view;
        super.onDestroy();
        Runnable runnable = this.p;
        if (runnable != null && (view = this.o) != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, runnable);
        }
        TaskPageBackEventOps taskPageBackEventOps = this.s;
        if (taskPageBackEventOps != null) {
            ALog.i("task_page_back_event_ops", "unRegisterJsEventSubscriber is called.");
            if (((C1154210g24) TaskPageBackEventOpt.LIZIZ.getValue()).LIZJ()) {
                EventCenter.unregisterJsEventSubscriber("luckycatTaskPageBackEvent", taskPageBackEventOps.LJFF);
                EventCenter.unregisterJsEventSubscriber("luckycatTaskPageTriggerBackEvent", taskPageBackEventOps.LJI);
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.y && this.d != null && !isHidden()) {
            this.y = false;
            this.d.xV(true);
        }
        if (!isHidden()) {
            vV(true);
        }
    }

    @Override // X.InterfaceC1142870fjm
    public final void A9() {
        TaskPageBackEventOps taskPageBackEventOps = this.s;
        if (taskPageBackEventOps != null) {
            long jLIZ = ((C1154210g24) TaskPageBackEventOpt.LIZIZ.getValue()).LIZ();
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("instance_id", taskPageBackEventOps.LIZIZ.getContainerId());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.tas1.bot.tas46", "dointbace", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error msg = ");
                sb.append(th.getMessage());
                ALog.e("task_page_back_event_ops", StringBuilderCache.release(sb));
            }
            EventCenter.enqueueEvent(new Event("leavePageBackEvent", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
            ALog.i("task_page_back_event_ops", "isInterceptBackEvent is called, timeoutDuration = " + jLIZ);
            QmiHandler.removeCallbacks2(taskPageBackEventOps.LJ, taskPageBackEventOps.LJII);
            taskPageBackEventOps.LJ.postDelayed(taskPageBackEventOps.LJII, jLIZ);
        }
    }

    public final Uri wV(String str) {
        if (str != null && !str.isEmpty()) {
            Uri uri = Uri.parse(C1138940fdR.LIZJ(str, this.k));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Fragment任务页的url=");
            sb.append(uri);
            C1139330fe4.LIZ("task_page_init", StringBuilderCache.release(sb), "TaskPageFragment");
            return uri;
        }
        return null;
    }

    public final void AV(boolean z2) {
        if (!z2) {
            FlavorUtils.onDyLite(new AObjectS21S0000000_12(0));
        }
        TaskPageBackEventOps taskPageBackEventOps = this.s;
        if (taskPageBackEventOps != null && !z2) {
            taskPageBackEventOps.LIZLLL = false;
        }
        GoldBoosterDowngradeImpl.LIZ().luckyCatVisibleChange().onNext(Boolean.valueOf(z2));
        if (z2) {
            PageShowParams pageShowParams = new PageShowParams();
            pageShowParams.setReuse(true);
            BtmSDK.INSTANCE.onPageShow((Fragment) this, (Boolean) null, pageShowParams);
            if (this.u.booleanValue()) {
                this.u = Boolean.FALSE;
                return;
            } else {
                C1122690fDE.LIZIZ.LIZJ(getContext(), Uri.parse(this.f2960t), "task_page_fragment");
                return;
            }
        }
        BtmSDK.INSTANCE.onPageHide((Fragment) this, Boolean.TRUE);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z2) throws JSONException {
        super.onHiddenChanged(z2);
        if (z2) {
            vV(false);
        } else {
            vV(true);
            C1154190g22 c1154190g22 = this.d;
            if (c1154190g22 instanceof C1154190g22) {
                c1154190g22.getClass();
                C1139310fe2 c1139310fe2 = C1139320fe3.LIZ;
                if (c1139310fe2.LIZJ()) {
                    Uri uri = Uri.parse(c1154190g22.r);
                    if (uri.isHierarchical()) {
                        Uri uri2 = Uri.parse(c1139310fe2.LIZIZ());
                        if (uri2.isHierarchical()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("origin url = ");
                            sb.append(c1154190g22.r);
                            sb.append("  experiment url = ");
                            sb.append(c1139310fe2.LIZIZ());
                            C1139330fe4.LIZ("task_page_load", StringBuilderCache.release(sb), "RapidTaskTabFragment");
                            if (!TextUtils.equals(uri.getPath(), uri2.getPath())) {
                                String strAddCommonParams = LuckyCatConfigManager.getInstance().addCommonParams(c1139310fe2.LIZIZ(), true);
                                Intrinsics.checkNotNullExpressionValue(strAddCommonParams, "addCommonParams(...)");
                                c1154190g22.r = strAddCommonParams;
                                c1154190g22.aa(strAddCommonParams, PageLoadReason.PAGE_RELOAD);
                            }
                        }
                    }
                }
            }
        }
        if (this.d != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onTabSelected = ");
            boolean z3 = !z2;
            sb2.append(z3);
            StringBuilderCache.release(sb2);
            this.d.xV(z3);
        }
    }

    public final void vV(boolean z2) {
        if (this.x != z2 && z2 && this.r) {
            this.r = false;
        }
        this.x = z2;
        if (z2) {
            Map<String, Boolean> map = FrameTabReporter.LIZ;
            FrameTabReporter.LJ(63);
            if (this.w) {
                FrameTabReporter.LJI(63, "success", null, null, "");
                C1BUW.LIZIZ.LIZLLL("money");
            }
            C1318760kJT c1318760kJT = this.h;
            if (c1318760kJT != null) {
                long jLongValue = ((Long) c1318760kJT.get(this.c, -1L)).longValue();
                if (jLongValue > 0) {
                    final long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                    final boolean zCompareAndSet = this.j.compareAndSet(true, false);
                    this.h.bl1(-1L, this.c);
                    Task.callInBackground(new Callable() { // from class: X.03WV
                        @Override // java.util.concurrent.Callable
                        public final Object call() throws JSONException {
                            long j = jCurrentTimeMillis;
                            boolean z3 = zCompareAndSet;
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("duration", j);
                            jSONObject.put("is_first", z3 ? 1 : 0);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("money_growth", jSONObject, "com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageFragment", "com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageFragment", "lambda$monitorOnVisible$4", "(JZ)Ljava/lang/Object;", ProfileManager.VERSION);
                            return null;
                        }
                    });
                }
            }
            AV(true);
            C1154190g22 c1154190g22 = this.d;
            if (c1154190g22 != null) {
                c1154190g22.iQ();
            }
        } else {
            Map<String, Boolean> map2 = FrameTabReporter.LIZ;
            FrameTabReporter.LJIILJJIL(FrameTabReporter.LIZJ(63));
            AV(false);
            C1154190g22 c1154190g222 = this.d;
            if (c1154190g222 != null) {
                c1154190g222.mH();
            }
        }
        if (C1139270fdy.LJII()) {
            Fragment fragment = this.e;
            if (fragment instanceof C1154470g2U) {
                if (z2) {
                    ((C1154470g2U) fragment).onEnterForeground();
                    return;
                } else {
                    ((C1154470g2U) fragment).onEnterBackground();
                    return;
                }
            }
        }
        ActivityResultCaller activityResultCaller = this.e;
        if (!(activityResultCaller instanceof InterfaceC1154250g28)) {
            return;
        }
        InterfaceC1154250g28 interfaceC1154250g28 = (InterfaceC1154250g28) activityResultCaller;
        if (z2) {
            interfaceC1154250g28.iQ();
        } else {
            interfaceC1154250g28.mH();
        }
    }

    public final void zV(String str) {
        String host;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reloadPage ,mCurrentFragment = ");
        sb.append(this.e);
        ALog.d("TaskPageFragment", StringBuilderCache.release(sb));
        Fragment fragment = this.e;
        if (fragment instanceof C1154470g2U) {
            C1154470g2U c1154470g2U = (C1154470g2U) fragment;
            if (str != null && !str.isEmpty()) {
                Uri uri = wV(str);
                c1154470g2U.getClass();
                Intrinsics.checkNotNullParameter(uri, "uri");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadNewUri. uri=");
                sb2.append(uri);
                C1139330fe4.LIZIZ("task_page_load", StringBuilderCache.release(sb2), "TaskPageBulletFragment");
                c1154470g2U.vV(uri, c1154470g2U.f);
                Uri uri2 = c1154470g2U.e;
                if (uri2 != null) {
                    host = uri2.getHost();
                } else {
                    host = null;
                }
                if (TextUtils.equals(host, "flower")) {
                    C1139330fe4.LIZIZ("task_page_load", "loadNewUri. reCreate bulletView", "TaskPageBulletFragment");
                    View view = c1154470g2U.getView();
                    if (view != null) {
                        c1154470g2U.release();
                        c1154470g2U.uV(view);
                        c1154470g2U.loadUri(uri, c1154470g2U.f, c1154470g2U.p);
                    }
                } else {
                    c1154470g2U.loadUri(uri, c1154470g2U.f, c1154470g2U.p);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("reload uri = ");
                sb3.append(str);
                ALog.d("TaskPageFragment", StringBuilderCache.release(sb3));
                return;
            }
            return;
        }
        if (!(fragment instanceof InterfaceC1154250g28)) {
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("loadNewUri() 是激励容器，重新加载url; reload uri = ");
        sb4.append(str);
        ALog.i("TaskPageFragment", StringBuilderCache.release(sb4));
        ActivityResultCaller activityResultCaller = this.e;
        if (!(activityResultCaller instanceof InterfaceC1154240g27)) {
            return;
        }
        ALog.i("TaskPageFragment", "loadNewUri() 是激励容器，重新加载url; 调用：bulletTaskTabFragment.reload(url)");
        ((InterfaceC1154240g27) activityResultCaller).LJJZ(str);
    }

    public static /* synthetic */ void uV(C1154170g20 c1154170g20, View view) {
        c1154170g20.p = null;
        if (!c1154170g20.isAdded()) {
            C1139330fe4.LIZJ("task_page_init", "fragment has not added", "TaskPageFragment");
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("task_page_fragment_not_been_attached_with_delay", null, "com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageFragment", "com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageFragment", "lambda$onViewCreated$0", "(Landroid/view/View;)V", "0");
        } else {
            if (c1154170g20.getActivity() != null && !c1154170g20.getActivity().isFinishing()) {
                if (c1154170g20.getActivity().isDestroyed()) {
                    C1139330fe4.LIZJ("task_page_init", "HostActivity is destroyed", "TaskPageFragment");
                    return;
                } else {
                    if (view == null) {
                        return;
                    }
                    c1154170g20.xV(view, true);
                    return;
                }
            }
            C1139330fe4.LIZJ("task_page_init", "HostActivity is null or finishing", "TaskPageFragment");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0085  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r6, android.os.Bundle r7) {
        /*
            r5 = this;
            super.onViewCreated(r6, r7)
            com.bytedance.android.btm.api.BtmSDK r2 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            java.lang.String r1 = "a1128.b71059"
            r0 = 0
            r2.registerBtmPageOnCreate(r5, r1, r0)
            r5.o = r6
            X.0g25 r4 = X.C1154230g26.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onViewCreated, configData="
            r1.append(r0)
            r1.append(r4)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r1 = "TaskPageFragment"
            java.lang.String r0 = "task_page_init"
            X.C1139330fe4.LIZIZ(r0, r2, r1)
            r3 = 0
            if (r4 == 0) goto L85
            boolean r2 = r4.LIZ()
            boolean r0 = r4.LIZIZ()
            if (r0 != 0) goto L48
            com.ss.android.ugc.aweme.service.IPerfService r1 = com.ss.android.ugc.aweme.service.PerfServiceImpl.LIZ()
            if (r1 == 0) goto L48
            com.ss.android.ugc.aweme.interfaces.IDeviceTypeInfo r0 = r1.getDeviceTypeInfo()
            if (r0 == 0) goto L48
            com.ss.android.ugc.aweme.interfaces.IDeviceTypeInfo r0 = r1.getDeviceTypeInfo()
            boolean r0 = r0.isPerformancePoor()
            r2 = r2 & r0
        L48:
            if (r2 == 0) goto L85
            r0 = 2131369211(0x7f0a1cfb, float:1.8358394E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            r0 = -1
            r1.setBackgroundColor(r0)
            Y.ARunnableS159S0200000_25 r2 = new Y.ARunnableS159S0200000_25
            r0 = 5
            r2.<init>(r5, r6, r0)
            r5.p = r2
            r0 = 350(0x15e, double:1.73E-321)
            t.TimonTransmit.android_view_View_postDelayed(r6, r2, r0)
        L62:
            androidx.fragment.app.FragmentActivity r0 = r5.getActivity()
            androidx.lifecycle.ViewModelProvider r0 = androidx.lifecycle.ViewModelProviders.of(r0)
            X.0kJT r0 = X.C1318760kJT.Yk1(r0, r5)
            r5.h = r0
            com.ss.android.ugc.aweme.goldbooster.taskpage.bottom.TaskPageBackEventOps r0 = r5.s
            if (r0 != 0) goto L89
            androidx.fragment.app.FragmentActivity r1 = r5.getActivity()
            if (r1 == 0) goto L84
            com.ss.android.ugc.aweme.goldbooster.taskpage.bottom.TaskPageBackEventOps r0 = new com.ss.android.ugc.aweme.goldbooster.taskpage.bottom.TaskPageBackEventOps
            r0.<init>(r1, r5)
            r5.s = r0
            r0.LIZIZ()
        L84:
            return
        L85:
            r5.xV(r6, r3)
            goto L62
        L89:
            r0.LIZIZ()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1154170g20.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    public final void xV(View view, boolean z2) {
        Fragment fragment;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initView. delayMode=");
        sb.append(z2);
        C1139330fe4.LIZ("task_page_init", StringBuilderCache.release(sb), "TaskPageFragment");
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dx4);
        this.f = imageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS62S0100000_25(this, 19));
        String str = C1139270fdy.LIZIZ;
        String str2 = "0";
        if (TextUtils.equals(Uri.parse(C1139270fdy.LIZLLL(false, false, false)).getQueryParameter("show_native_tab_close"), "0")) {
            this.f.setVisibility(8);
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("WEB_TAB_TASK");
        Fragment fragment2 = fragmentFindFragmentByTag;
        if (fragmentFindFragmentByTag == null) {
            if (C1139270fdy.LJII()) {
                C1139330fe4.LIZ("task_page_init", "initView with bullet", "TaskPageFragment");
                String strLIZLLL = C1139270fdy.LIZLLL(false, true, this.v.booleanValue());
                if (C1139270fdy.LJI(strLIZLLL)) {
                    Map<String, Boolean> map = FrameTabReporter.LIZ;
                    FrameTabReporter.LJIILL(63, "start", null, null, "ug_bullet");
                    String strBV = BV(strLIZLLL, this.k, this.n, this.l);
                    this.f2960t = strBV;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("initView() 命中实验，使用ug容器, url = ");
                    sb2.append(strBV);
                    ALog.i("TaskPageFragment", StringBuilderCache.release(sb2));
                    if (!C0WDG.LIZ.LIZIZ) {
                        C1155940g4r.LIZ();
                    }
                    BulletTaskTabFragment bulletTaskTabFragment = new BulletTaskTabFragment(strBV);
                    bulletTaskTabFragment.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.0g2e
                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            LynxContext lynxContext;
                            ALog.i("ILynxClientDelegate", event.name());
                            if (event == Lifecycle.Event.ON_START) {
                                C1154170g20 c1154170g20 = this.a;
                                ActivityResultCaller activityResultCaller = c1154170g20.e;
                                if (!c1154170g20.w && (activityResultCaller instanceof InterfaceC1154240g27)) {
                                    InterfaceC1154240g27 interfaceC1154240g27 = (InterfaceC1154240g27) activityResultCaller;
                                    if (interfaceC1154240g27.getLuckyCatView() != null && interfaceC1154240g27.getLuckyCatView().getRealView() != null && (interfaceC1154240g27.getLuckyCatView().getRealView() instanceof BulletCardView)) {
                                        c1154170g20.w = true;
                                        if (((BulletCardView) interfaceC1154240g27.getLuckyCatView().getRealView()).getKitView() != null && (((BulletCardView) interfaceC1154240g27.getLuckyCatView().getRealView()).getKitView().realView() instanceof LynxView) && (lynxContext = ((LynxView) ((BulletCardView) interfaceC1154240g27.getLuckyCatView().getRealView()).getKitView().realView()).getLynxContext()) != null) {
                                            ALog.d("TaskPageFragment", "update taskPage image async: false");
                                            lynxContext.setEnableAsyncImageCallback(false);
                                        }
                                        ((BulletCardView) interfaceC1154240g27.getLuckyCatView().getRealView()).addLifeCycleListener(new IBulletLifeCycle.Base() { // from class: X.0g2f
                                            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                                            public final ILynxClientDelegate getLynxClient() {
                                                return new ILynxClientDelegate.Base() { // from class: X.0g2i
                                                    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                                                    public final void onFirstScreen(IKitViewService iKitViewService) {
                                                        ALog.d("ILynxClientDelegate", "onFirstScreen");
                                                        Map<String, Boolean> map2 = FrameTabReporter.LIZ;
                                                        FrameTabReporter.LJI(63, "success", "", "", null);
                                                        C1BUW.LIZIZ.LIZLLL("money");
                                                    }

                                                    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                                                    public final void onLoadSuccess(IKitViewService iKitViewService) {
                                                        super.onLoadSuccess(iKitViewService);
                                                        ALog.d("ILynxClientDelegate", "onLoadSuccess");
                                                        Map<String, Boolean> map2 = FrameTabReporter.LIZ;
                                                        FrameTabReporter.LJI(63, "success", "", "", null);
                                                        C1BUW.LIZIZ.LIZLLL("money");
                                                    }

                                                    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                                                    public final void onPageStart(IKitViewService iKitViewService, String str3) {
                                                        ALog.d("ILynxClientDelegate", "onPageStart");
                                                    }

                                                    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                                                    public final void onLoadFailed(IKitViewService iKitViewService, String str3) {
                                                        super.onLoadFailed(iKitViewService, str3);
                                                        ALog.d("ILynxClientDelegate", "onLoadFailed");
                                                        Map<String, Boolean> map2 = FrameTabReporter.LIZ;
                                                        FrameTabReporter.LJI(63, "failed", "", "", null);
                                                    }
                                                };
                                            }
                                        });
                                    }
                                }
                            }
                        }
                    });
                    UGAllLinksManager uGAllLinksManager = UGAllLinksManager.INSTANCE;
                    String str3 = this.k;
                    uGAllLinksManager.getClass();
                    UGAllLinksManager.LJFF(strBV, "page_enter_from", str3);
                    if (Lego.INSTANCE.isBootFinish()) {
                        str2 = ProfileManager.VERSION;
                    }
                    UGAllLinksManager.LJFF(strBV, "enter_state", str2);
                    uGAllLinksManager.injectMetrics(strBV, "page_commit_end", System.currentTimeMillis());
                    UGAllLinksManager.LJFF(strBV, "is_ug_container", ProfileManager.VERSION);
                    fragment = bulletTaskTabFragment;
                } else {
                    ALog.i("TaskPageFragment", "initView() 没有命中实验，使用原来的bullet容器");
                    C1154470g2U c1154470g2U = new C1154470g2U();
                    String enterFrom = this.k;
                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                    c1154470g2U.r = enterFrom;
                    new WeakReference(c1154470g2U);
                    c1154470g2U.q = new C1541590q6s(getActivity());
                    if (this.q == null) {
                        this.q = new C1154510g2Y(this, c1154470g2U);
                    }
                    C1154510g2Y viewService = this.q;
                    Intrinsics.checkNotNullParameter(viewService, "viewService");
                    c1154470g2U.n = viewService;
                    BulletContainerView bulletContainerView = c1154470g2U.l;
                    if (bulletContainerView != null) {
                        bulletContainerView.setLoadingView(viewService);
                        BulletContainerView bulletContainerView2 = c1154470g2U.l;
                        if (bulletContainerView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
                            bulletContainerView2 = null;
                        }
                        BulletContainerView.setErrorView$default(bulletContainerView2, viewService, null, null, 6, null);
                    }
                    String strLJIIIIZZ = GoldBoosterDowngradeImpl.LIZ().getPendantBubbleTipsManager().LJIIIIZZ(C1139270fdy.LIZLLL(false, true, false));
                    TaskPageAnchorManager taskPageAnchorManager = TaskPageAnchorManager.LIZ;
                    String strLJ = TaskPageAnchorManager.LJ(strLJIIIIZZ, this.k);
                    InterfaceC1132150fSU interfaceC1132150fSU = (InterfaceC1132150fSU) GoldPendantService.INSTANCE.query(InterfaceC1132150fSU.class);
                    if (interfaceC1132150fSU != null) {
                        strLJ = interfaceC1132150fSU.LLIIIILZ(strLJ, this.k);
                    }
                    Map<String, String> map2 = this.l;
                    if (map2 != null) {
                        for (Map.Entry<String, String> entry : map2.entrySet()) {
                            if (entry != null) {
                                String key = entry.getKey();
                                String value = entry.getValue();
                                if (key != null && !key.isEmpty() && value != null && !value.isEmpty()) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(strLJ);
                                    sb3.append("&");
                                    sb3.append(key);
                                    sb3.append("=");
                                    sb3.append(value);
                                    strLJ = StringBuilderCache.release(sb3);
                                }
                            }
                        }
                    }
                    Uri uriWV = wV(strLJ);
                    fragment = c1154470g2U;
                    if (uriWV != null) {
                        c1154470g2U.vV(uriWV, null);
                        fragment = c1154470g2U;
                    }
                }
                getView().setBackgroundColor(-1);
                fragment2 = fragment;
                if (this.v.booleanValue()) {
                    getView().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060d70));
                    fragment2 = fragment;
                }
            } else {
                C1139330fe4.LIZ("task_page_init", "initView with rapid", "TaskPageFragment");
                this.d = new C1154190g22();
                if (!this.n.equals("preload")) {
                    this.d.xV(true);
                }
                C1154190g22 c1154190g22 = this.d;
                c1154190g22.getClass();
                fragment2 = c1154190g22;
            }
        }
        this.e = fragment2;
        fragment2.setUserVisibleHint(true);
        fragmentTransactionBeginTransaction.replace(R.id.container, fragment2, "WEB_TAB_TASK");
        UGAllLinksManager uGAllLinksManager2 = UGAllLinksManager.INSTANCE;
        String str4 = C1139270fdy.LIZIZ;
        uGAllLinksManager2.injectMetrics(C1139270fdy.LJ(), "page_commit_start", System.currentTimeMillis());
        if (z2) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commit();
        }
        childFragmentManager.executePendingTransactions();
        C1154190g22 c1154190g222 = this.d;
        if (c1154190g222 != null) {
            c1154190g222.p = this;
        }
        C1122690fDE.LIZIZ.LIZJ(getContext(), Uri.parse(this.f2960t), "task_page_fragment");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d1298, viewGroup, false);
    }

    public static String BV(String str, String str2, String str3, Map map) {
        String strLJIIIIZZ = C1139270fdy.LJIIIIZZ(str);
        if (strLJIIIIZZ == null) {
            return str;
        }
        String strLIZJ = C1138940fdR.LIZJ(strLJIIIIZZ, str2);
        if (GoldBoosterDowngradeImpl.LIZ().getPendantBubbleTipsManager() != null) {
            strLIZJ = GoldBoosterDowngradeImpl.LIZ().getPendantBubbleTipsManager().LJIIIIZZ(strLIZJ);
        }
        TaskPageAnchorManager taskPageAnchorManager = TaskPageAnchorManager.LIZ;
        String url = TaskPageAnchorManager.LJ(strLIZJ, str2);
        InterfaceC1132150fSU interfaceC1132150fSU = (InterfaceC1132150fSU) GoldPendantService.INSTANCE.query(InterfaceC1132150fSU.class);
        if (interfaceC1132150fSU != null) {
            url = interfaceC1132150fSU.LLIIIILZ(url, str2);
        }
        if (TextUtils.equals("preload", str3)) {
            TaskPageOptimize taskPageOptimize = TaskPageOptimize.a;
            Intrinsics.checkNotNullParameter(url, "url");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(url);
            sb.append("&pre_render=1");
            Uri uri = Uri.parse(StringsKt__StringsJVMKt.replace$default(StringBuilderCache.release(sb), "&enable_prefetch=1", "", false, 4, (Object) null));
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            url = SchemaUtilsKt.removeQueryParameterSafely(uri, "scroll_to").toString();
            Intrinsics.checkNotNullExpressionValue(url, "toString(...)");
        }
        TaskPageOptimize taskPageOptimize2 = TaskPageOptimize.a;
        Intrinsics.checkNotNullParameter(url, "url");
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry != null) {
                    String str4 = (String) entry.getKey();
                    String str5 = (String) entry.getValue();
                    if (str4 != null && !str4.isEmpty() && str5 != null && !str5.isEmpty()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(url);
                        sb2.append("&");
                        sb2.append(str4);
                        sb2.append("=");
                        sb2.append(str5);
                        url = StringBuilderCache.release(sb2);
                    }
                }
            }
        }
        return url;
    }
}
