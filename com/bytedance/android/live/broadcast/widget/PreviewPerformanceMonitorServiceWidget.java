package com.bytedance.android.live.broadcast.widget;

import X.C2359291HGy;
import X.C638190Otq;
import X.C639660OwD;
import X.InterfaceC1445080nbD;
import X.InterfaceC639670OwE;
import Y.AConsumerS102S0100000_15;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.v2.mediacore.VideoAudioEffectCoreManager;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class PreviewPerformanceMonitorServiceWidget extends AbsPreviewWidget {
    public LiveMode q;
    public boolean r;
    public final String p = "PreviewPerformanceMonitorServiceWidget";
    public boolean s = true;

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        getCompositeDisposable().clear();
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        C639660OwD.LIZ.LIZ();
        if (Intrinsics.areEqual(Jg().ml1().getValue(), Boolean.TRUE)) {
            zh(true);
        }
        IPreviewWidget.DefaultImpls.LIZ(this, DataContextExtensionKt.LIZIZ(Jg().ml1(), new ALambdaS899S0100000_15(this, 65)));
        IPreviewWidget.DefaultImpls.LIZ(this, DataContextExtensionKt.LIZ(Jg().gl1(), new ALambdaS899S0100000_15(this, 66)));
    }

    public final void Ah() {
        LiveMode liveMode;
        String string;
        StartLiveScene startLiveScene;
        VideoAudioEffectCoreManager videoAudioEffectCoreManager;
        InterfaceC639670OwE interfaceC639670OwE;
        Float fValueOf;
        if (this.r && ((liveMode = this.q) == LiveMode.VIDEO || liveMode == LiveMode.MEDIA)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
            linkedHashMap.put("event_page", "live_take_page");
            InterfaceC1445080nbD interfaceC1445080nbD = this.f;
            if (!(interfaceC1445080nbD instanceof StartLiveScene) || (startLiveScene = (StartLiveScene) interfaceC1445080nbD) == null || (videoAudioEffectCoreManager = startLiveScene.g) == null || (interfaceC639670OwE = videoAudioEffectCoreManager.g) == null || (fValueOf = Float.valueOf(interfaceC639670OwE.getPreviewFps())) == null || (string = fValueOf.toString()) == null) {
                string = "";
            }
            linkedHashMap.put("preview_fps", string);
            C2359291HGy.LIZLLL().sendLog("ttlive_anchor_start_live_preview_performance", linkedHashMap, new Object[0]);
        }
        getCompositeDisposable().add(Observable.timer(C638190Otq.LIZ.getValue().LIZIZ(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 67), 31)));
    }

    public final void zh(boolean z) {
        this.r = z;
        if (C638190Otq.LIZ.getValue().LIZ() && z && this.s) {
            this.s = false;
            Ah();
        }
    }
}
