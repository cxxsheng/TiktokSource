package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcast.preview.inter.BroadcastLiveStreamPool;
import com.bytedance.android.live.broadcast.preview.inter.BroadcastStreamDestroyReason;
import com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.broadcast.preview.v2.component.listener.ComponentLoadedWithRoomCreateInfoHandler;
import com.bytedance.android.live.broadcast.preview.v2.mediacore.VideoAudioEffectCoreManager;
import com.bytedance.android.live.broadcast.preview.v2.scene.OthersComponentViewModel;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.broadcast.preview.v2.scene.ViewModelCenter;
import com.bytedance.android.live.broadcast.preview.widgetloadstrategy.PreviewWidgetConfigLoaderNew;
import com.bytedance.android.live.broadcast.toolbar.PreviewToolbarDataContext;
import com.bytedance.android.live.broadcast.widget.PreviewCoverPickerWidget;
import com.bytedance.android.live.broadcast.widget.PreviewCustomBgWidget;
import com.bytedance.android.live.broadcast.widget.PreviewLiveInformationWidget;
import com.bytedance.android.live.broadcast.widget.PreviewMediaAlertWidget;
import com.bytedance.android.live.broadcast.widget.PreviewStickerWidget;
import com.bytedance.android.live.broadcast.widget.PreviewVoiceLiveThemeWidget;
import com.bytedance.android.live.broadcast.widget.StartLiveWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.effect.view.EffectLivePreviewActivityProxy;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.comp.EnumComponent;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_PREVIEW_ENABLE_LIVECORE_RENDER;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.NewShellFragmentConfig;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdk.config.setting.StartPageAbConfig;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0naq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444850naq extends C04YA implements InterfaceC2399651Iq0, InterfaceC945170aau {
    public final StartLiveScene c = new StartLiveScene(this);

    @Override // X.InterfaceC2399651Iq0
    public final Fragment getFragment() {
        return this;
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/preview/v2/NewStartLiveFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "NewStartLiveFragment";
    }

    @Override // X.InterfaceC2399651Iq0
    public final void mp() {
    }

    @Override // X.InterfaceC2399651Iq0
    public final boolean v7() {
        return false;
    }

    @Override // X.InterfaceC2399651Iq0
    public final void O1() {
        this.c.g.LJI();
    }

    @Override // X.InterfaceC945170aau
    public final boolean isViewValidforCover() {
        return super.isViewValid();
    }

    @Override // X.InterfaceC2399651Iq0
    public final void C1() {
        C0B66 c0b66 = (C0B66) this.c.getAbility(C0B66.class);
        if (c0b66 != null) {
            c0b66.C1();
        }
    }

    @Override // X.InterfaceC2399651Iq0
    public final void LLJJIJI() {
        this.c.g.LIZJ().LIZLLL();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.c.getClass();
    }

    @Override // X.InterfaceC2399651Iq0
    public final void K2() {
        StartLiveEventViewModel startLiveEventViewModelLIZIZ;
        NextLiveData<Integer> nextLiveDataAl1;
        ViewModelCenter viewModelCenter = this.c.e;
        if (viewModelCenter != null && (startLiveEventViewModelLIZIZ = viewModelCenter.LIZIZ()) != null && (nextLiveDataAl1 = startLiveEventViewModelLIZIZ.al1()) != null) {
            nextLiveDataAl1.postValue(5);
        }
    }

    @Override // X.InterfaceC2399651Iq0
    public final int getCameraType() {
        this.c.g.getClass();
        PluginProperty<Integer> pluginProperty = LivePluginProperties.KEY_LIVE_CAMERA_TYPE;
        pluginProperty.getClass();
        Object objLIZIZ = C289870BHq.LIZIZ(pluginProperty);
        Intrinsics.checkNotNullExpressionValue(objLIZIZ, "getCommonValue(...)");
        return ((Number) objLIZIZ).intValue();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        final VideoAudioEffectCoreManager videoAudioEffectCoreManager = this.c.g;
        videoAudioEffectCoreManager.getClass();
        if (VideoAudioEffectCoreManager.LJIILL() && videoAudioEffectCoreManager.a.n) {
            MainThreadPostUtils.LIZJ(new Runnable() { // from class: X.0QCO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC639670OwE interfaceC639670OwE;
                    if (!videoAudioEffectCoreManager.LJFF()) {
                        if (new SSettingKey<Boolean>() { // from class: X.0QCR
                            {
                                Boolean bool = Boolean.FALSE;
                            }
                        }.getValue().booleanValue()) {
                            InterfaceC639050OvE interfaceC639050OvE = videoAudioEffectCoreManager.l;
                            if (interfaceC639050OvE != null && interfaceC639050OvE.getLiveStream() != null && (interfaceC639670OwE = videoAudioEffectCoreManager.f) != null) {
                                interfaceC639670OwE.closeCamera();
                            }
                        } else {
                            InterfaceC639670OwE interfaceC639670OwE2 = videoAudioEffectCoreManager.f;
                            if (interfaceC639670OwE2 != null) {
                                interfaceC639670OwE2.closeCamera();
                            }
                        }
                    }
                    VideoAudioEffectCoreManager.LJIIL(videoAudioEffectCoreManager);
                }
            }, 10L);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        boolean z;
        super.onPause();
        VideoAudioEffectCoreManager videoAudioEffectCoreManager = this.c.g;
        videoAudioEffectCoreManager.getClass();
        if (VideoAudioEffectCoreManager.LJIILL() && videoAudioEffectCoreManager.a.n && ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom() == null) {
            Integer value = videoAudioEffectCoreManager.a.e.LIZIZ().al1().getValue();
            if (value != null && value.intValue() == 5) {
                z = true;
            } else {
                z = false;
            }
            if (C1421080myV.LIZ.getValue().intValue() > 0 && z) {
                return;
            }
            VideoAudioEffectCoreManager.LJIIJJI(videoAudioEffectCoreManager);
        }
    }

    @Override // X.InterfaceC2399651Iq0
    public final void LLJ() {
        IPreviewWidget iPreviewWidget;
        InterfaceC639670OwE interfaceC639670OwE;
        StartLiveScene startLiveScene = this.c;
        startLiveScene.n = true;
        startLiveScene.e.LIZLLL().ml1().setValue(Boolean.TRUE);
        VideoAudioEffectCoreManager videoAudioEffectCoreManager = startLiveScene.g;
        C0QC5 c0qc5 = videoAudioEffectCoreManager.h;
        if (c0qc5 != null) {
            videoAudioEffectCoreManager.LJ();
            c0qc5.LIZIZ();
        }
        C0QC5 c0qc52 = videoAudioEffectCoreManager.h;
        if (c0qc52 != null) {
            c0qc52.LIZ(videoAudioEffectCoreManager.LJ());
        }
        C0QC3 c0qc3 = videoAudioEffectCoreManager.i;
        if (c0qc3 != null) {
            c0qc3.onLiveLayoutShow(videoAudioEffectCoreManager.LJ());
        }
        LivePluginProperties.CURRENT_PREVIEW_START_TIME_V3.LIZJ(Long.valueOf(System.currentTimeMillis()));
        LivePluginProperties.CURRENT_PREVIEW_START_TIME.LIZJ(Long.valueOf(SystemClock.elapsedRealtime()));
        LiveMode liveModeLIZLLL = videoAudioEffectCoreManager.a.LIZLLL();
        if (liveModeLIZLLL != null) {
            if (VideoAudioEffectCoreManager.LJIILL()) {
                C0QCS c0qcs = videoAudioEffectCoreManager.n;
                if (c0qcs != null) {
                    c0qcs.kE();
                }
                EffectLivePreviewActivityProxy effectLivePreviewActivityProxyLIZJ = videoAudioEffectCoreManager.LIZJ();
                if (effectLivePreviewActivityProxyLIZJ != null) {
                    effectLivePreviewActivityProxyLIZJ.LIZLLL();
                }
                videoAudioEffectCoreManager.LIZIZ(liveModeLIZLLL);
            } else {
                videoAudioEffectCoreManager.LIZIZ(liveModeLIZLLL);
            }
        }
        if (VideoAudioEffectCoreManager.LJIILL() && C0QCQ.LIZ.getValue().booleanValue() && (interfaceC639670OwE = videoAudioEffectCoreManager.f) != null) {
            interfaceC639670OwE.ge(false);
        }
        Iterator<Map.Entry<String, WeakReference<Widget>>> it = startLiveScene.h.LJ.entrySet().iterator();
        while (it.hasNext()) {
            LifecycleOwner lifecycleOwner = it.next().getValue().get();
            if ((lifecycleOwner instanceof IPreviewWidget) && (iPreviewWidget = (IPreviewWidget) lifecycleOwner) != null) {
                iPreviewWidget.LLJ();
            }
        }
    }

    @Override // X.InterfaceC2399651Iq0
    public final void LLJI() {
        IPreviewWidget iPreviewWidget;
        InterfaceC639670OwE interfaceC639670OwE;
        StartLiveScene startLiveScene = this.c;
        startLiveScene.n = false;
        startLiveScene.e.LIZLLL().ml1().setValue(Boolean.FALSE);
        VideoAudioEffectCoreManager videoAudioEffectCoreManager = startLiveScene.g;
        C0QC3 c0qc3 = videoAudioEffectCoreManager.i;
        if (c0qc3 != null && c0qc3.LJIILIIL && c0qc3.LIZ != null && c0qc3.LJIILJJIL) {
            c0qc3.LJ(null);
            C0QC3.LIZ(c0qc3, c0qc3.LJFF, c0qc3.LJI, c0qc3.LJII, c0qc3.LJIIIIZZ, true, false, false, 384);
        }
        C0QC5 c0qc5 = videoAudioEffectCoreManager.h;
        if (c0qc5 != null) {
            try {
                c0qc5.LIZ.LIZLLL();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.pre44", "res7olpre4res10", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.i("PreviewResolutionHelper", "restoreOldPreviewResolution failed");
            }
        }
        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
        if (NewStartLiveFragmentConfig.LIZ(null)) {
            if (videoAudioEffectCoreManager.a.c.getContext() != null) {
                StartLiveViewModel startLiveViewModelLJ = videoAudioEffectCoreManager.a.e.LJ();
                C062K value = startLiveViewModelLJ.jl1().getValue();
                value.LIZ = 1.0f;
                value.LIZIZ = 1.0f;
                value.LIZJ = 1.0f;
                C068T.LJIIIZ = 1.0f;
                startLiveViewModelLJ.jl1().setValue(value);
                videoAudioEffectCoreManager.LJIILJJIL("");
            }
            if (C0QCQ.LIZ.getValue().booleanValue() && (interfaceC639670OwE = videoAudioEffectCoreManager.f) != null) {
                interfaceC639670OwE.ge(true);
            }
        }
        Iterator<Map.Entry<String, WeakReference<Widget>>> it = startLiveScene.h.LJ.entrySet().iterator();
        while (it.hasNext()) {
            LifecycleOwner lifecycleOwner = it.next().getValue().get();
            if ((lifecycleOwner instanceof IPreviewWidget) && (iPreviewWidget = (IPreviewWidget) lifecycleOwner) != null) {
                iPreviewWidget.LLJI();
            }
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        boolean z;
        C0QC8 c0qc8;
        C0QC3 c0qc3;
        super.onDestroy();
        StartLiveScene startLiveScene = this.c;
        startLiveScene.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewStartLiveFragment[");
        sb.append(startLiveScene.hashCode());
        sb.append("] onDestroy");
        ALogger.i("NewStartLiveFragmentTag", StringBuilderCache.release(sb));
        IRoomService iRoomService = (IRoomService) ServiceManager.getService(IRoomService.class);
        boolean z2 = false;
        if (iRoomService != null) {
            iRoomService.setBroadcastActivityDirectlyShow(false);
        }
        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
        if (!NewStartLiveFragmentConfig.LIZ(null) && !NewShellFragmentConfig.LIZ()) {
            startLiveScene.e.LJFF();
        }
        VideoAudioEffectCoreManager videoAudioEffectCoreManager = startLiveScene.g;
        if (videoAudioEffectCoreManager.LJFF() && (c0qc3 = videoAudioEffectCoreManager.i) != null) {
            c0qc3.LIZJ(true);
        }
        if (!videoAudioEffectCoreManager.b.isDisposed()) {
            videoAudioEffectCoreManager.b.dispose();
        }
        videoAudioEffectCoreManager.g = null;
        if (LIVE_ANCHOR_PREVIEW_ENABLE_LIVECORE_RENDER.INSTANCE.getValue().booleanValue()) {
            C645190PCg.LIZ.getClass();
            C645190PCg.LJ = false;
            C645190PCg.LIZLLL = null;
        }
        boolean zBooleanValue = videoAudioEffectCoreManager.a.e.LIZLLL().ql1().getValue().booleanValue();
        Integer value = videoAudioEffectCoreManager.a.e.LIZIZ().al1().getValue();
        if (value != null && value.intValue() == 5) {
            z = true;
        } else {
            z = false;
        }
        if (VideoAudioEffectCoreManager.LJIILL() && !zBooleanValue && !z) {
            videoAudioEffectCoreManager.a.e.LIZIZ().al1().setValue(0);
            if (!videoAudioEffectCoreManager.LJFF() || !videoAudioEffectCoreManager.a.LJ().LJII || !C1559805wv.LIZ.getValue().booleanValue()) {
                HashMap<String, InterfaceC639050OvE> map = BroadcastLiveStreamPool.LIZ;
                BroadcastLiveStreamPool.LIZLLL(BroadcastStreamDestroyReason.EXIT_PREVIEW_PAGE);
            }
        } else if (C1421080myV.LIZ.getValue().intValue() > 0 && !VideoAudioEffectCoreManager.LJIILL() && z && (c0qc8 = videoAudioEffectCoreManager.j) != null) {
            c0qc8.LJ(0, 0, null);
        }
        startLiveScene.f.LIZLLL();
        C1444860nar c1444860nar = startLiveScene.h;
        PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew = c1444860nar.LJFF;
        if (previewWidgetConfigLoaderNew != null) {
            ((CompositeDisposable) previewWidgetConfigLoaderNew.LIZIZ.getValue()).clear();
        }
        C1444920nax c1444920nax = c1444860nar.LIZLLL;
        if (c1444920nax != null) {
            ((CompositeDisposable) c1444920nax.LJ.LIZ.getValue()).clear();
        }
        C187O.LIZJ().LIZIZ();
        PreviewToolbarDataContext previewToolbarDataContext = c1444860nar.LIZJ;
        if (previewToolbarDataContext != null) {
            Iterator it = ((HashMap) previewToolbarDataContext.o).entrySet().iterator();
            while (it.hasNext()) {
                ((BasePreviewToolbarItem) ((Map.Entry) it.next()).getValue()).LJIIIIZZ();
            }
            for (Map.Entry entry : ((HashMap) previewToolbarDataContext.p).entrySet()) {
                if (entry.getValue() instanceof C1443900nZJ) {
                    Object value2 = entry.getValue();
                    Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.toolbar.item.PreviewSimpleSwitchItem");
                    Disposable disposable = ((C1904207Rd) value2).o;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                }
            }
            previewToolbarDataContext.f.clear();
        }
        C280670AsY c280670AsY = startLiveScene.j;
        Iterator<Map.Entry<Class<? extends InterfaceC1445020nb7>, InterfaceC1445020nb7>> it2 = c280670AsY.LIZ.entrySet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().qh1();
        }
        c280670AsY.LIZ.clear();
        if (NewShellFragmentConfig.LIZ()) {
            boolean zBooleanValue2 = startLiveScene.e.LIZLLL().ql1().getValue().booleanValue();
            Integer value3 = startLiveScene.e.LIZIZ().al1().getValue();
            if (value3 != null && value3.intValue() == 5) {
                z2 = true;
            }
            if (!zBooleanValue2 && !z2) {
                ((InterfaceC1452270nmo) startLiveScene.d.getValue()).stop("Preview");
            } else {
                ALogger.i("BroadcastScopeTag", "don't stop whole broadcast scope.");
            }
        }
        Lazy lazy2 = NewStartLiveFragmentConfig.LIZ;
        if (NewStartLiveFragmentConfig.LIZ(null) || NewShellFragmentConfig.LIZ()) {
            startLiveScene.e.LJFF();
        }
        ((LinkedHashMap) startLiveScene.b).clear();
        C1();
    }

    @Override // X.InterfaceC2399651Iq0
    public final void X8(InterfaceC1445130nbI interfaceC1445130nbI) {
        this.c.f5631m = interfaceC1445130nbI;
    }

    @Override // X.InterfaceC2399651Iq0
    public final void LJJLJ(HashMap<String, String> map) {
        InterfaceC1437980nPl interfaceC1437980nPl = (InterfaceC1437980nPl) this.c.getAbility(InterfaceC1437980nPl.class);
        if (interfaceC1437980nPl != null) {
            interfaceC1437980nPl.LJJLJ(map);
        }
    }

    @Override // X.InterfaceC2399651Iq0
    public final void LLLLLZIL(InterfaceC1302800jtj listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        StartLiveScene startLiveScene = this.c;
        startLiveScene.getClass();
        startLiveScene.l = listener;
    }

    @Override // X.InterfaceC2399651Iq0
    public final void U1(InterfaceC639670OwE interfaceC639670OwE) {
        VideoAudioEffectCoreManager videoAudioEffectCoreManager = this.c.g;
        videoAudioEffectCoreManager.f = interfaceC639670OwE;
        videoAudioEffectCoreManager.g = interfaceC639670OwE;
    }

    @Override // X.InterfaceC2399651Iq0
    public final void LLIIII(int i) {
        this.c.g.getClass();
        LivePluginProperties.KEY_LIVE_CAMERA_TYPE.LIZJ(Integer.valueOf(i));
    }

    @Override // X.InterfaceC2399651Iq0
    public final void LJJJLZIJ(Bundle bundle) {
        StartLiveScene startLiveScene = this.c;
        startLiveScene.getClass();
        C1419230mvW c1419230mvW = PreviewSourceParam.Companion;
        String string = bundle.getString("sourceParams");
        c1419230mvW.getClass();
        PreviewSourceParam previewSourceParamLIZIZ = C1419230mvW.LIZIZ(string);
        PreviewSourceParam value = startLiveScene.e.LJ().Vl1().getValue();
        if (value != null) {
            value.update(previewSourceParamLIZIZ);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ALogger.d("NewStartLiveFragmentTag", "onCreate");
        final StartLiveScene startLiveScene = this.c;
        C280670AsY c280670AsY = startLiveScene.j;
        c280670AsY.LIZ(InterfaceC1444650naW.class, new C1444450naC(startLiveScene));
        c280670AsY.LIZ(C1445170nbM.class, new C1445170nbM(startLiveScene));
        final Fragment fragment = startLiveScene.c;
        c280670AsY.LIZ(InterfaceC1445230nbS.class, new InterfaceC1445230nbS(startLiveScene, fragment) { // from class: X.0nat
            public final StartLiveScene a;
            public final Fragment b;

            @Override // X.InterfaceC1445020nb7
            public final /* synthetic */ void qh1() {
            }

            @Override // X.InterfaceC1445230nbS
            public final void finish() {
                Activity activity;
                FragmentActivity activity2;
                Fragment fragment2 = this.b;
                if (fragment2 != null && (activity2 = fragment2.getActivity()) != null) {
                    activity2.finish();
                }
                if (C1559805wv.LIZ.getValue().booleanValue() && this.a.LJ().LJII) {
                    WeakReference<Context> weakReference = C1445000nb5.LIZ;
                    Context context = null;
                    if (weakReference != null) {
                        context = weakReference.get();
                    }
                    if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                        activity.finish();
                    }
                }
            }

            @Override // X.InterfaceC1445230nbS
            public final void JV() {
                View view;
                View view2;
                ViewGroup viewGroup;
                ViewGroup viewGroup2;
                Lazy lazy = NewStartLiveFragmentConfig.LIZ;
                View view3 = null;
                if (NewStartLiveFragmentConfig.LIZ(null)) {
                    View viewFindViewById = this.a.findViewById(R.id.yyx);
                    Fragment fragment2 = this.b;
                    if (fragment2 != null) {
                        view2 = fragment2.getView();
                    } else {
                        view2 = null;
                    }
                    if ((view2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view2) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, viewFindViewById);
                    }
                    Fragment fragment3 = this.b;
                    if (fragment3 != null) {
                        view3 = fragment3.getView();
                    }
                    if ((view3 instanceof ViewGroup) && (viewGroup = (ViewGroup) view3) != null) {
                        viewGroup.addView(viewFindViewById);
                        return;
                    }
                    return;
                }
                Fragment fragment4 = this.b;
                if (fragment4 == null || (view = fragment4.getView()) == null) {
                    return;
                }
                UtilityKotlinExtentionsKt.LJIJI(view);
            }

            @Override // X.InterfaceC1445230nbS
            public final void SZ() {
                View view;
                View view2;
                ViewGroup viewGroup;
                ViewGroup viewGroup2;
                Lazy lazy = NewStartLiveFragmentConfig.LIZ;
                View view3 = null;
                if (NewStartLiveFragmentConfig.LIZ(null)) {
                    View viewFindViewById = this.a.findViewById(R.id.yyx);
                    Fragment fragment2 = this.b;
                    if (fragment2 != null) {
                        view2 = fragment2.getView();
                    } else {
                        view2 = null;
                    }
                    if ((view2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view2) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, viewFindViewById);
                    }
                    Fragment fragment3 = this.b;
                    if (fragment3 != null) {
                        view3 = fragment3.getView();
                    }
                    if ((view3 instanceof ViewGroup) && (viewGroup = (ViewGroup) view3) != null) {
                        viewGroup.addView(viewFindViewById, 0);
                        return;
                    }
                    return;
                }
                Fragment fragment4 = this.b;
                if (fragment4 == null || (view = fragment4.getView()) == null) {
                    return;
                }
                UtilityKotlinExtentionsKt.LJIL(view);
            }

            {
                Intrinsics.checkNotNullParameter(startLiveScene, "scene");
                this.a = startLiveScene;
                this.b = fragment;
            }
        });
        final C1444860nar c1444860nar = startLiveScene.h;
        PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew = null;
        WidgetManager widgetManagerOf = WidgetManager.of(c1444860nar.LIZ.c, (View) null);
        Intrinsics.checkNotNullExpressionValue(widgetManagerOf, "of(...)");
        c1444860nar.LIZIZ = widgetManagerOf;
        c1444860nar.LJFF = new PreviewWidgetConfigLoaderNew(widgetManagerOf);
        final PreviewWidgetContext previewWidgetContextLIZLLL = c1444860nar.LIZ.e.LIZLLL();
        WidgetManager widgetManager = c1444860nar.LIZIZ;
        if (widgetManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
            widgetManager = null;
        }
        widgetManager.setWidgetConfigHandler(new C1441510nVS(previewWidgetContextLIZLLL, c1444860nar.LIZ.c));
        final PreviewToolbarDataContext previewToolbarDataContext = new PreviewToolbarDataContext(previewWidgetContextLIZLLL, c1444860nar.LIZ);
        c1444860nar.LIZJ = previewToolbarDataContext;
        WidgetManager widgetManager2 = c1444860nar.LIZIZ;
        if (widgetManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
            widgetManager2 = null;
        }
        Intrinsics.checkNotNullParameter(widgetManager2, "<set-?>");
        previewToolbarDataContext.u = widgetManager2;
        c1444860nar.LIZ.j.LIZ(InterfaceC1444210nZo.class, previewToolbarDataContext);
        PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew2 = c1444860nar.LJFF;
        if (previewWidgetConfigLoaderNew2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
            previewWidgetConfigLoaderNew2 = null;
        }
        InterfaceC1444570naO interfaceC1444570naO = new InterfaceC1444570naO(previewToolbarDataContext) { // from class: X.0naM
            public final PreviewToolbarDataContext LIZ;

            {
                Intrinsics.checkNotNullParameter(previewToolbarDataContext, "previewToolbarDataContext");
                this.LIZ = previewToolbarDataContext;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1444570naO
            public final void LIZ(C0QKM desc, Widget widget) {
                IPreviewWidget iPreviewWidget;
                C1441490nVQ c1441490nVQ;
                Intrinsics.checkNotNullParameter(desc, "desc");
                Intrinsics.checkNotNullParameter(widget, "widget");
                if ((widget instanceof IPreviewWidget) && (iPreviewWidget = (IPreviewWidget) widget) != null) {
                    Boolean boolValueOf = Boolean.valueOf(widget.getClass().isAnnotationPresent(ToolAreaItem.class));
                    if (boolValueOf.booleanValue()) {
                        boolValueOf.booleanValue();
                        PreviewToolbarDataContext previewToolbarDataContext2 = this.LIZ;
                        String keyName = desc.LIZ().LIZ();
                        previewToolbarDataContext2.getClass();
                        Intrinsics.checkNotNullParameter(keyName, "keyName");
                        ((HashMap) previewToolbarDataContext2.f5642m).put(keyName, iPreviewWidget);
                        Object obj = ((HashMap) previewToolbarDataContext2.o).get(keyName);
                        if ((obj instanceof C1441490nVQ) && (c1441490nVQ = (C1441490nVQ) obj) != null) {
                            c1441490nVQ.L = iPreviewWidget;
                            iPreviewWidget.ec(c1441490nVQ);
                        }
                    }
                }
            }
        };
        previewWidgetConfigLoaderNew2.getClass();
        previewWidgetConfigLoaderNew2.LIZLLL.add(interfaceC1444570naO);
        StartLiveScene startLiveScene2 = c1444860nar.LIZ;
        c1444860nar.LIZLLL = new C1444920nax(startLiveScene2, previewToolbarDataContext, startLiveScene2.e.LJ(), c1444860nar.LIZ.g.LIZJ(), c1444860nar.LIZ.e.LIZIZ(), c1444860nar.LIZ.LJ().LJFF);
        PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew3 = c1444860nar.LJFF;
        if (previewWidgetConfigLoaderNew3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
            previewWidgetConfigLoaderNew3 = null;
        }
        InterfaceC1444570naO interfaceC1444570naO2 = new InterfaceC1444570naO() { // from class: X.0naN
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1444570naO
            public final void LIZ(C0QKM desc, Widget widget) {
                Intrinsics.checkNotNullParameter(desc, "desc");
                Intrinsics.checkNotNullParameter(widget, "widget");
                c1444860nar.LJ.put(desc.LIZ().LIZ(), new WeakReference<>(widget));
                if (widget instanceof IPreviewWidget) {
                    ((IPreviewWidget) widget).LLJ();
                }
            }
        };
        previewWidgetConfigLoaderNew3.getClass();
        previewWidgetConfigLoaderNew3.LIZLLL.add(interfaceC1444570naO2);
        if (c1444860nar.LIZ.LJ().LJIIIIZZ) {
            PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew4 = c1444860nar.LJFF;
            if (previewWidgetConfigLoaderNew4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
                previewWidgetConfigLoaderNew4 = null;
            }
            InterfaceC1444570naO interfaceC1444570naO3 = new InterfaceC1444570naO(previewWidgetContextLIZLLL) { // from class: X.0naK
                public final PreviewWidgetContext LIZ;

                {
                    Intrinsics.checkNotNullParameter(previewWidgetContextLIZLLL, "previewWidgetContext");
                    this.LIZ = previewWidgetContextLIZLLL;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1444570naO
                public final void LIZ(C0QKM desc, Widget widget) {
                    RoomCreateInfo value;
                    Intrinsics.checkNotNullParameter(desc, "desc");
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    if (desc instanceof InterfaceC1444540naL) {
                        if (StartPageAbConfig.LIZLLL()) {
                            value = this.LIZ.jl1().getValue();
                        } else {
                            value = this.LIZ.kl1().getValue();
                        }
                        if (value != null) {
                            InterfaceC1443210nYC interfaceC1443210nYCLIZLLL = ((InterfaceC1444540naL) desc).LIZLLL(value);
                            if ((widget instanceof IPreviewWidget) && interfaceC1443210nYCLIZLLL != null) {
                                ((IPreviewWidget) widget).oc(interfaceC1443210nYCLIZLLL);
                            }
                        }
                    }
                }
            };
            previewWidgetConfigLoaderNew4.getClass();
            previewWidgetConfigLoaderNew4.LIZLLL.add(interfaceC1444570naO3);
        }
        PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew5 = c1444860nar.LJFF;
        if (previewWidgetConfigLoaderNew5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
        } else {
            previewWidgetConfigLoaderNew = previewWidgetConfigLoaderNew5;
        }
        ComponentLoadedWithRoomCreateInfoHandler componentLoadedWithRoomCreateInfoHandler = new ComponentLoadedWithRoomCreateInfoHandler(previewWidgetContextLIZLLL);
        previewWidgetConfigLoaderNew.getClass();
        previewWidgetConfigLoaderNew.LJ.add(componentLoadedWithRoomCreateInfoHandler);
        startLiveScene.g.LJII();
        startLiveScene.f.LIZJ(startLiveScene.c, startLiveScene.h);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        PreviewSourceParam value;
        int iIntValue;
        int iIntValue2;
        Integer checkFirstChatGroupLive;
        InterfaceC1162304Zu interfaceC1162304Zu;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        StartLiveScene startLiveScene = this.c;
        startLiveScene.getClass();
        C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).put("event_page", "live_take_page");
        if (!(context instanceof FragmentActivity)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAttach: invalid context ");
            sb.append(context);
            sb.append(", wtf");
            ALogger.e("NewStartLiveFragmentTag", StringBuilderCache.release(sb));
            return;
        }
        if (NewShellFragmentConfig.LIZ()) {
            ((InterfaceC1452270nmo) startLiveScene.d.getValue()).start("Preview");
        }
        ViewModelCenter viewModelCenter = startLiveScene.e;
        C1444870nas initData = startLiveScene.LJ();
        InterfaceC1445130nbI interfaceC1445130nbI = startLiveScene.f5631m;
        viewModelCenter.getClass();
        Intrinsics.checkNotNullParameter(initData, "initData");
        viewModelCenter.LJ();
        viewModelCenter.LIZLLL();
        viewModelCenter.LIZIZ();
        viewModelCenter.LIZJ();
        C1409190mfK c1409190mfK = new SSettingKey<Boolean>() { // from class: X.0mfK
            {
                Boolean bool = Boolean.TRUE;
            }
        };
        if (c1409190mfK.getValue().booleanValue()) {
            viewModelCenter.LIZIZ().el1().setValue(Boolean.FALSE);
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtSl1 = viewModelCenter.LIZLLL().sl1();
        Boolean bool = Boolean.TRUE;
        interfaceC1162204ZtSl1.setValue(bool);
        viewModelCenter.f = new OthersComponentViewModel(viewModelCenter.a, viewModelCenter.LIZ(), viewModelCenter.b);
        AbstractC1446550nda abstractC1446550ndaLIZJ = viewModelCenter.LIZJ();
        if (abstractC1446550ndaLIZJ != null) {
            abstractC1446550ndaLIZJ.al1(viewModelCenter.LIZLLL());
        }
        if (C1409070mf8.LIZ().booleanValue() && initData.LJIIIIZZ) {
            viewModelCenter.LIZLLL().tl1().setValue(Boolean.valueOf(initData.LJIIIIZZ));
        }
        if (C672700QKb.LIZ().booleanValue() && initData.LJI) {
            viewModelCenter.LIZLLL().pl1().setValue(Boolean.valueOf(initData.LJI));
        }
        viewModelCenter.LJ().cl1().setValue(initData.LJ);
        viewModelCenter.LJ().ul1().postValue(initData.LJIILJJIL);
        InterfaceC1162204Zt<String> interfaceC1162204ZtUl1 = viewModelCenter.LJ().Ul1();
        String str = initData.LJIIIZ;
        if (str == null) {
            str = "";
        }
        interfaceC1162204ZtUl1.setValue(str);
        int iIntValue3 = 0;
        if (!viewModelCenter.LJ().Vl1().hasValue()) {
            viewModelCenter.LJ().Vl1().LIZLLL(initData.LJIIL);
        } else {
            PreviewSourceParam previewSourceParam = initData.LJIIL;
            if (previewSourceParam != null && Intrinsics.areEqual(previewSourceParam.getRecreateEnable(), bool) && c1409190mfK.getValue().booleanValue() && (value = viewModelCenter.LJ().Vl1().getValue()) != null) {
                value.update(initData.LJIIL);
            }
        }
        if (C1409070mf8.LIZ().booleanValue() && viewModelCenter.LJ().Vl1().hasValue() && !initData.LJIIIIZZ) {
            PreviewSourceParam value2 = viewModelCenter.LJ().Vl1().getValue();
            if (value2 != null) {
                value2.setQuickLiveSource("");
            }
            PreviewSourceParam value3 = viewModelCenter.LJ().Vl1().getValue();
            if (value3 != null) {
                value3.setQuickStartBizParams("");
            }
        }
        long j = initData.LIZIZ;
        StartLiveViewModel startLiveViewModelLJ = viewModelCenter.LJ();
        if (startLiveViewModelLJ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) startLiveViewModelLJ.z.LIZ(startLiveViewModelLJ, StartLiveViewModel.B4[21])) != null) {
            interfaceC1162304Zu.setValue(Long.valueOf(j));
        }
        PreviewSourceParam value4 = viewModelCenter.LJ().Vl1().getValue();
        if (value4 != null && Intrinsics.areEqual(value4.getEnterFrom(), "chat_group_live") && (checkFirstChatGroupLive = value4.getCheckFirstChatGroupLive()) != null && checkFirstChatGroupLive.intValue() == 1 && LiveInfraPluginProperties.LJIIL.LIZ().booleanValue()) {
            value4.setLiveScene(null);
            value4.setScene(null);
            value4.setUiLayout(null);
        }
        PreviewSourceParam value5 = viewModelCenter.LJ().Vl1().getValue();
        if (value5 != null && LiveMode.createBySchemeLiveScene(value5.getLiveScene()) != null) {
            if (viewModelCenter.LIZLLL().gl1().getValue() == LiveMode.VIDEO) {
                InterfaceC1162204Zt<Integer> interfaceC1162204ZtGm1 = viewModelCenter.LJ().gm1();
                Integer scene = value5.getScene();
                if (scene != null) {
                    iIntValue2 = scene.intValue();
                } else {
                    iIntValue2 = 0;
                }
                interfaceC1162204ZtGm1.setValue(Integer.valueOf(iIntValue2));
                Integer uiLayout = value5.getUiLayout();
                if (uiLayout != null && uiLayout.intValue() > 0) {
                    viewModelCenter.LJ().im1().setValue(Integer.valueOf(uiLayout.intValue()));
                }
            } else {
                InterfaceC1162204Zt<Integer> interfaceC1162204ZtTl1 = viewModelCenter.LJ().tl1();
                Integer scene2 = value5.getScene();
                if (scene2 != null) {
                    iIntValue = scene2.intValue();
                } else {
                    iIntValue = 0;
                }
                interfaceC1162204ZtTl1.setValue(Integer.valueOf(iIntValue));
            }
            InterfaceC1162204Zt<Integer> interfaceC1162204ZtNl1 = viewModelCenter.LJ().Nl1();
            Integer propsActivityType = value5.getPropsActivityType();
            if (propsActivityType != null) {
                iIntValue3 = propsActivityType.intValue();
            }
            interfaceC1162204ZtNl1.setValue(Integer.valueOf(iIntValue3));
            viewModelCenter.LJ().Gl1().setValue(value5.getPlayMode());
        }
        InterfaceC1440780nUH interfaceC1440780nUH = viewModelCenter.c;
        if (interfaceC1440780nUH != null) {
            interfaceC1440780nUH.LIZ(viewModelCenter.a);
        }
        PreviewWidgetContext previewWidgetContextLIZLLL = viewModelCenter.LIZLLL();
        ((InterfaceC1162304Zu) previewWidgetContextLIZLLL.q.LIZ(previewWidgetContextLIZLLL, PreviewWidgetContext.I[13])).setValue(interfaceC1445130nbI);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x01a8 A[Catch: Exception -> 0x0204, TryCatch #1 {Exception -> 0x0204, blocks: (B:51:0x0138, B:53:0x0151, B:55:0x0155, B:56:0x0166, B:58:0x0182, B:59:0x0187, B:61:0x0192, B:63:0x0196, B:64:0x019a, B:80:0x01cc, B:81:0x01ce, B:70:0x01a8, B:73:0x01b8, B:74:0x01bb, B:76:0x01c1, B:77:0x01c4, B:79:0x01c8), top: B:103:0x0138 }] */
    @Override // X.InterfaceC2399651Iq0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setBundle(android.os.Bundle r17) {
        /*
            Method dump skipped, instructions count: 650
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1444850naq.setBundle(android.os.Bundle):void");
    }

    @Override // X.InterfaceC2399651Iq0
    public final void LLII(int i, Sticker sticker) {
        InterfaceC1438650nQq interfaceC1438650nQq = (InterfaceC1438650nQq) this.c.getAbility(InterfaceC1438650nQq.class);
        if (interfaceC1438650nQq != null) {
            interfaceC1438650nQq.LLII(i, sticker);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        StartLiveScene startLiveScene = this.c;
        startLiveScene.getClass();
        PreviewWidgetContext previewWidgetContextLIZLLL = startLiveScene.e.LIZLLL();
        InterfaceC1162304Zu interfaceC1162304Zu2 = (InterfaceC1162304Zu) previewWidgetContextLIZLLL.k.LIZ(previewWidgetContextLIZLLL, PreviewWidgetContext.I[7]);
        Boolean bool = Boolean.TRUE;
        interfaceC1162304Zu2.setValue(bool);
        startLiveScene.g.LJIIIZ();
        startLiveScene.f.LIZIZ.LJII(C1446830ne2.LIZ);
        InterfaceC1445130nbI interfaceC1445130nbI = startLiveScene.f5631m;
        if (interfaceC1445130nbI != null) {
            interfaceC1445130nbI.onViewCreated();
        }
        C1444870nas c1444870nas = startLiveScene.i;
        if (c1444870nas.LJI && c1444870nas.LJII) {
            PreviewDataContext.c.getClass();
            StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
            if (startLiveViewModel != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) startLiveViewModel.R.LIZ(startLiveViewModel, StartLiveViewModel.B4[39])) != null) {
                interfaceC1162304Zu.setValue(bool);
            }
            IRoomService iRoomService = (IRoomService) ServiceManager.getService(IRoomService.class);
            if (iRoomService != null) {
                iRoomService.setBroadcastActivityDirectlyShow(true);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        StartLiveScene startLiveScene = this.c;
        startLiveScene.getClass();
        if (new SSettingKey<Boolean>() { // from class: X.0OoK
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            i = R.layout.__res_0x7f0d3bee;
        } else {
            i = R.layout.__res_0x7f0d3bed;
        }
        startLiveScene.setMRootView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false));
        View mRootView = startLiveScene.getMRootView();
        if (mRootView != null) {
            C1444860nar c1444860nar = startLiveScene.h;
            c1444860nar.getClass();
            WidgetManager widgetManager = c1444860nar.LIZIZ;
            if (widgetManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widgetManager");
                widgetManager = null;
            }
            widgetManager.contentView = mRootView;
        }
        return startLiveScene.getMRootView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zAreEqual;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl1;
        LiveData liveData;
        NextLiveData<Boolean> nextLiveDataDl1;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        C1444860nar c1444860nar = this.c.h;
        C1444920nax c1444920nax = c1444860nar.LIZLLL;
        if (c1444920nax != null) {
            StartLiveEventViewModel startLiveEventViewModel = c1444920nax.LIZJ;
            if (startLiveEventViewModel != null && (nextLiveDataDl1 = startLiveEventViewModel.dl1()) != null && Intrinsics.areEqual(nextLiveDataDl1.getValue(), Boolean.TRUE)) {
                Widget widgetLIZ = c1444920nax.LJ.LIZ("PreviewVoiceLiveThemeWidget");
                if ((widgetLIZ instanceof PreviewVoiceLiveThemeWidget) && widgetLIZ != null) {
                    widgetLIZ.onActivityResult(i, i2, intent);
                }
            } else {
                StartLiveEventViewModel startLiveEventViewModel2 = c1444920nax.LIZJ;
                if (startLiveEventViewModel2 != null && (liveData = (LiveData) startLiveEventViewModel2.n.getValue()) != null && Intrinsics.areEqual(liveData.getValue(), Boolean.TRUE)) {
                    Widget widgetLIZ2 = c1444920nax.LJ.LIZ("AUDIO_THEME");
                    if ((widgetLIZ2 instanceof PreviewCustomBgWidget) && widgetLIZ2 != null) {
                        widgetLIZ2.onActivityResult(i, i2, intent);
                    }
                } else {
                    StartLiveViewModel startLiveViewModel = c1444920nax.LIZ;
                    if (startLiveViewModel != null && (interfaceC1162204ZtQl1 = startLiveViewModel.Ql1()) != null && interfaceC1162204ZtQl1.getValue().booleanValue()) {
                        Widget widgetLIZ3 = c1444920nax.LJ.LIZ("PreviewMediaAlertWidget");
                        if ((widgetLIZ3 instanceof PreviewMediaAlertWidget) && widgetLIZ3 != null) {
                            widgetLIZ3.onActivityResult(i, i2, intent);
                        }
                    } else {
                        Widget widgetLIZ4 = c1444920nax.LJ.LIZ("PreviewCoverPickerWidget");
                        if ((widgetLIZ4 instanceof PreviewCoverPickerWidget) && widgetLIZ4 != null) {
                            widgetLIZ4.onActivityResult(i, i2, intent);
                        }
                        Widget widgetLIZ5 = c1444920nax.LJ.LIZ("PreviewLiveInformationWidget");
                        if ((widgetLIZ5 instanceof PreviewLiveInformationWidget) && widgetLIZ5 != null) {
                            widgetLIZ5.onActivityResult(i, i2, intent);
                        }
                        Widget widgetLIZ6 = c1444920nax.LJ.LIZ("StartLiveWidget");
                        if ((widgetLIZ6 instanceof StartLiveWidget) && widgetLIZ6 != null) {
                            widgetLIZ6.onActivityResult(i, i2, intent);
                        }
                        Widget widgetLIZ7 = c1444920nax.LJ.LIZ("STICKER");
                        if ((widgetLIZ7 instanceof PreviewStickerWidget) && widgetLIZ7 != null) {
                            widgetLIZ7.onActivityResult(i, i2, intent);
                        }
                    }
                }
            }
        }
        if (c1444860nar.LJFF == null) {
            SafetyGuard.ensureNotReachHere("componentLoader is not init.");
        } else {
            StartLiveEventViewModel startLiveEventViewModelLIZIZ = c1444860nar.LIZ.e.LIZIZ();
            NextLiveData<Boolean> nextLiveDataDl12 = startLiveEventViewModelLIZIZ.dl1();
            if (nextLiveDataDl12 != null) {
                zAreEqual = Intrinsics.areEqual(nextLiveDataDl12.getValue(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew = c1444860nar.LJFF;
                if (previewWidgetConfigLoaderNew == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
                    previewWidgetConfigLoaderNew = null;
                }
                Widget widgetLIZ8 = previewWidgetConfigLoaderNew.LIZ("PreviewVoiceLiveThemeWidget");
                if ((widgetLIZ8 instanceof PreviewVoiceLiveThemeWidget) && widgetLIZ8 != null) {
                    widgetLIZ8.onActivityResult(i, i2, intent);
                }
            } else {
                LiveData liveData2 = (LiveData) startLiveEventViewModelLIZIZ.n.getValue();
                if (liveData2 != null && Intrinsics.areEqual(liveData2.getValue(), Boolean.TRUE)) {
                    PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew2 = c1444860nar.LJFF;
                    if (previewWidgetConfigLoaderNew2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
                        previewWidgetConfigLoaderNew2 = null;
                    }
                    Widget widgetLIZ9 = previewWidgetConfigLoaderNew2.LIZ("AUDIO_THEME");
                    if ((widgetLIZ9 instanceof PreviewCustomBgWidget) && widgetLIZ9 != null) {
                        widgetLIZ9.onActivityResult(i, i2, intent);
                    }
                } else {
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQl12 = c1444860nar.LIZ.e.LJ().Ql1();
                    if (interfaceC1162204ZtQl12 != null && interfaceC1162204ZtQl12.getValue().booleanValue()) {
                        PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew3 = c1444860nar.LJFF;
                        if (previewWidgetConfigLoaderNew3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
                            previewWidgetConfigLoaderNew3 = null;
                        }
                        Widget widgetLIZ10 = previewWidgetConfigLoaderNew3.LIZ("PreviewMediaAlertWidget");
                        if ((widgetLIZ10 instanceof PreviewMediaAlertWidget) && widgetLIZ10 != null) {
                            widgetLIZ10.onActivityResult(i, i2, intent);
                        }
                    } else {
                        PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew4 = c1444860nar.LJFF;
                        if (previewWidgetConfigLoaderNew4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
                            previewWidgetConfigLoaderNew4 = null;
                        }
                        Widget widgetLIZ11 = previewWidgetConfigLoaderNew4.LIZ("PreviewCoverPickerWidget");
                        if ((widgetLIZ11 instanceof PreviewCoverPickerWidget) && widgetLIZ11 != null) {
                            widgetLIZ11.onActivityResult(i, i2, intent);
                        }
                        PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew5 = c1444860nar.LJFF;
                        if (previewWidgetConfigLoaderNew5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
                            previewWidgetConfigLoaderNew5 = null;
                        }
                        Widget widgetLIZ12 = previewWidgetConfigLoaderNew5.LIZ("PreviewLiveInformationWidget");
                        if ((widgetLIZ12 instanceof PreviewLiveInformationWidget) && widgetLIZ12 != null) {
                            widgetLIZ12.onActivityResult(i, i2, intent);
                        }
                        PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew6 = c1444860nar.LJFF;
                        if (previewWidgetConfigLoaderNew6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
                            previewWidgetConfigLoaderNew6 = null;
                        }
                        Widget widgetLIZ13 = previewWidgetConfigLoaderNew6.LIZ("StartLiveWidget");
                        if ((widgetLIZ13 instanceof StartLiveWidget) && widgetLIZ13 != null) {
                            widgetLIZ13.onActivityResult(i, i2, intent);
                        }
                        PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew7 = c1444860nar.LJFF;
                        if (previewWidgetConfigLoaderNew7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
                            previewWidgetConfigLoaderNew7 = null;
                        }
                        Widget widgetLIZ14 = previewWidgetConfigLoaderNew7.LIZ("STICKER");
                        if ((widgetLIZ14 instanceof PreviewStickerWidget) && widgetLIZ14 != null) {
                            widgetLIZ14.onActivityResult(i, i2, intent);
                        }
                        PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew8 = c1444860nar.LJFF;
                        if (previewWidgetConfigLoaderNew8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
                            previewWidgetConfigLoaderNew8 = null;
                        }
                        Widget widgetLIZ15 = previewWidgetConfigLoaderNew8.LIZ("PreviewScreenRecordCastPluginWidget");
                        if (widgetLIZ15 != null) {
                            widgetLIZ15.onActivityResult(i, i2, intent);
                        }
                        if (c1444860nar.LIZ.LJ().LJIIIIZZ) {
                            PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew9 = c1444860nar.LJFF;
                            if (previewWidgetConfigLoaderNew9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
                                previewWidgetConfigLoaderNew9 = null;
                            }
                            Widget widgetLIZ16 = previewWidgetConfigLoaderNew9.LIZ(EnumComponent.PREVIEW_START_LIVE_BUTTON.getKey());
                            if ((widgetLIZ16 instanceof StartLiveWidget) && widgetLIZ16 != null) {
                                widgetLIZ16.onActivityResult(i, i2, intent);
                            }
                        }
                    }
                }
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
