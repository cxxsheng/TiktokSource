package com.bytedance.android.livesdk.floatview;

import X.C04OJ;
import X.C1752906my;
import X.C2388441IVb;
import X.C2396611Il6;
import X.C442650HHg;
import X.C913120ZlD;
import X.C914140Zmr;
import X.C914180Zmv;
import X.C914230Zn0;
import X.C914250Zn2;
import X.C940140aSn;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ViewUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.utils.LiveMultiTabHandler;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.floatview.NewVideoInnerFloatManager;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.FloatWindowBusinessLine;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.LiveBizWindowAbilityCenter;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.model.LiveBizWindowAbilityEnv;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.experiment.LiveInnerFeedMoreLeftEntranceExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class NewVideoInnerFloatManager implements IVideoFloatManager {
    public static final C2388441IVb LJIILJJIL;
    public static final Lazy<C914230Zn0> LJIILL;
    public static final Lazy<NewVideoInnerFloatManager> LJIILLIIL;
    public VideoFloatWindowView LIZ;
    public VideoFloatWindowView LIZIZ;
    public final List<IVideoFloatManager.VideoFloatManagerListener> LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public final List<InnerContextEntity> LJFF;
    public int LJI;
    public final List<Integer> LJII;
    public InnerContextEntity.InnerFloatExtra LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final LiveBizWindowAbilityEnv LJIIJJI;
    public final LiveBizWindowAbilityCenter LJIIL;
    public boolean LJIILIIL;

    public enum ActionType {
        SHOW,
        CLICK,
        MUTECLICK,
        CLOSE,
        RETURNCLICK
    }

    public static final NewVideoInnerFloatManager LJI() {
        return C04OJ.LIZ();
    }

    public static void LJ() {
        C914140Zmr.LIZIZ(0L, "start commerce window", true);
    }

    public static boolean LJIIIZ() {
        VideoFloatWindowView videoFloatWindowView = C04OJ.LIZ().LIZ;
        if (videoFloatWindowView != null && videoFloatWindowView.f6448t) {
            return true;
        }
        return false;
    }

    public static RelativeLayout.LayoutParams LJII() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(1, 1);
        layoutParams.addRule(12);
        layoutParams.addRule(11);
        layoutParams.bottomMargin = (int) C1752906my.LIZ(C442650HHg.LIZ(), 86.0f);
        return layoutParams;
    }

    public final void LIZJ() {
        ((ArrayList) this.LJFF).clear();
        InnerContextEntity.InnerFloatExtra innerFloatExtra = this.LJIIIIZZ;
        if (innerFloatExtra != null) {
            innerFloatExtra.clear();
        }
        this.LJI = 0;
        this.LJ = 0;
    }

    public final boolean LJIIIIZZ() {
        if ((C04OJ.LIZ().LIZ == null || !this.LIZLLL) && this.LJ != 4) {
            return false;
        }
        return true;
    }

    public final boolean LJIIJJI() {
        String value;
        FloatWindowBusinessLine businessLine;
        InnerContextEntity.InnerFloatExtra innerFloatExtra = this.LJIIIIZZ;
        if (innerFloatExtra != null && (businessLine = innerFloatExtra.getBusinessLine()) != null) {
            value = businessLine.getValue();
        } else {
            value = null;
        }
        return Intrinsics.areEqual(value, FloatWindowBusinessLine.MoreAnchor.getValue());
    }

    static {
        Application applicationLIZ = C442650HHg.LIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
        LJIILJJIL = new C2388441IVb(applicationLIZ, new C914250Zn2() { // from class: X.0Zmz
            @Override // X.C914250Zn2, X.InterfaceC2388451IVc
            public final void LIZJ() {
                VideoFloatWindowView videoFloatWindowView;
                LivePlayerView mLivePlayerView$livesdk_release;
                ILivePlayerClient client;
                VideoFloatWindowView videoFloatWindowView2;
                super.LIZJ();
                C2388441IVb c2388441IVb = NewVideoInnerFloatManager.LJIILJJIL;
                VideoFloatWindowView videoFloatWindowView3 = C04OJ.LIZ().LIZ;
                if (((videoFloatWindowView3 != null && videoFloatWindowView3.s) || ((videoFloatWindowView = C04OJ.LIZ().LIZ) != null && (mLivePlayerView$livesdk_release = videoFloatWindowView.getMLivePlayerView$livesdk_release()) != null && (client = mLivePlayerView$livesdk_release.getClient()) != null && !client.isPlaying())) && (videoFloatWindowView2 = C04OJ.LIZ().LIZ) != null) {
                    videoFloatWindowView2.LIZJ();
                }
            }

            @Override // X.C914250Zn2, X.InterfaceC2388451IVc
            public final void LIZIZ(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                C2388441IVb c2388441IVb = NewVideoInnerFloatManager.LJIILJJIL;
                C04OJ.LIZ().LJIILIIL(new InnerContextEntity(activity));
            }

            @Override // X.C914250Zn2, X.InterfaceC2388451IVc
            public final void onStop(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                C2388441IVb c2388441IVb = NewVideoInnerFloatManager.LJIILJJIL;
                C04OJ.LIZ().LJIILL(new InnerContextEntity(activity));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C914250Zn2, X.InterfaceC2388451IVc
            public final void onStart(Activity activity) {
                LifecycleOwner lifecycleOwner;
                Intrinsics.checkNotNullParameter(activity, "activity");
                C2388441IVb c2388441IVb = NewVideoInnerFloatManager.LJIILJJIL;
                NewVideoInnerFloatManager newVideoInnerFloatManagerLIZ = C04OJ.LIZ();
                InnerContextEntity innerContextEntityLIZ = C914240Zn1.LIZ(activity, C04OJ.LIZ().LJIIIIZZ);
                if (activity instanceof LifecycleOwner) {
                    lifecycleOwner = (LifecycleOwner) activity;
                } else {
                    lifecycleOwner = null;
                }
                newVideoInnerFloatManagerLIZ.LJIILJJIL(innerContextEntityLIZ, lifecycleOwner);
            }

            @Override // X.C914250Zn2, X.InterfaceC2388451IVc
            public final void LIZLLL(Context context) {
                super.LIZLLL(context);
                ALogger.i("NewVideoInnerFloatManager", "onBackToDesktop");
                LiveMultiTabHandler liveMultiTabHandler = LiveMultiTabHandler.LIZ;
                IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                if (iHostBusiness != null && iHostBusiness.getLiveMultiTabDepend() != null && LiveInnerFeedMoreLeftEntranceExperiment.LIZ().LJFF()) {
                    C2388441IVb c2388441IVb = NewVideoInnerFloatManager.LJIILJJIL;
                    if (C04OJ.LIZ().LJIIJJI()) {
                        VideoFloatWindowView videoFloatWindowView = C04OJ.LIZ().LIZ;
                        if (videoFloatWindowView != null) {
                            videoFloatWindowView.LIZIZ();
                        }
                        ALogger.i("NewVideoInnerFloatManager", "moreLive pausePullStream");
                        return;
                    }
                }
                if (!NetworkUtils.isNetworkAvailable(context) || NetworkUtils.isWifi(context)) {
                    return;
                }
                C2388441IVb c2388441IVb2 = NewVideoInnerFloatManager.LJIILJJIL;
                VideoFloatWindowView videoFloatWindowView2 = C04OJ.LIZ().LIZ;
                if (videoFloatWindowView2 != null) {
                    videoFloatWindowView2.LIZIZ();
                }
                ALogger.i("NewVideoInnerFloatManager", "4g pausePullStream");
            }

            @Override // X.C914250Zn2, X.InterfaceC2388451IVc
            public final void onPause(Activity activity) {
                Object parent;
                VideoFloatWindowView videoFloatWindowView;
                View view;
                Intrinsics.checkNotNullParameter(activity, "activity");
                C2388441IVb c2388441IVb = NewVideoInnerFloatManager.LJIILJJIL;
                NewVideoInnerFloatManager newVideoInnerFloatManagerLIZ = C04OJ.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onContextPause = ");
                sb.append(activity);
                newVideoInnerFloatManagerLIZ.LJIIL(StringBuilderCache.release(sb));
                VideoFloatWindowView videoFloatWindowView2 = C04OJ.LIZ().LIZ;
                Context context = null;
                if (videoFloatWindowView2 != null) {
                    parent = videoFloatWindowView2.getParent();
                } else {
                    parent = null;
                }
                if ((parent instanceof View) && (view = (View) parent) != null) {
                    context = view.getContext();
                }
                if (Intrinsics.areEqual(ViewUtils.getRequestActivity(context), activity) && (videoFloatWindowView = C04OJ.LIZ().LIZ) != null) {
                    videoFloatWindowView.onPause();
                }
            }

            @Override // X.C914250Zn2, X.InterfaceC2388451IVc
            public final void onResume(Activity activity) {
                Object parent;
                VideoFloatWindowView videoFloatWindowView;
                View view;
                Intrinsics.checkNotNullParameter(activity, "activity");
                C2388441IVb c2388441IVb = NewVideoInnerFloatManager.LJIILJJIL;
                NewVideoInnerFloatManager newVideoInnerFloatManagerLIZ = C04OJ.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onContextResume = ");
                sb.append(activity);
                newVideoInnerFloatManagerLIZ.LJIIL(StringBuilderCache.release(sb));
                VideoFloatWindowView videoFloatWindowView2 = C04OJ.LIZ().LIZ;
                Context context = null;
                if (videoFloatWindowView2 != null) {
                    parent = videoFloatWindowView2.getParent();
                } else {
                    parent = null;
                }
                if ((parent instanceof View) && (view = (View) parent) != null) {
                    context = view.getContext();
                }
                if (Intrinsics.areEqual(ViewUtils.getRequestActivity(context), activity) && (videoFloatWindowView = C04OJ.LIZ().LIZ) != null) {
                    videoFloatWindowView.onResume();
                }
            }
        });
        LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(485));
        LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(486));
    }

    public final void LIZIZ() {
        FrameLayout frameLayoutLIZIZ;
        if (C913120ZlD.LIZ.getValue().LIZ()) {
            VideoFloatWindowView videoFloatWindowView = this.LIZ;
            if (videoFloatWindowView != null) {
                InnerContextEntity containContext = videoFloatWindowView.getContainContext();
                if (containContext != null) {
                    frameLayoutLIZIZ = containContext.LIZIZ();
                } else {
                    frameLayoutLIZIZ = null;
                }
                LIZLLL(frameLayoutLIZIZ);
            }
            LIZJ();
            this.LJ = 0;
            this.LIZ = null;
        }
    }

    public final void LJIIZILJ() {
        FrameLayout frameLayoutLIZIZ;
        ALogger.i("NewVideoInnerFloatManager", "stopShowFloat");
        LJIILLIIL();
        VideoFloatWindowView videoFloatWindowView = this.LIZ;
        if (videoFloatWindowView != null) {
            InnerContextEntity containContext = videoFloatWindowView.getContainContext();
            if (containContext != null) {
                frameLayoutLIZIZ = containContext.LIZIZ();
            } else {
                frameLayoutLIZIZ = null;
            }
            LIZLLL(frameLayoutLIZIZ);
        }
        LIZJ();
        this.LJ = 0;
        LJIJ(this.LIZJ, ActionType.CLOSE, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF() {
        /*
            r7 = this;
            java.util.List<com.bytedance.android.livesdkapi.model.InnerContextEntity> r0 = r7.LJFF
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r4 = r0.size()
            r3 = 1
            int r4 = r4 - r3
        La:
            r0 = -1
            if (r0 >= r4) goto L71
            java.util.List<com.bytedance.android.livesdkapi.model.InnerContextEntity> r0 = r7.LJFF
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r6 = r0.get(r4)
            com.bytedance.android.livesdkapi.model.InnerContextEntity r6 = (com.bytedance.android.livesdkapi.model.InnerContextEntity) r6
            int r0 = r6.LIZLLL
            r5 = 2
            if (r0 != r5) goto L34
            android.app.Activity r2 = r6.LIZ()
            if (r2 == 0) goto L34
            java.util.List<com.bytedance.android.livesdkapi.model.InnerContextEntity> r1 = r7.LJFF
            com.bytedance.android.livesdkapi.model.InnerContextEntity r0 = new com.bytedance.android.livesdkapi.model.InnerContextEntity
            r0.<init>(r2)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L34
        L31:
            int r4 = r4 + (-1)
            goto La
        L34:
            int r1 = r6.LIZLLL
            if (r1 == r3) goto L61
            if (r1 == r5) goto L45
            r0 = 3
            if (r1 != r0) goto L31
            com.bytedance.android.livesdkapi.view.IVideoFloatManager$AutoFloatEnable r0 = r6.LIZJ
            if (r0 == 0) goto L31
            r0.finish()
            goto L31
        L45:
            java.lang.ref.WeakReference<androidx.fragment.app.DialogFragment> r0 = r6.LIZIZ
            if (r0 == 0) goto L31
            java.lang.Object r1 = r0.get()
            androidx.fragment.app.DialogFragment r1 = (androidx.fragment.app.DialogFragment) r1
            if (r1 == 0) goto L31
            androidx.fragment.app.FragmentManager r0 = r1.getFragmentManager()
            if (r0 == 0) goto L31
            boolean r0 = r0.isDestroyed()
            if (r0 != 0) goto L31
            r1.dismissAllowingStateLoss()
            goto L31
        L61:
            java.lang.ref.WeakReference<android.app.Activity> r0 = r6.LIZ
            if (r0 == 0) goto L31
            java.lang.Object r0 = r0.get()
            android.app.Activity r0 = (android.app.Activity) r0
            if (r0 == 0) goto L31
            r0.finish()
            goto L31
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.floatview.NewVideoInnerFloatManager.LJFF():void");
    }

    public NewVideoInnerFloatManager() {
        if (C940140aSn.LIZ()) {
            IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
            if (iHostApp != null) {
                iHostApp.registerLiveLifeCycleListener(LJIILJJIL);
            }
            C914230Zn0 listener = LJIILL.getValue();
            Intrinsics.checkNotNullParameter(listener, "listener");
            ArrayList arrayList = (ArrayList) C2396611Il6.LIZIZ;
            if (!arrayList.contains(listener)) {
                arrayList.add(listener);
            }
        } else {
            ALogger.i("NewVideoInnerFloatManager", "isFloatInsideWindowOpen is false");
        }
        this.LIZJ = new ArrayList();
        new HashSet();
        this.LJFF = new ArrayList();
        this.LJII = new ArrayList();
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(73));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(487));
        LiveBizWindowAbilityEnv liveBizWindowAbilityEnv = new LiveBizWindowAbilityEnv();
        liveBizWindowAbilityEnv.setShowingOnToolbar(AFLambdaS369S0000000_15.get$arr$(NitaOptAB.OPEN_ALL));
        this.LJIIJJI = liveBizWindowAbilityEnv;
        this.LJIIL = new LiveBizWindowAbilityCenter(liveBizWindowAbilityEnv);
    }

    public final void LJIILLIIL() {
        InnerContextEntity.InnerFloatExtra innerFloatExtra;
        InnerContextEntity.InnerFloatExtra innerFloatExtra2;
        ILivePlayerClient client;
        ILivePlayerClient client2;
        VideoFloatWindowView videoFloatWindowView = this.LIZ;
        if (videoFloatWindowView != null) {
            InnerContextEntity innerContextEntity = videoFloatWindowView.l;
            if (innerContextEntity != null && (innerFloatExtra2 = innerContextEntity.LJFF) != null && innerFloatExtra2.getWhetherUnMuteWhenStop()) {
                LivePlayerView livePlayerView = videoFloatWindowView.i;
                if (livePlayerView != null && (client = livePlayerView.getClient()) != null && client.isMute()) {
                    LivePlayerView livePlayerView2 = videoFloatWindowView.i;
                    if (livePlayerView2 != null && (client2 = livePlayerView2.getClient()) != null) {
                        client2.unmute("VideoFloatWindowView.resumeNormal");
                    }
                } else if (Intrinsics.areEqual(videoFloatWindowView.u, Boolean.TRUE) && new SSettingKey<Boolean>() { // from class: X.0OoC
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    RxBus.LIZJ().LIZ(new LiveEvent(48));
                }
            }
            InnerContextEntity innerContextEntity2 = videoFloatWindowView.l;
            if (innerContextEntity2 != null && (innerFloatExtra = innerContextEntity2.LJFF) != null && innerFloatExtra.getForceResumeWhenStop()) {
                RxBus.LIZJ().LIZ(new LiveEvent(42));
                return;
            } else {
                RxBus.LIZJ().LIZ(new LiveEvent(33));
                return;
            }
        }
        InnerContextEntity.InnerFloatExtra innerFloatExtra3 = this.LJIIIIZZ;
        if (innerFloatExtra3 != null && innerFloatExtra3.getForceResumeWhenStop()) {
            RxBus.LIZJ().LIZ(new LiveEvent(42));
        } else {
            RxBus.LIZJ().LIZ(new LiveEvent(33));
        }
    }

    public static boolean LJIIJ(Activity activity) {
        IHostApp iHostApp;
        List<Class> allLiveActivity;
        if (activity == null || (iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class)) == null || (allLiveActivity = iHostApp.getAllLiveActivity()) == null) {
            return false;
        }
        for (Object obj : allLiveActivity) {
            if (((Class) obj).isAssignableFrom(activity.getClass())) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void LJIIL(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("state = ");
        sb.append(this.LJ);
        sb.append("  ");
        sb.append(text);
        ALogger.i("NewVideoInnerFloatManager", StringBuilderCache.release(sb));
    }

    public final void LIZLLL(FrameLayout frameLayout) {
        ViewParent parent;
        VideoFloatWindowView videoFloatWindowView = this.LIZ;
        if (videoFloatWindowView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detach ");
            sb.append(videoFloatWindowView.getContainContext());
            LJIIL(StringBuilderCache.release(sb));
            this.LIZLLL = false;
            VideoFloatWindowView videoFloatWindowView2 = this.LIZ;
            if (videoFloatWindowView2 != null) {
                parent = videoFloatWindowView2.getParent();
            } else {
                parent = null;
            }
            if (Intrinsics.areEqual(frameLayout, parent)) {
                videoFloatWindowView.stop();
                if (frameLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, this.LIZ);
                }
                if (!C913120ZlD.LIZ.getValue().LIZ()) {
                    this.LIZ = null;
                }
            }
        }
    }

    public final void LJIILIIL(InnerContextEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onContextDestroy = ");
        sb.append(entity);
        LJIIL(StringBuilderCache.release(sb));
        if (((ArrayList) this.LJFF).contains(entity)) {
            ((ArrayList) this.LJFF).remove(entity);
        }
        if (((ArrayList) this.LJII).contains(Integer.valueOf(entity.hashCode()))) {
            ((ArrayList) this.LJII).remove(Integer.valueOf(entity.hashCode()));
        }
        if (this.LJI == entity.hashCode()) {
            LIZJ();
        }
    }

    public final void LJIILL(InnerContextEntity entity) {
        InnerContextEntity containContext;
        InnerContextEntity containContext2;
        Intrinsics.checkNotNullParameter(entity, "entity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onContextStop = ");
        sb.append(entity);
        LJIIL(StringBuilderCache.release(sb));
        int i = this.LJ;
        if (i != 2 && i != 4) {
            return;
        }
        C2388441IVb c2388441IVb = LJIILJJIL;
        if (!c2388441IVb.a && i == 4 && ((ArrayList) C04OJ.LIZ().LJFF).contains(entity) && (((ArrayList) C04OJ.LIZ().LJFF).size() <= 1 || entity.hashCode() == this.LJI)) {
            LJIILLIIL();
            this.LJ = 0;
            C04OJ.LIZ().LIZLLL = false;
        }
        VideoFloatWindowView videoFloatWindowView = C04OJ.LIZ().LIZ;
        if (videoFloatWindowView != null && (containContext = videoFloatWindowView.getContainContext()) != null && containContext.equals(entity)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("equal ");
            VideoFloatWindowView videoFloatWindowView2 = C04OJ.LIZ().LIZ;
            String simpleName = null;
            if (videoFloatWindowView2 != null) {
                containContext2 = videoFloatWindowView2.getContainContext();
            } else {
                containContext2 = null;
            }
            sb2.append(containContext2);
            sb2.append("  ");
            sb2.append(entity);
            LJIIL(StringBuilderCache.release(sb2));
            if (!c2388441IVb.a && ((ArrayList) C04OJ.LIZ().LJFF).size() == 1) {
                Activity topActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getTopActivity();
                if (topActivity != null) {
                    simpleName = topActivity.getClass().getSimpleName();
                }
                if (!Intrinsics.areEqual(simpleName, ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getTimingCloseActivityName())) {
                    LJIILLIIL();
                    C04OJ.LIZ().LIZLLL(entity.LIZIZ());
                    C04OJ.LIZ().LIZLLL = false;
                    this.LJ = 0;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onContextDetach and resume ");
                    sb3.append(entity);
                    LJIIL(StringBuilderCache.release(sb3));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.livesdkapi.model.InnerContextEntity r14, androidx.lifecycle.LifecycleOwner r15) {
        /*
            Method dump skipped, instructions count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.floatview.NewVideoInnerFloatManager.LIZ(com.bytedance.android.livesdkapi.model.InnerContextEntity, androidx.lifecycle.LifecycleOwner):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(com.bytedance.android.livesdkapi.model.InnerContextEntity r9, androidx.lifecycle.LifecycleOwner r10) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.floatview.NewVideoInnerFloatManager.LJIILJJIL(com.bytedance.android.livesdkapi.model.InnerContextEntity, androidx.lifecycle.LifecycleOwner):void");
    }

    public static void LJIJ(List list, ActionType actionType, boolean z) {
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(list);
        int i = C914180Zmv.LIZ[actionType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener = (IVideoFloatManager.VideoFloatManagerListener) it.next();
                                if (videoFloatManagerListener != null) {
                                    videoFloatManagerListener.onReturnClick();
                                }
                            }
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener2 = (IVideoFloatManager.VideoFloatManagerListener) it2.next();
                        if (videoFloatManagerListener2 != null) {
                            videoFloatManagerListener2.onClose(z);
                        }
                    }
                    return;
                }
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener3 = (IVideoFloatManager.VideoFloatManagerListener) it3.next();
                    if (videoFloatManagerListener3 != null) {
                        videoFloatManagerListener3.onMuteButtonClick(z);
                    }
                }
                return;
            }
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener4 = (IVideoFloatManager.VideoFloatManagerListener) it4.next();
                if (videoFloatManagerListener4 != null) {
                    videoFloatManagerListener4.onClick();
                }
            }
            return;
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener5 = (IVideoFloatManager.VideoFloatManagerListener) it5.next();
            if (videoFloatManagerListener5 != null) {
                videoFloatManagerListener5.onShow();
            }
        }
    }
}
