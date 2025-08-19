package X;

import android.view.SurfaceView;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.AudioDiagnosisConfig;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import com.ss.avframework.utils.TEBundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Oi1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C630860Oi1 implements InterfaceC20989816yD {
    public final LiveCore a;

    @Override // X.InterfaceC20989816yD, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public LiveCore LIZIZ() {
        return this.a;
    }

    @Override // X.InterfaceC20989816yD
    public void LJLJL() {
        LIZ().resetSdkParams();
    }

    @Override // X.InterfaceC20989816yD
    public boolean audioMute() {
        return LIZ().audioMute();
    }

    @Override // X.InterfaceC20989816yD
    public int getVideoCapture() {
        return LIZ().getVideoCaptureDevice();
    }

    @Override // X.InterfaceC20989816yD
    public InterfaceC20946016r9 LJIILLIIL() {
        LiveCore.Builder builder = LIZ().getBuilder();
        if (builder != null) {
            return new C626710ObK(builder);
        }
        return null;
    }

    @Override // X.InterfaceC20989816yD
    public InterfaceC907550ZcE LJIJ() {
        IRenderFilter renderFilter = LIZ().getRenderFilter();
        if (renderFilter != null) {
            return new C631660OjJ(renderFilter);
        }
        return null;
    }

    @Override // X.InterfaceC20989816yD
    public InterfaceC20994616yz LJJJLL() {
        final AudioDeviceModule adm = LIZ().getADM();
        if (adm != null) {
            return new InterfaceC20994616yz(adm) { // from class: X.0P78
                public final AudioDeviceModule a;

                @Override // X.InterfaceC20994616yz, X.InterfaceC406280Fpf
                public AudioDeviceModule LIZIZ() {
                    return this.a;
                }

                @Override // X.InterfaceC20994616yz
                public void LJLLL() {
                    LIZIZ().stopAudioKitDiagnosis();
                }

                @Override // X.InterfaceC20994616yz
                public InterfaceC21245317yK LJJIIJ() {
                    final AudioDeviceModule.AudioRenderSink audioRenderSinkCreateRenderSink = LIZIZ().createRenderSink();
                    Intrinsics.checkNotNullExpressionValue(audioRenderSinkCreateRenderSink, "createRenderSink(...)");
                    return new InterfaceC21245317yK(audioRenderSinkCreateRenderSink) { // from class: X.0P79
                        public final AudioDeviceModule.AudioRenderSink a;

                        @Override // X.InterfaceC21245317yK, X.InterfaceC406280Fpf
                        public AudioDeviceModule.AudioRenderSink LIZIZ() {
                            return this.a;
                        }

                        @Override // X.InterfaceC21245317yK
                        public void release() {
                            LIZIZ().release();
                        }

                        @Override // X.InterfaceC21245317yK
                        public void setQuirks(long j) {
                            LIZIZ().setQuirks(j);
                        }

                        @Override // X.InterfaceC21245317yK
                        public void setVolume(float f) {
                            LIZIZ().setVolume(f);
                        }

                        {
                            Intrinsics.checkNotNullParameter(audioRenderSinkCreateRenderSink, "real");
                            this.a = audioRenderSinkCreateRenderSink;
                        }
                    };
                }

                {
                    Intrinsics.checkNotNullParameter(adm, "real");
                    this.a = adm;
                }

                @Override // X.InterfaceC20994616yz
                public void LJJJJ(C0P77 observer) {
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    AudioDeviceModule audioDeviceModuleLIZIZ = LIZIZ();
                    Object objLIZIZ = observer.LIZIZ();
                    Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type com.ss.avframework.engine.AudioDeviceModule.AudioKitDiagnosisObserver");
                    audioDeviceModuleLIZIZ.setAudioKitDiagnosisObserver((AudioDeviceModule.AudioKitDiagnosisObserver) objLIZIZ);
                }

                @Override // X.InterfaceC20994616yz
                public void LLJJIJIIJIL(C0P7O config) {
                    Intrinsics.checkNotNullParameter(config, "config");
                    AudioDeviceModule audioDeviceModuleLIZIZ = LIZIZ();
                    Object objLIZIZ = config.LIZIZ();
                    Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type com.ss.avframework.engine.AudioDiagnosisConfig");
                    audioDeviceModuleLIZIZ.startAudioKitDiagnosis((AudioDiagnosisConfig) objLIZIZ);
                }
            };
        }
        return null;
    }

    @Override // X.InterfaceC20989816yD
    public InterfaceC631110OiQ LJLJJLL() {
        final ILayerControl layerControl = LIZ().getLayerControl();
        if (layerControl != null) {
            return new InterfaceC631110OiQ(layerControl) { // from class: X.0Oi2
                public final ILayerControl LIZ;

                @Override // X.InterfaceC631110OiQ
                public final C629610Og0 getLocalOriginLayer() {
                    ILayerControl.ILayer localOriginLayer = this.LIZ.getLocalOriginLayer();
                    if (localOriginLayer != null) {
                        return new C629610Og0(localOriginLayer);
                    }
                    return null;
                }

                {
                    Intrinsics.checkNotNullParameter(layerControl, "layerControl");
                    this.LIZ = layerControl;
                }
            };
        }
        return null;
    }

    @Override // X.InterfaceC20989816yD
    public InterfaceC628030OdS createInputVideoStream() {
        IInputVideoStream iInputVideoStreamCreateInputVideoStream = LIZ().createInputVideoStream();
        Intrinsics.checkNotNullExpressionValue(iInputVideoStreamCreateInputVideoStream, "createInputVideoStream(...)");
        return new C628020OdR(iInputVideoStreamCreateInputVideoStream);
    }

    @Override // X.InterfaceC20989816yD
    public InterfaceC631670OjK getVideoEffectManager() {
        IVideoEffectProcessor videoEffectProcessor = LIZ().getVideoFilterMgr().getVideoEffectProcessor();
        if (videoEffectProcessor != null) {
            return new C629920OgV(videoEffectProcessor);
        }
        return null;
    }

    @Override // X.InterfaceC20989816yD
    public void startVideoCapture() {
        LiveCore liveCoreLIZ = LIZ();
        if (!HeliosOptimize.shouldSkip(9200018, liveCoreLIZ)) {
            Object[] objArr = new Object[0];
            if (!HeliosOptimize.shouldSkip(9200018, liveCoreLIZ, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                extraInfo.setHashTokenValue(-370992054);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(9200018, "com/ss/avframework/livestreamv2/core/LiveCore", "startVideoCapture", liveCoreLIZ, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        liveCoreLIZ.startVideoCapture();
    }

    @Override // X.InterfaceC20989816yD
    public void stopVideoCapture() {
        LiveCore liveCoreLIZ = LIZ();
        if (!HeliosOptimize.shouldSkip(9200019, liveCoreLIZ)) {
            Object[] objArr = new Object[0];
            if (!HeliosOptimize.shouldSkip(9200019, liveCoreLIZ, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                extraInfo.setHashTokenValue(396750826);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(9200019, "com/ss/avframework/livestreamv2/core/LiveCore", "stopVideoCapture", liveCoreLIZ, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        liveCoreLIZ.stopVideoCapture();
    }

    @Override // X.InterfaceC20989816yD
    public void LLILLL(boolean z) {
        LIZ().enableFpsFallback(z);
    }

    @Override // X.InterfaceC20989816yD
    public void j(boolean z) {
        LIZ().setDisplayPlanarRender(z);
    }

    @Override // X.InterfaceC20989816yD
    public void setPublishPlanarRender(boolean z) {
        LIZ().setPublishPlanarRender(z);
    }

    public C630860Oi1(LiveCore real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }

    @Override // X.InterfaceC20989816yD
    public void LLL(SurfaceView surfaceViewByLazy) {
        Intrinsics.checkNotNullParameter(surfaceViewByLazy, "surfaceViewByLazy");
        LIZ().setDisplay(surfaceViewByLazy);
    }

    @Override // X.InterfaceC20989816yD
    public boolean isEnableMixer(boolean z) {
        return LIZ().isEnableMixer(z);
    }

    @Override // X.InterfaceC20989816yD
    public void LJJIZ(C0P7J bundle) {
        TEBundle tEBundle;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        LiveCore liveCoreLIZ = LIZ();
        Object objLIZ = bundle.LIZIZ();
        if (objLIZ instanceof TEBundle) {
            tEBundle = (TEBundle) objLIZ;
        } else {
            tEBundle = null;
        }
        liveCoreLIZ.updateSdkParams(tEBundle);
    }

    @Override // X.InterfaceC20989816yD
    public void updateSdkParams(String liveCoreExtInfo) {
        InterfaceC912590ZkM featureManager;
        Intrinsics.checkNotNullParameter(liveCoreExtInfo, "liveCoreExtInfo");
        LIZ().updateSdkParams(liveCoreExtInfo);
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LJIILL("is_strategy_support_scene", Boolean.FALSE, FeatureType.MONITOR);
        }
    }

    @Override // X.InterfaceC20989816yD
    public void setAudioMute(boolean z) {
        LiveCore liveCoreLIZ = LIZ();
        if (!HeliosOptimize.shouldSkip(9200025, liveCoreLIZ)) {
            Object[] objArr = {Boolean.valueOf(z)};
            if (!HeliosOptimize.shouldSkip(9200025, liveCoreLIZ, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Z)V");
                extraInfo.setHashTokenValue(138989524);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(9200025, "com/ss/avframework/livestreamv2/core/LiveCore", "setAudioMute", liveCoreLIZ, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        liveCoreLIZ.setAudioMute(z);
    }

    @Override // X.InterfaceC20989816yD
    public void switchVideoCapture(int i) {
        LiveCore liveCoreLIZ = LIZ();
        if (!HeliosOptimize.shouldSkip(9200021, liveCoreLIZ)) {
            Object[] objArr = {Integer.valueOf(i)};
            if (!HeliosOptimize.shouldSkip(9200021, liveCoreLIZ, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
                extraInfo.setHashTokenValue(168234709);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(9200021, "com/ss/avframework/livestreamv2/core/LiveCore", "switchVideoCapture", liveCoreLIZ, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        liveCoreLIZ.switchVideoCapture(i);
    }

    @Override // X.InterfaceC20989816yD
    public void enableMixer(boolean z, boolean z2) {
        LIZ().enableMixer(z, z2);
    }

    @Override // X.InterfaceC20989816yD
    public int addSeiField(String key, Object obj, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZ().addSeiField(key, obj, i, z, z2);
    }
}
