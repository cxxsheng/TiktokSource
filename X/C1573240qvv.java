package X;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qvv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1573240qvv {
    public final Fragment LIZ;
    public final boolean LIZIZ;
    public final Function0<Unit> LIZJ;
    public SensorManager LIZLLL;
    public boolean LJ;
    public int LJFF;
    public float LJI;
    public boolean LJII;
    public final C1573260qvx LJIIIIZZ;
    public boolean LJIIIZ;

    public final void LIZ() {
        Object systemService;
        Fragment fragment = this.LIZ;
        if (fragment == null || !this.LJ) {
            return;
        }
        if (this.LIZLLL == null) {
            FragmentActivity activity = fragment.getActivity();
            if (activity != null) {
                systemService = activity.getSystemService("sensor");
            } else {
                systemService = null;
            }
            this.LIZLLL = (SensorManager) systemService;
        }
        AdALogHelper.LIZIZ("AdEffectShaker", "disableShakeSensor");
        SensorManager sensorManager = this.LIZLLL;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this.LJIIIIZZ);
        }
        this.LJ = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r14 = this;
            boolean r0 = r14.LJIIIZ
            if (r0 != 0) goto L5
            return
        L5:
            androidx.fragment.app.Fragment r2 = r14.LIZ
            if (r2 != 0) goto La
            return
        La:
            boolean r0 = r14.LJ
            if (r0 == 0) goto Lf
            return
        Lf:
            android.hardware.SensorManager r1 = r14.LIZLLL
            r0 = 0
            if (r1 != 0) goto L24
            androidx.fragment.app.FragmentActivity r1 = r2.getActivity()
            if (r1 == 0) goto L20
            java.lang.String r0 = "sensor"
            java.lang.Object r0 = r1.getSystemService(r0)
        L20:
            android.hardware.SensorManager r0 = (android.hardware.SensorManager) r0
            r14.LIZLLL = r0
        L24:
            android.hardware.SensorManager r3 = r14.LIZLLL
            r4 = 1
            if (r3 == 0) goto L96
            com.bytedance.bpea.entry.api.device.info.SensorEntry$Companion r2 = com.bytedance.bpea.entry.api.device.info.SensorEntry.Companion
            com.bytedance.bpea.cert.token.TokenCert$Companion r1 = com.bytedance.bpea.cert.token.TokenCert.Companion
            java.lang.String r0 = "bpea-ad_effect_shaker"
            com.bytedance.bpea.cert.token.TokenCert r0 = r1.with(r0)
            android.hardware.Sensor r5 = r2.getDefaultSensor(r3, r4, r0)
            if (r5 == 0) goto L96
            java.lang.String r1 = "AdEffectShaker"
            java.lang.String r0 = "enableShakeSensor: real register sensor manager"
            com.ss.android.ugc.aweme.ad.base.log.AdALogHelper.LIZIZ(r1, r0)
            android.hardware.SensorManager r10 = r14.LIZLLL
            if (r10 == 0) goto L94
            X.0qvx r3 = r14.LJIIIIZZ
            r6 = 100700(0x1895c, float:1.41111E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r6, r10)
            r2 = 2
            if (r0 != 0) goto L97
            r0 = 3
            java.lang.Object[] r11 = new java.lang.Object[r0]
            r1 = 0
            r11[r1] = r3
            r11[r4] = r5
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r11[r2] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r6, r10, r11)
            if (r0 != 0) goto L97
            com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r6.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z"
            r13.<init>(r1, r0)
            r0 = 1413591920(0x5441b370, float:3.3277566E12)
            r13.setHashTokenValue(r0)
            r13.psm = r1
            r7 = 100700(0x1895c, float:1.41111E-40)
            java.lang.String r8 = "android/hardware/SensorManager"
            java.lang.String r9 = "registerListener"
            java.lang.String r12 = "boolean"
            com.bytedance.helios.statichook.api.Result r1 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L97
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r0.booleanValue()
        L94:
            r14.LJ = r4
        L96:
            return
        L97:
            r10.registerListener(r3, r5, r2)
            goto L94
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1573240qvv.LIZIZ():void");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0qvx] */
    public C1573240qvv(Fragment fragment, Function0 onShakeListener) {
        Intrinsics.checkNotNullParameter(onShakeListener, "onShakeListener");
        this.LIZ = fragment;
        this.LIZIZ = false;
        this.LIZJ = onShakeListener;
        this.LJIIIIZZ = new SensorEventListener() { // from class: X.0qvx
            @Override // android.hardware.SensorEventListener
            public final void onAccuracyChanged(Sensor sensor, int i) {
            }

            @Override // android.hardware.SensorEventListener
            public final void onSensorChanged(SensorEvent sensorEvent) {
                float f;
                float f2;
                float f3;
                float[] fArr;
                float[] fArr2;
                float[] fArr3;
                C1573240qvv c1573240qvv = this.a;
                if (c1573240qvv.LIZIZ && c1573240qvv.LJII) {
                    return;
                }
                if (sensorEvent != null && (fArr3 = sensorEvent.values) != null) {
                    f = fArr3[0];
                } else {
                    f = 0.0f;
                }
                if (sensorEvent != null && (fArr2 = sensorEvent.values) != null) {
                    f2 = fArr2[1];
                } else {
                    f2 = 0.0f;
                }
                if (sensorEvent != null && (fArr = sensorEvent.values) != null) {
                    f3 = fArr[2];
                } else {
                    f3 = 0.0f;
                }
                c1573240qvv.getClass();
                if (Math.sqrt(Math.pow(f, 2.0d) + Math.pow(f2, 2.0d) + Math.pow(f3, 2.0d)) >= 18.0d) {
                    C1573240qvv c1573240qvv2 = this.a;
                    if (c1573240qvv2.LJI * f <= 0.0f) {
                        c1573240qvv2.LJFF++;
                        c1573240qvv2.LJI = f;
                    }
                }
                if (this.a.LJFF >= 2) {
                    AdALogHelper.LIZIZ("AdEffectShaker", "onSensorChanged: this is a shake action");
                    C1573240qvv c1573240qvv3 = this.a;
                    c1573240qvv3.LJII = true;
                    c1573240qvv3.LIZJ.invoke();
                    C1573240qvv c1573240qvv4 = this.a;
                    c1573240qvv4.LJI = 0.0f;
                    c1573240qvv4.LJFF = 0;
                }
            }
        };
    }
}
