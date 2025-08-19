package com.bytedance.android.live.broadcast.preview.v2.scene;

import X.AbstractC1446550nda;
import X.C04QK;
import X.C0QJ1;
import X.C1140204Rh;
import X.C1439740nSb;
import X.C1441520nVT;
import X.C1443920nZL;
import X.C1445030nb8;
import X.C1446170ncy;
import X.C1454900nr3;
import X.C289910BHu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1440780nUH;
import X.InterfaceC1444400na7;
import X.InterfaceC1447470nf4;
import X.InterfaceC1447900nfl;
import Y.AObjectS167S0100000_30;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.model.AudioInteractMode;
import com.bytedance.android.live.broadcast.model.Challenge;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.viewmodel.PreviewAudioInteractModeViewModel;
import com.bytedance.android.live.broadcast.viewmodel.PreviewBWProbeContext;
import com.bytedance.android.live.broadcast.viewmodel.VideoBWProbeContext;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.livesdk.chatroom.ui.ProbeState;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.LiveNetworkBroadcastReceiver;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.avframework.livestreamv2.core.LiveCoreUploadBWProbe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ViewModelCenter implements InterfaceC1444400na7 {
    public final Fragment a;
    public InterfaceC1447470nf4 b;
    public InterfaceC1440780nUH c;
    public InterfaceC1447900nfl d;
    public final CompositeDisposable e;
    public OthersComponentViewModel f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;

    public final FragmentActivity LIZ() {
        Context context = this.a.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (FragmentActivity) context;
    }

    public final StartLiveEventViewModel LIZIZ() {
        return (StartLiveEventViewModel) this.h.getValue();
    }

    public final AbstractC1446550nda LIZJ() {
        return (AbstractC1446550nda) this.j.getValue();
    }

    public final PreviewWidgetContext LIZLLL() {
        return (PreviewWidgetContext) this.i.getValue();
    }

    public final StartLiveViewModel LJ() {
        return (StartLiveViewModel) this.g.getValue();
    }

    public final void LJFF() {
        CompositeDisposable compositeDisposable;
        CompositeDisposable compositeDisposable2;
        if (C1441520nVT.LJIIIIZZ(false, true)) {
            AbstractC1446550nda abstractC1446550ndaLIZJ = LIZJ();
            if (abstractC1446550ndaLIZJ != null && (compositeDisposable2 = abstractC1446550ndaLIZJ.b) != null) {
                compositeDisposable2.clear();
            }
        } else {
            AbstractC1446550nda abstractC1446550ndaLIZJ2 = LIZJ();
            if (abstractC1446550ndaLIZJ2 != null && (compositeDisposable = abstractC1446550ndaLIZJ2.b) != null) {
                compositeDisposable.dispose();
            }
        }
        OthersComponentViewModel othersComponentViewModel = this.f;
        if (othersComponentViewModel != null) {
            PreviewBWProbeContext previewBWProbeContext = (PreviewBWProbeContext) othersComponentViewModel.LJI.getValue();
            if (previewBWProbeContext != null) {
                previewBWProbeContext.fl1(ProbeState.RELEASE);
                LiveCoreUploadBWProbe liveCoreUploadBWProbe = previewBWProbeContext.o;
                if (liveCoreUploadBWProbe != null) {
                    liveCoreUploadBWProbe.release();
                }
                Disposable disposable = previewBWProbeContext.n;
                if (disposable != null) {
                    disposable.dispose();
                }
                LiveNetworkBroadcastReceiver liveNetworkBroadcastReceiver = previewBWProbeContext.h;
                if (liveNetworkBroadcastReceiver != null) {
                    liveNetworkBroadcastReceiver.removeChangeListener((LiveNetworkBroadcastReceiver.OnNetworkChangeListener) previewBWProbeContext.w.getValue());
                }
                LiveNetworkBroadcastReceiver liveNetworkBroadcastReceiver2 = previewBWProbeContext.h;
                if (liveNetworkBroadcastReceiver2 != null) {
                    liveNetworkBroadcastReceiver2.unBind();
                }
                C0QJ1 c0qj1 = previewBWProbeContext.i;
                if (c0qj1 != null) {
                    c0qj1.stop();
                }
            }
            if (C1446170ncy.LIZIZ()) {
                AnchorVideoResolutionManager.LJIIIZ = "";
                VideoBWProbeContext videoBWProbeContext = (VideoBWProbeContext) othersComponentViewModel.LJII.getValue();
                if (videoBWProbeContext != null) {
                    videoBWProbeContext.release();
                }
            }
            if (C1445030nb8.LIZ()) {
                othersComponentViewModel.LIZLLL.clear();
            }
        }
        PluginProperty<HashMap<String, String>> pluginProperty = LivePluginProperties.LIVE_PREVIEW_TOOLBAR_DOT_SHOW_MAP;
        HashMap<String, String> mapLIZ = pluginProperty.LIZ();
        Map<String, String> map = C1443920nZL.LIZ;
        mapLIZ.putAll(map);
        C289910BHu.LJ(pluginProperty, pluginProperty.LIZ());
        ((LinkedHashMap) map).clear();
        InterfaceC1440780nUH interfaceC1440780nUH = this.c;
        if (interfaceC1440780nUH != null) {
            interfaceC1440780nUH.release();
        }
        this.e.clear();
    }

    public ViewModelCenter(Fragment sceneContext) {
        Intrinsics.checkNotNullParameter(sceneContext, "sceneContext");
        this.a = sceneContext;
        this.e = new CompositeDisposable();
        BroadcastService.Companion.getClass();
        C1439740nSb c1439740nSbLIZJ = ((C1454900nr3) BroadcastService.diComponent).LIZJ();
        this.b = c1439740nSbLIZJ.LIZ.LJII.get();
        this.c = c1439740nSbLIZJ.LIZ.LJIILIIL.get();
        InterfaceC1447900nfl interfaceC1447900nfl = c1439740nSbLIZJ.LIZ.LIZIZ.get();
        this.d = interfaceC1447900nfl;
        if (interfaceC1447900nfl != null) {
            interfaceC1447900nfl.init();
        }
        this.g = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 211));
        this.h = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 209));
        this.i = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 210));
        this.j = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(157));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1444400na7
    public final void G2(LiveMode liveMode, LiveMode mode) {
        String str;
        PropertyOwner propertyOwner;
        AudioInteractMode audioInteractMode;
        VideoBWProbeContext videoBWProbeContext;
        Intrinsics.checkNotNullParameter(mode, "mode");
        OthersComponentViewModel othersComponentViewModel = this.f;
        if (othersComponentViewModel != null) {
            PreviewBWProbeContext previewBWProbeContext = (PreviewBWProbeContext) othersComponentViewModel.LJI.getValue();
            if (previewBWProbeContext != null) {
                previewBWProbeContext.j = mode;
                if (C1140204Rh.LIZ[mode.ordinal()] == 1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mode update ");
                    sb.append(mode);
                    previewBWProbeContext.el1(StringBuilderCache.release(sb));
                    previewBWProbeContext.u = true;
                    FragmentActivity fragmentActivity = previewBWProbeContext.e;
                    if (fragmentActivity != null) {
                        Observer<String> aObjectS167S0100000_30 = previewBWProbeContext.s;
                        if (aObjectS167S0100000_30 == null) {
                            aObjectS167S0100000_30 = new AObjectS167S0100000_30(previewBWProbeContext, 23);
                        }
                        previewBWProbeContext.s = aObjectS167S0100000_30;
                        AnchorVideoResolutionManager.LJIIJJI.observe(fragmentActivity, aObjectS167S0100000_30);
                    }
                    previewBWProbeContext.start();
                } else if (previewBWProbeContext.u) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("mode update ");
                    sb2.append(mode);
                    previewBWProbeContext.el1(StringBuilderCache.release(sb2));
                    Observer<String> observer = previewBWProbeContext.s;
                    if (observer != null) {
                        AnchorVideoResolutionManager.LJIIJJI.removeObserver(observer);
                    }
                    previewBWProbeContext.dl1(true);
                }
            }
            if (C1446170ncy.LIZIZ() && (videoBWProbeContext = (VideoBWProbeContext) othersComponentViewModel.LJII.getValue()) != null) {
                videoBWProbeContext.dl1(mode);
            }
        }
        int i = C04QK.LIZ[mode.ordinal()];
        Challenge challenge = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    InterfaceC1162704Zy<Challenge> interfaceC1162704ZyCl1 = LJ().cl1();
                    PreviewAudioInteractModeViewModel value = LJ().al1().getValue();
                    if (value != null && (propertyOwner = value.b) != null && (audioInteractMode = (AudioInteractMode) propertyOwner.c) != null) {
                        challenge = audioInteractMode.getChallenge();
                    }
                    interfaceC1162704ZyCl1.setValue(challenge);
                    return;
                }
                return;
            }
            LJ().cl1().setValue(null);
            return;
        }
        if (LJ().il1().getValue().challengeName != null) {
            return;
        }
        Challenge value2 = LJ().cl1().getValue();
        if (value2 != null) {
            str = value2.source;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "challenge")) {
            return;
        }
        LJ().cl1().setValue(null);
    }
}
