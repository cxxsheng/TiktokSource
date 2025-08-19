package X;

import Y.AConsumerS136S0100000_49;
import Y.AConsumerS175S0000000_5;
import Y.AConsumerS93S0100000_5;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.IMultiCommonService;
import com.bytedance.android.live.liveinteract.api.data.GalileoResponse;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApis;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.operators.flowable.FlowableCreate;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E2c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2278991E2c implements SensorEventListener, ByteXGenericLifecycleObserver {
    public static final TokenCert o = TokenCert.with("bpea-shakeutils_getdefaultsensor");
    public SensorManager a;
    public InterfaceC287240B7n b;
    public boolean c;
    public long e;
    public long f;
    public int g;
    public final int h;
    public float j;
    public float k;
    public float l;
    public int d = 1024;
    public int i = 55;

    /* renamed from: m, reason: collision with root package name */
    public final C0CAN f4763m = C1946107d2.LIZ.getValue();
    public Disposable n = null;

    public static void LIZ(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            sensorManager.registerListener(sensorEventListener, sensor, 2);
            return;
        }
        Object[] objArr = {sensorEventListener, sensor, 2};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            sensorManager.registerListener(sensorEventListener, sensor, 2);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        extraInfo.setHashTokenValue(155770362);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
        } else {
            sensorManager.registerListener(sensorEventListener, sensor, 2);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final void LIZIZ() {
        this.c = true;
        if (!this.f4763m.LIZ()) {
            this.a.unregisterListener(this);
            return;
        }
        Disposable disposable = this.n;
        if (disposable == null) {
            return;
        }
        disposable.dispose();
    }

    public final void LIZJ() {
        this.c = false;
        if (!this.f4763m.LIZ()) {
            try {
                SensorManager sensorManager = this.a;
                LIZ(sensorManager, this, C453800Hk7.LIZIZ(sensorManager, o));
                return;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.mat3.ut.sha127", "regsen1lis", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                ALogger.e("ShakeUtils", e);
                return;
            }
        }
        TokenCert tokenCert = C1793120weZ.LIZ;
        final SensorManager sensorManager2 = this.a;
        Intrinsics.checkNotNullParameter(sensorManager2, "sensorManager");
        FlowableCreate flowableCreateLJI = Flowable.LJI(new InterfaceC544290LGe() { // from class: X.0weW
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:13:0x008f  */
            /* JADX WARN: Type inference failed for: r3v1, types: [X.0weX, android.hardware.SensorEventListener] */
            @Override // X.InterfaceC544290LGe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(final io.reactivex.FlowableEmitter<android.hardware.SensorEvent> r19) {
                /*
                    r18 = this;
                    java.lang.String r0 = "emitter"
                    r5 = r19
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    r7 = r18
                    android.hardware.SensorManager r1 = r1     // Catch: com.bytedance.bpea.basics.BPEAException -> L93
                    com.bytedance.bpea.cert.token.TokenCert r0 = X.C1793120weZ.LIZ     // Catch: com.bytedance.bpea.basics.BPEAException -> L93
                    android.hardware.Sensor r8 = X.C453800Hk7.LIZIZ(r1, r0)     // Catch: com.bytedance.bpea.basics.BPEAException -> L93
                    com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2 r6 = new com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2
                    java.lang.String r0 = "SensorThread"
                    r6.<init>(r0)
                    com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.start(r6)
                    com.ss.android.ugc.bytex.async.stack.TransmitHandler r4 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
                    android.os.Looper r0 = r6.getLooper()
                    r4.<init>(r0)
                    java.lang.String r0 = "MultiLinkSensorFlowable$observeAccelerometer$1_subscribe_e"
                    com.bytedance.qmi.handler.base.QmiHandler.setName2(r4, r0)
                    X.0weX r3 = new X.0weX
                    r3.<init>()
                    android.hardware.SensorManager r14 = r1
                    r1 = 100700(0x1895c, float:1.41111E-40)
                    boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r14)
                    r2 = 2
                    if (r0 != 0) goto L8f
                    r0 = 4
                    java.lang.Object[] r15 = new java.lang.Object[r0]
                    r9 = 0
                    r15[r9] = r3
                    r0 = 1
                    r15[r0] = r8
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                    r15[r2] = r0
                    r0 = 3
                    r15[r0] = r4
                    boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r14, r15)
                    if (r0 != 0) goto L8f
                    com.bytedance.helios.statichook.api.HeliosApiHook r10 = new com.bytedance.helios.statichook.api.HeliosApiHook
                    r10.<init>()
                    com.bytedance.helios.statichook.api.ExtraInfo r1 = new com.bytedance.helios.statichook.api.ExtraInfo
                    java.lang.String r0 = "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;ILandroid/os/Handler;)Z"
                    r1.<init>(r9, r0)
                    r0 = -1623878855(0xffffffff9f359339, float:-3.845002E-20)
                    r1.setHashTokenValue(r0)
                    r1.psm = r9
                    r11 = 100700(0x1895c, float:1.41111E-40)
                    java.lang.String r12 = "android/hardware/SensorManager"
                    java.lang.String r13 = "registerListener"
                    java.lang.String r16 = "boolean"
                    r17 = r1
                    com.bytedance.helios.statichook.api.Result r1 = r10.preInvoke(r11, r12, r13, r14, r15, r16, r17)
                    boolean r0 = r1.isIntercept()
                    if (r0 == 0) goto L8f
                    java.lang.Object r0 = r1.getReturnValue()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    r0.booleanValue()
                L84:
                    X.0weY r1 = new X.0weY
                    android.hardware.SensorManager r0 = r1
                    r1.<init>()
                    r5.setCancellable(r1)
                    return
                L8f:
                    r14.registerListener(r3, r8, r2, r4)
                    goto L84
                L93:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.a.l.liv1.voi1.mat3.ut.MultiLinkSensorFlowable$observeAccelerometer$1"
                    java.lang.String r2 = "sub1"
                    java.lang.String r1 = "com/bytedance/bpea/basics/BPEAException"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.String r1 = "SensorRx"
                    java.lang.String r0 = "Error getting sensor"
                    com.bytedance.android.live.core.log.ALogger.e(r1, r0, r4)
                    r5.onError(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1793090weW.LIZ(io.reactivex.FlowableEmitter):void");
            }
        }, BackpressureStrategy.LATEST);
        Intrinsics.checkNotNullExpressionValue(flowableCreateLJI, "create(...)");
        this.n = flowableCreateLJI.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49(this, 0), new AConsumerS175S0000000_5(0));
    }

    public final void LIZLLL(Map<String, Double> map) {
        this.g = map.get("speed_shake_millisecond").intValue();
        this.d = map.get("min_shake_interval").intValue();
        this.i = map.get("shake_interval_millisecond").intValue();
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr;
        if (!this.c && sensorEvent != null && (fArr = sensorEvent.values) != null && fArr.length >= 3) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - this.f;
            if (j < this.i) {
                return;
            }
            this.f = jCurrentTimeMillis;
            float[] fArr2 = sensorEvent.values;
            float f = fArr2[0];
            float f2 = fArr2[1];
            float f3 = fArr2[2];
            float f4 = f - this.j;
            float f5 = f2 - this.k;
            float f6 = f3 - this.l;
            this.j = f;
            this.k = f2;
            this.l = f3;
            double dSqrt = (Math.sqrt(((f4 * f4) + (f5 * f5)) + (f6 * f6)) * 1000.0d) / j;
            if (C0C7H.LJIIJ().LJIIL()) {
                if (dSqrt < this.h) {
                    return;
                }
            } else if (dSqrt < this.g) {
                return;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (jCurrentTimeMillis2 - this.e >= this.d) {
                this.e = jCurrentTimeMillis2;
                InterfaceC287240B7n interfaceC287240B7n = this.b;
                if (interfaceC287240B7n != null && !this.c) {
                    interfaceC287240B7n.onShake();
                }
            }
        }
    }

    public C2278991E2c(Context context, int i) {
        this.g = 400;
        this.h = 400;
        if (context instanceof FragmentActivity) {
            ((ComponentActivity) context).getLifecycle().addObserver(this);
        }
        this.a = (SensorManager) context.getSystemService("sensor");
        this.g = i;
        if (((IMultiCommonService) ServiceManager.getService(IMultiCommonService.class)).useGalileoData()) {
            Map<String, Double> mapLIZ = C0C07.LLILLIZIL.LIZ();
            LIZLLL(mapLIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initGalileoConfig galileoData: ");
            sb.append(mapLIZ);
            ALogger.d("ShakeUtils", StringBuilderCache.release(sb));
        }
        this.h = C668970Q5s.LJJJLIIL().getMinShakeSpeedOnLine();
        if (this.g < 200) {
            this.g = CameraPositionSearchWaitTime.DEFAULT;
        }
        if (((IMultiCommonService) ServiceManager.getService(IMultiCommonService.class)).useGalileoData()) {
            FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
            long jCurrentTimeMillis = System.currentTimeMillis() - C0C07.LLJJJJ.LIZ().longValue();
            if (fragmentActivity != null && jCurrentTimeMillis >= 86400000) {
                Observable<C12M5<GalileoResponse>> observableGalileoParamsRequest = ((LinkApis) LiveClient.get().getService(LinkApis.class)).galileoParamsRequest();
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                ((InterfaceC918970Zue) observableGalileoParamsRequest.compose(new C945080aal()).as(C1634230sWI.LJ(fragmentActivity))).LIZJ(new AConsumerS93S0100000_5(this, 0), new AConsumerS175S0000000_5(1));
            }
        }
    }
}
