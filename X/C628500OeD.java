package X;

import Y.AComparatorS798S0100000_15;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.videocapture.ve.CameraAlgorithmChain;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TECameraServer;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ttvecamera.TEFocusSettings;
import com.ss.android.ttvecamera.TEFrameRateRange;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OeD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C628500OeD extends C628760Oed implements InterfaceC1768100w0D, InterfaceC1767590vzO, InterfaceC628420Oe5, InterfaceC629010Of2 {
    public static final Map<String, Bundle> b4 = new HashMap();
    public static final Map<String, List<TEFrameRateRange>> k4 = new HashMap();
    public static List<TEFrameSizei> l4;
    public int A;
    public long B;
    public boolean C;
    public final int C1;
    public long C2;
    public InterfaceC629110OfC C3;
    public final float[] D;
    public final Object E;
    public long F;
    public final Bundle G;
    public long G2;
    public C628740Oeb G3;
    public int H;
    public volatile int H0;
    public final int H1;
    public long H2;
    public long H3;
    public final int I;

    /* renamed from: J, reason: collision with root package name */
    public final int f1931J;
    public int K;
    public int L;
    public int L0;
    public final boolean L1;
    public final boolean M;
    public final C629160OfH N;

    /* renamed from: O, reason: collision with root package name */
    public final boolean f1932O;
    public final boolean P;
    public final boolean P0;
    public final boolean P1;
    public long P2;
    public long P3;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public final boolean T1;
    public long T2;
    public final int U;
    public final boolean V;
    public long V0;
    public final boolean V1;
    public final boolean V2;
    public final HandlerC628440Oe7 V3;
    public final boolean W;

    /* renamed from: X, reason: collision with root package name */
    public final int f1933X;

    /* renamed from: Y, reason: collision with root package name */
    public final boolean f1934Y;
    public volatile int Z;
    public JSONObject b1;
    public final boolean b2;
    public final String g1;
    public int g2;
    public Context h;
    public final int i;
    public final C1767280vyt j;
    public boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public int f1935m;
    public InterfaceC629420Ofh n;
    public C629220OfN o;
    public final boolean o3;
    public TECameraSettings p;
    public volatile int p1;
    public final boolean p2;
    public C1767700vzZ q;
    public final InterfaceC628800Oeh r;
    public final InterfaceC628850Oem s;

    /* renamed from: t, reason: collision with root package name */
    public SurfaceTexture f1936t;
    public C626830ObW u;
    public C628490OeC u1;
    public TECameraFrame u2;
    public final Handler v;
    public InterfaceC629290OfU v1;
    public C628860Oen v2;
    public int w;
    public boolean x;
    public final int x1;
    public CameraAlgorithmChain x2;
    public boolean y;
    public final int y1;
    public boolean y2;
    public int z;

    @Override // X.InterfaceC629010Of2
    public final void LJFF(JSONObject jSONObject) {
    }

    @Override // X.InterfaceC1768100w0D
    public final void onInfoForTrack(int i, int i2, String str, long j) {
    }

    @Override // X.InterfaceC1767590vzO
    public final void onNewSurfaceTexture(SurfaceTexture surfaceTexture) {
    }

    @Override // X.InterfaceC629010Of2
    public final long getAverageExposureTime() {
        return this.C2;
    }

    @Override // X.InterfaceC629010Of2
    public final long getAvgFps() {
        return this.G2;
    }

    @Override // X.InterfaceC629010Of2
    public final long getISOInfo() {
        return this.H2;
    }

    @Override // X.InterfaceC629010Of2
    public final float getInCaptureRealFps() {
        return LJIILL();
    }

    @Override // X.InterfaceC629010Of2
    public final void startLiveOneKeyProcess() {
        CameraAlgorithmChain cameraAlgorithmChain = this.x2;
        if (cameraAlgorithmChain != null) {
            cameraAlgorithmChain.LIZ(LJIILLIIL());
        }
    }

    @Override // X.InterfaceC629010Of2
    public final void stopCameraRhythmAlgorithm() {
        CameraAlgorithmChain cameraAlgorithmChain = this.x2;
        if (cameraAlgorithmChain != null) {
            cameraAlgorithmChain.LIZIZ(1);
        }
    }

    @Override // X.InterfaceC629010Of2
    public final void stopLiveOneKeyProcess() {
        CameraAlgorithmChain cameraAlgorithmChain = this.x2;
        if (cameraAlgorithmChain != null) {
            cameraAlgorithmChain.LIZIZ(2);
        }
    }

    @Override // X.InterfaceC629010Of2
    public final C629190OfK LIZ() {
        C1767280vyt c1767280vyt = this.j;
        if (c1767280vyt != null) {
            C629190OfK c629190OfK = new C629190OfK();
            C632030Oju cameraECInfo = TECameraServer.INSTANCE.getCameraECInfo(c1767280vyt);
            if (cameraECInfo != null) {
                c629190OfK.LIZJ = cameraECInfo.LIZJ;
                c629190OfK.LIZ = cameraECInfo.LIZ;
                c629190OfK.LIZIZ = cameraECInfo.LIZIZ;
                return c629190OfK;
            }
            return null;
        }
        return null;
    }

    public final void LJJIFFI() {
        try {
            this.f1936t.updateTexImage();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.vid.liv13", "utex2im", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("CameraVideoCapturer", th.getMessage(), null);
        }
    }

    @Override // X.C628760Oed
    public final synchronized void LJIIIIZZ() {
        if (this.v != null) {
            LJIJJLI();
            final C628840Oel c628840Oel = (C628840Oel) this;
            this.v.post(new Runnable() { // from class: X.0Oec
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SurfaceTexture surfaceTexture = c628840Oel.f1936t;
                    if (surfaceTexture != null) {
                        surfaceTexture.release();
                        c628840Oel.f1936t = null;
                    }
                    InterfaceC629290OfU interfaceC629290OfU = c628840Oel.v1;
                    if (interfaceC629290OfU != null) {
                        interfaceC629290OfU.release();
                        c628840Oel.v1 = null;
                    }
                    C628490OeC c628490OeC = c628840Oel.u1;
                    if (c628490OeC != null) {
                        c628490OeC.LIZIZ();
                        c628840Oel.u1 = null;
                    }
                    C628500OeD c628500OeD = c628840Oel;
                    c628500OeD.G3 = null;
                    c628500OeD.getClass();
                }
            });
        }
        this.h = null;
        this.G3 = null;
        super.LJIIIIZZ();
    }

    public final List<TEFrameRateRange> LJIILJJIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.H);
        sb.append("_");
        sb.append(this.w);
        return (List) ((HashMap) k4).get(StringBuilderCache.release(sb));
    }

    public final float LJIILL() {
        C628740Oeb c628740Oeb = this.G3;
        if (c628740Oeb == null) {
            return 0.0f;
        }
        synchronized (c628740Oeb.LIZJ) {
            c628740Oeb.LIZ();
            if (((ArrayList) c628740Oeb.LIZ).isEmpty()) {
                return 0.0f;
            }
            return (((ArrayList) c628740Oeb.LIZ).size() * 1000.0f) / c628740Oeb.LIZIZ;
        }
    }

    public final void LJIIIZ() {
        if (this.s != null) {
            HashMap map = new HashMap();
            if (this.T2 > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.T2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(jCurrentTimeMillis);
                sb.append("");
                map.put("lastFrameTime", StringBuilderCache.release(sb));
                map.put("hasFrame", ProfileManager.VERSION);
            } else {
                map.put("hasFrame", "0");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.z);
            sb2.append("");
            map.put("rotation", StringBuilderCache.release(sb2));
            this.s.LIZIZ(map);
        }
        this.T2 = 0L;
    }

    public final void LJIIJJI() {
        String str = this.g1;
        int i = 1;
        if (str != null && (str.equals("linear_mipmap_linear") || this.g1.equals("linear_mipmap_nearest") || this.g1.equals("nearest_mipmap_nearest") || this.g1.equals("nearest_mipmap_linear"))) {
            if (this.a > 0 && this.b > 0 && this.Z > 0 && this.H0 > 0) {
                if (this.a <= (this.Z << 1) || this.b <= (this.H0 << 1)) {
                    i = -2;
                }
                this.p1 = i;
                return;
            }
            this.p1 = -1;
            return;
        }
        this.p1 = 0;
    }

    public final C629440Ofj LJIILLIIL() {
        C629440Ofj c629440Ofj = new C629440Ofj();
        Bundle bundle = this.G;
        if (bundle != null) {
            c629440Ofj.LIZ = bundle.getBoolean("enableHDR");
            c629440Ofj.LIZIZ = bundle.getBoolean("enableDenoise");
            c629440Ofj.LIZJ = bundle.getBoolean("enableAfs");
            c629440Ofj.LIZLLL = bundle.getBoolean("enableHdrV2");
            c629440Ofj.LJ = bundle.getBoolean("enableAsyncProcess");
            c629440Ofj.LJFF = bundle.getBoolean("enableDayScene");
            c629440Ofj.LJI = bundle.getBoolean("enableNightScene");
            String string = bundle.getString("algParams");
            Intrinsics.checkNotNullParameter(string, "<set-?>");
            c629440Ofj.LJIILIIL = string;
            c629440Ofj.LJII = bundle.getBoolean("isFirstFrame");
            c629440Ofj.LJIIIIZZ = bundle.getBoolean("enableAlgoConfig");
        }
        return c629440Ofj;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b9 A[Catch: all -> 0x00c3, TryCatch #0 {, blocks: (B:5:0x0014, B:7:0x001a, B:8:0x001e, B:10:0x0023, B:20:0x00b5, B:22:0x00b9, B:19:0x008b, B:23:0x00c0, B:11:0x002e, B:13:0x003a, B:17:0x005f, B:16:0x0057, B:15:0x0047), top: B:32:0x0014, outer: #1, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LJIJJLI() {
        /*
            r11 = this;
            monitor-enter(r11)
            X.0ObW r0 = r11.u     // Catch: java.lang.Throwable -> Lc6
            r0.LIZ()     // Catch: java.lang.Throwable -> Lc6
            X.0Oe7 r1 = r11.V3     // Catch: java.lang.Throwable -> Lc6
            r2 = 0
            r1.r = r2     // Catch: java.lang.Throwable -> Lc6
            r0 = 58924(0xe62c, float:8.257E-41)
            com.bytedance.qmi.handler.base.QmiHandler.removeMessages2(r1, r0)     // Catch: java.lang.Throwable -> Lc6
            java.lang.Object r4 = r11.E     // Catch: java.lang.Throwable -> Lc6
            monitor-enter(r4)     // Catch: java.lang.Throwable -> Lc6
            X.0vyt r7 = r11.j     // Catch: java.lang.Throwable -> Lc3
            com.bytedance.android.live.videocapture.ve.CameraAlgorithmChain r1 = r11.x2     // Catch: java.lang.Throwable -> Lc3
            if (r1 == 0) goto L1e
            r0 = 3
            r1.LIZIZ(r0)     // Catch: java.lang.Throwable -> Lc3
        L1e:
            r6 = 0
            r11.x2 = r6     // Catch: java.lang.Throwable -> Lc3
            if (r7 == 0) goto Lc0
            com.ss.android.ttvecamera.TECameraServer r1 = com.ss.android.ttvecamera.TECameraServer.INSTANCE     // Catch: java.lang.Throwable -> Lc3
            r1.setLensCallback(r6)     // Catch: java.lang.Throwable -> Lc3
            r11.n = r6     // Catch: java.lang.Throwable -> Lc3
            long r9 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r8 = "PrivacyCertManager"
            X.0OeI r0 = X.C628550OeI.LIZIZ()     // Catch: java.lang.Throwable -> L8a
            X.0OfY r0 = r0.LIZJ(r2)     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto L57
            java.lang.String r0 = "TECameraCapture.disConnect with Cert"
            com.bytedance.android.live.core.log.ALogger.i(r8, r0)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L8a
            r1.registerFpsConfigListener(r6)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L8a
            r1.disConnect(r7, r6)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L8a
            goto L5f
        L46:
            r5 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.vid.uti.pri10"
            java.lang.String r0 = "camdis19wcer"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r3, r2)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r0 = "cameraDisconnectWithCert failed"
            com.bytedance.android.live.core.log.ALogger.e(r8, r0, r5)     // Catch: java.lang.Throwable -> L8a
        L57:
            com.ss.android.ttvecamera.TECameraServer r0 = com.ss.android.ttvecamera.TECameraServer.INSTANCE     // Catch: java.lang.Throwable -> L8a
            r0.registerFpsConfigListener(r6)     // Catch: java.lang.Throwable -> L8a
            r0.disConnect(r7, r6)     // Catch: java.lang.Throwable -> L8a
        L5f:
            r7.LJIIIZ()     // Catch: java.lang.Throwable -> L8a
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L8a
            java.lang.String r0 = "Close TECamera: "
            r2.append(r0)     // Catch: java.lang.Throwable -> L8a
            r2.append(r7)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r0 = " cost time "
            r2.append(r0)     // Catch: java.lang.Throwable -> L8a
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L8a
            long r0 = r0 - r9
            r2.append(r0)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r0 = " ms"
            r2.append(r0)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)     // Catch: java.lang.Throwable -> L8a
            java.lang.String r0 = "CameraVideoCapturer"
            com.bytedance.android.live.core.log.ALogger.e(r0, r1, r6)     // Catch: java.lang.Throwable -> L8a
            goto Lb5
        L8a:
            r5 = move-exception
            java.lang.String r3 = "c.b.a.l.vid.liv13"
            java.lang.String r2 = "sto"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lc3
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r0 = "Close TECamera fail. cost time "
            r2.append(r0)     // Catch: java.lang.Throwable -> Lc3
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lc3
            long r0 = r0 - r9
            r2.append(r0)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r0 = " ms"
            r2.append(r0)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)     // Catch: java.lang.Throwable -> Lc3
            java.lang.String r0 = "CameraVideoCapturer"
            com.bytedance.android.live.core.log.ALogger.e(r0, r1, r5)     // Catch: java.lang.Throwable -> Lc3
        Lb5:
            com.ss.android.ttvecamera.TECameraSettings r0 = r11.p     // Catch: java.lang.Throwable -> Lc3
            if (r0 == 0) goto Lc0
            r0.a = r6     // Catch: java.lang.Throwable -> Lc3
            android.os.Bundle r0 = r0.f8346J     // Catch: java.lang.Throwable -> Lc3
            r0.clear()     // Catch: java.lang.Throwable -> Lc3
        Lc0:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc3
            monitor-exit(r11)
            return
        Lc3:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc3
            throw r0     // Catch: java.lang.Throwable -> Lc6
        Lc6:
            r0 = move-exception
            monitor-exit(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C628500OeD.LJIJJLI():void");
    }

    public final void LJIL() {
        boolean z;
        int i;
        int i2;
        try {
            this.u.LIZ();
            ALogger.i("CameraVideoCapturer", "switchCamera");
            if (this.j == null) {
                this.s.onVideoCaptureError(-205, new Exception("Capture already release"));
                return;
            }
            int i3 = 1;
            if (this.d != 1) {
                ALogger.i("CameraVideoCapturer", "Camera no ready.");
                return;
            }
            if (this.w != 1) {
                z = true;
            } else {
                z = false;
            }
            if (this.T != 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.T = i;
            if (this.S != 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            this.S = i2;
            if (z) {
                this.T = -101;
            }
            if (this.H == 1) {
                this.T = -100;
                this.S = -100;
            }
            if (!z) {
                if (this.T == 1) {
                    i3 = 2;
                } else {
                    i3 = 0;
                }
            }
            this.w = i3;
            LJIIJ(false);
            C1767280vyt c1767280vyt = this.j;
            int i4 = this.w;
            if (C628550OeI.LIZIZ().LIZJ(0) != null) {
                try {
                    ALogger.i("PrivacyCertManager", "TECameraCapture.switchCamera with Cert");
                    c1767280vyt.getClass();
                    TECameraServer.INSTANCE.switchCamera(c1767280vyt, i4, (Cert) null);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.vid.uti.pri10", "swcamwcer", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("PrivacyCertManager", "switchCameraWithCert failed", e);
                    return;
                }
            }
            c1767280vyt.getClass();
            TECameraServer.INSTANCE.switchCamera(c1767280vyt, i4, (Cert) null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.vid.liv13", "swcam", "java/lang/Throwable", ProfileManager.VERSION);
            this.v.post(new Runnable() { // from class: X.0OfE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIL();
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a8 A[Catch: Exception -> 0x0121, all -> 0x0131, TryCatch #1 {Exception -> 0x0121, blocks: (B:7:0x0010, B:9:0x001d, B:10:0x0024, B:12:0x0028, B:13:0x0038, B:20:0x0057, B:22:0x0066, B:34:0x00e9, B:37:0x00fa, B:38:0x0102, B:40:0x0108, B:42:0x0113, B:43:0x0117, B:29:0x00a0, B:30:0x00a8, B:32:0x00b1, B:33:0x00b3, B:35:0x00f1, B:21:0x005f, B:16:0x003d, B:17:0x004c), top: B:53:0x0010, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fa A[Catch: Exception -> 0x0121, all -> 0x0131, TryCatch #1 {Exception -> 0x0121, blocks: (B:7:0x0010, B:9:0x001d, B:10:0x0024, B:12:0x0028, B:13:0x0038, B:20:0x0057, B:22:0x0066, B:34:0x00e9, B:37:0x00fa, B:38:0x0102, B:40:0x0108, B:42:0x0113, B:43:0x0117, B:29:0x00a0, B:30:0x00a8, B:32:0x00b1, B:33:0x00b3, B:35:0x00f1, B:21:0x005f, B:16:0x003d, B:17:0x004c), top: B:53:0x0010, outer: #0 }] */
    @Override // X.InterfaceC629010Of2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject getRealCameraStatus() {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C628500OeD.getRealCameraStatus():org.json.JSONObject");
    }

    @Override // X.InterfaceC629010Of2
    public final void LJI(C628860Oen c628860Oen) {
        CameraAlgorithmChain cameraAlgorithmChain = this.x2;
        if (cameraAlgorithmChain != null) {
            cameraAlgorithmChain.LIZ(c628860Oen);
        }
    }

    @Override // X.InterfaceC629010Of2
    public final void LLF(int i) {
        if (i >= 0 && i <= 360) {
            this.g2 = i;
        }
    }

    public final void LJIJJ(float f) {
        if (C629250OfQ.LIZ.getValue().booleanValue()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.P3 >= 1000) {
                C944660aa5 c944660aa5LIZIZ = NewBroadcastMonitor.LIZIZ(NewBroadcastMonitor.SERVICE.ANCHOR_SET_EXPOSURE);
                c944660aa5LIZIZ.LJIILIIL(0);
                c944660aa5LIZIZ.LJIIIIZZ("CameraVideoCapturer setExposureCompensation", "status_msg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exposure value: ");
                sb.append(f);
                c944660aa5LIZIZ.LJIILJJIL(StringBuilderCache.release(sb));
                c944660aa5LIZIZ.LIZ().LIZ();
                this.P3 = jCurrentTimeMillis;
            }
        }
    }

    @Override // X.InterfaceC1768100w0D
    public final void onCaptureStopped(final int i) {
        try {
            this.u.LIZ();
            if (this.q != null) {
                this.q = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCaptureStopped ");
            sb.append(i);
            ALogger.i("CameraVideoCapturer", StringBuilderCache.release(sb));
            this.d = 2;
            LJIIIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.vid.liv13", "ocapsto6", "java/lang/Throwable", ProfileManager.VERSION);
            if (!this.v.post(new Runnable() { // from class: X.0OfD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.onCaptureStopped(i);
                }
            }) && this.T1) {
                this.d = 2;
                LJIIIZ();
            }
        }
    }

    @Override // X.InterfaceC629010Of2
    public final int setExposureCompensation(float f) {
        C1767280vyt c1767280vyt;
        C629190OfK c629190OfKLIZ;
        final int[] iArr = {-1};
        C629100OfB c629100OfB = new C629100OfB();
        if (this.j != null && (c629190OfKLIZ = LIZ()) != null) {
            c629100OfB.LIZ = c629190OfKLIZ.LIZ;
            c629100OfB.LIZIZ = c629190OfKLIZ.LIZJ;
        }
        if ((f <= c629100OfB.LIZ || f >= c629100OfB.LIZIZ) && (c1767280vyt = this.j) != null) {
            try {
                this.R = true;
                TECameraServer.INSTANCE.setExposureCompensation(c1767280vyt, (int) f);
                LJIJI(this.v, new Runnable() { // from class: X.0Of4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        int[] iArr2 = iArr;
                        if (this.b.R) {
                            i = 0;
                        } else {
                            i = -1;
                        }
                        iArr2[0] = i;
                    }
                }, 1000L);
                LJIJJ(f);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.vid.liv13", "seexp6com45", "java/lang/Throwable", ProfileManager.VERSION);
                return -1;
            }
        }
        return iArr[0];
    }

    public final void LJIIJ(boolean z) {
        StringBuilder sb;
        int i;
        try {
            if (!z) {
                sb = new StringBuilder();
                sb.append(this.H);
                sb.append("_");
                i = this.w;
            } else {
                sb = new StringBuilder();
                sb.append(this.p.b);
                sb.append("_");
                i = this.p.d;
            }
            sb.append(i);
            String string = sb.toString();
            Map<String, Bundle> map = b4;
            if (((Bundle) ((HashMap) map).get(string)) == null) {
                if (!z) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("camera_support_fps_range", null);
                this.j.getClass();
                TECameraServer.INSTANCE.queryFeatures(string, bundle);
                if (bundle.get("camera_support_fps_range") != null) {
                    ((HashMap) map).put(string, bundle);
                }
            } else if (z) {
                return;
            }
            Bundle bundle2 = (Bundle) ((HashMap) map).get(string);
            if (bundle2 == null) {
                ALogger.i("CameraVideoCapturer", "CAMERA_FEATURES[\"" + string + "\"] is null.");
                return;
            }
            ALogger.i("CameraVideoCapturer", "Feature of " + string + "(type_facing): " + bundle2);
            LJIIL(bundle2, z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.vid.liv13", "chcamfea1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("CameraVideoCapturer", "queryFeatures fail. ", e);
        }
    }

    @Override // X.InterfaceC628420Oe5
    public final TEFrameSizei getPreviewSize(List<TEFrameSizei> list) {
        int i;
        int i2;
        int i3;
        if (l4 == null) {
            ArrayList arrayList = new ArrayList();
            l4 = arrayList;
            arrayList.addAll(list);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Camera supportPreviewSizes:");
            sb.append(l4.toString());
            ALogger.i("CameraVideoCapturer", StringBuilderCache.release(sb));
        }
        if (this.C3 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (TEFrameSizei tEFrameSizei : l4) {
                arrayList2.add(new C629270OfS(tEFrameSizei.b, tEFrameSizei.a));
            }
            this.C3.onSupportCaptureResolution(this.K, this.L, arrayList2);
        }
        TEFrameSizei tEFrameSizeiLIZ = C626100OaL.LIZ(list, this.K, this.o3, this.L);
        if (tEFrameSizeiLIZ != null) {
            int i4 = this.K;
            int i5 = tEFrameSizeiLIZ.a;
            if (i4 == i5 && (i2 = this.L) == tEFrameSizeiLIZ.b) {
                boolean z = this.y2;
                if (z) {
                    i3 = i2;
                } else {
                    i3 = i4;
                }
                this.a = i3;
                if (!z) {
                    i4 = i2;
                }
                this.b = i4;
            } else {
                this.K = i5;
                int i6 = tEFrameSizeiLIZ.b;
                this.L = i6;
                boolean z2 = this.y2;
                if (z2) {
                    i = i6;
                } else {
                    i = i5;
                }
                this.a = i;
                if (!z2) {
                    i5 = i6;
                }
                this.b = i5;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Calling getPreviewSize and get default resolution:");
                sb2.append(this.a);
                sb2.append("x");
                sb2.append(this.b);
                ALogger.i("CameraVideoCapturer", StringBuilderCache.release(sb2));
                this.s.onVideoCaptureInfo(2, this.a, this.b, "Capture Resolution Changed.");
            }
            this.s.onVideoCaptureInfo(3, tEFrameSizeiLIZ.a, tEFrameSizeiLIZ.b, "Camera Size Changed!");
        }
        return tEFrameSizeiLIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0142  */
    @Override // X.InterfaceC1767590vzO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFrameCaptured(final com.ss.android.ttvecamera.TECameraFrame r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C628500OeD.onFrameCaptured(com.ss.android.ttvecamera.TECameraFrame):void");
    }

    public final int LJIILIIL(TEFrameRateRange tEFrameRateRange, TEFrameRateRange tEFrameRateRange2) {
        int i = tEFrameRateRange.b;
        int i2 = tEFrameRateRange.c;
        int i3 = i / i2;
        int i4 = tEFrameRateRange.a / i2;
        int i5 = tEFrameRateRange2.b;
        int i6 = tEFrameRateRange2.c;
        int i7 = i5 / i6;
        int i8 = tEFrameRateRange2.a / i6;
        if (i3 != i7) {
            return i3 - i7;
        }
        return i4 - i8;
    }

    @Override // X.InterfaceC629010Of2
    public final int startZoom(boolean z, float f) {
        C1767280vyt c1767280vyt = this.j;
        if (c1767280vyt != null) {
            return TECameraServer.INSTANCE.startZoom(c1767280vyt, f, new InterfaceC1768770w1I() { // from class: X.0Oe4
                @Override // X.InterfaceC1768770w1I
                public final boolean enableSmooth() {
                    return true;
                }

                @Override // X.InterfaceC1768770w1I
                public final void onChange(int i, float f2, boolean z2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cameraType ");
                    sb.append(i);
                    sb.append(", zoomValue ");
                    sb.append(f2);
                    sb.append(", stopped ");
                    sb.append(z2);
                    ALogger.i("CameraVideoCapturer", StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC1768770w1I
                public final void onZoomSupport(int i, boolean z2, boolean z3, float f2, List<Integer> list) {
                    String str;
                    Iterator<Integer> it = list.iterator();
                    String str2 = "";
                    String strRelease = "";
                    while (it.hasNext()) {
                        int iIntValue = it.next().intValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strRelease);
                        if (strRelease.isEmpty()) {
                            str = "[";
                        } else {
                            str = ", ";
                        }
                        sb.append(str);
                        sb.append(iIntValue);
                        strRelease = StringBuilderCache.release(sb);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    if (!strRelease.isEmpty()) {
                        str2 = "]";
                    }
                    sb2.append(str2);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("cameraType ");
                    sb3.append(i);
                    sb3.append(", supportZoom ");
                    sb3.append(z2);
                    sb3.append(", supportSmooth ");
                    sb3.append(z3);
                    sb3.append(", maxZoom ");
                    sb3.append(f2);
                    sb3.append(", ratios ");
                    sb3.append(strRelease2);
                    ALogger.i("CameraVideoCapturer", StringBuilderCache.release(sb3));
                }
            });
        }
        return -1;
    }

    public final C1767700vzZ LJIIZILJ(int i, int i2) {
        this.u.LIZ();
        this.f1936t.release();
        this.f1936t = new SurfaceTexture(this.i);
        LJJIFFI();
        this.f1936t.setDefaultBufferSize(i, i2);
        return new C1767700vzZ(new TEFrameSizei(i, i2), (InterfaceC1767590vzO) this, true, this.f1936t, this.i);
    }

    @Override // X.InterfaceC1768100w0D
    public final void onError(final int i, String str) throws JSONException {
        final Exception exc = new Exception(str);
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(this.v.getLooper())) {
            LJIJ(i, exc);
        } else {
            this.v.post(new Runnable() { // from class: X.0Of0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.c.LJIJ(i, exc);
                }
            });
        }
    }

    public final void LJIJ(int i, Exception exc) throws JSONException {
        switch (i) {
            case -417:
            case -416:
                break;
            case -415:
            case -414:
            case -413:
                this.R = false;
                break;
            case -412:
            case -411:
                this.Q = false;
                break;
            default:
                this.d = 2;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("TECaptureError", i);
                    jSONObject.put("params", this.G);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.vid.liv13", "oerohan", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (i != -404) {
                    ALogger.e("CameraVideoCapturer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), exc);
                }
                if (this.Q && this.R && i != -404 && i != -409 && i != -403 && i != -420 && i != -421 && i != -105) {
                    this.s.onVideoCaptureError(i, exc);
                    break;
                } else {
                    this.s.onVideoCaptureInfo(1, i, 0, "Camera error!");
                    break;
                }
                break;
        }
    }

    public final void LJJI(ArrayList<TEFrameRateRange> arrayList, TEFrameRateRange tEFrameRateRange) {
        TECameraSettings tECameraSettings;
        if (this.b2 && (tECameraSettings = this.p) != null && tECameraSettings.b == 2) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<TEFrameRateRange> it = arrayList.iterator();
            while (it.hasNext()) {
                TEFrameRateRange next = it.next();
                if (next.b < tEFrameRateRange.b) {
                    arrayList2.add(next);
                }
            }
            arrayList2.add(tEFrameRateRange);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.H);
            sb.append("_");
            sb.append(this.w);
            ((HashMap) k4).put(StringBuilderCache.release(sb), arrayList2);
        }
    }

    public final void LJIIL(Bundle bundle, boolean z) {
        String str;
        String str2;
        try {
            int i = this.f1933X;
            if (i <= 0) {
                if (this.b2 && this.p != null) {
                    LJJI(bundle.getParcelableArrayList("camera_support_fps_range"), this.p.c);
                    return;
                }
                return;
            }
            ArrayList<TEFrameRateRange> parcelableArrayList = bundle.getParcelableArrayList("camera_support_fps_range");
            if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
                Collections.sort(parcelableArrayList, new AComparatorS798S0100000_15(this, 0));
                TEFrameRateRange tEFrameRateRange = new TEFrameRateRange(UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE);
                String string = "";
                Iterator<TEFrameRateRange> it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    TEFrameRateRange next = it.next();
                    int i2 = next.b;
                    int i3 = next.c;
                    int i4 = i2 / i3;
                    int i5 = next.a / i3;
                    int i6 = tEFrameRateRange.b / tEFrameRateRange.c;
                    if (i4 >= i && (LJIILIIL(next, tEFrameRateRange) < 0 || (this.f1934Y && i6 < i))) {
                        tEFrameRateRange = new TEFrameRateRange(i5, i4);
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(string);
                    if (string.isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = ", ";
                    }
                    sb.append(str2);
                    sb.append("(");
                    sb.append(i5);
                    sb.append(", ");
                    sb.append(i4);
                    sb.append(")");
                    string = sb.toString();
                }
                if (tEFrameRateRange.b != Integer.MAX_VALUE && LJIILIIL(tEFrameRateRange, this.p.c) != 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Dest fps: ");
                    sb2.append(this.f1933X);
                    sb2.append(". Fps range list: [");
                    sb2.append(string);
                    sb2.append("]. mCapture.setPreviewFpsRange(");
                    sb2.append(tEFrameRateRange.a);
                    sb2.append(", ");
                    sb2.append(tEFrameRateRange.b);
                    sb2.append(")");
                    if (!z) {
                        str = " before ";
                    } else {
                        str = " after ";
                    }
                    sb2.append(str);
                    sb2.append("open camera.");
                    ALogger.i("CameraVideoCapturer", sb2.toString());
                    synchronized (this.E) {
                        this.p.c = tEFrameRateRange;
                        this.j.getClass();
                        TECameraServer.INSTANCE.setPreviewFpsRange(tEFrameRateRange);
                        this.c = tEFrameRateRange.b;
                    }
                }
                LJJI(parcelableArrayList, this.p.c);
                return;
            }
            ALogger.i("CameraVideoCapturer", "TECameraCapture query CAMERA_SUPPORT_FPS_RANGE get null.");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.vid.liv13", "chres6fpran", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0098 A[PHI: r2 r9
      0x0098: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v10 java.lang.String), (r2v1 java.lang.String) binds: [B:26:0x0064, B:32:0x0087, B:29:0x0082] A[DONT_GENERATE, DONT_INLINE]
      0x0098: PHI (r9v1 int) = (r9v0 int), (r9v3 int), (r9v4 int) binds: [B:26:0x0064, B:32:0x0087, B:29:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1768100w0D
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCaptureStarted(final int r8, int r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C628500OeD.onCaptureStarted(int, int):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(8:100|(8:101|(3:189|103|201)(1:200)|108|(1:110)|195|111|114|(1:116)(2:183|184))|108|(0)|195|111|114|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x02b5, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x02b6, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.b.a.l.vid.buf.glt2", "sesi", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.android.live.core.log.ALogger.e("GLTextureFrameBuffer", "try reSizeTextureInner first time with exception", r2);
        r10.LIZ(r13, r12);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0257 A[PHI: r24
      0x0257: PHI (r24v2 boolean) = (r24v1 boolean), (r24v5 boolean) binds: [B:97:0x0253, B:66:0x0146] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(long r29, android.os.Bundle r31) {
        /*
            Method dump skipped, instructions count: 1272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C628500OeD.LJJ(long, android.os.Bundle):void");
    }

    public final void LJIJI(Handler handler, final Runnable runnable, long j) {
        if (handler != null && j > 0) {
            final Object obj = new Object();
            final boolean[] zArr = {false};
            synchronized (obj) {
                if (handler.post(new Runnable() { // from class: X.0Of1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        runnable.run();
                        zArr[0] = true;
                        synchronized (obj) {
                            obj.notify();
                        }
                    }
                })) {
                    try {
                        obj.wait(j);
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.vid.liv13", "poandwa", "java/lang/InterruptedException", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1768100w0D
    public final void onInfo(int i, int i2, String str) throws JSONException {
        if (i == 120) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("TECaptureInfo", i);
                jSONObject.put("Ext", i2);
                jSONObject.put("msg", str);
                jSONObject.put("CameraType", this.H);
                jSONObject.put("CameraOpenRetryCnt", this.I);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.vid.liv13", "oi", "java/lang/Exception", ProfileManager.VERSION);
            }
            ALogger.i("CameraVideoCapturer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            return;
        }
        if (i == 0) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("TECaptureInfo", i);
                jSONObject2.put("Ext", i2);
                jSONObject2.put("msg", str);
                jSONObject2.put("CameraType", this.H);
                jSONObject2.put("CameraRetryStartPreviewCnt", this.f1931J);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.vid.liv13", "oi", "java/lang/Exception", ProfileManager.VERSION);
            }
            ALogger.i("CameraVideoCapturer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            return;
        }
        if (i == 1) {
            LJIIJ(true);
            return;
        }
        if (i == 121) {
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("TECaptureInfo", i);
                jSONObject3.put("VideoCaptureMinFps", this.x1);
                jSONObject3.put("VideoCaptureFps", this.c);
                jSONObject3.put("RealFpsRange", str);
                jSONObject3.put("CameraType", this.H);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.l.vid.liv13", "oi", "java/lang/Exception", ProfileManager.VERSION);
            }
            ALogger.i("CameraVideoCapturer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
            return;
        }
        ALogger.i("CameraVideoCapturer", "TECapture type " + i + " ext " + i2 + " msg " + str);
    }

    @Override // X.InterfaceC629010Of2
    public final int setFocusAreas(int i, int i2, int i3, int i4) {
        final int[] iArr = {-1};
        C1767280vyt c1767280vyt = this.j;
        if (c1767280vyt != null) {
            try {
                this.Q = true;
                TEFocusSettings tEFocusSettings = new TEFocusSettings(i, i2, i3, i4, 0.15f);
                tEFocusSettings.LJFF = System.currentTimeMillis();
                TECameraServer.INSTANCE.focusAtPoint(c1767280vyt, tEFocusSettings);
                LJIJI(this.v, new Runnable() { // from class: X.0Of5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i5;
                        int[] iArr2 = iArr;
                        if (this.b.Q) {
                            i5 = 0;
                        } else {
                            i5 = -1;
                        }
                        iArr2[0] = i5;
                    }
                }, PageSessionHandleDelay.DEFAULT);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.vid.liv13", "sefocare3", "java/lang/Throwable", ProfileManager.VERSION);
                return -1;
            }
        }
        return iArr[0];
    }

    /* JADX WARN: Type inference failed for: r0v86, types: [X.0OfH] */
    public C628500OeD(Handler handler, boolean z, InterfaceC628850Oem interfaceC628850Oem, Context context, int i, InterfaceC628800Oeh interfaceC628800Oeh, Bundle bundle) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z2;
        boolean z3;
        boolean z4;
        WindowManager windowManager;
        int i7;
        super(handler);
        this.l = "";
        this.D = new float[16];
        this.E = new Object();
        this.Q = false;
        this.R = false;
        this.Z = 0;
        this.H0 = 0;
        this.L0 = -1;
        this.C1 = -1;
        this.H1 = -1;
        this.L1 = true;
        this.P1 = false;
        this.T1 = true;
        this.V1 = false;
        this.b2 = false;
        this.g2 = 0;
        this.p2 = false;
        this.C2 = 0L;
        this.G2 = 0L;
        this.H2 = -2147483648L;
        this.o3 = false;
        this.G3 = null;
        this.H3 = 0L;
        this.P3 = 0L;
        this.r = interfaceC628800Oeh;
        this.i = i;
        this.G = bundle;
        boolean z5 = bundle.getBoolean("useCamera2API");
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 24 && z5) {
            if (handler != null && interfaceC628850Oem != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Find using CameraV2 at SDK ");
                sb.append(i8);
                sb.append(" with force using CameraV1");
                ALogger.i("CameraVideoCapturer", StringBuilderCache.release(sb));
            }
            bundle.putBoolean("useCamera2API", false);
            z5 = false;
        }
        if (z5) {
            i2 = 2;
            if (bundle.containsKey("cameraType") && (i7 = bundle.getInt("cameraType")) > 2) {
                i2 = i7;
            }
        } else {
            i2 = 1;
        }
        C1767280vyt c1767280vyt = new C1767280vyt(this);
        this.j = c1767280vyt;
        if (bundle.getBoolean("auto_cap_size")) {
            c1767280vyt.LIZLLL = this;
        }
        final C628840Oel c628840Oel = (C628840Oel) this;
        C1767280vyt.LJI(new InterfaceC1767530vzI() { // from class: X.0Oe1
            @Override // X.InterfaceC1767530vzI
            public final void LIZIZ(long j, String str) throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str, j);
                    ALogger.i("CameraVideoCapturer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.vid.LiveVECameraCapture$1", "perfLong", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // X.InterfaceC1767530vzI
            public final void LIZJ(double d, String str) throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str, d);
                    ALogger.i("CameraVideoCapturer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.vid.LiveVECameraCapture$1", "perfDouble", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // X.InterfaceC1767530vzI
            public final void LIZ(String str, String str2) throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(str, str2);
                    ALogger.i("CameraVideoCapturer", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.vid.LiveVECameraCapture$1", "perfString", "java/lang/Exception", ProfileManager.VERSION);
                }
                if ("te_record_camera_runtime_info".equals(str)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(str2);
                        c628840Oel.C2 = JSONObjectProtectorUtils.getLong(jSONObject2, "avgExposureTime");
                        c628840Oel.G2 = JSONObjectProtectorUtils.getLong(jSONObject2, "AvgFps");
                        if (!jSONObject2.isNull("AvgISO")) {
                            C628500OeD c628500OeD = c628840Oel;
                            c628500OeD.H2 = JSONObjectProtectorUtils.getInt(jSONObject2, "AvgISO");
                            c628500OeD.F = System.currentTimeMillis();
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.l.vid.LiveVECameraCapture$1", "perfString", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        });
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("TECameraCapture: ");
        sb2.append(c1767280vyt);
        sb2.append(" is created, CameraVideoCapturer: ");
        sb2.append(this);
        sb2.append(", front ");
        sb2.append(z);
        sb2.append(", params ");
        sb2.append(bundle);
        ALogger.i("CameraVideoCapturer", StringBuilderCache.release(sb2));
        C2268641DkB.LIZ(handler, new Runnable() { // from class: X.0Oek
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c628840Oel.u = new C626830ObW();
                c628840Oel.f1936t = new SurfaceTexture(c628840Oel.i);
            }
        });
        this.v = handler;
        this.s = interfaceC628850Oem;
        this.h = context;
        this.H = i2;
        this.I = bundle.getInt("camera_open_retry_cnt");
        this.f1931J = bundle.getInt("camera_retry_start_preview_cnt");
        int i9 = bundle.getInt("camera_log_level");
        int i10 = -100;
        if (z5) {
            if (bundle.getBoolean("enableCameraStabilization")) {
                i3 = 1;
            } else {
                i3 = 0;
            }
        } else {
            i3 = -100;
        }
        this.S = i3;
        if (z) {
            i10 = -101;
        } else if (z5) {
            if (bundle.getBoolean("enableWideAngle")) {
                i10 = 1;
            } else {
                i10 = 0;
            }
        }
        this.T = i10;
        if (z) {
            i4 = 1;
        } else if (i10 == 1) {
            i4 = 2;
        } else {
            i4 = 0;
        }
        this.w = i4;
        this.U = bundle.getInt("cameraFaceAEStrategy");
        boolean z6 = bundle.getBoolean("enable_camera_face");
        this.p2 = z6;
        if (z6) {
            this.U = 3;
        }
        this.V = bundle.getBoolean("enableWideFov");
        this.f1933X = bundle.getInt("destFps");
        this.f1934Y = bundle.getBoolean("fixFpsRangeCompareBug");
        this.W = bundle.getBoolean("enableFallback");
        this.M = bundle.getBoolean("isForceCloseCamera");
        this.f1932O = bundle.getBoolean("is_camera_open_close_sync");
        HandlerC628440Oe7 handlerC628440Oe7 = new HandlerC628440Oe7(c628840Oel, handler.getLooper());
        QmiHandler.setName2(handlerC628440Oe7, "LiveVECameraCapture_<init>_mGetISOHandler");
        this.V3 = handlerC628440Oe7;
        this.g1 = bundle.containsKey("textureMinFilter") ? bundle.getString("textureMinFilter") : null;
        LJIIJJI();
        this.x1 = bundle.getInt("videoCaptureMinFps");
        this.y1 = bundle.getInt("cameraFrameRateStrategy");
        this.P = bundle.getBoolean("enableOpenCamera1Opt");
        if (bundle.containsKey("requiredCameraLevel")) {
            i5 = bundle.getInt("requiredCameraLevel");
        } else {
            i5 = -1;
        }
        this.C1 = i5;
        if (bundle.containsKey("cameraMode")) {
            i6 = bundle.getInt("cameraMode");
        } else {
            i6 = -1;
        }
        this.H1 = i6;
        if (bundle.containsKey("enableFrontFacingVideoContinueFocus")) {
            z2 = bundle.getBoolean("enableFrontFacingVideoContinueFocus");
        } else {
            z2 = true;
        }
        this.L1 = z2;
        if (bundle.containsKey("enablePreviewTemplate")) {
            z3 = bundle.getBoolean("enablePreviewTemplate");
        } else {
            z3 = false;
        }
        this.P1 = z3;
        if (bundle.containsKey("enableCallBackStop")) {
            z4 = bundle.getBoolean("enableCallBackStop");
        } else {
            z4 = true;
        }
        this.T1 = z4;
        this.P0 = bundle.getBoolean("try_delive_frame_with_time");
        this.V2 = bundle.getBoolean("using_self_define_timestamp");
        this.o3 = bundle.getBoolean("enableChooseBestCaptureResolution");
        this.V1 = bundle.getBoolean("is_use_hint");
        this.b2 = bundle.getBoolean("adapt_cap_fps");
        Context context2 = this.h;
        if (context2 != null && (windowManager = (WindowManager) context2.getSystemService("window")) != null) {
            this.A = windowManager.getDefaultDisplay().getRotation();
        }
        if (i9 > 0 && i9 <= 5) {
            this.N = new InterfaceC1766140vx3() { // from class: X.0OfH
                @Override // X.InterfaceC1766140vx3
                public final void Log(byte b, String str, String str2) {
                    if (b == 16) {
                        ALogger.i(str, str2);
                        return;
                    }
                    if (b == 8) {
                        ALogger.i(str, str2);
                        return;
                    }
                    if (b == 4) {
                        ALogger.i(str, str2);
                    } else if (b == 2) {
                        ALogger.i(str, str2);
                    } else {
                        if (b != 1) {
                            return;
                        }
                        ALogger.i(str, str2);
                    }
                }
            };
        }
        C629160OfH c629160OfH = this.N;
        if (c629160OfH != null) {
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            if (i9 != 4) {
                                if (i9 != 5) {
                                    C1767280vyt.LJFF((byte) 0, c629160OfH);
                                } else {
                                    C1767280vyt.LJFF((byte) 1, c629160OfH);
                                }
                            } else {
                                C1767280vyt.LJFF((byte) 3, c629160OfH);
                            }
                        } else {
                            C1767280vyt.LJFF((byte) 7, c629160OfH);
                        }
                    } else {
                        C1767280vyt.LJFF((byte) 15, c629160OfH);
                    }
                } else {
                    C1767280vyt.LJFF((byte) 31, c629160OfH);
                }
            } else {
                C1767280vyt.LJFF((byte) 0, c629160OfH);
            }
        }
        this.x2 = new CameraAlgorithmChain(c1767280vyt, handler);
    }
}
