package com.bytedance.android.live.broadcast.preview.v2.component.comp.noview;

import X.C1444670naY;
import X.C1448910nhO;
import X.C1448920nhP;
import X.C1451820nm5;
import X.C1480890oWy;
import X.C1487450ohY;
import X.InterfaceC1444510naI;
import X.InterfaceC1445080nbD;
import X.InterfaceC1448940nhR;
import X.InterfaceC1487540ohh;
import Y.AConsumerS117S0100000_30;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.core.privacy.av.api.AudioAndVideoException;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PrivacyFacadeWidget extends AbsPreviewWidget {
    public boolean q;
    public final String p = "PrivacyFacadeWidget";
    public int r = Integer.MIN_VALUE;
    public int s = -1;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5629t = true;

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
        C1487450ohY.LJ(PageSessionHandleDelay.DEFAULT, "NewStartLiveFragment");
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void LLJ() {
        StartLiveScene startLiveScene;
        if (this.f5629t) {
            this.f5629t = false;
            return;
        }
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        LiveMode liveModeLIZLLL = null;
        if ((interfaceC1445080nbD instanceof StartLiveScene) && (startLiveScene = (StartLiveScene) interfaceC1445080nbD) != null) {
            liveModeLIZLLL = startLiveScene.LIZLLL();
        }
        zh(liveModeLIZLLL, LivePhotoEditExperiments.DEFAULT);
        InterfaceC1487540ohh interfaceC1487540ohh = C1487450ohY.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onShowStartLiveFragment, hashcode=");
        sb.append(hashCode());
        interfaceC1487540ohh.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void LLJI() {
        C1487450ohY c1487450ohY = C1487450ohY.LIZ;
        InterfaceC1487540ohh interfaceC1487540ohh = C1487450ohY.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHideNewStartLiveFragment, hashcode=");
        sb.append(hashCode());
        interfaceC1487540ohh.LIZ(StringBuilderCache.release(sb));
        int i = this.s;
        if (i != -1) {
            c1487450ohY.LIZJ(i);
            this.s = -1;
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        C1487450ohY.LJII("NewStartLiveFragment");
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C1480890oWy.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 241), 132));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        StartLiveScene startLiveScene;
        LiveMode liveModeLIZLLL;
        super.onResume();
        int i = this.r;
        if (i > 0) {
            C1487450ohY.LIZ.LIZJ(i);
            this.r = Integer.MIN_VALUE;
        }
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if ((interfaceC1445080nbD instanceof StartLiveScene) && (startLiveScene = (StartLiveScene) interfaceC1445080nbD) != null && (liveModeLIZLLL = startLiveScene.LIZLLL()) != null) {
            zh(liveModeLIZLLL, LivePhotoEditExperiments.DEFAULT);
        }
        InterfaceC1487540ohh interfaceC1487540ohh = C1487450ohY.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewStartLiveFragment_onResume, hashcode=");
        sb.append(hashCode());
        interfaceC1487540ohh.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        StartLiveScene startLiveScene;
        boolean z;
        StartLiveScene startLiveScene2;
        super.onStop();
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        boolean z2 = interfaceC1445080nbD instanceof StartLiveScene;
        LiveMode liveModeLIZLLL = null;
        if (z2) {
            startLiveScene = (StartLiveScene) interfaceC1445080nbD;
        } else {
            startLiveScene = null;
        }
        if (startLiveScene != null) {
            z = startLiveScene.n;
        } else {
            z = false;
        }
        if (z2 && (startLiveScene2 = (StartLiveScene) interfaceC1445080nbD) != null) {
            liveModeLIZLLL = startLiveScene2.LIZLLL();
        }
        if (!Jg().ql1().getValue().booleanValue() && z) {
            if (!this.q) {
                C1487450ohY c1487450ohY = C1487450ohY.LIZ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("live_mode", C1444670naY.LIZJ(liveModeLIZLLL));
                InterfaceC1448940nhR interfaceC1448940nhR = new InterfaceC1448940nhR() { // from class: X.0nhN
                    @Override // X.InterfaceC1448940nhR
                    public final void LIZIZ(String biz, String sense, String type, Map<String, String> params, C1451820nm5 config) {
                        Intrinsics.checkNotNullParameter(biz, "biz");
                        Intrinsics.checkNotNullParameter(sense, "sense");
                        Intrinsics.checkNotNullParameter(type, "type");
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(config, "config");
                    }

                    @Override // X.InterfaceC1448940nhR
                    public final void LIZJ(String biz, String sense, String type, Map<String, String> params, C1451820nm5 config) {
                        Intrinsics.checkNotNullParameter(biz, "biz");
                        Intrinsics.checkNotNullParameter(sense, "sense");
                        Intrinsics.checkNotNullParameter(type, "type");
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(config, "config");
                        this.LIZIZ.r = Integer.MIN_VALUE;
                    }

                    @Override // X.InterfaceC1448940nhR
                    public final void LIZLLL(String biz, String sense, String type, Map<String, String> params, C1451820nm5 config) {
                        Intrinsics.checkNotNullParameter(biz, "biz");
                        Intrinsics.checkNotNullParameter(sense, "sense");
                        Intrinsics.checkNotNullParameter(type, "type");
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(config, "config");
                        this.LIZIZ.r = Integer.MIN_VALUE;
                    }

                    @Override // X.InterfaceC1448940nhR
                    public final void LIZ(String biz, String sense, String type, Map params, C1451820nm5 config, AudioAndVideoException exception) {
                        Intrinsics.checkNotNullParameter(biz, "biz");
                        Intrinsics.checkNotNullParameter(sense, "sense");
                        Intrinsics.checkNotNullParameter(type, "type");
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(config, "config");
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        this.LIZIZ.r = Integer.MIN_VALUE;
                    }
                };
                C1451820nm5 c1451820nm5 = new C1451820nm5();
                c1451820nm5.LIZLLL();
                this.r = c1487450ohY.LIZLLL("privacy_start_live", "start_live_fragment_invisible", linkedHashMap, interfaceC1448940nhR, c1451820nm5);
            } else {
                this.q = false;
            }
        }
        InterfaceC1487540ohh interfaceC1487540ohh = C1487450ohY.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewStartLiveFragment_onStop, isFragmentShowning=");
        sb.append(z);
        sb.append(", hashcode=");
        sb.append(hashCode());
        interfaceC1487540ohh.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        InterfaceC1444510naI interfaceC1444510naI;
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null && (interfaceC1444510naI = (InterfaceC1444510naI) interfaceC1445080nbD.getAbility(InterfaceC1444510naI.class)) != null && interfaceC1444510naI.Kx() != null) {
            zh(liveMode, 3000);
        }
    }

    public final void zh(LiveMode liveMode, int i) {
        if (liveMode == null) {
            return;
        }
        C1487450ohY c1487450ohY = C1487450ohY.LIZ;
        InterfaceC1487540ohh interfaceC1487540ohh = C1487450ohY.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("monitorPrivacyOnTabChange, hashcode=");
        sb.append(hashCode());
        sb.append(", currentTabChangePrivacyCheckTaskId=");
        sb.append(this.s);
        sb.append(", liveMode=");
        sb.append(LiveMode.convertLiveModeToString(liveMode));
        interfaceC1487540ohh.LIZ(StringBuilderCache.release(sb));
        int i2 = this.s;
        if (i2 != -1) {
            c1487450ohY.LIZJ(i2);
            this.s = -1;
        }
        if (liveMode != LiveMode.VIDEO && liveMode != LiveMode.MEDIA) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String strConvertLiveModeToString = LiveMode.convertLiveModeToString(liveMode);
            Intrinsics.checkNotNullExpressionValue(strConvertLiveModeToString, "convertLiveModeToString(...)");
            linkedHashMap.put("live_mode", strConvertLiveModeToString);
            InterfaceC1448940nhR.LIZ.getClass();
            C1448910nhO c1448910nhO = C1448920nhP.LIZIZ;
            C1451820nm5 c1451820nm5 = new C1451820nm5();
            c1451820nm5.LIZJ(i);
            c1451820nm5.LIZLLL();
            this.s = c1487450ohY.LIZLLL("privacy_start_live", "start_live_fragment_tab_change", linkedHashMap, c1448910nhO, c1451820nm5);
        }
    }
}
