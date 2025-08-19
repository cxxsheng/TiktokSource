package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.GameCenterServiceImpl;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Pb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19537211Pb extends BaseCommonJavaMethod implements C11N4 {
    public C11OZ a;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        C11OZ c11oz = this.a;
        if (c11oz != null) {
            c11oz.LIZ.LJ();
        }
    }

    public final C11OZ LJIIIIZZ() {
        if (this.a == null) {
            this.a = new C11OZ(getActContext(), this);
        }
        return this.a;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        if (this.a != null && this.mContextRef != null && getActContext() != null) {
            this.a.LIZLLL();
            this.a = null;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        if (this.a != null && this.mContextRef != null && getActContext() != null) {
            this.a.LJ(getActContext());
        }
    }

    public C19537211Pb(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final BaseCommonJavaMethod attach(WeakReference<Context> weakReference) {
        Object actContext = super.getActContext(weakReference);
        if (actContext instanceof LifecycleOwner) {
            ((LifecycleOwner) actContext).getLifecycle().addObserver(this);
        }
        super.attach(weakReference);
        return this;
    }

    @Override // X.C11N4
    public final void LJ(String str, JSONObject jSONObject) throws JSONException {
        if (this.mJsBridge != null) {
            if ("app_ad_event".equals(str)) {
                String strOptString = jSONObject.optString("status");
                if ("download_start".equals(strOptString) || "jump_install".equals(strOptString)) {
                    return;
                }
            }
            this.mJsBridge.sendJsEvent(str, jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
        Context actContext;
        JSONObject jSONObjectOptJSONObject;
        char c;
        if (this.mContextRef == null || (actContext = getActContext()) == null) {
            return;
        }
        String strOptString = jSONObject.optString("func");
        if (TextUtils.isEmpty(strOptString) || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
            return;
        }
        GameCenterServiceImpl.LJ(actContext);
        try {
            switch (strOptString.hashCode()) {
                case -1653963506:
                    if (strOptString.equals("gsdk.orderApp")) {
                        c = 4;
                        break;
                    } else {
                        return;
                    }
                case -1626853660:
                    if (strOptString.equals("gsdk.cancelDownloadApp")) {
                        c = 3;
                        break;
                    } else {
                        return;
                    }
                case -955707797:
                    if (strOptString.equals("gsdk.unsubscribeApp")) {
                        c = 1;
                        break;
                    } else {
                        return;
                    }
                case 610418046:
                    if (strOptString.equals("gsdk.downloadApp")) {
                        c = 2;
                        break;
                    } else {
                        return;
                    }
                case 962369554:
                    if (strOptString.equals("gsdk.subscribeApp")) {
                        c = 0;
                        break;
                    } else {
                        return;
                    }
                default:
                    return;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c != 2) {
                        if (c != 3) {
                            if (c == 4) {
                                if (LJIIIIZZ().LJFF(actContext, jSONObjectOptJSONObject)) {
                                    iReturn.onSuccess(null);
                                    return;
                                } else {
                                    iReturn.onFailed(-1, "some params are null");
                                    return;
                                }
                            }
                            return;
                        }
                        LJIIIIZZ().LIZ(actContext, jSONObjectOptJSONObject);
                        iReturn.onSuccess(null);
                        return;
                    }
                    LJIIIIZZ().LIZIZ(actContext, jSONObjectOptJSONObject);
                    iReturn.onSuccess(null);
                    return;
                }
                LJIIIIZZ().LJII(actContext, jSONObjectOptJSONObject);
                iReturn.onSuccess(null);
                return;
            }
            LJIIIIZZ().LJI(actContext, jSONObjectOptJSONObject, null, false);
            iReturn.onSuccess(null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.gam125", "h", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
