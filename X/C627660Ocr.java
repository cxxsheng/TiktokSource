package X;

import android.content.Context;
import android.content.Intent;
import android.graphics.Matrix;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.AudioRecord;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule;
import com.bytedance.live.pipenode.VeLiveFrame;
import com.bytedance.live.pipenode.VeLivePipeNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.buffer.SurfaceTextureHelper;
import com.ss.avframework.buffer.SurfaceTextureSharedHandler;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import com.ss.avframework.opengl.GLThread;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.ThreadUtils;
import com.ss.avframework.utils.VideoFrameStatics;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ocr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C627660Ocr extends VeLivePipeNode implements InterfaceC627320OcJ, InterfaceC627850OdA {

    /* renamed from: J, reason: collision with root package name */
    public static final AtomicInteger f1928J = new AtomicInteger();
    public static final AtomicInteger K = new AtomicInteger();
    public C627180Oc5 A;
    public GLThread B;
    public Handler C;
    public final int[] D;
    public final int[] E;
    public boolean F;
    public RunnableC627640Ocp G;
    public int H;
    public int I;
    public Intent a;
    public C627680Oct b;
    public int c;
    public int d;
    public VirtualDisplay e;
    public SurfaceTextureHelper f;
    public MediaProjection g;
    public boolean h;
    public MediaProjectionManager i;
    public int j;
    public RunnableC627720Ocx k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f1929m;
    public final long n;
    public long o;
    public Context p;
    public final float[] q;
    public boolean r;
    public AudioRecord s;

    /* renamed from: t, reason: collision with root package name */
    public RunnableC627790Od4 f1930t;
    public final int u;
    public int v;
    public final int w;
    public boolean x;
    public C627450OcW y;
    public VideoFrameStatics z;

    public static MediaProjection LIZIZ(MediaProjectionManager mediaProjectionManager, Intent intent) {
        if (HeliosOptimize.shouldSkip(102101, mediaProjectionManager)) {
            return mediaProjectionManager.getMediaProjection(-1, intent);
        }
        Object[] objArr = {-1, intent};
        if (HeliosOptimize.shouldSkip(102101, mediaProjectionManager, objArr)) {
            return mediaProjectionManager.getMediaProjection(-1, intent);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(ILandroid/content/Intent;)Landroid/media/projection/MediaProjection;");
        extraInfo.setHashTokenValue(-191622065);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102101, "android/media/projection/MediaProjectionManager", "getMediaProjection", mediaProjectionManager, objArr, "android.media.projection.MediaProjection", extraInfo);
        return resultPreInvoke.isIntercept() ? (MediaProjection) resultPreInvoke.getReturnValue() : mediaProjectionManager.getMediaProjection(-1, intent);
    }

    public static VirtualDisplay LIZJ(MediaProjection mediaProjection, String str, int i, int i2, Surface surface) {
        if (HeliosOptimize.shouldSkip(102107, mediaProjection)) {
            return mediaProjection.createVirtualDisplay(str, i, i2, 400, 3, surface, null, null);
        }
        Object[] objArr = {str, Integer.valueOf(i), Integer.valueOf(i2), 400, 3, surface, null, null};
        if (HeliosOptimize.shouldSkip(102107, mediaProjection, objArr)) {
            return mediaProjection.createVirtualDisplay(str, i, i2, 400, 3, surface, null, null);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;IIIILandroid/view/Surface;Landroid/hardware/display/VirtualDisplay$Callback;Landroid/os/Handler;)Landroid/hardware/display/VirtualDisplay;");
        extraInfo.setHashTokenValue(-1969145975);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102107, "android/media/projection/MediaProjection", "createVirtualDisplay", mediaProjection, objArr, "android.hardware.display.VirtualDisplay", extraInfo);
        return resultPreInvoke.isIntercept() ? (VirtualDisplay) resultPreInvoke.getReturnValue() : mediaProjection.createVirtualDisplay(str, i, i2, 400, 3, surface, null, null);
    }

    @Override // com.bytedance.live.pipenode.VeLivePipeNode
    public final boolean onProcess(VeLiveFrame frame, boolean z) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        return true;
    }

    @Override // X.InterfaceC627320OcJ
    public final float LIZ() {
        VideoFrameStatics videoFrameStatics = this.z;
        if (videoFrameStatics != null) {
            return videoFrameStatics.getRealRatePerSecond();
        }
        return 0.0f;
    }

    public final AudioDeviceModule LJ() {
        AudioDeviceModule audioDeviceModule;
        C627180Oc5 c627180Oc5 = this.A;
        if (c627180Oc5 != null) {
            C627090Obw c627090Obw = c627180Oc5.LJFF;
            if (c627090Obw != null && (audioDeviceModule = c627090Obw.LIZ) != null) {
                return audioDeviceModule;
            }
            return c627180Oc5.LJII;
        }
        return null;
    }

    public final void LJIILJJIL() {
        Handler handler = this.C;
        if (handler == null) {
            return;
        }
        if (this.G == null) {
            this.G = new RunnableC627640Ocp(this);
        }
        RunnableC627640Ocp runnableC627640Ocp = this.G;
        if (runnableC627640Ocp != null) {
            handler.post(runnableC627640Ocp);
        }
    }

    @Override // com.bytedance.live.pipenode.VeLivePipeNode
    public final synchronized void release() {
        if (this.mReleased) {
            return;
        }
        super.release();
        SafeHandlerThreadPoolExecutor.unlockThread(this.B);
        this.B = null;
        this.C = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII() {
        /*
            r13 = this;
            r3 = 4
            java.lang.String r2 = "ScreenCaptureNode"
            java.lang.String r1 = "release()"
            r0 = 0
            com.ss.avframework.utils.AVLog.logKibana(r3, r2, r1, r0)
            r1 = r13
            android.media.AudioRecord r8 = r1.s
            if (r8 == 0) goto L53
            r4 = 100403(0x18833, float:1.40695E-40)
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            if (r2 != 0) goto L6a
            r3 = 0
            java.lang.Object[] r9 = new java.lang.Object[r3]
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r2 != 0) goto L6a
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r2 = "()V"
            r11.<init>(r3, r2)
            r2 = 1803782890(0x6b838aea, float:3.1805057E26)
            r11.setHashTokenValue(r2)
            r11.psm = r3
            r5 = 100403(0x18833, float:1.40695E-40)
            java.lang.String r6 = "android/media/AudioRecord"
            java.lang.String r7 = "release"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r3 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r2 = r3.isIntercept()
            if (r2 == 0) goto L58
            java.lang.String r6 = "android/media/AudioRecord"
            java.lang.String r7 = "release"
            java.lang.Object r10 = r3.getReturnValue()
            r12 = 0
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
        L53:
            r1.s = r0
            r1.f1930t = r0
            return
        L58:
            r8.release()
            java.lang.String r6 = "android/media/AudioRecord"
            java.lang.String r7 = "release"
            r12 = 1
            r4 = r4
            r5 = r5
            r8 = r8
            r9 = r9
            r10 = r0
            r11 = r11
            r4.postInvoke(r5, r6, r7, r8, r9, r10, r11, r12)
            goto L53
        L6a:
            r8.release()
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C627660Ocr.LJII():void");
    }

    @Override // com.bytedance.live.pipenode.VeLivePipeNode
    public final JSONObject nodeLogInfo() throws JSONException {
        int i;
        int i2;
        JSONObject jSONObjectNodeLogInfo = super.nodeLogInfo();
        jSONObjectNodeLogInfo.put("capture_mode", this.I);
        C627180Oc5 c627180Oc5 = this.A;
        int i3 = 0;
        if (c627180Oc5 != null) {
            i = c627180Oc5.LIZIZ;
        } else {
            i = 0;
        }
        jSONObjectNodeLogInfo.put("meta_capture_width", i);
        C627180Oc5 c627180Oc52 = this.A;
        if (c627180Oc52 != null) {
            i2 = c627180Oc52.LIZJ;
        } else {
            i2 = 0;
        }
        jSONObjectNodeLogInfo.put("meta_capture_height", i2);
        C627180Oc5 c627180Oc53 = this.A;
        if (c627180Oc53 != null) {
            i3 = c627180Oc53.LIZLLL;
        }
        jSONObjectNodeLogInfo.put("meta_capture_fps", i3);
        jSONObjectNodeLogInfo.put("real_capture_width", this.c);
        jSONObjectNodeLogInfo.put("real_capture_height", this.d);
        jSONObjectNodeLogInfo.put("real_capture_fps", Float.valueOf(LIZ()));
        jSONObjectNodeLogInfo.put("picture_type", "oes_texture");
        jSONObjectNodeLogInfo.put("color_range", "");
        jSONObjectNodeLogInfo.put("status", this.mStatus);
        return jSONObjectNodeLogInfo;
    }

    public final boolean LIZLLL() {
        SurfaceTextureHelper surfaceTextureHelper = this.f;
        Intrinsics.checkNotNull(surfaceTextureHelper);
        surfaceTextureHelper.getSurfaceTexture().setDefaultBufferSize(this.c, this.d);
        try {
            C627180Oc5 c627180Oc5 = this.A;
            Intrinsics.checkNotNull(c627180Oc5);
            if (c627180Oc5.LJI) {
                Context context = this.p;
                Intrinsics.checkNotNull(context);
                Object systemService = context.getSystemService("display");
                if (systemService != null) {
                    C627180Oc5 c627180Oc52 = this.A;
                    Intrinsics.checkNotNull(c627180Oc52);
                    String str = c627180Oc52.LJ;
                    int i = this.c;
                    int i2 = this.d;
                    SurfaceTextureHelper surfaceTextureHelper2 = this.f;
                    Intrinsics.checkNotNull(surfaceTextureHelper2);
                    this.e = ((DisplayManager) systemService).createVirtualDisplay(str, i, i2, 400, new Surface(surfaceTextureHelper2.getSurfaceTexture()), 16, null, null);
                    AVLog.ioe("ScreenCaptureNode", "create virtualDisplay by displayManager!");
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.hardware.display.DisplayManager");
                }
            } else {
                MediaProjection mediaProjection = this.g;
                Intrinsics.checkNotNull(mediaProjection);
                C627180Oc5 c627180Oc53 = this.A;
                Intrinsics.checkNotNull(c627180Oc53);
                String str2 = c627180Oc53.LJ;
                int i3 = this.c;
                int i4 = this.d;
                SurfaceTextureHelper surfaceTextureHelper3 = this.f;
                Intrinsics.checkNotNull(surfaceTextureHelper3);
                this.e = LIZJ(mediaProjection, str2, i3, i4, new Surface(surfaceTextureHelper3.getSurfaceTexture()));
            }
            f1928J.incrementAndGet();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.nodes.scr1.ScreenCaptureNode", "createVirtualDisplay", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MediaProjection.createVirtualDisplay exception. create count ");
            sb.append(f1928J.get());
            sb.append(", release count ");
            sb.append(K.get());
            AVLog.logKibana(6, "ScreenCaptureNode", StringBuilderCache.release(sb), e);
            LJI(-204, e);
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0Oct] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0Ocx] */
    public final void LJIIJJI() {
        Object systemService;
        C627090Obw c627090Obw;
        LiveStreamBuilder liveStreamBuilder;
        Intent screenCaptureIntent;
        int i = this.I;
        if (i != 1) {
            if (i != 2 && i != 3) {
                return;
            }
            LJIILJJIL();
            return;
        }
        if (this.f == null) {
            ThreadUtils.invokeAtFrontUninterruptibly(this.C, new Runnable() { // from class: X.0Ocw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.f = new SurfaceTextureSharedHandler(this.a.C);
                }
            });
        }
        C627180Oc5 c627180Oc5 = this.A;
        if (c627180Oc5 != null && (c627090Obw = c627180Oc5.LJFF) != null && (liveStreamBuilder = c627090Obw.LJ) != null && (screenCaptureIntent = liveStreamBuilder.getScreenCaptureIntent()) != null) {
            this.a = screenCaptureIntent;
            this.b = new MediaProjection.Callback() { // from class: X.0Oct
                public static MediaProjection LIZ(MediaProjectionManager mediaProjectionManager, Intent intent) {
                    if (HeliosOptimize.shouldSkip(102101, mediaProjectionManager)) {
                        return mediaProjectionManager.getMediaProjection(-1, intent);
                    }
                    Object[] objArr = {-1, intent};
                    if (HeliosOptimize.shouldSkip(102101, mediaProjectionManager, objArr)) {
                        return mediaProjectionManager.getMediaProjection(-1, intent);
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(ILandroid/content/Intent;)Landroid/media/projection/MediaProjection;");
                    extraInfo.setHashTokenValue(502307303);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(102101, "android/media/projection/MediaProjectionManager", "getMediaProjection", mediaProjectionManager, objArr, "android.media.projection.MediaProjection", extraInfo);
                    return resultPreInvoke.isIntercept() ? (MediaProjection) resultPreInvoke.getReturnValue() : mediaProjectionManager.getMediaProjection(-1, intent);
                }

                @Override // android.media.projection.MediaProjection.Callback
                public final void onStop() {
                    try {
                        Context context = this.LIZ.p;
                        if (context != null) {
                            Intrinsics.checkNotNull(context);
                            Object systemService2 = context.getSystemService("media_projection");
                            if (systemService2 != null) {
                                MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) systemService2;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("rMediaProjectionManager:");
                                sb.append(mediaProjectionManager);
                                AVLog.logKibana(6, "ScreenCaptureNode", StringBuilderCache.release(sb), null);
                                Intent intent = this.LIZ.a;
                                if (intent != null) {
                                    MediaProjection mediaProjectionLIZ = LIZ(mediaProjectionManager, intent);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("rMediaProjectionManager's MediaProjection:");
                                    sb2.append(mediaProjectionLIZ);
                                    AVLog.logKibana(6, "ScreenCaptureNode", StringBuilderCache.release(sb2), null);
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type android.content.Intent");
                                }
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
                            }
                        }
                        MediaProjectionManager mediaProjectionManager2 = this.LIZ.i;
                        if (mediaProjectionManager2 != null) {
                            Intrinsics.checkNotNull(mediaProjectionManager2);
                            Intent intent2 = this.LIZ.a;
                            if (intent2 != null) {
                                MediaProjection mediaProjectionLIZ2 = LIZ(mediaProjectionManager2, intent2);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("MediaProjectionManager's MediaProjection:");
                                sb3.append(mediaProjectionLIZ2);
                                AVLog.logKibana(6, "ScreenCaptureNode", StringBuilderCache.release(sb3), null);
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type android.content.Intent");
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.nodes.scr1.ScreenCaptureNode$initScreenVideoCapturer$1", "osto", "java/lang/Exception", ProfileManager.VERSION);
                        AVLog.logKibana(6, "ScreenCaptureNode", e.toString(), e);
                    }
                    C627660Ocr c627660Ocr = this.LIZ;
                    if (!c627660Ocr.h) {
                        c627660Ocr.LJI(-201, new Exception("mediaProjection session is no longer valid"));
                    }
                    MediaProjection mediaProjection = this.LIZ.g;
                    if (mediaProjection != null) {
                        mediaProjection.unregisterCallback(this);
                    }
                }
            };
            this.k = new Runnable() { // from class: X.0Ocx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C627660Ocr c627660Ocr = this.a;
                    SurfaceTextureHelper surfaceTextureHelper = c627660Ocr.f;
                    if (surfaceTextureHelper != null && c627660Ocr.j == 1) {
                        Intrinsics.checkNotNull(surfaceTextureHelper);
                        surfaceTextureHelper.insertTextureFrameIfNeed();
                    }
                }
            };
            this.j = 2;
            this.z = new VideoFrameStatics(1000);
        } else {
            AVLog.e("ScreenCaptureNode", "initScreenVideoCapturer error. intent is null");
        }
        SurfaceTextureHelper surfaceTextureHelper = this.f;
        C627180Oc5 c627180Oc52 = this.A;
        Intrinsics.checkNotNull(c627180Oc52);
        Context context = c627180Oc52.LIZ;
        synchronized (this) {
            this.p = context;
            if (surfaceTextureHelper != null) {
                this.f = surfaceTextureHelper;
                if (context != null && (systemService = context.getSystemService("media_projection")) != null) {
                    this.i = (MediaProjectionManager) systemService;
                    this.j = 0;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
                }
            } else {
                throw new RuntimeException("surfaceTextureHelper not set.");
            }
        }
        LJIILIIL(this.c, this.d, this.l);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL() throws java.lang.IllegalStateException, java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C627660Ocr.LJIIL():void");
    }

    @Override // com.bytedance.live.pipenode.VeLivePipeNode, X.InterfaceC627430OcU
    public final void setStatus(int i) {
        super.setStatus(i);
    }

    public C627660Ocr(String str) {
        super(str);
        this.n = 66L;
        float[] fArrConvertMatrixFromAndroidGraphicsMatrix = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(new Matrix());
        Intrinsics.checkNotNullExpressionValue(fArrConvertMatrixFromAndroidGraphicsMatrix, "RendererCommon.convertMa…x(\n        Matrix()\n    )");
        this.q = fArrConvertMatrixFromAndroidGraphicsMatrix;
        this.r = true;
        this.u = 10;
        this.w = -207;
        this.D = new int[1];
        this.E = new int[1];
        this.F = true;
        this.H = -1;
        this.I = 1;
    }

    public final void LJFF(int[] iArr) {
        if (iArr[0] == 0) {
            iArr[0] = GlUtil.generateTexture(3553);
            AVLog.iod("ScreenCaptureNode", "initTex.");
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.c * this.d * 4);
            byteBufferAllocateDirect.clear();
            byteBufferAllocateDirect.put(new byte[this.c * this.d * 4]);
            byteBufferAllocateDirect.position(0);
            byteBufferAllocateDirect.rewind();
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, iArr[0]);
            GLES20.glTexImage2D(3553, 0, 6408, this.c, this.d, 0, 6408, 5121, byteBufferAllocateDirect);
            GLES20.glBindTexture(3553, 0);
            GlUtil.checkNoGLES2Error("initTex");
        }
    }

    public final void LJIIIZ(C627450OcW c627450OcW) {
        int i;
        if (Build.VERSION.SDK_INT >= 29) {
            StringBuilder sb = new StringBuilder("setAudioPlayBackObserver: ");
            if (c627450OcW == null) {
                i = 0;
            } else {
                i = 1;
            }
            sb.append(i);
            AVLog.logKibana(4, "ScreenCaptureNode", sb.toString(), null);
            if (c627450OcW != null) {
                try {
                    LJIIL();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.nodes.scr1.ScreenCaptureNode", "setAudioPlayBackObserver", "java/lang/Exception", ProfileManager.VERSION);
                    int i2 = this.v;
                    this.v = i2 + 1;
                    if (i2 < this.u) {
                        LJIIIZ(c627450OcW);
                        AVLog.logKibana(5, "ScreenCaptureNode", "try restart audioRecord", e);
                        return;
                    }
                    if (c627450OcW != null) {
                        c627450OcW.onError(this.w, e);
                    }
                    AVLog.logKibana(5, "ScreenCaptureNode", "ScreenVideoCaptureWithInnerRecordError,code:" + this.w, e);
                    return;
                }
            }
            RunnableC627790Od4 runnableC627790Od4 = this.f1930t;
            if (runnableC627790Od4 != null) {
                runnableC627790Od4.j = c627450OcW;
            }
        }
    }

    @Override // com.bytedance.live.pipenode.VeLivePipeNode
    public final boolean onSetStatus(int i) {
        Handler handler;
        if (i == VeLivePipeNode.VeLiveStatusNull) {
            int i2 = this.I;
            Handler handler2 = this.C;
            if (handler2 != null) {
                handler2.post(new RunnableC627690Ocu(this, i2));
            }
            LJII();
            int[] iArr = this.D;
            if (iArr[0] != 0) {
                GLES20.glDeleteTextures(1, iArr, 0);
                this.D[0] = 0;
            }
            int[] iArr2 = this.E;
            if (iArr2[0] != 0) {
                GLES20.glDeleteTextures(1, iArr2, 0);
                this.E[0] = 0;
            }
        } else if (i != VeLivePipeNode.VeLiveStatusPause && i != VeLivePipeNode.VeLiveStatusReady && i == VeLivePipeNode.VeLiveStatusPlaying) {
            if (this.B == null) {
                GLThread gLThreadLockGLThread = SafeHandlerThreadPoolExecutor.lockGLThread("IESLSScreenCaptureThread");
                this.B = gLThreadLockGLThread;
                if (gLThreadLockGLThread != null) {
                    ThreadMethodProxy.start(gLThreadLockGLThread);
                }
                GLThread gLThread = this.B;
                if (gLThread != null) {
                    handler = gLThread.getHandler();
                } else {
                    handler = null;
                }
                this.C = handler;
            }
            LJIILL(this.I);
            return true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(java.lang.Object r18) {
        /*
            r17 = this;
            r10 = r18
            r2 = r17
            int r0 = r2.c
            if (r0 == 0) goto L97
            int r0 = r2.d
            if (r0 == 0) goto L97
            boolean r0 = r10 instanceof java.lang.String
            if (r0 == 0) goto L8d
            java.lang.String r10 = (java.lang.String) r10
            android.graphics.Bitmap r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r10)
            r9 = 1
            android.graphics.Matrix r8 = com.ss.avframework.utils.MatrixUtil.obtainMatrix(r9)
            r1 = 1065353216(0x3f800000, float:1.0)
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r8.setScale(r1, r0)
            r4 = 0
            java.lang.String r0 = "tmpBmp"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            int r6 = r3.getWidth()
            int r7 = r3.getHeight()
            r5 = r4
            android.graphics.Bitmap r10 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r3, r4, r5, r6, r7, r8, r9)
            r3.recycle()
        L38:
            if (r10 == 0) goto L50
            int r3 = r2.c
            int r1 = r2.d
            int r0 = r10.getWidth()
            if (r0 != r3) goto L5d
            int r0 = r10.getHeight()
            if (r0 != r1) goto L5d
            if (r9 != 0) goto L50
            android.graphics.Bitmap r10 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r10)
        L50:
            android.os.Handler r1 = r2.C
            if (r1 == 0) goto L5c
            X.0ObX r0 = new X.0ObX
            r0.<init>()
            r1.post(r0)
        L5c:
            return
        L5d:
            float r3 = (float) r3
            int r0 = r10.getWidth()
            float r0 = (float) r0
            float r3 = r3 / r0
            float r1 = (float) r1
            int r0 = r10.getHeight()
            float r0 = (float) r0
            float r1 = r1 / r0
            android.graphics.Matrix r15 = new android.graphics.Matrix
            r15.<init>()
            r15.reset()
            r15.postScale(r3, r1)
            r11 = 0
            int r13 = r10.getWidth()
            int r14 = r10.getHeight()
            r16 = 1
            r12 = r11
            android.graphics.Bitmap r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r10, r11, r12, r13, r14, r15, r16)
            if (r9 == 0) goto L8b
            r10.recycle()
        L8b:
            r10 = r0
            goto L50
        L8d:
            boolean r0 = r10 instanceof android.graphics.Bitmap
            r9 = 0
            if (r0 == 0) goto L95
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10
            goto L38
        L95:
            r10 = 0
            goto L50
        L97:
            java.lang.String r1 = "ScreenCaptureNode"
            java.lang.String r0 = "setBackgroundPhotoPath failed. Size is 0"
            com.ss.avframework.utils.AVLog.ioe(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C627660Ocr.LJIIJ(java.lang.Object):void");
    }

    public final synchronized void LJIILL(int i) {
        Handler handler;
        if (this.I == i && this.H != -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switchCapture error. mCurrentMode:");
            sb.append(this.I);
            sb.append(", mode:");
            sb.append(i);
            AVLog.iow("ScreenCaptureNode", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("switchCapture mode:");
        sb2.append(i);
        AVLog.ioi("ScreenCaptureNode", StringBuilderCache.release(sb2));
        int i2 = this.H;
        Handler handler2 = this.C;
        if (handler2 != null) {
            handler2.post(new RunnableC627690Ocu(this, i2));
        }
        C627180Oc5 c627180Oc5 = this.A;
        Intrinsics.checkNotNull(c627180Oc5);
        this.c = c627180Oc5.LIZIZ;
        C627180Oc5 c627180Oc52 = this.A;
        Intrinsics.checkNotNull(c627180Oc52);
        this.d = c627180Oc52.LIZJ;
        C627180Oc5 c627180Oc53 = this.A;
        Intrinsics.checkNotNull(c627180Oc53);
        int i3 = c627180Oc53.LIZLLL;
        this.l = i3;
        this.f1929m = 1000 / i3;
        this.H = i;
        this.I = i;
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && (handler = this.C) != null) {
                    handler.post(new Runnable() { // from class: X.0Ocv
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C627660Ocr c627660Ocr = this.a;
                            c627660Ocr.LJFF(c627660Ocr.E);
                            this.a.LJIILJJIL();
                        }
                    });
                }
            } else {
                Handler handler3 = this.C;
                if (handler3 != null) {
                    handler3.post(new Runnable() { // from class: X.0Od2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJIILJJIL();
                        }
                    });
                }
            }
        } else {
            LJIIJJI();
        }
    }

    public final void LJI(int i, Exception exc) {
        C627090Obw c627090Obw;
        C627060Obt c627060Obt;
        C627180Oc5 c627180Oc5 = this.A;
        if (c627180Oc5 != null && (c627090Obw = c627180Oc5.LJFF) != null && (c627060Obt = c627090Obw.LJFF) != null) {
            c627060Obt.LIZ(2, i, exc);
        }
    }

    public final void LJIIIIZZ(int i, int i2, int i3) {
        C627090Obw c627090Obw;
        C627060Obt c627060Obt;
        C627180Oc5 c627180Oc5 = this.A;
        if (c627180Oc5 != null && (c627090Obw = c627180Oc5.LJFF) != null && (c627060Obt = c627090Obw.LJFF) != null) {
            c627060Obt.LIZIZ(i, 3, i3);
        }
    }

    public final synchronized void LJIILIIL(int i, int i2, int i3) {
        this.h = false;
        C627180Oc5 c627180Oc5 = this.A;
        Intrinsics.checkNotNull(c627180Oc5);
        if (!c627180Oc5.LJI) {
            try {
                MediaProjectionManager mediaProjectionManager = this.i;
                Intrinsics.checkNotNull(mediaProjectionManager);
                Intent intent = this.a;
                Intrinsics.checkNotNull(intent);
                this.g = LIZIZ(mediaProjectionManager, intent);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MediaProjectionManager getMediaProjection ");
                sb.append(this.g);
                AVLog.ioi("ScreenCaptureNode", StringBuilderCache.release(sb));
                MediaProjection mediaProjection = this.g;
                if (mediaProjection == null) {
                    LJI(-203, new Exception("mediaProjection is null, please check permission"));
                    return;
                }
                Intrinsics.checkNotNull(mediaProjection);
                C627680Oct c627680Oct = this.b;
                SurfaceTextureHelper surfaceTextureHelper = this.f;
                Intrinsics.checkNotNull(surfaceTextureHelper);
                mediaProjection.registerCallback(c627680Oct, surfaceTextureHelper.getHandler());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.nodes.scr1.ScreenCaptureNode", "stcap", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MediaProjectionManager getMediaProjection fail: ");
                sb2.append(e.getMessage());
                AVLog.ioe("ScreenCaptureNode", StringBuilderCache.release(sb2));
                LJI(-202, e);
                return;
            }
        }
        if (!LIZLLL()) {
            return;
        }
        SurfaceTextureHelper surfaceTextureHelper2 = this.f;
        Intrinsics.checkNotNull(surfaceTextureHelper2);
        surfaceTextureHelper2.startListening(this);
        this.j = 1;
        this.I = 1;
        C627180Oc5 c627180Oc52 = this.A;
        Intrinsics.checkNotNull(c627180Oc52);
        LJIIIIZZ(5, 3, c627180Oc52.LIZLLL);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b0  */
    @Override // X.InterfaceC627850OdA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onTextureFrameAvailable(int r19, float[] r20, long r21) {
        /*
            r18 = this;
            r5 = r21
            java.lang.String r0 = "transformMatrix"
            r9 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r8 = r18
            X.0Ocx r1 = r8.k
            if (r1 == 0) goto L1b
            com.ss.avframework.buffer.SurfaceTextureHelper r0 = r8.f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            android.os.Handler r0 = r0.getHandler()
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r0, r1)
        L1b:
            X.0Ocx r3 = r8.k
            if (r3 == 0) goto L2d
            com.ss.avframework.buffer.SurfaceTextureHelper r0 = r8.f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            android.os.Handler r2 = r0.getHandler()
            long r0 = r8.n
            r2.postDelayed(r3, r0)
        L2d:
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r5 = r5 / r0
            long r5 = r5 / r0
            long r3 = r8.o
            r15 = 0
            int r0 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            r14 = 2
            r7 = 1
            r2 = 0
            if (r0 <= 0) goto Lb0
            long r3 = r3 - r5
            double r0 = (double) r3
            double r12 = java.lang.Math.abs(r0)
            int r11 = r8.f1929m
            int r0 = r11 * 2
            double r0 = (double) r0
            int r10 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r10 >= 0) goto Lb0
            int r0 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            if (r0 > 0) goto Lb8
            long r3 = r8.o
            long r0 = (long) r11
            long r3 = r3 + r0
            r8.o = r3
        L56:
            boolean r0 = r8.mReleased
            if (r0 != 0) goto Lb8
            r3 = 3
            int[] r10 = new int[r3]
            r10[r2] = r19
            r10[r7] = r2
            r10[r14] = r2
            long r15 = com.ss.avframework.utils.TimeUtils.currentTimeUs()
            int r4 = r8.c
            int r1 = r8.d
            X.0Od0 r0 = new X.0Od0
            r0.<init>()
            r17 = r0
            r12 = r9
            r13 = r4
            r14 = r1
            r11 = r7
            com.bytedance.live.pipenode.VeLiveVideoFrame r4 = com.bytedance.live.pipenode.VeLiveVideoFrame.LIZ(r10, r11, r12, r13, r14, r15, r17)
            X.0Oc5 r0 = r8.A
            if (r0 == 0) goto L8e
            X.0Obw r0 = r0.LJFF
            if (r0 == 0) goto L8e
            com.ss.avframework.utils.NodeShare r1 = r0.LJI
            if (r1 == 0) goto L8e
            r0 = 100
            r1.setIso(r0)
            r1.setCameraType(r3)
        L8e:
            boolean r0 = r8.r
            if (r0 == 0) goto L9e
            r0 = 28
            r8.LJIIIIZZ(r0, r3, r2)
            r0 = 30
            r8.LJIIIIZZ(r0, r3, r2)
            r8.r = r2
        L9e:
            boolean r0 = r8.mReleased
            if (r0 != 0) goto La5
            r8.chainVeLiveFrame(r4, r2)
        La5:
            r4.release()
            com.ss.avframework.utils.VideoFrameStatics r0 = r8.z
            if (r0 == 0) goto Laf
            r0.add()
        Laf:
            return
        Lb0:
            int r0 = r8.f1929m
            int r0 = r0 / r14
            long r0 = (long) r0
            long r5 = r5 + r0
            r8.o = r5
            goto L56
        Lb8:
            com.ss.avframework.buffer.SurfaceTextureHelper r0 = r8.f
            if (r0 == 0) goto Lbf
            r0.returnTextureFrame(r7)
        Lbf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C627660Ocr.onTextureFrameAvailable(int, float[], long):void");
    }
}
