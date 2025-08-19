package X;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import com.ss.android.ugc.aweme.face2face.shake.ShakeDetectorExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1GUu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2337411GUu implements SensorEventListener, InterfaceC1142820fjh {
    public long a;
    public long b;
    public final C1GMI e;
    public SensorManager f;
    public Sensor g;
    public String h;
    public int c = 169;
    public final C2337431GUw d = new C2337431GUw();
    public long i = 10000000;
    public final AtomicBoolean j = new AtomicBoolean(false);

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // X.InterfaceC1142820fjh
    public final void stop() {
        C2246981CqL.LIZ("stop detector old");
        this.j.set(false);
        if (this.g != null) {
            ((Handler) ShakeDetectorExecutor.LIZ.getValue()).post(new Runnable() { // from class: X.1GUv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2337431GUw c2337431GUw = this.a.d;
                    while (true) {
                        C2337441GUx c2337441GUx = c2337431GUw.LIZIZ;
                        if (c2337441GUx != null) {
                            c2337431GUw.LIZIZ = c2337441GUx.LIZJ;
                            C2337451GUy c2337451GUy = c2337431GUw.LIZ;
                            c2337441GUx.LIZJ = c2337451GUy.LIZ;
                            c2337451GUy.LIZ = c2337441GUx;
                        } else {
                            c2337431GUw.LIZJ = null;
                            c2337431GUw.LIZLLL = 0;
                            c2337431GUw.LJ = 0;
                            return;
                        }
                    }
                }
            });
            this.f.unregisterListener(this, this.g);
            this.f = null;
            this.g = null;
        }
    }

    public C2337411GUu(C1GMF c1gmf) {
        this.e = c1gmf;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009f  */
    @Override // X.InterfaceC1142820fjh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(android.hardware.SensorManager r16) {
        /*
            r15 = this;
            java.lang.String r0 = "start detector old"
            X.C2246981CqL.LIZ(r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r15.j
            boolean r0 = r0.get()
            r4 = 1
            if (r0 == 0) goto Lf
            return r4
        Lf:
            java.util.concurrent.atomic.AtomicBoolean r0 = r15.j
            r0.set(r4)
            android.hardware.Sensor r0 = r15.g
            if (r0 == 0) goto L19
            return r4
        L19:
            r6 = 0
            r11 = r16
            if (r11 != 0) goto L1f
            return r6
        L1f:
            com.bytedance.bpea.entry.api.device.info.SensorEntry$Companion r1 = com.bytedance.bpea.entry.api.device.info.SensorEntry.Companion
            java.lang.String r0 = r15.h
            com.bytedance.bpea.cert.token.TokenCert r0 = com.bytedance.bpea.cert.token.TokenCert.with(r0)
            android.hardware.Sensor r5 = r1.getDefaultSensor(r11, r4, r0)
            r15.g = r5
            if (r5 == 0) goto L99
            r15.f = r11
            r0 = 0
            r15.a = r0
            r15.b = r0
            long r0 = r15.i
            r7 = 10000000(0x989680, double:4.9406565E-317)
            int r2 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r2 >= 0) goto La3
            r3 = 0
        L41:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.face2face.shake.ShakeDetectorExecutor.LIZ
            java.lang.Object r2 = r0.getValue()
            android.os.Handler r2 = (android.os.Handler) r2
            r7 = 100700(0x1895c, float:1.41111E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r7, r11)
            if (r0 != 0) goto L9f
            r0 = 4
            java.lang.Object[] r12 = new java.lang.Object[r0]
            r12[r6] = r15
            r12[r4] = r5
            r1 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r12[r1] = r0
            r0 = 3
            r12[r0] = r2
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r7, r11, r12)
            if (r0 != 0) goto L9f
            com.bytedance.helios.statichook.api.HeliosApiHook r7 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r7.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r14 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;ILandroid/os/Handler;)Z"
            r14.<init>(r6, r0)
            r0 = -1365538339(0xffffffffae9b89dd, float:-7.0730734E-11)
            r14.setHashTokenValue(r0)
            r14.psm = r6
            r8 = 100700(0x1895c, float:1.41111E-40)
            java.lang.String r9 = "android/hardware/SensorManager"
            java.lang.String r10 = "registerListener"
            java.lang.String r13 = "boolean"
            com.bytedance.helios.statichook.api.Result r1 = r7.preInvoke(r8, r9, r10, r11, r12, r13, r14)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L9f
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r0.booleanValue()
        L99:
            android.hardware.Sensor r0 = r15.g
            if (r0 != 0) goto L9e
            r4 = 0
        L9e:
            return r4
        L9f:
            r11.registerListener(r15, r5, r3, r2)
            goto L99
        La3:
            r3 = 1
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2337411GUu.LIZ(android.hardware.SensorManager):boolean");
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        boolean z;
        int i;
        C2337441GUx c2337441GUx;
        C2337441GUx c2337441GUx2;
        long j = sensorEvent.timestamp;
        if (j - this.a < this.i) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.b < 1500 || !this.j.get()) {
            return;
        }
        this.a = j;
        if (this.e != null) {
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            if ((f * f) + (f2 * f2) + (f3 * f3) > this.c) {
                z = true;
            } else {
                z = false;
            }
            C2337431GUw c2337431GUw = this.d;
            long j2 = j - c2337431GUw.LJFF;
            while (true) {
                i = c2337431GUw.LIZLLL;
                if (i < 4 || (c2337441GUx2 = c2337431GUw.LIZIZ) == null || j2 - c2337441GUx2.LIZ <= 0) {
                    break;
                }
                if (c2337441GUx2.LIZIZ) {
                    c2337431GUw.LJ--;
                }
                c2337431GUw.LIZLLL = i - 1;
                C2337441GUx c2337441GUx3 = c2337441GUx2.LIZJ;
                c2337431GUw.LIZIZ = c2337441GUx3;
                if (c2337441GUx3 == null) {
                    c2337431GUw.LIZJ = null;
                }
                C2337451GUy c2337451GUy = c2337431GUw.LIZ;
                c2337441GUx2.LIZJ = c2337451GUy.LIZ;
                c2337451GUy.LIZ = c2337441GUx2;
            }
            C2337451GUy c2337451GUy2 = c2337431GUw.LIZ;
            C2337441GUx c2337441GUx4 = c2337451GUy2.LIZ;
            if (c2337441GUx4 == null) {
                c2337441GUx4 = new C2337441GUx();
            } else {
                c2337451GUy2.LIZ = c2337441GUx4.LIZJ;
            }
            c2337441GUx4.LIZ = j;
            c2337441GUx4.LIZIZ = z;
            c2337441GUx4.LIZJ = null;
            C2337441GUx c2337441GUx5 = c2337431GUw.LIZJ;
            if (c2337441GUx5 != null) {
                c2337441GUx5.LIZJ = c2337441GUx4;
            }
            c2337431GUw.LIZJ = c2337441GUx4;
            if (c2337431GUw.LIZIZ == null) {
                c2337431GUw.LIZIZ = c2337441GUx4;
            }
            c2337431GUw.LIZLLL = i + 1;
            if (z) {
                c2337431GUw.LJ++;
            }
            C2337431GUw c2337431GUw2 = this.d;
            C2337441GUx c2337441GUx6 = c2337431GUw2.LIZJ;
            if (c2337441GUx6 != null && (c2337441GUx = c2337431GUw2.LIZIZ) != null && c2337441GUx6.LIZ - c2337441GUx.LIZ >= c2337431GUw2.LJI) {
                int i2 = c2337431GUw2.LJ;
                int i3 = c2337431GUw2.LIZLLL;
                if (i2 < (i3 >> 1) + (i3 >> 2)) {
                    return;
                }
                while (true) {
                    C2337441GUx c2337441GUx7 = c2337431GUw2.LIZIZ;
                    if (c2337441GUx7 != null) {
                        c2337431GUw2.LIZIZ = c2337441GUx7.LIZJ;
                        C2337451GUy c2337451GUy3 = c2337431GUw2.LIZ;
                        c2337441GUx7.LIZJ = c2337451GUy3.LIZ;
                        c2337451GUy3.LIZ = c2337441GUx7;
                    } else {
                        c2337431GUw2.LIZJ = null;
                        c2337431GUw2.LIZLLL = 0;
                        c2337431GUw2.LJ = 0;
                        this.b = jCurrentTimeMillis;
                        ShakeDetectorExecutor.LIZIZ.post(new Runnable() { // from class: X.1GMJ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.e.hearShake();
                            }
                        });
                        return;
                    }
                }
            }
        }
    }
}
