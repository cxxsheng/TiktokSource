package com.bytedance.android.live.broadcast.preview;

import X.C04YA;
import X.C1439605dX;
import X.C1445180nbN;
import X.C1454900nr3;
import X.C1478810oTc;
import X.C2352311Gvq;
import X.C637690Ot2;
import X.C638280Otz;
import X.C639520Ovz;
import X.InterfaceC1447700nfR;
import X.InterfaceC1447900nfl;
import X.InterfaceC1453760npD;
import X.InterfaceC2270621DnN;
import X.InterfaceC639540Ow1;
import X.InterfaceC639670OwE;
import X.InterfaceC672850QKq;
import android.graphics.Point;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.depend.NewPluginType;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ILivePreviewContainer;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LivePreviewContainerFragment extends C04YA implements ILivePreviewContainer, InterfaceC639670OwE, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int k = 0;
    public InterfaceC1447700nfR c;
    public InterfaceC672850QKq d;
    public InterfaceC1447900nfl e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 154));
    public int g;
    public WidgetManager h;
    public InterfaceC1453760npD j;

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    private final void onLifecyclePause() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onLifecycleResume() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private final void onLifecycleStart() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private final void onLifecycleStop() {
    }

    @Override // X.InterfaceC639670OwE
    public final View G() {
        return null;
    }

    @Override // X.InterfaceC639670OwE
    public final Point LJIILJJIL() {
        return null;
    }

    @Override // X.InterfaceC639670OwE
    public final boolean LJJJLL() {
        return true;
    }

    @Override // X.InterfaceC639670OwE
    public final List<Point> LLD() {
        return null;
    }

    @Override // X.InterfaceC639670OwE
    public final void LLZILL(int i, int i2) {
    }

    @Override // X.InterfaceC639670OwE
    public final void ge(boolean z) {
    }

    @Override // X.InterfaceC639670OwE
    public final C637690Ot2 getCameraECInfo() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILivePreviewContainer
    public final Fragment getFragment() {
        return this;
    }

    @Override // X.InterfaceC639670OwE
    public final float getPreviewFps() {
        return 0.0f;
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/preview/LivePreviewContainerFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LivePreviewContainerFragment";
    }

    @Override // X.InterfaceC639670OwE
    public final void nI(float f, float f2, float f3, float f4) {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onLifecycleStart();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onLifecycleResume();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            onLifecyclePause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onLifecycleStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onLifecycleOnDestroy();
        }
    }

    @Override // X.InterfaceC639670OwE
    public final void setPreviewSize(int i, int i2) {
    }

    @Override // X.InterfaceC639670OwE
    public final void startZoom(float f) {
    }

    @Override // X.InterfaceC639670OwE
    public final void x2(int i) {
    }

    @Override // X.InterfaceC639670OwE
    public final Point LLIILZL() {
        return new Point(0, 0);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILivePreviewContainer
    public final void onHideFragment() {
        InterfaceC1453760npD interfaceC1453760npD = this.j;
        if (interfaceC1453760npD != null) {
            interfaceC1453760npD.LLJI();
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILivePreviewContainer
    public final void onShowFragment() {
        InterfaceC1453760npD interfaceC1453760npD = this.j;
        if (interfaceC1453760npD != null) {
            interfaceC1453760npD.LLJ();
        }
    }

    public final Widget uV() {
        return (Widget) this.f.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onLifecycleOnDestroy() {
        InterfaceC1447900nfl interfaceC1447900nfl = this.e;
        if (interfaceC1447900nfl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("broadcastCommonService");
            interfaceC1447900nfl = null;
        }
        interfaceC1447900nfl.LJIIIZ(null);
        InterfaceC672850QKq interfaceC672850QKq = this.d;
        if (interfaceC672850QKq != null) {
            interfaceC672850QKq.release();
        }
    }

    @Override // X.InterfaceC639670OwE
    public final void closeCamera() {
        InterfaceC672850QKq interfaceC672850QKq;
        ILiveCamera iLiveCameraLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("closeCamera is running cameraWidget: ");
        sb.append(uV());
        ALogger.e("LivePreviewContainerFragment", StringBuilderCache.release(sb));
        if (uV() != null && (interfaceC672850QKq = this.d) != null && (iLiveCameraLIZ = interfaceC672850QKq.LIZ()) != null) {
            iLiveCameraLIZ.closeCamera();
        }
    }

    @Override // X.InterfaceC639670OwE
    public final void openCamera() {
        InterfaceC672850QKq interfaceC672850QKq;
        ILiveCamera iLiveCameraLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openCamera is running cameraWidget: ");
        sb.append(uV());
        ALogger.e("LivePreviewContainerFragment", StringBuilderCache.release(sb));
        if (uV() != null && (interfaceC672850QKq = this.d) != null && (iLiveCameraLIZ = interfaceC672850QKq.LIZ()) != null) {
            iLiveCameraLIZ.openCamera();
        }
    }

    public LivePreviewContainerFragment() {
        InterfaceC1453760npD interfaceC1453760npDCreateStartLiveFragment;
        BroadcastService.Companion.getClass();
        C1454900nr3 c1454900nr3 = (C1454900nr3) BroadcastService.diComponent;
        this.e = c1454900nr3.LIZIZ.get();
        this.c = c1454900nr3.LIZJ.get();
        this.d = c1454900nr3.LJIIJJI.get();
        InterfaceC1447700nfR interfaceC1447700nfR = this.c;
        if (interfaceC1447700nfR != null) {
            interfaceC1453760npDCreateStartLiveFragment = interfaceC1447700nfR.createStartLiveFragment();
        } else {
            interfaceC1453760npDCreateStartLiveFragment = null;
        }
        this.j = interfaceC1453760npDCreateStartLiveFragment;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILivePreviewContainer
    public final void LLIIII(int i) {
        InterfaceC1453760npD interfaceC1453760npD = this.j;
        if (interfaceC1453760npD != null) {
            interfaceC1453760npD.LLIIII(i);
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILivePreviewContainer
    public final void LJJLJ(HashMap<String, String> paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        InterfaceC1453760npD interfaceC1453760npD = this.j;
        if (interfaceC1453760npD != null) {
            interfaceC1453760npD.LJJLJ(paramsMap);
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILivePreviewContainer
    public final void bD(C1445180nbN c1445180nbN) {
        InterfaceC1447900nfl interfaceC1447900nfl = this.e;
        if (interfaceC1447900nfl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("broadcastCommonService");
            interfaceC1447900nfl = null;
        }
        interfaceC1447900nfl.LJIIIZ(c1445180nbN);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILivePreviewContainer
    public final void setBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        InterfaceC1453760npD interfaceC1453760npD = this.j;
        if (interfaceC1453760npD != null) {
            interfaceC1453760npD.setBundle(bundle);
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILivePreviewContainer
    public final void i8(C2352311Gvq c2352311Gvq) {
        InterfaceC672850QKq interfaceC672850QKq;
        ILiveCamera iLiveCameraLIZ;
        if (uV() != null && (interfaceC672850QKq = this.d) != null && (iLiveCameraLIZ = interfaceC672850QKq.LIZ()) != null) {
            iLiveCameraLIZ.qQ(c2352311Gvq);
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILivePreviewContainer
    public final InterfaceC1453760npD M8(boolean z) {
        InterfaceC1453760npD interfaceC1453760npDCreateStartLiveFragment;
        final AFLambdaS328S0000000_30 aFLambdaS328S0000000_30 = AFLambdaS328S0000000_30.get$arr$(141);
        if (this.j == null || z) {
            InterfaceC1447700nfR interfaceC1447700nfR = this.c;
            if (interfaceC1447700nfR != null) {
                interfaceC1453760npDCreateStartLiveFragment = interfaceC1447700nfR.createStartLiveFragment();
            } else {
                interfaceC1453760npDCreateStartLiveFragment = null;
            }
            this.j = interfaceC1453760npDCreateStartLiveFragment;
        }
        InterfaceC1453760npD interfaceC1453760npD = this.j;
        if (interfaceC1453760npD != null) {
            interfaceC1453760npD.L2(new C638280Otz() { // from class: X.0npt
            });
        }
        ((C639520Ovz) ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).startLiveManager()).LIZLLL(new InterfaceC639540Ow1() { // from class: X.0nps
            @Override // X.InterfaceC639540Ow1
            public final void LJZI() {
                aFLambdaS328S0000000_30.invoke();
            }
        });
        return this.j;
    }

    public final void initView(View view) {
        C1439605dX c1439605dXLIZLLL;
        WidgetManager widgetManager;
        WidgetManager widgetManager2;
        InterfaceC1447900nfl interfaceC1447900nfl = this.e;
        if (interfaceC1447900nfl != null) {
            interfaceC1447900nfl.init();
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("broadcastCommonService");
        }
        this.h = WidgetManager.of(this, view);
        Widget widgetUV = uV();
        if (widgetUV != null && (widgetManager2 = this.h) != null) {
            widgetManager2.load(R.id.cl6, widgetUV, false);
        }
        InterfaceC672850QKq interfaceC672850QKq = this.d;
        if (interfaceC672850QKq != null && (c1439605dXLIZLLL = interfaceC672850QKq.LIZLLL()) != null && (widgetManager = this.h) != null) {
            widgetManager.load(R.id.ble, c1439605dXLIZLLL);
        }
        getLifecycle().addObserver(this);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.ILivePreviewContainer
    public final void LLII(int i, Sticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        InterfaceC1453760npD interfaceC1453760npD = this.j;
        if (interfaceC1453760npD != null) {
            interfaceC1453760npD.LLII(i, sticker);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        final AFLambdaS328S0000000_30 aFLambdaS328S0000000_30 = AFLambdaS328S0000000_30.get$arr$(143);
        final AFLambdaS328S0000000_30 aFLambdaS328S0000000_302 = AFLambdaS328S0000000_30.get$arr$(142);
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            C1478810oTc.LIZ(getContext(), R.string.__res_0x7f11947e);
        } else if (NetworkUtils.getNetworkType(getContext()) == NetworkUtils.NetworkType.MOBILE_2G) {
            C1478810oTc.LIZ(getContext(), R.string.__res_0x7f11a7c5);
        } else if (this.g <= 5) {
            NewPluginType.LiveResource.checkInstall(getContext(), "", new InterfaceC2270621DnN() { // from class: X.0npr
                @Override // X.InterfaceC2270621DnN
                public final void onSuccess(String packageName) {
                    Intrinsics.checkNotNullParameter(packageName, "packageName");
                    aFLambdaS328S0000000_30.invoke();
                }

                @Override // X.InterfaceC2270621DnN
                public final void onCancel(String packageName) {
                    Intrinsics.checkNotNullParameter(packageName, "packageName");
                    aFLambdaS328S0000000_302.invoke();
                    this.g++;
                }
            }, false);
        }
        initView(view);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bdd, viewGroup, false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setFitsSystemWindows(false);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
