package X;

import Y.ADListenerS714S0100000_30;
import Y.AObjectS167S0100000_30;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.LiveCameraResManager;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.v2.component.comp.afterview.pre.PreviewPluginCameraResourceWidget$mainHandler$2;
import com.bytedance.android.live.broadcast.preview.v2.mediacore.VideoAudioEffectCoreManager;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.depend.NewPluginType;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* renamed from: X.0ncF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445720ncF extends AbsPreviewWidget implements InterfaceC1446040ncl {
    public LiveDialog r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f3337t;
    public InterfaceC1447900nfl v;
    public final String p = "PreviewPluginCameraResourceWidget";
    public final TokenCert q = TokenCert.Companion.with("bpea-live_start_live_load_resource");
    public final Lazy u = LazyKt__LazyJVMKt.lazy((PreviewPluginCameraResourceWidget$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.live.broadcast.preview.v2.component.comp.afterview.pre.PreviewPluginCameraResourceWidget$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "PreviewPluginCameraResourceWidget$mainHandler$2_invoke");
            return transmitHandler;
        }
    });

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void LLJI() {
        LiveDialog liveDialog;
        LiveDialog liveDialog2 = this.r;
        if (liveDialog2 != null && liveDialog2.isShowing() && (liveDialog = this.r) != null) {
            liveDialog.dismiss();
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        LiveDialog liveDialog;
        super.onDestroy();
        LiveDialog liveDialog2 = this.r;
        if (liveDialog2 != null && liveDialog2.isShowing() && (liveDialog = this.r) != null) {
            liveDialog.dismiss();
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() throws JSONException {
        C280670AsY c280670AsYLIZIZ;
        super.onCreate();
        BroadcastService.Companion.getClass();
        this.v = ((C1454900nr3) BroadcastService.diComponent).LIZJ().LIZ.LIZIZ.get();
        if (!((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).isLiveInPluginMode()) {
            v7();
        }
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null && (c280670AsYLIZIZ = interfaceC1445080nbD.LIZIZ()) != null) {
            c280670AsYLIZIZ.LIZ(InterfaceC1446040ncl.class, this);
        }
    }

    @Override // X.InterfaceC1446040ncl
    public final boolean v7() throws JSONException {
        StartLiveScene startLiveScene;
        VideoAudioEffectCoreManager videoAudioEffectCoreManager;
        StartLiveScene startLiveScene2;
        VideoAudioEffectCoreManager videoAudioEffectCoreManager2;
        NewPluginType newPluginType = NewPluginType.LiveResource;
        boolean zIsInstalled = newPluginType.isInstalled();
        if (!zIsInstalled) {
            C936910aNa.LJIIIIZZ("ttlive_anchor_plugin_load_all", 1, null);
            if (!NetworkUtils.LJ(this.context)) {
                C1478810oTc.LIZ(this.context, R.string.__res_0x7f11947e);
                return false;
            }
            if (NetworkUtils.LIZIZ(this.context, this.q) == NetworkUtils.NetworkType.MOBILE_2G) {
                C1478810oTc.LIZ(this.context, R.string.__res_0x7f11a7c5);
                return false;
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_live_take_page_plugin_load");
            final Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = System.currentTimeMillis();
            newPluginType.checkInstall(this.context, "", new InterfaceC2270621DnN() { // from class: X.0ncG
                @Override // X.InterfaceC2270621DnN
                public final void onCancel(String packageName) {
                    Intrinsics.checkNotNullParameter(packageName, "packageName");
                    Handler handler = (Handler) this.LIZ.u.getValue();
                    final C1445720ncF c1445720ncF = this.LIZ;
                    handler.post(new Runnable() { // from class: X.0ncW
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            C1445720ncF c1445720ncF2 = c1445720ncF;
                            if (c1445720ncF2.s < 2) {
                                c1445720ncF2.v7();
                                c1445720ncF.s++;
                            }
                        }
                    });
                }

                @Override // X.InterfaceC2270621DnN
                public final void onSuccess(String packageName) {
                    StartLiveScene startLiveScene3;
                    Fragment fragment;
                    Intrinsics.checkNotNullParameter(packageName, "packageName");
                    if (!NetworkUtils.LJ(this.LIZ.context)) {
                        C1445280nbX.LIZ(2);
                        C1478810oTc.LIZ(this.LIZ.context, R.string.__res_0x7f11947e);
                        return;
                    }
                    C1445720ncF c1445720ncF = this.LIZ;
                    if (NetworkUtils.LIZIZ(c1445720ncF.context, c1445720ncF.q) == NetworkUtils.NetworkType.MOBILE_2G) {
                        C1445280nbX.LIZ(3);
                        C1478810oTc.LIZ(this.LIZ.context, R.string.__res_0x7f11a7c5);
                        return;
                    }
                    C1445720ncF c1445720ncF2 = this.LIZ;
                    long j = longRef.element;
                    c1445720ncF2.getClass();
                    HashMap map = new HashMap();
                    map.put("duration", String.valueOf(System.currentTimeMillis() - j));
                    C2359291HGy.LIZLLL().sendLog("livesdk_live_plugin_load_duration", map, new Object[0]);
                    NewPluginType newPluginType2 = NewPluginType.LiveResource;
                    newPluginType2.preload();
                    newPluginType2.load(this.LIZ.context, true);
                    if (this.LIZ.context == null) {
                        C1445280nbX.LIZ(4);
                        return;
                    }
                    LiveCameraResManager liveCameraResManager = LiveCameraResManager.INST;
                    if (!liveCameraResManager.isLoadedRes()) {
                        newPluginType2.preload();
                        C1445720ncF c1445720ncF3 = this.LIZ;
                        if (c1445720ncF3.r == null) {
                            LiveDialog.Builder builder = new LiveDialog.Builder(c1445720ncF3.context, 2);
                            builder.LIZ.LJIIIIZZ = new ADListenerS714S0100000_30(this.LIZ, 5);
                            c1445720ncF3.r = builder.LJII();
                        }
                        C1445720ncF c1445720ncF4 = this.LIZ;
                        InterfaceC1445080nbD interfaceC1445080nbD = c1445720ncF4.f;
                        if ((interfaceC1445080nbD instanceof StartLiveScene) && (startLiveScene3 = (StartLiveScene) interfaceC1445080nbD) != null && (fragment = startLiveScene3.c) != null) {
                            liveCameraResManager.isLoadedRes.observe(fragment, new AObjectS167S0100000_30(c1445720ncF4, 21));
                        }
                    }
                }
            }, !(!newPluginType.isInstalled()));
            if (!newPluginType.isInstalled()) {
                InterfaceC1445080nbD interfaceC1445080nbD = this.f;
                if ((interfaceC1445080nbD instanceof StartLiveScene) && (startLiveScene2 = (StartLiveScene) interfaceC1445080nbD) != null && (videoAudioEffectCoreManager2 = startLiveScene2.g) != null) {
                    videoAudioEffectCoreManager2.LJI();
                }
            }
        } else {
            C936910aNa.LJIIIIZZ("ttlive_anchor_plugin_load_all", 0, null);
            newPluginType.load(this.context, true);
            LiveCameraResManager.INST.loadResources();
            InterfaceC1445080nbD interfaceC1445080nbD2 = this.f;
            if ((interfaceC1445080nbD2 instanceof StartLiveScene) && (startLiveScene = (StartLiveScene) interfaceC1445080nbD2) != null && (videoAudioEffectCoreManager = startLiveScene.g) != null) {
                videoAudioEffectCoreManager.LJI();
                return zIsInstalled;
            }
        }
        return zIsInstalled;
    }
}
