package X;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.log.IECHostLogService;
import com.bytedance.android.ec.hybrid.xelement.ecomimage.ecgyroscopeimageview.ECGyroscopeImageView;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wEh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777080wEh extends FrameLayout implements SensorEventListener {
    public final ECGyroscopeImageView a;
    public int b;
    public int c;
    public float d;
    public float e;
    public String f;
    public boolean g;
    public final float h;
    public final SensorManager i;
    public long j;
    public final double k;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        SensorManager sensorManager = this.i;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }

    public final int getImageFinialHeight() {
        int i = this.c;
        if (i != 0) {
            float f = this.e;
            if (f >= 1.0f) {
                return (int) (i * f);
            }
            if (this.e < 1.0f) {
                return i;
            }
            return -1;
        }
        return -1;
    }

    public final int getImageFinialWidth() {
        int i = this.b;
        if (i != 0) {
            float f = this.d;
            if (f >= 1.0f) {
                return (int) (i * f);
            }
            if (this.d < 1.0f) {
                return i;
            }
            return -1;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttachedToWindow() {
        /*
            r12 = this;
            super.onAttachedToWindow()
            android.hardware.SensorManager r8 = r12.i
            if (r8 == 0) goto L69
            com.bytedance.bpea.entry.api.device.info.SensorEntry$Companion r2 = com.bytedance.bpea.entry.api.device.info.SensorEntry.Companion
            com.bytedance.bpea.cert.token.TokenCert$Companion r1 = com.bytedance.bpea.cert.token.TokenCert.Companion
            java.lang.String r0 = "bpea-deviceinfo_ec_gyroscope_sensor"
            com.bytedance.bpea.cert.token.TokenCert r1 = r1.with(r0)
            r0 = 4
            android.hardware.Sensor r3 = r2.getDefaultSensor(r8, r0, r1)
            r4 = 100700(0x1895c, float:1.41111E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            r2 = 2
            if (r0 != 0) goto L6a
            r0 = 3
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r1 = 0
            r9[r1] = r12
            r0 = 1
            r9[r0] = r3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r9[r2] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto L6a
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z"
            r11.<init>(r1, r0)
            r0 = -136626642(0xfffffffff7db3e2e, float:-8.893548E33)
            r11.setHashTokenValue(r0)
            r11.psm = r1
            r5 = 100700(0x1895c, float:1.41111E-40)
            java.lang.String r6 = "android/hardware/SensorManager"
            java.lang.String r7 = "registerListener"
            java.lang.String r10 = "boolean"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L6a
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r0.booleanValue()
        L65:
            r0 = 0
            r12.j = r0
        L69:
            return
        L6a:
            r8.registerListener(r12, r3, r2)
            goto L65
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1777080wEh.onAttachedToWindow():void");
    }

    public final void setImageScaleX(float f) {
        this.d = f;
    }

    public final void setImageScaleY(float f) {
        this.e = f;
    }

    public final void setSrc(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f = url;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.hy.xe.eco56.ecgyroscopeimageview.ECGyroscopeImageViewWrapper", "com_bytedance_android_ec_hybrid_xelement_ecomimage_ecgyroscopeimageview_ECGyroscopeImageViewWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1777080wEh(Context context) throws JSONException {
        int i;
        SensorManager sensorManager;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = 1.0E-9f;
        this.k = 1.5707963267948966d;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout.inflate(context, R.layout.__res_0x7f0d0f33, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kgf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ECGyroscopeImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (this.i == null) {
            Object systemService = context.getSystemService("sensor");
            if (systemService instanceof SensorManager) {
                sensorManager = (SensorManager) systemService;
            } else {
                sensorManager = null;
            }
            this.i = sensorManager;
        }
        IECHostLogService iECHostLogService = ECBaseHostService.INSTANCE.getIECHostLogService();
        JSONObject jSONObject = new JSONObject();
        if (this.i == null) {
            i = 0;
        } else {
            i = 1;
        }
        jSONObject.put("is_static_image", i);
        iECHostLogService.logV3("show_panorama_card", jSONObject);
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        Sensor sensor;
        if (sensorEvent != null && (sensor = sensorEvent.sensor) != null && sensor.getType() == 4) {
            if (this.j != 0 && this.g) {
                ECGyroscopeImageView eCGyroscopeImageView = this.a;
                eCGyroscopeImageView.setAngleX((sensorEvent.values[0] * (sensorEvent.timestamp - r4) * this.h * 2.0f) + eCGyroscopeImageView.getAngleX());
                ECGyroscopeImageView eCGyroscopeImageView2 = this.a;
                eCGyroscopeImageView2.setAngleY((sensorEvent.values[1] * (sensorEvent.timestamp - this.j) * this.h * 2.0f) + eCGyroscopeImageView2.getAngleY());
                double angleX = this.a.getAngleX();
                double d = this.k;
                if (angleX > d) {
                    this.a.setAngleX(d);
                }
                double angleX2 = this.a.getAngleX();
                double d2 = this.k;
                double d3 = -1;
                if (angleX2 < d2 * d3) {
                    this.a.setAngleX(d2 * d3);
                }
                double angleY = this.a.getAngleY();
                double d4 = this.k;
                if (angleY > d4) {
                    this.a.setAngleY(d4);
                }
                double angleY2 = this.a.getAngleY();
                double d5 = this.k;
                if (angleY2 < d5 * d3) {
                    this.a.setAngleY(d5 * d3);
                }
                ECGyroscopeImageView eCGyroscopeImageView3 = this.a;
                double angleY3 = eCGyroscopeImageView3.getAngleY() / this.k;
                double angleX3 = this.a.getAngleX() / this.k;
                eCGyroscopeImageView3.a = angleY3;
                eCGyroscopeImageView3.b = angleX3;
                eCGyroscopeImageView3.invalidate();
            }
            this.j = sensorEvent.timestamp;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = View.MeasureSpec.getSize((i - getPaddingLeft()) - getPaddingRight());
        this.c = View.MeasureSpec.getSize((i2 - getPaddingTop()) - getPaddingBottom());
    }
}
