package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.videoarch.liveplayer.ILiveListener;
import com.ss.videoarch.liveplayer.INetworkClient;
import com.ss.videoarch.liveplayer.VideoLiveManager;
import com.ss.videoarch.liveplayer.log.LiveError;
import com.ss.videoarch.liveplayer.model.LiveURL;
import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0x6u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1810690x6u extends AbstractC2339021GaP implements INetworkClient {
    public static C1810690x6u LJIILL;
    public InterfaceC1683130tnA LIZ;
    public FrameLayout LIZIZ;
    public SurfaceView LIZJ;
    public SimpleDraweeView LIZLLL;
    public Surface LJ;
    public boolean LJI;
    public VideoLiveManager LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public float LJIILIIL;
    public final C1810700x6v LJIILJJIL = new ILiveListener.Stub() { // from class: X.0x6v
        @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
        public final void onAbrSwitch(String str, int i) {
        }

        @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
        public final void onAudioRenderStall(int i) {
        }

        @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
        public final void onBinarySeiUpdate(ByteBuffer byteBuffer) {
        }

        @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
        public final void onCacheFileCompletion() {
        }

        @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
        public final void onHeadPoseUpdate(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        }

        @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
        public final void onMonitorLog(JSONObject jSONObject, String str) {
        }

        @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
        public final void onNetworkQualityChanged(int i, String str) {
        }

        @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
        public final void onReportALog(int i, String str) {
        }

        @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
        public final void onResolutionDegrade(String str) {
        }

        @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
        public final void onResponseSmoothSwitch(boolean z, int i) {
        }

        @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
        public final void onSeiUpdate(String str) {
        }

        @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
        public final void onTextureRenderDrawFrame(Surface surface) {
        }

        @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
        public final void onVideoRenderStall(int i) {
        }

        @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
        public final void onCompletion() throws JSONException {
            this.LIZ.LIZLLL(6, null);
        }

        @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
        public final void onPrepared() throws JSONException {
            this.LIZ.LIZLLL(2, null);
        }

        @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
        public final void onStallStart() throws JSONException {
            C1810690x6u c1810690x6u = this.LIZ;
            if (c1810690x6u.LJFF == 3) {
                c1810690x6u.LIZLLL(4, null);
            }
        }

        @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
        public final void onStallEnd() throws JSONException {
            C1810690x6u c1810690x6u = this.LIZ;
            if (!c1810690x6u.LJI) {
                c1810690x6u.LIZLLL(3, null);
            } else {
                c1810690x6u.LIZLLL(5, null);
            }
        }

        @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
        public final void onError(LiveError liveError) throws JSONException {
            this.LIZ.LIZLLL(7, liveError.toString());
        }

        @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
        public final void onFirstFrame(boolean z) throws JSONException {
            final C1810690x6u c1810690x6u = this.LIZ;
            InterfaceC1683130tnA interfaceC1683130tnA = c1810690x6u.LIZ;
            if (interfaceC1683130tnA != null) {
                interfaceC1683130tnA.LIZJ(new Runnable() { // from class: X.0x74
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SimpleDraweeView simpleDraweeView = c1810690x6u.LIZLLL;
                        if (simpleDraweeView != null) {
                            simpleDraweeView.setVisibility(4);
                        }
                    }
                });
            }
            this.LIZ.LIZLLL(3, null);
        }

        @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
        public final void onVideoSizeChanged(int i, int i2) throws JSONException {
            if (this.LIZ.LIZ != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("width", i);
                    jSONObject.put("height", i2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ly.we.mix27.l.LivePlugin$6", "onVideoSizeChanged", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                this.LIZ.LIZ.LIZ("onVideoSizeChange", jSONObject);
            }
        }
    };
    public int LJFF = 0;

    @Override // com.ss.videoarch.liveplayer.INetworkClient
    public final INetworkClient.Result doPost(String str, String str2) {
        return null;
    }

    @Override // com.ss.videoarch.liveplayer.INetworkClient
    public final INetworkClient.Result doRequest(String str, String str2) {
        return null;
    }

    @Override // X.AbstractC2339021GaP
    public final View LIZJ() {
        return this.LIZIZ;
    }

    static {
        VideoLiveManager.enableLoadLibrary();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Mr_");
        sb.append(C1810690x6u.class.getSimpleName());
        StringBuilderCache.release(sb);
        LJIILL = null;
    }

    @Override // X.AbstractC2339021GaP
    public final void LIZ() throws JSONException {
        LJI();
        FrameLayout frameLayout = this.LIZIZ;
        if (frameLayout != null && frameLayout.getParent() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) this.LIZIZ.getParent(), this.LIZIZ);
        }
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public final void LJI() throws JSONException {
        if (LJIILL == this) {
            LJIILL = null;
        }
        VideoLiveManager videoLiveManager = this.LJII;
        if (videoLiveManager == null) {
            return;
        }
        videoLiveManager.stop();
        LIZLLL(0, null);
        InterfaceC1683130tnA interfaceC1683130tnA = this.LIZ;
        if (interfaceC1683130tnA != null) {
            interfaceC1683130tnA.LIZJ(new Runnable() { // from class: X.0x73
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SimpleDraweeView simpleDraweeView = this.a.LIZLLL;
                    if (simpleDraweeView != null) {
                        simpleDraweeView.setVisibility(0);
                    }
                }
            });
        }
        this.LJII.release();
        this.LJII = null;
    }

    public final void LJFF() throws JSONException {
        InterfaceC1683130tnA interfaceC1683130tnA;
        if (TextUtils.isEmpty(this.LJIIIIZZ)) {
            return;
        }
        C1810690x6u c1810690x6u = LJIILL;
        if (c1810690x6u != null && c1810690x6u != this) {
            c1810690x6u.LJI();
        }
        LJIILL = this;
        if (this.LJII == null && (interfaceC1683130tnA = this.LIZ) != null) {
            VideoLiveManager.Builder builderNewBuilder = VideoLiveManager.newBuilder(interfaceC1683130tnA.getContext().getApplicationContext());
            builderNewBuilder.setRetryTimeout(300000);
            builderNewBuilder.setProjectKey("ttplugin_live");
            builderNewBuilder.setNetworkClient(this);
            builderNewBuilder.setForceHttpDns(false);
            builderNewBuilder.setForceTTNetHttpDns(true);
            builderNewBuilder.setPlayerType(1);
            builderNewBuilder.setListener(this.LJIILJJIL);
            builderNewBuilder.setSeiCheckTimeOut(6000L);
            VideoLiveManager videoLiveManagerBuild = builderNewBuilder.build();
            this.LJII = videoLiveManagerBuild;
            Surface surface = this.LJ;
            if (surface != null) {
                videoLiveManagerBuild.setSurface(surface);
            }
            if (!TextUtils.isEmpty(this.LJIIIIZZ)) {
                this.LJII.setPlayURLs(new LiveURL[]{new LiveURL(this.LJIIIIZZ, null, "{\"VCodec\":\"h264\"}")});
            }
            this.LJII.setIntOption(4, this.LJIIJ);
            this.LJII.setPlayerVolume(this.LJIILIIL);
            this.LJII.setMute(Boolean.valueOf(this.LJIIL));
        }
        VideoLiveManager videoLiveManager = this.LJII;
        if (videoLiveManager != null) {
            videoLiveManager.play();
            this.LJI = false;
            int i = this.LJFF;
            if (i == 0) {
                LIZLLL(1, null);
                this.LJII.setPlayerVolume(this.LJIILIIL);
                this.LJII.setMute(Boolean.valueOf(this.LJIIL));
            } else {
                if (i != 5) {
                    return;
                }
                LIZLLL(3, null);
            }
        }
    }

    public static int LJ(String str) {
        if (TextUtils.equals(str, "container")) {
            return 0;
        }
        if (!TextUtils.equals(str, "cover")) {
            if (TextUtils.equals(str, "fill")) {
                return 1;
            }
            if (TextUtils.equals(str, "none")) {
                return 3;
            }
            return 2;
        }
        return 2;
    }

    public final void LIZLLL(int i, String str) throws JSONException {
        this.LJFF = i;
        if (this.LIZ != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("code", i);
                if (str == null) {
                    str = "";
                }
                jSONObject.put("ext", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.we.mix27.l.LivePlugin", "changePlayerStatus", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.LIZ.LIZ("onStateChange", jSONObject);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0x6v] */
    public C1810690x6u(InterfaceC1683130tnA interfaceC1683130tnA, JSONObject jSONObject) throws JSONException {
        this.LIZ = interfaceC1683130tnA;
        if (jSONObject != null) {
            this.LJIIIIZZ = jSONObject.optString("src");
            this.LJIIIZ = jSONObject.optString("poster");
            this.LJIIJ = LJ(jSONObject.optString("objectFit"));
            this.LJIIJJI = jSONObject.optBoolean("autoPlay", false);
            this.LJIIL = jSONObject.optBoolean("muted", false);
            this.LJIILIIL = (float) jSONObject.optDouble("volume", 1.0d);
        }
        if (this.LIZ != null) {
            this.LIZIZ = new FrameLayout(this.LIZ.getContext());
            SurfaceView surfaceView = new SurfaceView(this.LIZ.getContext());
            this.LIZJ = surfaceView;
            SurfaceHolder holder = surfaceView.getHolder();
            SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.0x6z
                public AsyncContext _async_context;

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
                }

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceDestroyed(SurfaceHolder surfaceHolder) throws JSONException {
                    C1810690x6u c1810690x6u = this.a;
                    c1810690x6u.LJ = null;
                    c1810690x6u.LJI();
                }

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceCreated(SurfaceHolder surfaceHolder) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        this.a.LJ = surfaceHolder.getSurface();
                        C1810690x6u c1810690x6u = this.a;
                        VideoLiveManager videoLiveManager = c1810690x6u.LJII;
                        if (videoLiveManager != null) {
                            videoLiveManager.setSurface(c1810690x6u.LJ);
                        } else if (c1810690x6u.LJIIJJI) {
                            c1810690x6u.LJFF();
                        }
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }
            };
            CallbackContextCarrier.captureAndSet(callback);
            holder.addCallback(callback);
            this.LIZIZ.addView(this.LIZJ, -1, -1);
            SimpleDraweeView simpleDraweeView = new SimpleDraweeView(this.LIZ.getContext());
            this.LIZLLL = simpleDraweeView;
            simpleDraweeView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            if (!TextUtils.isEmpty(this.LJIIIZ)) {
                SimpleDraweeView simpleDraweeView2 = this.LIZLLL;
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(this.LJIIIZ));
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0LnD
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFailure(String str, Throwable th) {
                        super.onFailure(str, th);
                    }

                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                        super.onFinalImageSet(str, obj, animatable);
                    }
                });
                simpleDraweeView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            }
            this.LIZIZ.addView(this.LIZLLL, -1, -1);
        }
        LIZLLL(0, null);
        this.LJI = false;
    }

    @Override // X.InterfaceC2339011GaO
    public final void LIZIZ(String str, JSONObject jSONObject, InterfaceC1683140tnB interfaceC1683140tnB) throws JSONException {
        if ("update".equals(str)) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("properties");
            if (jSONObjectOptJSONObject != null) {
                if (jSONObjectOptJSONObject.has("src")) {
                    String strOptString = jSONObjectOptJSONObject.optString("src");
                    if (!TextUtils.equals(this.LJIIIIZZ, strOptString)) {
                        this.LJIIIIZZ = strOptString;
                        if (LJIILL == this) {
                            LJI();
                            if (!this.LJI) {
                                LJFF();
                            }
                        }
                    }
                }
                if (jSONObjectOptJSONObject.has("poster")) {
                    String strOptString2 = jSONObjectOptJSONObject.optString("poster");
                    if (!TextUtils.isEmpty(strOptString2) && strOptString2.startsWith("//")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("https:");
                        sb.append(strOptString2);
                        strOptString2 = StringBuilderCache.release(sb);
                    }
                    if (!TextUtils.equals(this.LJIIIZ, strOptString2)) {
                        this.LJIIIZ = strOptString2;
                        SimpleDraweeView simpleDraweeView = this.LIZLLL;
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(this.LJIIIZ));
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0LnE
                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onFailure(String str2, Throwable th) {
                                super.onFailure(str2, th);
                            }

                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                                super.onFinalImageSet(str2, obj, animatable);
                            }
                        });
                        simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                    }
                }
                if (jSONObjectOptJSONObject.has("muted")) {
                    boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("muted", false);
                    this.LJIIL = zOptBoolean;
                    VideoLiveManager videoLiveManager = this.LJII;
                    if (videoLiveManager != null) {
                        videoLiveManager.setMute(Boolean.valueOf(zOptBoolean));
                    }
                }
                if (jSONObjectOptJSONObject.has("volume")) {
                    float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("volume", 1.0d);
                    this.LJIILIIL = fOptDouble;
                    VideoLiveManager videoLiveManager2 = this.LJII;
                    if (videoLiveManager2 != null) {
                        videoLiveManager2.setPlayerVolume(fOptDouble);
                    }
                }
                if (jSONObjectOptJSONObject.has("objectFit")) {
                    int iLJ = LJ(jSONObjectOptJSONObject.optString("objectFit"));
                    this.LJIIJ = iLJ;
                    VideoLiveManager videoLiveManager3 = this.LJII;
                    if (videoLiveManager3 != null) {
                        videoLiveManager3.setIntOption(4, iLJ);
                    }
                }
                if (jSONObjectOptJSONObject.has("play")) {
                    if (jSONObjectOptJSONObject.optBoolean("play", false)) {
                        LJFF();
                    } else {
                        VideoLiveManager videoLiveManager4 = this.LJII;
                        if (videoLiveManager4 != null) {
                            videoLiveManager4.pause();
                            this.LJI = true;
                            if (this.LJFF == 3) {
                                LIZLLL(5, null);
                            }
                        }
                    }
                }
            }
            if (interfaceC1683140tnB != null) {
                interfaceC1683140tnB.LIZ(C1810810x76.LIZJ);
                return;
            }
            return;
        }
        if (interfaceC1683140tnB == null) {
            return;
        }
        interfaceC1683140tnB.LIZ(C1810810x76.LIZLLL);
    }
}
