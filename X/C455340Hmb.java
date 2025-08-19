package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.usergrowth.data.deviceinfo.HostCommonServices;
import org.json.JSONObject;

/* renamed from: X.0Hmb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455340Hmb implements InterfaceC455580Hmz, InterfaceC455540Hmv, InterfaceC455300HmX {
    public final HandlerC455290HmW a;
    public final InterfaceC445790HTi b;
    public long c;
    public C455430Hmk d;
    public boolean e;
    public JSONObject f;
    public boolean g;

    public C455340Hmb() {
        this(null);
    }

    public C455340Hmb(C454420Hl7 c454420Hl7) {
        HandlerC455290HmW handlerC455290HmW = new HandlerC455290HmW(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(handlerC455290HmW, "UGDeviceSdk_<init>_mHandler");
        this.a = handlerC455290HmW;
        this.b = c454420Hl7;
    }

    @Override // X.InterfaceC455540Hmv
    public final void LIZJ(final Application application) {
        if ((C455400Hmh.LIZ == null || C455400Hmh.LIZIZ == null) && application != null) {
            application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0Hmc
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    String string;
                    if (C455400Hmh.LIZ != null && C455400Hmh.LIZIZ != null) {
                        application.unregisterActivityLifecycleCallbacks(this);
                        return;
                    }
                    if (activity.getIntent() == null) {
                        return;
                    }
                    Rect sourceBounds = activity.getIntent().getSourceBounds();
                    if (C455400Hmh.LIZ == null) {
                        C455400Hmh.LIZ = sourceBounds;
                    }
                    if (activity.getReferrer() == null) {
                        string = "";
                    } else {
                        string = activity.getReferrer().toString();
                    }
                    if (C455400Hmh.LIZIZ != null) {
                        return;
                    }
                    C455400Hmh.LIZIZ = string;
                }
            });
        }
    }

    @Override // X.InterfaceC455300HmX
    public final void handleMsg(Message message) {
        if (message != null) {
            if (message.what == 1 && this.c > 0) {
                if (C455360Hmd.LIZ()) {
                    C455430Hmk c455430Hmk = this.d;
                    c455430Hmk.getClass();
                    HostCommonServices.LIZIZ(new RunnableC455440Hml(c455430Hmk));
                }
                this.a.sendEmptyMessageDelayed(1, this.c);
            }
            if (message.what == 2) {
                Object obj = message.obj;
                if (obj instanceof Runnable) {
                    HostCommonServices.LIZIZ((Runnable) obj);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Hmj] */
    @Override // X.InterfaceC455570Hmy
    public final void LIZ(Context context) {
        if (this.e && !this.g && C455360Hmd.LIZ()) {
            InterfaceC455380Hmf interfaceC455380Hmf = (InterfaceC455380Hmf) C455610Hn2.LIZ(InterfaceC455380Hmf.class);
            if (interfaceC455380Hmf == null || interfaceC455380Hmf.LJIIIIZZ()) {
                this.g = true;
            }
            HostCommonServices.LIZIZ(new RunnableC455330Hma(context, new C455280HmV(), this.b, this.f));
        }
        if (this.c > 0 && !QmiHandler.hasMessages2(this.a, 1)) {
            HandlerC455290HmW handlerC455290HmW = this.a;
            this.d = new C455430Hmk(context, handlerC455290HmW, new InterfaceC455490Hmq() { // from class: X.0Hmj
            });
            handlerC455290HmW.sendEmptyMessage(1);
        }
    }

    @Override // X.InterfaceC455550Hmw
    public final void LIZLLL(JSONObject jSONObject) {
        boolean z;
        boolean z2;
        boolean z3;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("device_info_config");
        if (jSONObjectOptJSONObject == null) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("sdk_key_UGDataSDK");
            if (jSONObjectOptJSONObject2 != null) {
                jSONObject = jSONObjectOptJSONObject2;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("device_info_sdk_config");
            if (jSONObjectOptJSONObject3 != null) {
                jSONObject = jSONObjectOptJSONObject3;
            }
            jSONObjectOptJSONObject = jSONObject.optJSONObject("device_info_config");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
        }
        this.f = jSONObjectOptJSONObject;
        boolean z4 = true;
        if (jSONObjectOptJSONObject.optInt("enable_device", 1) > 0) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.c = jSONObjectOptJSONObject.optLong("rgl_task_interval", 0L);
        if (jSONObjectOptJSONObject.optInt("forbid_upload_when_enter_background", 1) > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        C455360Hmd.LIZ = z2;
        if (jSONObjectOptJSONObject.optInt("forbid_teen_mode_collect_and_upload", 1) > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        C455360Hmd.LIZIZ = z3;
        if (jSONObjectOptJSONObject.optInt("forbid_basic_mode_collect_and_upload", 1) <= 0) {
            z4 = false;
        }
        C455360Hmd.LIZJ = z4;
        jSONObjectOptJSONObject.optInt("enable_upload_package_teen_mode", 0);
        jSONObjectOptJSONObject.optInt("enable_upload_package_basic_mode", 0);
    }
}
