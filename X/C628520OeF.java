package X;

import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.content.Intent;
import android.opengl.GLES20;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.CameraWatchDogConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ttvecamera.TEFrameRateRange;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0OeF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C628520OeF extends AbstractC629200OfL implements InterfaceC628850Oem, InterfaceC629010Of2 {
    public int A;
    public int B;
    public final C628860Oen C;
    public InterfaceC629110OfC D;
    public C628810Oei E;
    public PthreadHandlerThreadV2 F;
    public HandlerC628690OeW G;
    public volatile boolean H;
    public int a;
    public final boolean b;
    public final boolean c;
    public final WeakReference<InterfaceC628910Oes> d;
    public final C628630OeQ e;
    public final InterfaceC628800Oeh f;
    public final HandlerC628570OeK g;
    public int h;
    public final Handler i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f1937m;
    public final Object n;
    public C628490OeC o;
    public C628840Oel p;
    public final Context q;
    public final Bundle r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1938t;
    public int u;
    public final RunnableC628790Oeg v;
    public int w;
    public final Deque<Integer> x;
    public final boolean y;
    public int z;

    public int LJIILJJIL() {
        return this.h;
    }

    public int LJJIIJ() {
        return this.f1937m;
    }

    public final C628840Oel LJIILIIL() {
        C628840Oel c628840Oel = this.p;
        if (c628840Oel == null) {
            return null;
        }
        return c628840Oel;
    }

    @Override // X.InterfaceC629010Of2
    public C629190OfK LIZ() {
        C628840Oel c628840OelLJIILIIL = LJIILIIL();
        if (c628840OelLJIILIIL != null) {
            return c628840OelLJIILIIL.LIZ();
        }
        return null;
    }

    @Override // X.InterfaceC629010Of2
    public long getAverageExposureTime() {
        C628840Oel c628840Oel = this.p;
        if (c628840Oel != null && (c628840Oel instanceof C628500OeD)) {
            return c628840Oel.C2;
        }
        return -1L;
    }

    @Override // X.InterfaceC629010Of2
    public long getAvgFps() {
        C628840Oel c628840Oel = this.p;
        if (c628840Oel != null && (c628840Oel instanceof C628500OeD)) {
            return c628840Oel.G2;
        }
        return -1L;
    }

    @Override // X.InterfaceC629010Of2
    public long getISOInfo() {
        C628840Oel c628840Oel = this.p;
        if (c628840Oel != null && (c628840Oel instanceof C628500OeD)) {
            return c628840Oel.H2;
        }
        return -1L;
    }

    @Override // X.InterfaceC629010Of2
    public float getInCaptureRealFps() {
        C628840Oel c628840Oel = this.p;
        if (c628840Oel != null) {
            return c628840Oel.LJIILL();
        }
        return 0.0f;
    }

    @Override // X.InterfaceC629010Of2
    public JSONObject getRealCameraStatus() {
        C628840Oel c628840OelLJIILIIL = LJIILIIL();
        if (c628840OelLJIILIIL != null) {
            return c628840OelLJIILIIL.getRealCameraStatus();
        }
        return null;
    }

    public int LJIILL() {
        int i = this.h;
        Deque<Integer> deque = this.x;
        if (deque != null && ((LinkedList) deque).size() != 0) {
            return ((Integer) ((LinkedList) this.x).removeFirst()).intValue();
        }
        return i;
    }

    public int LJIILLIIL() {
        TEFrameRateRange tEFrameRateRange;
        int i;
        C628840Oel c628840OelLJIILIIL = LJIILIIL();
        if (c628840OelLJIILIIL != null) {
            TECameraSettings tECameraSettings = c628840OelLJIILIIL.p;
            if (tECameraSettings != null && (i = (tEFrameRateRange = tECameraSettings.c).c) > 0) {
                return tEFrameRateRange.b / i;
            }
            return 0;
        }
        return this.l;
    }

    public final void LJIL() {
        if (this.F != null) {
            HandlerC628690OeW handlerC628690OeW = this.G;
            if (handlerC628690OeW != null) {
                QmiHandler.removeMessages2(handlerC628690OeW, 1);
                this.G = null;
            }
            this.F.quitSafely();
            this.F = null;
        }
        ALogger.w("LiveVideoHandlerImp", "releaseWatchThread");
    }

    @Override // X.InterfaceC629010Of2
    public void startLiveOneKeyProcess() {
        Bundle bundle = this.r;
        if (bundle != null && bundle.getBoolean("enableOneKeyProcess")) {
            this.C.LJ = true;
            C628840Oel c628840Oel = this.p;
            if (c628840Oel != null && (c628840Oel instanceof C628500OeD)) {
                c628840Oel.startLiveOneKeyProcess();
            }
        }
    }

    @Override // X.InterfaceC629010Of2
    public void stopCameraRhythmAlgorithm() {
        this.C.LIZLLL = false;
        C628840Oel c628840Oel = this.p;
        if (c628840Oel != null && (c628840Oel instanceof C628500OeD)) {
            c628840Oel.stopCameraRhythmAlgorithm();
        }
    }

    @Override // X.InterfaceC629010Of2
    public void stopLiveOneKeyProcess() {
        Bundle bundle = this.r;
        if (bundle != null && bundle.getBoolean("enableOneKeyProcess")) {
            this.C.LJ = false;
            C628840Oel c628840Oel = this.p;
            if (c628840Oel != null && (c628840Oel instanceof C628500OeD)) {
                c628840Oel.stopLiveOneKeyProcess();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0Oeo] */
    public void LJJIIJZLJL() {
        synchronized (this.n) {
            if (this.f1937m == 2) {
                return;
            }
            this.f1937m = 2;
            QmiHandler.removeMessages2(this.g, 10001);
            QmiHandler.removeCallbacks2(this.i, this.v);
            QmiHandler.removeCallbacks2(this.i, null);
            Handler handler = this.i;
            final ?? r2 = new Runnable() { // from class: X.0Oeo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C628520OeF c628520OeF = this.a;
                    C628840Oel c628840Oel = c628520OeF.p;
                    if (c628840Oel != null) {
                        c628840Oel.LJIJJLI();
                        c628520OeF.p.LJIIIIZZ();
                        c628520OeF.p = null;
                    }
                }
            };
            final int[] iArr = {0};
            handler.post(new Runnable(r2, iArr) { // from class: X.0OeJ
                public CallbackRunnable _d_p;
                public final HashMap<Integer, C629330OfY> a = new HashMap<>();
                public final Runnable b;

                @Override // java.lang.Runnable
                public final void run() {
                    for (Map.Entry<Integer, C629330OfY> entry : this.a.entrySet()) {
                        C628550OeI.LIZIZ().LIZLLL(entry.getKey().intValue(), entry.getValue());
                    }
                    Runnable runnable = this.b;
                    if (runnable != null) {
                        runnable.run();
                    }
                    Iterator<Integer> it = this.a.keySet().iterator();
                    while (it.hasNext()) {
                        C628550OeI.LIZIZ().LIZJ(it.next().intValue());
                    }
                }

                {
                    this.b = r2;
                    for (int i : iArr) {
                        if (i >= 0 && i < 2) {
                            this.a.put(Integer.valueOf(i), C628550OeI.LIZIZ().LIZJ(i));
                        }
                    }
                }
            });
        }
    }

    public void LJIIJ() {
        C1767280vyt c1767280vyt;
        TECameraSettings tECameraSettings;
        C628840Oel c628840Oel = this.p;
        if (c628840Oel != null && (c1767280vyt = c628840Oel.j) != null && (tECameraSettings = c628840Oel.p) != null) {
            int iLIZ = C628550OeI.LIZ(c1767280vyt, tECameraSettings);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TECameraCapture: ");
            sb.append(c628840Oel.j);
            sb.append(" is reconnected, CameraVideoCapturer: ");
            sb.append(c628840Oel);
            ALogger.i("CameraVideoCapturer", StringBuilderCache.release(sb));
            if (iLIZ != 0) {
                InterfaceC628850Oem interfaceC628850Oem = c628840Oel.s;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Capture reconnected failed(");
                sb2.append(iLIZ);
                sb2.append(")");
                interfaceC628850Oem.onVideoCaptureError(iLIZ, new Exception(StringBuilderCache.release(sb2)));
            }
        }
    }

    public void LJIJI() {
        synchronized (this.n) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Pause capture, status ");
            sb.append(LJJIIJ());
            ALogger.i("LiveVideoHandlerImp", StringBuilderCache.release(sb));
            QmiHandler.removeMessages2(this.g, 10001);
            C629180OfJ c629180OfJ = new C629180OfJ();
            c629180OfJ.LIZ = C628550OeI.LIZIZ().LIZJ(0);
            sendMessage(obtainMessage(10001, 0, 0, c629180OfJ));
        }
    }

    public synchronized void LJIJJLI() {
        boolean z;
        if (this.H && new SSettingKey<Boolean>() { // from class: X.0OfP
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            ALogger.i("LiveVideoHandlerImp", "release is true,  return");
            return;
        }
        this.H = true;
        LJJIIJZLJL();
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            z = true;
        } else {
            z = false;
        }
        if (this.i != null) {
            if (z && this.F != null) {
                QmiHandler.removeMessages2(this.G, 1);
                sendEmptyMessageDelayed(1, this.a * 1000);
                ALogger.i("LiveVideoHandlerImp", "release: send MSG_WATCHDOG_INTERRUPT");
            }
            C2268641DkB.LIZ(this.i, new Runnable() { // from class: X.0Oee
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i = this.a.z;
                    if (i > 0) {
                        GLES20.glDeleteTextures(0, new int[]{i}, 0);
                        this.a.z = 0;
                    }
                    this.a.getClass();
                    C628490OeC c628490OeC = this.a.o;
                    if (c628490OeC != null) {
                        c628490OeC.LIZIZ();
                        this.a.o = null;
                    }
                    C628520OeF c628520OeF = this.a;
                    if (c628520OeF.G != null) {
                        c628520OeF.LJIL();
                    }
                }
            });
        }
        ((LinkedList) this.x).clear();
    }

    public void LJJI() {
        synchronized (this.n) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Resume capture, status ");
            sb.append(LJJIIJ());
            ALogger.i("LiveVideoHandlerImp", StringBuilderCache.release(sb));
            QmiHandler.removeMessages2(this.g, 10001);
            C629180OfJ c629180OfJ = new C629180OfJ();
            c629180OfJ.LIZ = C628550OeI.LIZIZ().LIZJ(0);
            sendMessage(obtainMessage(10001, 1, 0, c629180OfJ));
        }
    }

    public final void LJJIFFI() {
        String str;
        C628840Oel c628840Oel = this.p;
        if (c628840Oel != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setupMirror: mHorizontalMirror ");
            sb.append(this.s);
            sb.append(", mVerticalMirror ");
            sb.append(this.f1938t);
            sb.append(". ");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("With ");
            if (c628840Oel.w != 1) {
                str = "back camera. ";
            } else {
                str = "front camera. ";
            }
            sb2.append(str);
            ALogger.i("LiveVideoHandlerImp", StringBuilderCache.release(sb2));
            c628840Oel.f = this.s;
            c628840Oel.g = this.f1938t;
        }
    }

    public void LJIJJ(InterfaceC629110OfC interfaceC629110OfC) {
        this.D = interfaceC629110OfC;
    }

    public boolean LJIIZILJ(boolean z) {
        if (z) {
            return this.s;
        }
        return this.f1938t;
    }

    @Override // X.InterfaceC629010Of2
    public void LJI(C628860Oen c628860Oen) {
        this.C.LIZLLL = true;
        C628840Oel c628840Oel = this.p;
        if (c628840Oel != null) {
            c628840Oel.LJI(c628860Oen);
        }
    }

    @Override // X.InterfaceC629010Of2
    public void LLF(int i) {
        C628840Oel c628840OelLJIILIIL = LJIILIIL();
        if (c628840OelLJIILIIL != null) {
            c628840OelLJIILIIL.LLF(i);
        }
    }

    @Override // X.InterfaceC629010Of2
    public int setExposureCompensation(float f) {
        C628840Oel c628840OelLJIILIIL = LJIILIIL();
        if (c628840OelLJIILIIL != null) {
            return c628840OelLJIILIIL.setExposureCompensation(f);
        }
        return -1;
    }

    @Override // X.InterfaceC628850Oem
    public void LIZLLL(Map<String, String> map) {
        InterfaceC628910Oes interfaceC628910Oes;
        WeakReference<InterfaceC628910Oes> weakReference = this.d;
        if (weakReference != null && (interfaceC628910Oes = weakReference.get()) != null) {
            interfaceC628910Oes.LIZLLL(map);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoCaptureStarted,device:");
        sb.append(this.h);
        ALogger.i("LiveVideoHandlerImp", StringBuilderCache.release(sb));
    }

    public void LJIIJJI(boolean z) {
        C1767280vyt c1767280vyt;
        C628840Oel c628840Oel = this.p;
        if (c628840Oel != null && (c1767280vyt = c628840Oel.j) != null) {
            c1767280vyt.LJIIIZ();
            c628840Oel.S = z ? 1 : 0;
            TECameraSettings tECameraSettings = c628840Oel.p;
            boolean z2 = true;
            if (!z) {
                z2 = false;
            }
            tECameraSettings.f8348X = z2;
            c628840Oel.j.LIZIZ(c628840Oel.LJIIZILJ(c628840Oel.K, c628840Oel.L));
            c628840Oel.j.LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC628850Oem
    public void LIZIZ(Map<String, String> map) {
        InterfaceC628910Oes interfaceC628910Oes;
        WeakReference<InterfaceC628910Oes> weakReference = this.d;
        if (weakReference != null && (interfaceC628910Oes = weakReference.get()) != null) {
            interfaceC628910Oes.LIZIZ(map);
        }
        C628810Oei c628810Oei = this.E;
        if (c628810Oei != null) {
            ALogger.i("FpsDegradeHelper", "stop");
            Disposable disposable = c628810Oei.LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = c628810Oei.LIZLLL;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            c628810Oei.LJ.clear();
            this.E = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoCaptureStopped,device:");
        sb.append(this.h);
        ALogger.i("LiveVideoHandlerImp", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC629010Of2
    public void LJFF(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(this, "iLiveVideoController");
        C628860Oen c628860Oen = new C628860Oen();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cropList");
        if (jSONArrayOptJSONArray != null) {
            float[] fArr = new float[jSONArrayOptJSONArray.length()];
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                fArr[i] = (float) jSONArrayOptJSONArray.optDouble(i);
            }
            c628860Oen.LIZ = fArr;
        }
        c628860Oen.LIZIZ = (float) jSONObject.optDouble("maxAlpha");
        c628860Oen.LIZJ = (float) jSONObject.optDouble("maxVelocity");
        LJI(c628860Oen);
    }

    public void LJIIIZ(InterfaceC629420Ofh interfaceC629420Ofh, String str) {
        C628840Oel c628840Oel = this.p;
        if (c628840Oel != null) {
            c628840Oel.k = true;
            c628840Oel.f1935m = 0;
            c628840Oel.l = str;
            c628840Oel.n = interfaceC629420Ofh;
        }
    }

    public void LJIIL(final boolean z, final boolean z2) {
        this.i.post(new Runnable() { // from class: X.0Oex
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z2) {
                    this.c.s = z;
                } else {
                    this.c.f1938t = z;
                }
                this.c.LJJIFFI();
            }
        });
    }

    @Override // X.InterfaceC629010Of2
    public int startZoom(boolean z, float f) {
        C628840Oel c628840OelLJIILIIL = LJIILIIL();
        if (c628840OelLJIILIIL != null) {
            return c628840OelLJIILIIL.startZoom(true, f);
        }
        return -1;
    }

    public void LJJIIZ(int i, Intent intent) {
        QmiHandler.removeCallbacks2(this.i, this.v);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchVideoCaptureDevice. videoCaptureDevice : ");
        sb.append(i);
        ALogger.i("LiveVideoHandlerImp", StringBuilderCache.release(sb));
        RunnableC628790Oeg runnableC628790Oeg = this.v;
        runnableC628790Oeg.a = i;
        runnableC628790Oeg.b = C628550OeI.LIZIZ().LIZJ(0);
        this.i.post(this.v);
    }

    @Override // X.InterfaceC628850Oem
    public void onVideoCaptureError(int i, Exception exc) {
        InterfaceC628910Oes interfaceC628910Oes;
        WeakReference<InterfaceC628910Oes> weakReference = this.d;
        if (weakReference != null && (interfaceC628910Oes = weakReference.get()) != null) {
            interfaceC628910Oes.LIZJ(2, i, exc);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoCaptureError,code:");
        sb.append(i);
        sb.append(",device:");
        sb.append(this.h);
        ALogger.w("LiveVideoHandlerImp", StringBuilderCache.release(sb), exc);
    }

    public final void LJJ(Thread thread, boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            for (StackTraceElement stackTraceElement : thread.getStackTrace()) {
                sb.append(stackTraceElement.toString());
                sb.append("\n");
            }
        }
        C944660aa5 c944660aa5LIZIZ = NewBroadcastMonitor.LIZIZ(NewBroadcastMonitor.SERVICE.SERVICE_CAMERA_WATCHDOG_LOG);
        c944660aa5LIZIZ.LJIILIIL(0);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" ");
        sb2.append(this.a);
        c944660aa5LIZIZ.LJIIIIZZ(StringBuilderCache.release(sb2), "delay");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" ");
        sb3.append(thread.getId());
        c944660aa5LIZIZ.LJIIIIZZ(StringBuilderCache.release(sb3), "thread");
        if (z) {
            c944660aa5LIZIZ.LJIIIIZZ(sb.toString(), "stacktrace");
        }
        c944660aa5LIZIZ.LJIILJJIL("camera release");
        c944660aa5LIZIZ.LIZ().LIZ();
    }

    public void LJJIIZI(final int i, final int i2) {
        boolean z;
        TEFrameSizei tEFrameSizeiLIZ;
        int i3;
        int i4;
        if (this.b) {
            if (i != this.j || i2 != this.k) {
                C628840Oel c628840Oel = this.p;
                if (c628840Oel instanceof C628500OeD) {
                    c628840Oel.getClass();
                    int iMax = Math.max(i, i2);
                    int iMin = Math.min(i, i2);
                    if (i2 != iMin) {
                        z = true;
                    } else {
                        z = false;
                    }
                    List<TEFrameSizei> list = C628500OeD.l4;
                    if (list != null && (tEFrameSizeiLIZ = C626100OaL.LIZ(list, iMax, c628840Oel.o3, iMin)) != null && (iMax != (i3 = tEFrameSizeiLIZ.a) || iMin != tEFrameSizeiLIZ.b)) {
                        if (z) {
                            i4 = tEFrameSizeiLIZ.b;
                        } else {
                            i4 = i3;
                            i3 = tEFrameSizeiLIZ.b;
                        }
                        TEFrameSizei tEFrameSizei = new TEFrameSizei(i4, i3);
                        if (this.j == tEFrameSizei.a && this.k == tEFrameSizei.b) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("no need to updateCaptureVideoResolution: ");
                            sb.append(i);
                            sb.append("x");
                            sb.append(i2);
                            ALogger.w("LiveVideoHandlerImp", StringBuilderCache.release(sb), null);
                            return;
                        }
                    }
                }
                this.j = i;
                this.k = i2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateCaptureVideoResolution: ");
                sb2.append(i);
                sb2.append("x");
                sb2.append(i2);
                ALogger.w("LiveVideoHandlerImp", StringBuilderCache.release(sb2), null);
                this.i.post(new Runnable() { // from class: X.0OeE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TEFrameSizei tEFrameSizeiLIZ2;
                        int i5;
                        int i6;
                        int i7;
                        C628520OeF c628520OeF = this.c;
                        boolean z2 = true;
                        if (!c628520OeF.c) {
                            C628840Oel c628840Oel2 = c628520OeF.p;
                            int i8 = i;
                            int i9 = i2;
                            c628840Oel2.getClass();
                            c628840Oel2.K = Math.max(i8, i9);
                            int iMin2 = Math.min(i8, i9);
                            c628840Oel2.L = iMin2;
                            if (i9 == iMin2) {
                                z2 = false;
                            }
                            c628840Oel2.y2 = z2;
                            List<TEFrameSizei> list2 = C628500OeD.l4;
                            if (list2 != null && (tEFrameSizeiLIZ2 = C626100OaL.LIZ(list2, c628840Oel2.K, c628840Oel2.o3, iMin2)) != null) {
                                int i10 = c628840Oel2.K;
                                int i11 = tEFrameSizeiLIZ2.a;
                                if (i10 == i11 && (i6 = c628840Oel2.L) == tEFrameSizeiLIZ2.b) {
                                    boolean z3 = c628840Oel2.y2;
                                    if (z3) {
                                        i7 = i6;
                                    } else {
                                        i7 = i10;
                                    }
                                    c628840Oel2.a = i7;
                                    if (!z3) {
                                        i10 = i6;
                                    }
                                    c628840Oel2.b = i10;
                                } else {
                                    c628840Oel2.K = i11;
                                    int i12 = tEFrameSizeiLIZ2.b;
                                    c628840Oel2.L = i12;
                                    boolean z4 = c628840Oel2.y2;
                                    if (z4) {
                                        i5 = i12;
                                    } else {
                                        i5 = i11;
                                    }
                                    c628840Oel2.a = i5;
                                    if (!z4) {
                                        i11 = i12;
                                    }
                                    c628840Oel2.b = i11;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("Calling getPreviewSize and get default resolution:");
                                    sb3.append(c628840Oel2.a);
                                    sb3.append("x");
                                    sb3.append(c628840Oel2.b);
                                    ALogger.i("CameraVideoCapturer", StringBuilderCache.release(sb3));
                                    c628840Oel2.s.onVideoCaptureInfo(2, c628840Oel2.a, c628840Oel2.b, "Capture Resolution Changed.");
                                }
                                c628840Oel2.s.onVideoCaptureInfo(3, tEFrameSizeiLIZ2.a, tEFrameSizeiLIZ2.b, "Camera Size Changed!");
                            }
                            long jNanoTime = System.nanoTime();
                            c628840Oel2.j.LJIIIZ();
                            c628840Oel2.j.LIZIZ(c628840Oel2.LJIIZILJ(c628840Oel2.K, c628840Oel2.L));
                            c628840Oel2.j.LJIIIIZZ();
                            long jNanoTime2 = System.nanoTime() - jNanoTime;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("restart Camera with cost Ns:");
                            sb4.append(jNanoTime2);
                            ALogger.w("CameraVideoCapturer", StringBuilderCache.release(sb4), null);
                            return;
                        }
                        c628520OeF.LJIJ(c628520OeF.u, true);
                    }
                });
            }
        }
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.0Oe5, X.0OeD, X.0Oel] */
    public final void LJIJ(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        int i3;
        boolean z5;
        if (i == this.h && this.p != null && !z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Ignore switching to video capture device ");
            sb.append(i);
            sb.append(" which is the same with previous.");
            ALogger.i("LiveVideoHandlerImp", StringBuilderCache.release(sb));
            return;
        }
        ((LinkedList) this.x).addLast(Integer.valueOf(i));
        this.h = i;
        if (i != 0 && this.f1937m != 1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Ignore switching to video capture device ");
            sb2.append(i);
            sb2.append(" , mStatus : ");
            sb2.append(this.f1937m);
            ALogger.i("LiveVideoHandlerImp", StringBuilderCache.release(sb2));
            return;
        }
        if (i != 1 && i != 2) {
            C628840Oel c628840Oel = this.p;
            if (c628840Oel != null) {
                c628840Oel.LJIJJLI();
                LJIIIIZZ();
                this.p = null;
                return;
            }
            return;
        }
        if (2 == i) {
            z2 = true;
        } else {
            z2 = false;
        }
        C628840Oel c628840Oel2 = this.p;
        if (c628840Oel2 != null) {
            if (c628840Oel2.w != 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5 == z2 && !z) {
                return;
            }
        }
        boolean z6 = this.r.getBoolean("useCamera2API");
        C628840Oel c628840Oel3 = this.p;
        if (c628840Oel3 != null) {
            if (this.y && !z6 && !z) {
                c628840Oel3.LJIL();
                return;
            } else {
                c628840Oel3.LJIJJLI();
                LJIIIIZZ();
                this.p = null;
            }
        }
        if (this.z == 0) {
            C2268641DkB.LIZ(this.i, new Runnable() { // from class: X.0Oev
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.z = C628480OeB.LIZJ(36197);
                }
            });
        }
        final Handler handler = this.i;
        final boolean z7 = !z2;
        final int i4 = this.z;
        final Bundle bundle = this.r;
        ?? r8 = new C628500OeD(this, handler, z7, this, i4, bundle) { // from class: X.0Oel
            {
                Context context = this.q;
                InterfaceC628800Oeh interfaceC628800Oeh = this.f;
            }
        };
        r8.v2 = this.C;
        int i5 = this.A;
        int i6 = this.B;
        int i7 = this.w;
        r8.Z = i5;
        r8.H0 = i6;
        r8.L0 = i7;
        r8.LJIIJJI();
        InterfaceC629110OfC interfaceC629110OfC = this.D;
        if (interfaceC629110OfC != null) {
            r8.C3 = interfaceC629110OfC;
            C1767280vyt c1767280vyt = r8.j;
            if (c1767280vyt != null) {
                c1767280vyt.LIZLLL = r8;
            }
        }
        this.p = r8;
        LJJIFFI();
        if (this.r.getBoolean("enableChooseBestCaptureResolution") && !this.r.getBoolean("disableUpdateVideoCapture")) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("adaptVideoCaptureResolution, mAdaptedWidth=");
            sb3.append(this.A);
            sb3.append(", mAdaptedHeight=");
            sb3.append(this.B);
            ALogger.i("LiveVideoHandlerImp", StringBuilderCache.release(sb3));
            this.j = this.A;
            this.k = this.B;
        }
        C628840Oel c628840Oel4 = this.p;
        int i8 = this.j;
        int i9 = this.k;
        int i10 = this.l;
        c628840Oel4.getClass();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("start(");
        sb4.append(i8);
        sb4.append(", ");
        sb4.append(i9);
        sb4.append(", ");
        sb4.append(i10);
        sb4.append(")");
        ALogger.i("CameraVideoCapturer", StringBuilderCache.release(sb4));
        c628840Oel4.a = i8;
        c628840Oel4.b = i9;
        c628840Oel4.LJIIJJI();
        c628840Oel4.L = Math.min(i8, i9);
        c628840Oel4.K = Math.max(i8, i9);
        if (c628840Oel4.a == c628840Oel4.L) {
            z3 = true;
        } else {
            z3 = false;
        }
        c628840Oel4.y2 = z3;
        c628840Oel4.c = i10;
        synchronized (c628840Oel4.E) {
            if (c628840Oel4.j != null) {
                TECameraSettings tECameraSettings = new TECameraSettings(c628840Oel4.h, c628840Oel4.H, c628840Oel4.K, c628840Oel4.L);
                c628840Oel4.p = tECameraSettings;
                int i11 = c628840Oel4.x1;
                if (i11 > 0 && i11 <= 30 && (i3 = c628840Oel4.c) > 0 && i3 <= 30 && i11 <= i3) {
                    tECameraSettings.c = new TEFrameRateRange(c628840Oel4.x1, c628840Oel4.c);
                } else {
                    int i12 = c628840Oel4.c;
                    if (i12 < 30) {
                        i2 = i12;
                    } else {
                        i2 = c628840Oel4.p.c.a;
                    }
                    tECameraSettings.c = new TEFrameRateRange(i2, i12);
                }
                if (c628840Oel4.y1 == 1) {
                    c628840Oel4.p.Q = 0;
                } else {
                    c628840Oel4.p.Q = 3;
                }
                TECameraSettings tECameraSettings2 = c628840Oel4.p;
                tECameraSettings2.R = c628840Oel4.V1;
                tECameraSettings2.d = c628840Oel4.w;
                int i13 = c628840Oel4.C1;
                if (i13 == -1) {
                    i13 = tECameraSettings2.I;
                }
                tECameraSettings2.I = i13;
                int i14 = c628840Oel4.H1;
                if (i14 == -1) {
                    i14 = tECameraSettings2.H;
                }
                tECameraSettings2.H = i14;
                tECameraSettings2.N = c628840Oel4.W;
                int i15 = c628840Oel4.I;
                tECameraSettings2.y = i15;
                tECameraSettings2.A = i15;
                tECameraSettings2.z = c628840Oel4.f1931J;
                tECameraSettings2.U = c628840Oel4.M;
                tECameraSettings2.T = c628840Oel4.f1932O;
                if (c628840Oel4.S == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                tECameraSettings2.f8348X = z4;
                tECameraSettings2.o = c628840Oel4.V;
                tECameraSettings2.u1 = c628840Oel4.P;
                tECameraSettings2.f8346J.putBoolean("enableFrontFacingVideoContinueFocus", c628840Oel4.L1);
                c628840Oel4.p.f8346J.putInt("useCameraFaceDetect", c628840Oel4.U);
                c628840Oel4.p.f8346J.putBoolean("enablePreviewTemplate", c628840Oel4.P1);
                TECameraSettings tECameraSettings3 = c628840Oel4.p;
                Boolean bool = Boolean.TRUE;
                try {
                    Field declaredField = TECameraSettings.class.getDeclaredField("mEnableMonitorRuntimeInfo");
                    declaredField.setAccessible(true);
                    declaredField.set(tECameraSettings3, bool);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.vid.liv13", "sefievaref1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                TECameraSettings tECameraSettings4 = c628840Oel4.p;
                try {
                    Field declaredField2 = TECameraSettings.class.getDeclaredField("mRuntimeInfoMonitorPeriod");
                    declaredField2.setAccessible(true);
                    declaredField2.set(tECameraSettings4, 5000);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.vid.liv13", "sefievaref1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                c628840Oel4.LJIIJ(false);
                if (c628840Oel4.p2) {
                    TECameraSettings tECameraSettings5 = c628840Oel4.p;
                    tECameraSettings5.C1 = true;
                    tECameraSettings5.H1 = true;
                    tECameraSettings5.f8350m = false;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("enableCameraFace:mFaceAEStrategy=");
                    sb5.append(c628840Oel4.U);
                    ALogger.i("CameraVideoCapturer", StringBuilderCache.release(sb5));
                }
                c628840Oel4.B = C629210OfM.LIZ();
                c628840Oel4.C = false;
                int iLIZ = C628550OeI.LIZ(c628840Oel4.j, c628840Oel4.p);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("TECameraCapture: ");
                sb6.append(c628840Oel4.j);
                sb6.append(" connect, CameraVideoCapturer: ");
                sb6.append(c628840Oel4);
                ALogger.i("CameraVideoCapturer", StringBuilderCache.release(sb6));
                if (iLIZ != 0) {
                    InterfaceC628850Oem interfaceC628850Oem = c628840Oel4.s;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("Capture connect failed(");
                    sb7.append(iLIZ);
                    sb7.append(")");
                    interfaceC628850Oem.onVideoCaptureError(iLIZ, new Exception(StringBuilderCache.release(sb7)));
                }
            } else {
                c628840Oel4.s.onVideoCaptureError(-204, new Exception("Capture already release"));
            }
        }
        C628630OeQ c628630OeQ = this.e;
        if (c628630OeQ == null || !c628630OeQ.LJI) {
            return;
        }
        if (this.E == null && this.p != null) {
            this.E = new C628810Oei(this.p, this.f);
        }
        C628810Oei c628810Oei = this.E;
        if (c628810Oei == null) {
            return;
        }
        ALogger.i("FpsDegradeHelper", "stop");
        Disposable disposable = c628810Oei.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = c628810Oei.LIZLLL;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        c628810Oei.LJ.clear();
        c628810Oei.LIZLLL = Observable.timer(3L, TimeUnit.SECONDS).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(c628810Oei, 379), 164), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(114), 164));
    }

    public void LJJII(int i, int i2, int i3) {
        this.j = i;
        this.k = i2;
        this.l = i3;
        synchronized (this.n) {
            if (this.f1937m == 1) {
                return;
            }
            this.f1937m = 1;
            LJJIIZ(this.h, null);
        }
    }

    public void LJJIII(int i, int i2, int i3) {
        this.j = i;
        this.k = i2;
        this.l = i3;
        synchronized (this.n) {
            if (this.f1937m == 1) {
                return;
            }
            this.f1937m = 1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startOnBackground: width ");
            sb.append(i);
            sb.append(", height ");
            sb.append(i2);
            sb.append(", fps ");
            sb.append(i3);
            ALogger.i("LiveVideoHandlerImp", StringBuilderCache.release(sb));
            LJIJI();
        }
    }

    public void LJIIIIZZ(int i, int i2, int i3) {
        this.w = i3;
        this.A = i;
        this.B = i2;
        C628840Oel c628840OelLJIILIIL = LJIILIIL();
        if (c628840OelLJIILIIL != null) {
            c628840OelLJIILIIL.Z = i;
            c628840OelLJIILIIL.H0 = i2;
            c628840OelLJIILIIL.L0 = i3;
            c628840OelLJIILIIL.LJIIJJI();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Adapted output format ");
        sb.append(this.A);
        sb.append("x");
        sb.append(this.B);
        sb.append("@");
        sb.append(i3);
        sb.append("fps");
        ALogger.i("LiveVideoHandlerImp", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC629010Of2
    public int setFocusAreas(int i, int i2, int i3, int i4) {
        C628840Oel c628840OelLJIILIIL = LJIILIIL();
        if (c628840OelLJIILIIL != null) {
            return c628840OelLJIILIIL.setFocusAreas(i, i2, i3, i4);
        }
        return -1;
    }

    @Override // X.InterfaceC628850Oem
    public void onVideoCaptureInfo(int i, int i2, int i3, String str) {
        InterfaceC628910Oes interfaceC628910Oes;
        if (i == 2) {
            this.j = i2;
            this.k = i3;
        }
        WeakReference<InterfaceC628910Oes> weakReference = this.d;
        if (weakReference != null && (interfaceC628910Oes = weakReference.get()) != null) {
            interfaceC628910Oes.onVideoCaptureInfo(i, i2, i3, str);
        }
    }

    public C628520OeF(int i, Handler handler, C628610OeO c628610OeO, C628630OeQ c628630OeQ, InterfaceC628800Oeh interfaceC628800Oeh) {
        boolean z;
        Context context = c628630OeQ.LIZIZ;
        this.a = 8;
        this.n = new Object();
        Bundle bundle = new Bundle();
        this.r = bundle;
        this.s = false;
        this.f1938t = false;
        this.u = 0;
        this.w = 0;
        this.x = new LinkedList();
        this.y = true;
        this.C = new C628860Oen();
        this.F = null;
        this.G = null;
        this.H = false;
        this.h = i;
        this.i = handler;
        this.H = false;
        this.d = new WeakReference<>(c628610OeO);
        this.e = c628630OeQ;
        this.f = interfaceC628800Oeh;
        this.f1937m = 0;
        this.q = context;
        this.u = this.h;
        C628620OeP c628620OeP = c628630OeQ.LIZ.LIZIZ;
        this.b = !c628620OeP.LJ;
        this.c = c628620OeP.LJI;
        C2268641DkB.LIZ(handler, new Runnable() { // from class: X.0Oeq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C628520OeF c628520OeF = this.a;
                new C626830ObW();
                c628520OeF.getClass();
                this.a.o = new C628490OeC();
            }
        });
        final Looper looper = handler.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0OeK
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                boolean z2;
                Object obj = message.obj;
                if (obj instanceof C629180OfJ) {
                    C628550OeI.LIZIZ().LIZLLL(0, ((C629180OfJ) obj).LIZ);
                }
                if (message.what == 10001) {
                    if (message.arg1 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.r.getClass();
                    if (!z2) {
                        this.r.LJIJ(4, false);
                        this.r.getClass();
                        C628520OeF c628520OeF = this.r;
                        System.nanoTime();
                        this.r.getClass();
                        c628520OeF.getClass();
                        C628520OeF c628520OeF2 = this.r;
                        Handler handler2 = c628520OeF2.i;
                        c628520OeF2.getClass();
                        handler2.post(null);
                    } else {
                        C628520OeF c628520OeF3 = this.r;
                        Handler handler3 = c628520OeF3.i;
                        c628520OeF3.getClass();
                        QmiHandler.removeCallbacks2(handler3, null);
                        C628520OeF c628520OeF4 = this.r;
                        int i2 = c628520OeF4.u;
                        if (i2 != 0) {
                            c628520OeF4.LJIJ(i2, false);
                        }
                    }
                }
                C628550OeI.LIZIZ().LIZJ(0);
            }
        };
        QmiHandler.setName2(transmitHandler, "LiveVideoCapture_<init>_mBGMHandler");
        this.g = (HandlerC628570OeK) transmitHandler;
        this.v = new RunnableC628790Oeg(this);
        CameraWatchDogConfig value = new SSettingKey<CameraWatchDogConfig>() { // from class: X.0OfO
            {
                new CameraWatchDogConfig();
                new CameraWatchDogConfig();
            }
        }.getValue();
        if (value.getEnable()) {
            LJIL();
            if (value.getDelaySeconds() > 0) {
                this.a = value.getDelaySeconds();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initWatchThread: ");
            sb.append(value.getDelaySeconds());
            ALogger.i("LiveVideoHandlerImp", StringBuilderCache.release(sb));
            final boolean enableDumpStacktrace = value.getEnableDumpStacktrace();
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("camera_watchdog");
            this.F = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            final Looper looper2 = this.F.getLooper();
            TransmitHandler transmitHandler2 = new TransmitHandler(looper2) { // from class: X.0OeW
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        LJI(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                public final void LJI(Message message) {
                    Handler handler2;
                    super.handleMessage(message);
                    try {
                        if (message.what == 1 && (handler2 = this.s.i) != null) {
                            Thread looperThread = ThreadMethodProxy.getLooperThread(handler2.getLooper());
                            this.s.LJJ(looperThread, enableDumpStacktrace);
                            if (ThreadMethodProxy.isAlive(looperThread)) {
                                looperThread.interrupt();
                                ALogger.i("LiveVideoHandlerImp", "watchdog thread run interrupt ");
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.vid.LiveVideoCapture$5", "com_bytedance_android_live_videocapture_LiveVideoCapture$5_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                        ALogger.w("LiveVideoHandlerImp", "handleMessage: ", th);
                    }
                }
            };
            QmiHandler.setName2(transmitHandler2, "LiveVideoCapture_initWatchThread_mWatchdogHandler");
            this.G = (HandlerC628690OeW) transmitHandler2;
        }
        this.y = c628630OeQ.LIZ.LIZIZ.LJIIIIZZ;
        c628630OeQ.LIZLLL();
        if ((c628630OeQ.LIZ.LIZIZ.LIZLLL & 4) != 0 && c628630OeQ.LIZIZ().LIZ) {
            z = true;
        } else {
            z = false;
        }
        bundle.putBoolean("useCamera2API", c628630OeQ.LIZLLL().LJII);
        bundle.putBoolean("adapt_cap_fps", c628630OeQ.LJI);
        bundle.putBoolean("enable_camera_face", c628630OeQ.LJFF);
        bundle.putInt("cameraType", c628630OeQ.LIZLLL().LJIIIIZZ);
        bundle.putBoolean("enableCameraStabilization", c628630OeQ.LIZLLL().LJIIIZ);
        bundle.putInt("camera_open_retry_cnt", c628630OeQ.LIZLLL().LJIIJ);
        bundle.putInt("camera_retry_start_preview_cnt", c628630OeQ.LIZLLL().LJIIJJI);
        bundle.putInt("destFps", c628630OeQ.LIZLLL().LJIIL ? c628630OeQ.LJFF() : 0);
        bundle.putBoolean("fixFpsRangeCompareBug", c628630OeQ.LIZLLL().LJIILIIL);
        bundle.putBoolean("enableWideFov", c628630OeQ.LIZLLL().LJIILJJIL);
        bundle.putBoolean("enableFallback", c628630OeQ.LIZLLL().LJIILL);
        bundle.putInt("cameraFaceAEStrategy", c628630OeQ.LIZLLL().LJIJJLI);
        bundle.putBoolean("enableWideAngle", c628630OeQ.LIZLLL().LJIL);
        bundle.putInt("cameraFrameFormat", c628630OeQ.LIZLLL().LJIJ);
        bundle.putBoolean("isForceCloseCamera", c628630OeQ.LIZLLL().LJIILLIIL);
        bundle.putInt("camera_log_level", c628630OeQ.LIZLLL().LJIJI);
        bundle.putBoolean("is_camera_open_close_sync", c628630OeQ.LIZLLL().LJIJJ);
        bundle.putString("textureMinFilter", c628630OeQ.LIZLLL().LJJ);
        bundle.putInt("videoCaptureMinFps", c628630OeQ.LIZLLL().LJFF);
        bundle.putInt("cameraFrameRateStrategy", c628630OeQ.LIZLLL().LJI);
        bundle.putBoolean("enableOpenCamera1Opt", c628630OeQ.LIZLLL().LJJI);
        bundle.putInt("requiredCameraLevel", c628630OeQ.LIZLLL().LJJIFFI);
        bundle.putInt("cameraMode", c628630OeQ.LIZLLL().LJJII);
        bundle.putBoolean("enableFrontFacingVideoContinueFocus", c628630OeQ.LIZLLL().LJJIII);
        bundle.putBoolean("enablePreviewTemplate", c628630OeQ.LIZLLL().LJJIIJ);
        bundle.putBoolean("enableCallBackStop", c628630OeQ.LIZLLL().LJJIIJZLJL);
        bundle.putBoolean("auto_cap_size", !c628630OeQ.LIZ.LIZIZ.LJ);
        bundle.putBoolean("enableChooseBestCaptureResolution", c628630OeQ.LIZ.LIZIZ.LJFF);
        bundle.putBoolean("need_oes_to_2d", c628630OeQ.LIZLLL().LJJIIZ);
        bundle.putBoolean("try_delive_frame_with_time", c628630OeQ.LIZLLL().LJJIIZI);
        bundle.putBoolean("using_self_define_timestamp", c628630OeQ.LIZLLL().LJJIJ);
        bundle.putBoolean("enableHDR", c628630OeQ.LIZIZ().LIZIZ);
        bundle.putBoolean("enableDenoise", c628630OeQ.LIZIZ().LIZJ);
        bundle.putBoolean("enableAfs", c628630OeQ.LIZIZ().LIZLLL);
        bundle.putBoolean("enableHdrV2", c628630OeQ.LIZIZ().LJ);
        bundle.putBoolean("enableAsyncProcess", c628630OeQ.LIZIZ().LJFF);
        bundle.putBoolean("enableDayScene", c628630OeQ.LIZIZ().LJI);
        bundle.putBoolean("enableNightScene", c628630OeQ.LIZIZ().LJII);
        bundle.putString("algParams", c628630OeQ.LIZIZ().LJIIIZ);
        bundle.putBoolean("isFirstFrame", c628630OeQ.LIZIZ().LJIIJ);
        bundle.putBoolean("enableAlgoConfig", c628630OeQ.LIZIZ().LJIIJJI);
        bundle.putInt("cvdetectFrames", c628630OeQ.LIZIZ().LJIIIIZZ);
        bundle.putBoolean("enableOneKeyProcess", z);
        bundle.putBoolean("is_use_hint", c628630OeQ.LIZLLL().LJIIZILJ);
    }
}
