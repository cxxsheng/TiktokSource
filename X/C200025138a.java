package X;

import Y.ARunnableS90S0300000_40;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.138a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C200025138a implements SensorEventListener {
    public Context a;
    public boolean b;
    public SensorManager d;
    public Sensor e;
    public Sensor f;
    public Sensor g;
    public boolean h;
    public int i;
    public InterfaceC1758340vkT k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4079m;
    public boolean n;
    public int c = -999;
    public int j = -999;
    public final List<Float> o = new ArrayList(CameraPositionSearchWaitTime.DEFAULT);
    public final List<Float> p = new ArrayList(CameraPositionSearchWaitTime.DEFAULT);
    public final List<Float> q = new ArrayList(CameraPositionSearchWaitTime.DEFAULT);
    public final List<Float> r = new ArrayList(CameraPositionSearchWaitTime.DEFAULT);
    public final List<Float> s = new ArrayList(CameraPositionSearchWaitTime.DEFAULT);

    /* renamed from: t, reason: collision with root package name */
    public final List<Float> f4080t = new ArrayList(CameraPositionSearchWaitTime.DEFAULT);
    public final List<Float> u = new ArrayList(CameraPositionSearchWaitTime.DEFAULT);
    public final List<Float> v = new ArrayList(CameraPositionSearchWaitTime.DEFAULT);
    public final List<Float> w = new ArrayList(CameraPositionSearchWaitTime.DEFAULT);
    public final C200029138e x = new C200029138e();
    public final Object y = new Object();
    public boolean z = false;
    public final RunnableC1758330vkS A = new RunnableC1758330vkS(this);

    public static boolean LIZIZ(SensorManager sensorManager, C200025138a c200025138a, Sensor sensor) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            return sensorManager.registerListener(c200025138a, sensor, 20000);
        }
        Object[] objArr = {c200025138a, sensor, 20000};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            return sensorManager.registerListener(c200025138a, sensor, 20000);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        extraInfo.setHashTokenValue(1599744214);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(c200025138a, sensor, 20000);
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    public final void LIZ() {
        if (LIZLLL() && LJ() && LJFF()) {
            C138Z c138z = C200035138k.LIZ;
            RunnableC1758330vkS runnableC1758330vkS = this.A;
            boolean z = this.z;
            TransmitHandler transmitHandler = c138z.LJIILIIL;
            if (transmitHandler != null && z) {
                transmitHandler.post(runnableC1758330vkS);
            } else {
                runnableC1758330vkS.run();
            }
        }
    }

    public final boolean LIZLLL() {
        if (((ArrayList) this.o).size() >= 100 && ((ArrayList) this.p).size() >= 100 && ((ArrayList) this.q).size() >= 100) {
            return true;
        }
        return false;
    }

    public final boolean LJ() {
        if (((ArrayList) this.r).size() >= 100 && ((ArrayList) this.s).size() >= 100 && ((ArrayList) this.f4080t).size() >= 100) {
            return true;
        }
        return false;
    }

    public final boolean LJFF() {
        if (((ArrayList) this.u).size() >= 100 && ((ArrayList) this.v).size() >= 100 && ((ArrayList) this.w).size() >= 100) {
            return true;
        }
        return false;
    }

    public final void LJIIIZ() {
        long jCurrentTimeMillis;
        if (C200039138o.LIZ) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        boolean z = this.h;
        SensorManager sensorManager = this.d;
        Sensor sensor = this.e;
        Sensor sensor2 = this.f;
        Sensor sensor3 = this.g;
        if (z && sensorManager != null && sensor != null && sensor2 != null && sensor3 != null) {
            sensorManager.unregisterListener(this, sensor);
            sensorManager.unregisterListener(this, sensor2);
            sensorManager.unregisterListener(this, sensor3);
            this.h = false;
        }
        if (C200039138o.LIZ) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HarSensorManager.unregister cost:");
            sb.append(jCurrentTimeMillis2);
            sb.append(" hasRegister:");
            sb.append(z);
            StringBuilderCache.release(sb);
        }
    }

    public final void LJIIIIZZ() {
        if (C200039138o.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HarSensorManager.unInit hasInit:");
            sb.append(this.b);
            sb.append(" lastInitErrCode:");
            sb.append(this.c);
            sb.append(" appContext:");
            sb.append(this.a);
            StringBuilderCache.release(sb);
        }
        if (this.b) {
            this.b = false;
            LJIIIZ();
            this.a = null;
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = null;
            this.c = -999;
            synchronized (this.y) {
                ((ArrayList) this.o).clear();
                ((ArrayList) this.p).clear();
                ((ArrayList) this.q).clear();
                ((ArrayList) this.r).clear();
                ((ArrayList) this.s).clear();
                ((ArrayList) this.f4080t).clear();
                ((ArrayList) this.u).clear();
                ((ArrayList) this.v).clear();
                ((ArrayList) this.w).clear();
            }
        }
    }

    public final void LJI() {
        long jCurrentTimeMillis;
        boolean z;
        if (C200039138o.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HarSensorManager.checkPredictInputData aSize:");
            sb.append(((ArrayList) this.o).size());
            sb.append(" gSize:");
            sb.append(((ArrayList) this.r).size());
            sb.append(" lSize:");
            sb.append(((ArrayList) this.u).size());
            StringBuilderCache.release(sb);
        }
        if (C200039138o.LIZ) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        float[] fArr = new float[900];
        synchronized (this.y) {
            if (LIZLLL() && LJ() && LJFF()) {
                int i = 0;
                do {
                    float fFloatValue = ((Float) ((ArrayList) this.o).get(i)).floatValue();
                    float fFloatValue2 = ((Float) ((ArrayList) this.p).get(i)).floatValue();
                    float fFloatValue3 = ((Float) ((ArrayList) this.q).get(i)).floatValue();
                    int i2 = i * 9;
                    fArr[i2] = fFloatValue;
                    fArr[i2 + 1] = fFloatValue2;
                    fArr[i2 + 2] = fFloatValue3;
                    fArr[i2 + 3] = ((Float) ((ArrayList) this.u).get(i)).floatValue();
                    fArr[i2 + 4] = ((Float) ((ArrayList) this.v).get(i)).floatValue();
                    fArr[i2 + 5] = ((Float) ((ArrayList) this.w).get(i)).floatValue();
                    fArr[i2 + 6] = ((Float) ((ArrayList) this.r).get(i)).floatValue();
                    fArr[i2 + 7] = ((Float) ((ArrayList) this.s).get(i)).floatValue();
                    fArr[i2 + 8] = ((Float) ((ArrayList) this.f4080t).get(i)).floatValue();
                    i++;
                } while (i < 100);
                this.x.LIZ(this.o, this.p, this.q, this.r, this.s, this.f4080t, this.u, this.v, this.w);
                ((ArrayList) this.o).clear();
                ((ArrayList) this.p).clear();
                ((ArrayList) this.q).clear();
                ((ArrayList) this.u).clear();
                ((ArrayList) this.v).clear();
                ((ArrayList) this.w).clear();
                ((ArrayList) this.r).clear();
                ((ArrayList) this.s).clear();
                ((ArrayList) this.f4080t).clear();
                if (C200039138o.LIZ) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("HarSensorManager.buildPredictInputData cost: ");
                    sb2.append(jCurrentTimeMillis2);
                    sb2.append(" inputs.size:");
                    sb2.append(900);
                    StringBuilderCache.release(sb2);
                }
                InterfaceC1758340vkT interfaceC1758340vkT = this.k;
                if (interfaceC1758340vkT != null) {
                    C200034138j c200034138j = (C200034138j) interfaceC1758340vkT;
                    if (C200039138o.LIZ) {
                        InterfaceC200033138i interfaceC200033138i = c200034138j.LIZ.LIZLLL;
                        if (interfaceC200033138i != null && interfaceC200033138i.isReady()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("HARService.onOnePredictSensorDataReady inputs.size:");
                        sb3.append(900);
                        sb3.append(" isEngineReady:");
                        sb3.append(z);
                        StringBuilderCache.release(sb3);
                    }
                    InterfaceC200033138i interfaceC200033138i2 = c200034138j.LIZ.LIZLLL;
                    if (interfaceC200033138i2 != null && interfaceC200033138i2.isReady()) {
                        TransmitHandler transmitHandler = c200034138j.LIZ.LJIILIIL;
                        if (transmitHandler != null) {
                            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
                            c200034138j.LIZ.LJIILIIL.post(new ARunnableS90S0300000_40(c200034138j, fArr, null, 6));
                            C138Z c138z = c200034138j.LIZ;
                            if (c138z.LIZ) {
                                c138z.LIZJ();
                            }
                        }
                    } else {
                        c200034138j.LIZ.LJIIIZ(false, -2, null, null, null);
                        c200034138j.LIZ.getClass();
                    }
                }
                if (this.l) {
                    this.l = false;
                    this.f4079m = true;
                }
            }
        }
    }

    public final void LJII(boolean z) {
        if (C200039138o.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HarSensorManager.onlyTrackDataOnceWithSensorKeepRegister only:");
            sb.append(z);
            StringBuilderCache.release(sb);
        }
        this.l = z;
        this.f4079m = false;
    }

    public final int LIZJ(Context context) {
        long jCurrentTimeMillis;
        if (C200039138o.LIZ) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        if (!this.b && context != null) {
            Context applicationContext = context.getApplicationContext();
            this.a = applicationContext;
            this.b = true;
            SensorManager sensorManager = (SensorManager) applicationContext.getSystemService("sensor");
            if (sensorManager != null) {
                this.e = C200030138f.LIZ(sensorManager, 1);
                this.f = C200030138f.LIZ(sensorManager, 4);
                this.g = C200030138f.LIZ(sensorManager, 10);
                this.d = sensorManager;
                if (C200039138o.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("HarSensorManager getDefaultSensor, accelerometer:");
                    sb.append(this.e);
                    sb.append(" gyroscope:");
                    sb.append(this.f);
                    sb.append(" linearAcceleration:");
                    sb.append(this.g);
                    StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("HarSensorManager useScreenStatus:");
                    sb2.append(false);
                    StringBuilderCache.release(sb2);
                }
            }
            if (this.e == null) {
                this.c = -1;
            } else if (this.f == null) {
                this.c = -2;
            } else if (this.g == null) {
                this.c = -3;
            } else {
                this.c = 0;
            }
            if (this.c != 0) {
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
            }
        }
        if (C200039138o.LIZ) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("HarSensorManager.init cost:");
            sb3.append(jCurrentTimeMillis2);
            sb3.append(" hasInit:");
            sb3.append(this.b);
            sb3.append(" lastInitErrCode:");
            sb3.append(this.c);
            sb3.append(" appContext:");
            sb3.append(this.a);
            StringBuilderCache.release(sb3);
        }
        return this.c;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (this.b && this.n && !this.f4079m) {
            Sensor sensor = sensorEvent.sensor;
            if (sensor.getType() == 1) {
                if (((ArrayList) this.o).size() < 200) {
                    ((ArrayList) this.o).add(Float.valueOf(sensorEvent.values[0]));
                    ((ArrayList) this.p).add(Float.valueOf(sensorEvent.values[1]));
                    ((ArrayList) this.q).add(Float.valueOf(sensorEvent.values[2]));
                    if (LIZLLL()) {
                        LIZ();
                        return;
                    }
                    return;
                }
                return;
            }
            if (sensor.getType() == 4) {
                if (((ArrayList) this.r).size() >= 200) {
                    return;
                }
                ((ArrayList) this.r).add(Float.valueOf(sensorEvent.values[0]));
                ((ArrayList) this.s).add(Float.valueOf(sensorEvent.values[1]));
                ((ArrayList) this.f4080t).add(Float.valueOf(sensorEvent.values[2]));
                if (!LJ()) {
                    return;
                }
                LIZ();
                return;
            }
            if (sensor.getType() != 10 || ((ArrayList) this.u).size() >= 200) {
                return;
            }
            ((ArrayList) this.u).add(Float.valueOf(sensorEvent.values[0]));
            ((ArrayList) this.v).add(Float.valueOf(sensorEvent.values[1]));
            ((ArrayList) this.w).add(Float.valueOf(sensorEvent.values[2]));
            if (!LJFF()) {
                return;
            }
            LIZ();
        }
    }
}
