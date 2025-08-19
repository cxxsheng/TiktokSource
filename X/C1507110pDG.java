package X;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import io.reactivex.disposables.Disposable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pDG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507110pDG extends BaseStatefulMethod<JSONObject, JSONObject> implements SensorEventListener {
    public SensorManager a;
    public Disposable b;
    public boolean c;
    public final TokenCert d = TokenCert.Companion.with("bpea-live_observeShakeMobile_jsb_observe_shake_mobile");

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onDestroy() {
        Disposable disposable;
        super.onDestroy();
        SensorManager sensorManager = this.a;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        Disposable disposable2 = this.b;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.b) != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable;
        SensorManager sensorManager = this.a;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        Disposable disposable2 = this.b;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.b) != null) {
            disposable.dispose();
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) throws JSONException {
        Sensor sensor;
        float[] fArr;
        if (sensorEvent != null && (sensor = sensorEvent.sensor) != null && sensor.getType() == 1 && (fArr = sensorEvent.values) != null) {
            for (float f : fArr) {
                if (Math.abs(f) > 25.0f && !this.c) {
                    this.c = true;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", 1);
                    finishWithResult(jSONObject);
                    SensorManager sensorManager = this.a;
                    if (sensorManager != null) {
                        sensorManager.unregisterListener(this);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00db  */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(org.json.JSONObject r15, com.bytedance.ies.web.jsbridge2.CallContext r16) {
        /*
            r14 = this;
            r4 = r15
            org.json.JSONObject r4 = (org.json.JSONObject) r4
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "context"
            r9 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "time"
            r5 = 0
            long r0 = r4.optLong(r0, r5)
            java.lang.String r3 = "token"
            java.lang.String r2 = ""
            java.lang.String r3 = r4.optString(r3, r2)
            r4 = 0
            r7 = 1
            if (r3 == 0) goto L37
            boolean r2 = kotlin.text.StringsKt.isBlank(r3)
            if (r2 != 0) goto L37
            com.bytedance.bpea.cert.token.TokenCert$Companion r2 = com.bytedance.bpea.cert.token.TokenCert.Companion
            com.bytedance.bpea.cert.token.TokenCert r8 = r2.with(r3)
        L2f:
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 > 0) goto L3a
            r14.finishWithFailure()
            return
        L37:
            com.bytedance.bpea.cert.token.TokenCert r8 = r14.d
            goto L2f
        L3a:
            android.hardware.SensorManager r3 = r14.a
            r2 = 0
            if (r3 != 0) goto L4f
            android.content.Context r3 = r9.getContext()
            if (r3 == 0) goto L4b
            java.lang.String r2 = "sensor"
            java.lang.Object r2 = r3.getSystemService(r2)
        L4b:
            android.hardware.SensorManager r2 = (android.hardware.SensorManager) r2
            r14.a = r2
        L4f:
            r14.c = r4
            android.hardware.SensorManager r2 = r14.a
            if (r2 == 0) goto L58
            r2.unregisterListener(r14)
        L58:
            android.hardware.SensorManager r2 = r14.a
            if (r2 == 0) goto Lb4
            android.hardware.Sensor r5 = X.C453800Hk7.LIZ(r2, r7, r8)
            if (r5 == 0) goto Lb4
            android.hardware.SensorManager r10 = r14.a
            if (r10 == 0) goto Lb4
            r6 = 100700(0x1895c, float:1.41111E-40)
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r6, r10)
            r3 = 2
            if (r2 != 0) goto Ldb
            r2 = 3
            java.lang.Object[] r11 = new java.lang.Object[r2]
            r11[r4] = r14
            r11[r7] = r5
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r11[r3] = r2
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r6, r10, r11)
            if (r2 != 0) goto Ldb
            com.bytedance.helios.statichook.api.HeliosApiHook r6 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r6.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r13 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r2 = "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z"
            r13.<init>(r4, r2)
            r2 = 1715314968(0x663da118, float:2.2387473E23)
            r13.setHashTokenValue(r2)
            r13.psm = r4
            r7 = 100700(0x1895c, float:1.41111E-40)
            java.lang.String r8 = "android/hardware/SensorManager"
            java.lang.String r9 = "registerListener"
            java.lang.String r12 = "boolean"
            r4 = 2
            com.bytedance.helios.statichook.api.Result r3 = r6.preInvoke(r7, r8, r9, r10, r11, r12, r13)
            boolean r2 = r3.isIntercept()
            if (r2 == 0) goto Ld7
            java.lang.Object r2 = r3.getReturnValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            r2.booleanValue()
        Lb4:
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
            io.reactivex.Observable r1 = io.reactivex.Observable.timer(r0, r2)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r3 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS915S0100000_31 r2 = new kotlin.jvm.internal.ALambdaS915S0100000_31
            r0 = 43
            r2.<init>(r14, r0)
            Y.AConsumerS117S0100000_30 r1 = new Y.AConsumerS117S0100000_30
            r0 = 330(0x14a, float:4.62E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r1)
            r14.b = r0
            return
        Ld7:
            r10.registerListener(r14, r5, r4)
            goto Lb4
        Ldb:
            r10.registerListener(r14, r5, r3)
            goto Lb4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1507110pDG.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }
}
