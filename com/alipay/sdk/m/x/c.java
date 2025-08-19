package com.alipay.sdk.m.x;

import X.C0XNL;
import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.DeviceInfoProxy;
import defpackage.v2;

/* loaded from: classes21.dex */
public abstract class c extends FrameLayout {
    public Activity a;
    public final String b;

    public abstract void a(String str);

    public abstract boolean b();

    public abstract void c();

    public boolean com_alipay_sdk_m_x_c__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_alipay_sdk_m_x_c_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public boolean a() {
        return "v1".equals(this.b);
    }

    public static void a(WebView webView) {
        if (webView != null) {
            try {
                webView.resumeTimers();
            } catch (Throwable unused) {
            }
        }
    }

    public c(Activity activity, String str) {
        super(activity);
        this.a = activity;
        this.b = str;
    }

    public static boolean com_alipay_sdk_m_x_c_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(c cVar, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(cVar.com_alipay_sdk_m_x_c__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, cVar);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void a(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            CookieSyncManager.createInstance(this.a.getApplicationContext()).sync();
            DeviceInfoProxy.setCookie(CookieManager.getInstance(), str, str2, TokenCert.with("bpea-auto_create_com_alipay_sdk_m_x_c_a_android_webkit_CookieManager_setCookie"));
            CookieSyncManager.getInstance().sync();
        }
    }
}
