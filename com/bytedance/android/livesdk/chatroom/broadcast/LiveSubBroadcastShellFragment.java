package com.bytedance.android.livesdk.chatroom.broadcast;

import X.AnonymousClass0632;
import X.C04YA;
import X.C04ZY;
import X.C062V;
import X.C0BUY;
import X.C0QK2;
import X.C0WAJ;
import X.C1433410nIO;
import X.C1445940ncb;
import X.C1453380nob;
import X.C1454060nph;
import X.C1454360nqB;
import X.C1479200oUF;
import X.C1554005vz;
import X.C1566205xx;
import X.C1634230sWI;
import X.C187O;
import X.C1887107Ko;
import X.C275130Ajc;
import X.C279640Aqt;
import X.C280640AsV;
import X.C289910BHu;
import X.C631090OiO;
import X.C936490aMu;
import X.C944660aa5;
import X.InterfaceC1129004Mz;
import X.InterfaceC1302800jtj;
import X.InterfaceC1419010mvA;
import X.InterfaceC1450020njB;
import X.InterfaceC1450140njN;
import X.InterfaceC1450170njQ;
import X.InterfaceC1452270nmo;
import X.InterfaceC1453800npH;
import X.InterfaceC1830106zQ;
import X.InterfaceC316240CLb;
import X.InterfaceC638250Otw;
import X.InterfaceC639450Ovs;
import X.InterfaceC918970Zue;
import X.RunnableC1453960npX;
import Y.AConsumerS117S0100000_30;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastMultiCameraService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.multicamera.RTCInfo;
import com.bytedance.android.live.broadcast.api.monitor.OpenLiveAction;
import com.bytedance.android.live.broadcast.api.monitor.OpenLiveCostMonitor;
import com.bytedance.android.live.broadcast.api.scope.BroadcastOnlyGlobalScope;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BroadcastFullLink;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.AnchorMainPostOptUtils;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.broadcast.monitor.LiveBroadcastSceneOwner;
import com.bytedance.android.livesdk.chatroom.broadcast.utils.RoomCreateStatusHelper;
import com.bytedance.android.livesdk.chatroom.widget.CountDownView;
import com.bytedance.android.livesdk.config.PerformanceTestSettingKey;
import com.bytedance.android.livesdk.config.PerformanceTestSettings;
import com.bytedance.android.livesdk.config.setting.NewShellFragmentConfig;
import com.bytedance.android.livesdk.interactivity.api.utils.MessageStyleFormatter;
import com.bytedance.android.livesdk.monitor.LiveBroadcastLifecycleMonitor;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.LiveComponentStrategySwitch;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveSubBroadcastShellFragment extends C04YA implements C0QK2, C04ZY, WeakHandler.IHandler, InterfaceC1302800jtj, InterfaceC638250Otw {
    public static final /* synthetic */ int x = 0;
    public View c;
    public InterfaceC1450170njQ d;
    public InterfaceC1453800npH e;
    public boolean f;
    public final WeakHandler g;
    public final Boolean h;
    public LiveMode j;
    public View k;
    public StreamUrlExtra l;

    /* renamed from: m, reason: collision with root package name */
    public final PluginProperty<String> f6262m;
    public RTCInfo n;
    public Long o;
    public Long p;
    public final Lazy q;
    public C1454360nqB r;
    public RoomCreateStatusHelper s;

    /* renamed from: t, reason: collision with root package name */
    public final RunnableC1453960npX f6263t;
    public boolean u;
    public boolean v;
    public boolean w;

    @Override // X.C04ZY
    public final void D0() {
    }

    @Override // X.C0QK2
    public final void LJJIIZI(int i) {
    }

    @Override // X.C0QK2
    public final boolean LJJJIL() {
        return true;
    }

    @Override // X.C0QK2
    public final void LJJJJIZL(int i) {
    }

    @Override // X.C0QK2
    public final boolean LLJILLL() {
        return false;
    }

    @Override // X.C0QK2
    public final boolean LLJJ() {
        return true;
    }

    @Override // X.C0QK2
    public final void LLJJIJI() {
    }

    @Override // X.InterfaceC1302800jtj
    public final void LLLLIL(String sourceParams) {
        Intrinsics.checkNotNullParameter(sourceParams, "sourceParams");
    }

    @Override // X.InterfaceC638250Otw
    public final void Q1() {
    }

    @Override // X.C0QK2
    public final boolean Vt() {
        return false;
    }

    @Override // X.C0QK2
    public final void e2(Bundle bundle, String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i) {
    }

    @Override // X.InterfaceC1302800jtj
    public final void fl() {
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/broadcast/LiveSubBroadcastShellFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveSubBroadcastShellFragment";
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // X.C0QK2
    public final void onLiveStreamPushKbps(float f) {
    }

    @Override // X.C0QK2
    public final void switchRecordEnable(boolean z) {
    }

    @Override // X.C0QK2
    public final boolean ti() {
        return false;
    }

    @Override // X.C0QK2
    public final void updateSmallIllegalDialog(boolean z, CharSequence charSequence, CharSequence charSequence2) {
    }

    @Override // X.C0QK2
    public final InterfaceC1450170njQ Fe() {
        return this.d;
    }

    @Override // X.InterfaceC638250Otw
    public final InterfaceC639450Ovs getLiveStream() {
        return vG();
    }

    @Override // X.C0QK2
    public final void stopLive() {
        InterfaceC1453800npH interfaceC1453800npH = this.e;
        if (interfaceC1453800npH != null) {
            interfaceC1453800npH.stopLive();
        }
    }

    @Override // X.C0QK2
    public final void notifyStreamReady() {
        m0();
        InterfaceC1453800npH interfaceC1453800npH = this.e;
        if (interfaceC1453800npH != null) {
            interfaceC1453800npH.notifyStreamReady();
        }
    }

    @Override // X.C0QK2
    public final void onSurfaceRenderReady() {
        if (this.v) {
            InterfaceC1453800npH interfaceC1453800npH = this.e;
            if (interfaceC1453800npH != null) {
                interfaceC1453800npH.onSurfaceRenderReady();
                return;
            }
            return;
        }
        this.w = true;
    }

    @Override // X.C0QK2
    public final InterfaceC639450Ovs vG() {
        InterfaceC1450170njQ interfaceC1450170njQ = this.d;
        if (interfaceC1450170njQ != null) {
            return interfaceC1450170njQ.getLiveStream();
        }
        return null;
    }

    @Override // X.C0QK4
    public final HSImageView y0() {
        View view = this.c;
        if (view != null) {
            return (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_o);
        }
        return null;
    }

    @Override // X.C0QK2
    public final boolean LLJILJIL() {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.findFragmentByTag("IBroadcastCoreFragment") != null) {
            return true;
        }
        return false;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ALogger.e("create_duration", "shell onPause");
        NewBroadcastMonitor.LJIIJJI(NewBroadcastMonitor.SERVICE.SERVICE_SUB_FRAGMENT_PAUSE, "LiveSubBroadcastShellFragment");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        BroadcastFullLink.INSTANCE.getCommonArgs().put("sdk_foreground", Boolean.TRUE);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        BroadcastFullLink.INSTANCE.getCommonArgs().put("sdk_foreground", Boolean.valueOf(C280640AsV.LIZ()));
    }

    public LiveSubBroadcastShellFragment() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "LiveSubBroadcastShellFragment_<init>_mWeakHandler");
        this.g = weakHandler;
        this.h = C1445940ncb.LIZ.getValue();
        this.f6262m = new PluginProperty<>("live_preview_stream_info", "");
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 653));
        this.f6263t = RunnableC1453960npX.a;
    }

    @Override // X.C0QK2
    public final void hideInteractionFragment() {
        FragmentManager supportFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        final InterfaceC1453800npH interfaceC1453800npH = this.e;
        if (interfaceC1453800npH != null) {
            interfaceC1453800npH.setLiveBroadcastFragment(null);
            try {
                FragmentActivity activity = getActivity();
                if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
                    fragmentTransactionBeginTransaction.remove(interfaceC1453800npH.self());
                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.bro.liv192", "remint8fr", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.e("LiveSubBroadcastFunctionBridge", th.toString());
                this.g.post(new Runnable() { // from class: X.0npN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FragmentManager supportFragmentManager2;
                        FragmentTransaction fragmentTransactionBeginTransaction2;
                        FragmentActivity activity2 = this.a.getActivity();
                        if (activity2 != null && (supportFragmentManager2 = activity2.getSupportFragmentManager()) != null && (fragmentTransactionBeginTransaction2 = supportFragmentManager2.beginTransaction()) != null) {
                            fragmentTransactionBeginTransaction2.remove(interfaceC1453800npH.self());
                            fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
                        }
                    }
                });
            }
            this.e = null;
            C187O.LIZJ().LIZIZ();
        }
        this.v = false;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        NewBroadcastMonitor.LJIIJJI(NewBroadcastMonitor.SERVICE.SERVICE_SUB_FRAGMENT_RESUME, "LiveSubBroadcastShellFragment");
        ALogger.e("create_duration", "shell onResume");
        this.h.booleanValue();
        if (C1453380nob.LIZ.getValue().booleanValue() && this.u) {
            this.u = false;
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (supportFragmentManager.findFragmentByTag("IBroadcastStreamFragment") == null) {
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                Object obj = this.d;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                fragmentTransactionBeginTransaction.add(R.id.y_n, (Fragment) obj, "IBroadcastStreamFragment");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
    }

    @Override // X.C0QK2
    public final void m0() {
        int iHashCode;
        Bundle bundle;
        ActivityResultCaller subInteractionFragment;
        InterfaceC1453800npH interfaceC1453800npH;
        InterfaceC639450Ovs liveStream;
        InterfaceC1450140njN interfaceC1450140njNRL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showInteractionFragment mBroadcastCoreFragment hashcode:");
        InterfaceC1453800npH interfaceC1453800npH2 = this.e;
        if (interfaceC1453800npH2 != null) {
            iHashCode = interfaceC1453800npH2.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        ALogger.e("LiveSubBroadcastFunctionBridge", StringBuilderCache.release(sb));
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        String str = InterfaceC1453800npH.LLILZIL;
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(str);
        if (fragmentFindFragmentByTag != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        Bundle arguments = getArguments();
        InterfaceC316240CLb interfaceC316240CLbB3 = null;
        if (arguments != null) {
            bundle = arguments.getBundle(MiPushMessage.KEY_EXTRA);
        } else {
            bundle = null;
        }
        IBroadcastMultiCameraService iBroadcastMultiCameraService = (IBroadcastMultiCameraService) C1566205xx.LIZ.LIZIZ(IBroadcastMultiCameraService.class);
        if (iBroadcastMultiCameraService != null) {
            subInteractionFragment = iBroadcastMultiCameraService.getSubInteractionFragment(this, this.n, this.o, this.p);
        } else {
            subInteractionFragment = null;
        }
        if (subInteractionFragment instanceof InterfaceC1453800npH) {
            interfaceC1453800npH = (InterfaceC1453800npH) subInteractionFragment;
        } else {
            interfaceC1453800npH = null;
        }
        this.e = interfaceC1453800npH;
        if (interfaceC1453800npH != null) {
            interfaceC1453800npH.setArguments(bundle);
            InterfaceC1450170njQ interfaceC1450170njQ = this.d;
            if (interfaceC1450170njQ != null) {
                liveStream = interfaceC1450170njQ.getLiveStream();
            } else {
                liveStream = null;
            }
            interfaceC1453800npH.setLiveStream(liveStream);
            Lazy lazy = MessageStyleFormatter.LIZ;
            InterfaceC1450170njQ interfaceC1450170njQ2 = this.d;
            if (interfaceC1450170njQ2 != null && (interfaceC1450140njNRL = interfaceC1450170njQ2.rL()) != null) {
                interfaceC316240CLbB3 = interfaceC1450140njNRL.B3();
            }
            interfaceC1453800npH.setLiveVideoClientFactory(interfaceC316240CLbB3);
            FragmentTransaction fragmentTransactionBeginTransaction2 = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction2.add(R.id.l30, interfaceC1453800npH.self(), str);
            fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            this.v = true;
        }
        if (this.w) {
            onSurfaceRenderReady();
            this.w = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C04ZY
    public final boolean onBackPressed() {
        String tag;
        ALogger.i("LiveSubBroadcastFunctionBridge", "LiveBroadcastShellFragment#onBackPressed");
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return false;
        }
        Object obj = this.e;
        if (obj instanceof DialogFragment) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
            Dialog dialog = ((DialogFragment) obj).getDialog();
            if (dialog != null) {
                Window window = dialog.getWindow();
                FragmentActivity activity2 = getActivity();
                Intrinsics.checkNotNull(activity2);
                if (window != activity2.getWindow()) {
                    ALogger.i("LiveSubBroadcastFunctionBridge", "is DialogFragment");
                    return false;
                }
            }
        }
        List<Fragment> fragments = activity.getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check fragment,tag = ");
            String simpleName = null;
            if (fragment != 0) {
                tag = fragment.getTag();
            } else {
                tag = null;
            }
            sb.append(tag);
            sb.append(", class = ");
            if (fragment != 0) {
                simpleName = fragment.getClass().getSimpleName();
            }
            sb.append(simpleName);
            ALogger.i("LiveSubBroadcastFunctionBridge", StringBuilderCache.release(sb));
            if ((fragment instanceof InterfaceC1129004Mz) && ((InterfaceC1129004Mz) fragment).onBackPressed()) {
                return true;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mIsLoadingFragment = ");
        sb2.append(this.f);
        ALogger.i("LiveSubBroadcastFunctionBridge", StringBuilderCache.release(sb2));
        return this.f;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        Bundle arguments;
        Bundle bundle;
        InterfaceC1452270nmo interfaceC1452270nmoLIZIZ;
        C0BUY perfManagerExternal;
        super.onDestroy();
        NewBroadcastMonitor.LJIIJJI(NewBroadcastMonitor.SERVICE.SERVICE_SUB_FRAGMENT_DESTROY, "sub_shell_fragment");
        AnchorMainPostOptUtils.clear();
        C1454360nqB c1454360nqB = this.r;
        if (c1454360nqB != null) {
            c1454360nqB.LIZIZ();
        }
        NewBroadcastMonitor.LJIILL();
        LiveBroadcastLifecycleMonitor liveBroadcastLifecycleMonitor = LiveBroadcastLifecycleMonitor.LIZ;
        LiveBroadcastLifecycleMonitor.LIZLLL = false;
        if (LiveBroadcastLifecycleMonitor.LJFF) {
            LiveBroadcastLifecycleMonitor.LJFF = false;
            Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
            C1887107Ko.LIZ().LIZIZ(LiveBroadcastLifecycleMonitor.LIZIZ);
            Disposable disposable = LiveBroadcastLifecycleMonitor.LJ;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null && (perfManagerExternal = iLinkServiceExternal.getPerfManagerExternal()) != null) {
            perfManagerExternal.release();
        }
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        if (iBroadcastService != null) {
            LiveMode liveMode = this.j;
            if (liveMode == null) {
                liveMode = LiveMode.VIDEO;
            }
            iBroadcastService.resetHeap(liveMode, getContext());
        }
        C1454060nph c1454060nph = C1454060nph.LIZ;
        if (c1454060nph.getValue().LIZJ && c1454060nph.getValue().LIZLLL > 0) {
            ALogger.i("【StartLive】", "removeCallbacks");
            QmiHandler.removeCallbacks2(this.g, this.f6263t);
        }
        RoomCreateStatusHelper roomCreateStatusHelper = this.s;
        if (roomCreateStatusHelper != null) {
            roomCreateStatusHelper.a = RoomCreateStatusHelper.RoomStatus.DESTROY_SHELL_FRAGMENT;
        }
        if (NewShellFragmentConfig.LIZ() && (arguments = getArguments()) != null && (bundle = arguments.getBundle(MiPushMessage.KEY_EXTRA)) != null) {
            long j = bundle.getLong("extra_live_start_session_code", 0L);
            if (j > 0) {
                ScopeManager scopeManager = ScopeManager.LIZ;
                BroadcastOnlyGlobalScope.Companion companion = BroadcastOnlyGlobalScope.Companion;
                scopeManager.getClass();
                InterfaceC1450020njB interfaceC1450020njB = (InterfaceC1450020njB) ScopeManager.LJFF(companion, InterfaceC1450020njB.class);
                if (interfaceC1450020njB != null && (interfaceC1452270nmoLIZIZ = interfaceC1450020njB.LIZIZ(j)) != null) {
                    interfaceC1452270nmoLIZIZ.stop("SubShell");
                }
            }
        }
    }

    @Override // X.InterfaceC638250Otw
    public final void xG(Map<String, String> map) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // X.InterfaceC1302800jtj
    public final void DI(String sdkParams) {
        Intrinsics.checkNotNullParameter(sdkParams, "sdkParams");
        PluginProperty<String> pluginProperty = this.f6262m;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, sdkParams);
        ALogger.i("LiveSubBroadcastFunctionBridge", "updateSdkParams by create info.");
        vV(sdkParams, "create_info_success");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            LiveBroadcastSceneOwner.LJII.LIZIZ(activity);
        }
        try {
            IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager != null) {
                iPerformanceManager.reportMemoryWhenEnterLivePage(this, true);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.bro.liv192", "oatt", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1302800jtj
    public final void P1(LiveMode liveMode) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLiveModeChange from ");
        sb.append(this.j);
        sb.append(" to ");
        sb.append(liveMode);
        ALogger.i("LiveSubBroadcastFunctionBridge", StringBuilderCache.release(sb));
        this.j = liveMode;
        NewBroadcastMonitor.LJIILJJIL(liveMode);
        InterfaceC1450170njQ interfaceC1450170njQ = this.d;
        if (interfaceC1450170njQ != null) {
            interfaceC1450170njQ.P1(liveMode);
        }
        String strLIZ = this.f6262m.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getValue(...)");
        vV(strLIZ, "liveMode_change");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        String liveCoreExtraInfo;
        LiveMode liveMode;
        Bundle bundle2;
        Pair<Integer, Integer> pair;
        StreamUrlExtra streamUrlExtra;
        super.onActivityCreated(bundle);
        Bundle arguments = getArguments();
        String string = "";
        if (arguments != null && (bundle2 = arguments.getBundle(MiPushMessage.KEY_EXTRA)) != null) {
            string = bundle2.getString("extra_start_live_sdk_params", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            StreamUrlExtra streamUrlExtra2 = new StreamUrlExtra();
            streamUrlExtra2.setWidth(bundle2.getInt("extra_start_live_stream_width", 0));
            streamUrlExtra2.setHeight(bundle2.getInt("extra_start_live_stream_height", 0));
            this.l = streamUrlExtra2;
            Serializable serializable = bundle2.getSerializable("extra_start_live_landscape_ratio");
            if ((serializable instanceof Pair) && (pair = (Pair) serializable) != null && (streamUrlExtra = this.l) != null) {
                streamUrlExtra.setRatio(pair);
            }
        }
        if (!StringUtils.isEmpty(string)) {
            ALogger.i("StartLiveAllInOne", "start with no room.");
            StreamUrlExtra streamUrlExtra3 = this.l;
            if (streamUrlExtra3 != null && !StringUtils.isEmpty(string) && ((liveMode = this.j) == null || liveMode == LiveMode.VIDEO)) {
                uV(streamUrlExtra3, string, "init_with_sdk_params");
            }
            this.f = true;
        } else {
            StreamUrlExtra streamUrlExtra4 = new StreamUrlExtra();
            streamUrlExtra4.setHeight(OpenOptimizeTakePhotoMaxH.OPTION_H);
            streamUrlExtra4.setWidth(OpenOptimizeTakePhotoMaxW.OPTION_W);
            streamUrlExtra4.setFPS(0);
            streamUrlExtra4.setMaxBitrate(0);
            streamUrlExtra4.setMinBitrate(0);
            streamUrlExtra4.setDefaultBitrate(0);
            streamUrlExtra4.setBitrateAdaptStrategy(0);
            streamUrlExtra4.setAnchorInteractProfile(0);
            streamUrlExtra4.setAudienceInteractProfile(0);
            streamUrlExtra4.setHardwareEncode(false);
            streamUrlExtra4.setProfile(0);
            streamUrlExtra4.setEnableH265(false);
            streamUrlExtra4.setGopSec(0.0f);
            streamUrlExtra4.setEnableBFrame(false);
            streamUrlExtra4.setRoi(false);
            streamUrlExtra4.setSwRoi(false);
            RTCInfo rTCInfo = this.n;
            if (rTCInfo != null && (liveCoreExtraInfo = rTCInfo.getLiveCoreExtraInfo()) != null) {
                uV(streamUrlExtra4, liveCoreExtraInfo, LiveAudienceAvatarConfig.DEFAULT);
            } else {
                return;
            }
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        new C280640AsV(activity);
        C1454360nqB c1454360nqBLIZ = C275130Ajc.LIZ();
        if (c1454360nqBLIZ != null) {
            this.r = c1454360nqBLIZ;
            c1454360nqBLIZ.LIZ(getActivity());
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        FragmentActivity activity;
        super.onCreate(bundle);
        System.currentTimeMillis();
        C1479200oUF.LIZ.startRecord("inter_load_total");
        PerformanceTestSettingKey<Integer> performanceTestSettingKey = PerformanceTestSettings.TEST_SCREEN_BRIGHTNESS;
        if (performanceTestSettingKey.getValue().intValue() > 0) {
            float fFloatValue = performanceTestSettingKey.getValue().floatValue() / 100.0f;
            if (getActivity() != null) {
                FragmentActivity activity2 = getActivity();
                Intrinsics.checkNotNull(activity2);
                if (activity2.getWindow() != null) {
                    FragmentActivity activity3 = getActivity();
                    Intrinsics.checkNotNull(activity3);
                    WindowManager.LayoutParams attributes = activity3.getWindow().getAttributes();
                    if (fFloatValue > 1.0f) {
                        fFloatValue = 1.0f;
                    }
                    attributes.screenBrightness = fFloatValue;
                    FragmentActivity activity4 = getActivity();
                    Intrinsics.checkNotNull(activity4);
                    activity4.getWindow().setAttributes(attributes);
                }
            }
        }
        C279640Aqt.LIZIZ(this);
        NewBroadcastMonitor.LJIIIZ(NewBroadcastMonitor.SERVICE.SERVICE_LIVE_SUB_BROADCAST_ACTIVITY_CREATE);
        if (C062V.LIZ.getValue().booleanValue()) {
            ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C631090OiO.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZJ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1059), 455), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(102), 455));
        }
        LiveBroadcastLifecycleMonitor liveBroadcastLifecycleMonitor = LiveBroadcastLifecycleMonitor.LIZ;
        LiveBroadcastLifecycleMonitor.LIZLLL = true;
        LiveBroadcastLifecycleMonitor.LIZ();
        C936490aMu.LIZ();
        Map<OpenLiveAction, Long> map = OpenLiveCostMonitor.LIZ;
        OpenLiveCostMonitor.LIZIZ(OpenLiveAction.SUB_SHELL_FRAGMENT_CREATE);
        C1454060nph c1454060nph = C1454060nph.LIZ;
        if (c1454060nph.getValue().LIZJ) {
            long j = c1454060nph.getValue().LIZLLL;
            if (j > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delay release: ");
                sb.append(j);
                ALogger.i("【StartLive】", StringBuilderCache.release(sb));
                this.g.postDelayed(this.f6263t, j);
            } else {
                this.f6263t.run();
            }
        }
        if (C1554005vz.LIZ.getValue().booleanValue() && (activity = getActivity()) != null) {
            RoomCreateStatusHelper roomCreateStatusHelper = (RoomCreateStatusHelper) ViewModelProviders.of(activity).get(RoomCreateStatusHelper.class);
            roomCreateStatusHelper.Zk1();
            this.s = roomCreateStatusHelper;
        }
    }

    public final void vV(String str, String str2) {
        StreamUrlExtra streamUrlExtra;
        LiveMode liveMode = this.j;
        if (liveMode == LiveMode.VIDEO || liveMode == LiveMode.MEDIA || liveMode == null) {
            FragmentManager fragmentManager = getFragmentManager();
            if ((fragmentManager == null || fragmentManager.findFragmentByTag("IBroadcastStreamFragment") == null) && (streamUrlExtra = this.l) != null) {
                uV(streamUrlExtra, str, str2);
            }
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        Bitmap previewBitmap;
        int height;
        Bundle bundle2;
        List<Activity> listEmptyList;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (bundle2 = arguments.getBundle(MiPushMessage.KEY_EXTRA)) != null) {
            RTCInfo rTCInfo = new RTCInfo();
            this.n = rTCInfo;
            rTCInfo.setUserId(bundle2.getString("extra_rtc_user_info"));
            rTCInfo.setRtcExtraInfo(bundle2.getString("extra_rtc_extra_info"));
            rTCInfo.setLiveCoreExtraInfo(bundle2.getString("extra_live_core_extra_info"));
            this.o = Long.valueOf(bundle2.getLong("extra_rtc_view_id"));
            this.p = Long.valueOf(bundle2.getLong("extra_rtc_room_id"));
            String string = bundle2.getString("extra_start_live_mode_intent", "");
            if (!StringUtils.isEmpty(string)) {
                Intrinsics.checkNotNull(string);
                this.j = LiveMode.valueOf(string);
            }
            if (bundle2.getBoolean("extra_start_live_optimization", false) && (C062V.LIZ.getValue().booleanValue() || !LiveComponentStrategySwitch.enableAnchorStrategy())) {
                final CountDownView countDownView = (CountDownView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e9w);
                if (countDownView != null) {
                    countDownView.setVisibility(0);
                }
                LiveAccessibilityHelper.LJIILIIL(countDownView);
                if (countDownView != null) {
                    countDownView.setNeedAccessibility(true);
                    countDownView.setCountDownListener(new InterfaceC1830106zQ() { // from class: X.0npK
                        @Override // X.InterfaceC1830106zQ
                        public final void LIZJ() {
                            View view2;
                            ViewGroup viewGroup;
                            CountDownView countDownView2 = countDownView;
                            if (countDownView2 != null) {
                                countDownView2.setVisibility(8);
                            }
                            if (C062V.LIZ.getValue().booleanValue() && (view2 = this.k) != null) {
                                ViewParent parent = view2.getParent();
                                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.k);
                                }
                                this.k = null;
                            }
                        }
                    });
                    countDownView.LIZIZ();
                }
            }
            if (bundle2.getBoolean("extra_start_live_restart") && bundle2.getBoolean("extra_start_live_restart_finish_other") && C1433410nIO.LIZ.getValue().booleanValue()) {
                IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
                if (iHostApp == null || (listEmptyList = iHostApp.getAllActivity()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                for (Activity activity : listEmptyList) {
                    if (!activity.isFinishing() && !Intrinsics.areEqual(activity, getContext())) {
                        activity.finish();
                    }
                }
            }
        }
        Boolean bool = NewBroadcastMonitor.LIZ;
        NewBroadcastMonitor.LJIILJJIL(this.j);
        if (C062V.LIZ.getValue().booleanValue() && this.j == LiveMode.VIDEO) {
            C0WAJ c0waj = C1566205xx.LIZ;
            IBroadcastService iBroadcastService = (IBroadcastService) c0waj.LIZIZ(IBroadcastService.class);
            ImageView imageView = null;
            if (iBroadcastService != null && (previewBitmap = iBroadcastService.getPreviewBitmap()) != null && !previewBitmap.isRecycled()) {
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l30);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d385b, viewGroup, false);
                this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                    imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.image);
                }
                View view2 = this.k;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new FrameLayout.LayoutParams(-1, -1));
                }
                if (imageView != null) {
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (previewBitmap != null) {
                        height = previewBitmap.getHeight();
                    } else {
                        height = marginLayoutParams.height;
                    }
                    marginLayoutParams.height = height;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, marginLayoutParams);
                    imageView.setImageBitmap(previewBitmap);
                }
                viewGroup.addView(this.k);
            }
            IBroadcastService iBroadcastService2 = (IBroadcastService) c0waj.LIZIZ(IBroadcastService.class);
            if (iBroadcastService2 != null) {
                iBroadcastService2.recyclerPreviewBitmap();
            }
        }
        if (AnonymousClass0632.LIZ.getValue().getEnable()) {
            ((InterfaceC1419010mvA) Single.timer(15L, TimeUnit.SECONDS).observeOn(Schedulers.single()).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1060), 455));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        InterfaceC1453800npH interfaceC1453800npH = this.e;
        if (interfaceC1453800npH != null) {
            interfaceC1453800npH.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d385d, viewGroup, false);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.oz4);
        }
        return this.c;
    }

    public final void uV(StreamUrlExtra streamUrlExtra, String str, String str2) {
        boolean z;
        Fragment fragmentCreateBroadcastStreamFragment;
        String str3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showSubBroadcastStreamFragment: ");
        sb.append(str2);
        sb.append(" ,  none");
        ALogger.i("LiveSubBroadcastFunctionBridge", StringBuilderCache.release(sb));
        this.w = false;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("IBroadcastStreamFragment");
        if (fragmentFindFragmentByTag != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            z = true;
        } else {
            z = false;
        }
        LiveMode liveMode = this.j;
        if (liveMode == null) {
            liveMode = LiveMode.VIDEO;
        }
        if (NewShellFragmentConfig.LIZ()) {
            IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_from_sub_shell_for_multi_camera", true);
            fragmentCreateBroadcastStreamFragment = iBroadcastService.createBroadcastStreamFragment(this, liveMode, streamUrlExtra, str, bundle);
        } else {
            fragmentCreateBroadcastStreamFragment = ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).createBroadcastStreamFragment(this, liveMode, streamUrlExtra, str);
        }
        if (fragmentCreateBroadcastStreamFragment instanceof InterfaceC1450170njQ) {
            this.d = (InterfaceC1450170njQ) fragmentCreateBroadcastStreamFragment;
        }
        FragmentTransaction fragmentTransactionBeginTransaction2 = supportFragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction2.add(R.id.y_n, fragmentCreateBroadcastStreamFragment, "IBroadcastStreamFragment");
        fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
        this.u = true;
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_SHOW_SUB_BROADCAST_STREAM_FRAGMENT, null, null, null);
        c944660aa5LIZJ.LJIILIIL(0);
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        c944660aa5LIZJ.LJIIIIZZ(str3, "remove_old");
        c944660aa5LIZJ.LJIIIIZZ(str2, "from");
        c944660aa5LIZJ.LJIIIIZZ("", "room_id");
        c944660aa5LIZJ.LJIIIIZZ(liveMode.name(), "live_mode");
        c944660aa5LIZJ.LIZ().LIZ();
    }
}
