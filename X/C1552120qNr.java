package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ugc.aweme.ad.download.api.JsDownloadListener;
import com.ss.android.ugc.aweme.bullet.bridge.jsdownload.adapter.JsAppDownloadManagerWrapper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qNr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1552120qNr extends BaseCommonJavaMethod implements JsDownloadListener {
    public JsAppDownloadManagerWrapper a;
    public final WeakReference<C1546420qEf> b;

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
        JsAppDownloadManagerWrapper jsAppDownloadManagerWrapper = this.a;
        if (jsAppDownloadManagerWrapper != null) {
            jsAppDownloadManagerWrapper.onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        WeakReference<Context> weakReference;
        if (this.a != null && (weakReference = this.mContextRef) != null && weakReference.get() != null) {
            this.a.onDestroy();
            this.a = null;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        WeakReference<Context> weakReference;
        if (this.a != null && (weakReference = this.mContextRef) != null && weakReference.get() != null) {
            this.a.LIZ(this.mContextRef.get());
        }
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final BaseCommonJavaMethod attach(WeakReference<Context> weakReference) {
        Object obj = (Context) weakReference.get();
        if (obj instanceof LifecycleOwner) {
            ((LifecycleOwner) obj).getLifecycle().addObserver(this);
        }
        super.attach(weakReference);
        return this;
    }

    @Override // com.ss.android.ugc.aweme.ad.download.api.JsDownloadListener
    public final void sendJsMsg(String str, JSONObject jSONObject) throws JSONException {
        IESJsBridge iESJsBridge = this.mJsBridge;
        if (iESJsBridge != null) {
            iESJsBridge.sendJsEvent(str, jSONObject);
        }
    }

    public C1552120qNr(IESJsBridge iESJsBridge, C1546420qEf c1546420qEf) {
        super(iESJsBridge);
        if (c1546420qEf != null) {
            this.b = new WeakReference<>(c1546420qEf);
        }
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
        JsAppDownloadManagerWrapper jsAppDownloadManagerWrapper;
        C1546420qEf c1546420qEf;
        WeakReference<Context> weakReference = this.mContextRef;
        if (weakReference != null && weakReference.get() != null) {
            if (this.a == null) {
                Context applicationContext = this.mContextRef.get();
                if (applicationContext == null) {
                    applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                }
                this.a = new JsAppDownloadManagerWrapper(applicationContext, this);
            }
            String strOptString = jSONObject.optString("func");
            if (TextUtils.equals("subscribe_app_ad", strOptString)) {
                this.a.subscribe(this.mContextRef.get(), jSONObject);
                return;
            }
            if (TextUtils.equals("unsubscribe_app_ad", strOptString)) {
                JsAppDownloadManagerWrapper jsAppDownloadManagerWrapper2 = this.a;
                if (jsAppDownloadManagerWrapper2 == null) {
                    return;
                }
                jsAppDownloadManagerWrapper2.unSubscribe(jSONObject);
                return;
            }
            if (TextUtils.equals("download_app_ad", strOptString)) {
                JsAppDownloadManagerWrapper jsAppDownloadManagerWrapper3 = this.a;
                if (jsAppDownloadManagerWrapper3 == null) {
                    return;
                }
                AdDownloadModel adDownloadModelDownload = jsAppDownloadManagerWrapper3.download(this.mContextRef.get(), jSONObject);
                try {
                    WeakReference<C1546420qEf> weakReference2 = this.b;
                    if (weakReference2 == null || (c1546420qEf = weakReference2.get()) == null || c1546420qEf.LIZ(C1552140qNt.class) == null) {
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("page_url", (Object) null);
                    if (adDownloadModelDownload != null) {
                        jSONObject2.put("url", adDownloadModelDownload.getDownloadUrl());
                        jSONObject2.put("package", adDownloadModelDownload.getPackageName());
                        jSONObject2.put(MiPushMessage.KEY_TITLE, adDownloadModelDownload.getName());
                    }
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("rd_apk_download_intercept_log", jSONObject2, "com.ss.android.ugc.aweme.fe.method.JsAppDownloadMethod", "com.ss.android.ugc.aweme.fe.method.JsAppDownloadMethod", "monitorAppDownload", "(Lcom/ss/android/downloadad/api/download/AdDownloadModel;)V", "0");
                    return;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.jsa", "moappdow", "org/json/JSONException", ProfileManager.VERSION);
                    ALog.e("JsAppDownloadMethod", e.toString());
                    return;
                }
            }
            if (TextUtils.equals("cancel_download_app_ad", strOptString)) {
                JsAppDownloadManagerWrapper jsAppDownloadManagerWrapper4 = this.a;
                if (jsAppDownloadManagerWrapper4 == null) {
                    return;
                }
                jsAppDownloadManagerWrapper4.cancelDownload(jSONObject);
                return;
            }
            if (TextUtils.equals("download_order", strOptString)) {
                JsAppDownloadManagerWrapper jsAppDownloadManagerWrapper5 = this.a;
                if (jsAppDownloadManagerWrapper5 == null) {
                    return;
                }
                jsAppDownloadManagerWrapper5.LJII(jSONObject, new C11UZ(iReturn) { // from class: X.0qNs
                    public final BaseCommonJavaMethod.IReturn LIZ;

                    @Override // X.C11UZ
                    public final void onFailed() {
                        BaseCommonJavaMethod.IReturn iReturn2 = this.LIZ;
                        if (iReturn2 != null) {
                            iReturn2.onFailed(0, "empty");
                        }
                    }

                    @Override // X.C11UZ
                    public final void onSuccess() {
                        BaseCommonJavaMethod.IReturn iReturn2 = this.LIZ;
                        if (iReturn2 != null) {
                            iReturn2.onSuccess(null);
                        }
                    }

                    {
                        this.LIZ = iReturn;
                    }

                    @Override // X.C11UZ
                    public final void onRawSuccess(JSONObject jSONObject3) {
                        BaseCommonJavaMethod.IReturn iReturn2 = this.LIZ;
                        if (iReturn2 != null) {
                            iReturn2.onRawSuccess(jSONObject3);
                        }
                    }
                });
                return;
            }
            if (TextUtils.equals("get_download_pause_task", strOptString)) {
                JsAppDownloadManagerWrapper jsAppDownloadManagerWrapper6 = this.a;
                if (jsAppDownloadManagerWrapper6 == null) {
                    return;
                }
                jsAppDownloadManagerWrapper6.LIZJ();
                return;
            }
            if (TextUtils.equals("get_downloading_task", strOptString)) {
                JsAppDownloadManagerWrapper jsAppDownloadManagerWrapper7 = this.a;
                if (jsAppDownloadManagerWrapper7 == null) {
                    return;
                }
                jsAppDownloadManagerWrapper7.LIZLLL();
                return;
            }
            if (TextUtils.equals("get_install_status", strOptString)) {
                JsAppDownloadManagerWrapper jsAppDownloadManagerWrapper8 = this.a;
                if (jsAppDownloadManagerWrapper8 == null) {
                    return;
                }
                jsAppDownloadManagerWrapper8.LIZIZ(jSONObject);
                return;
            }
            if (TextUtils.equals("ad_download_list", strOptString)) {
                JsAppDownloadManagerWrapper jsAppDownloadManagerWrapper9 = this.a;
                if (jsAppDownloadManagerWrapper9 == null) {
                    return;
                }
                jsAppDownloadManagerWrapper9.LJ(jSONObject, new C11UZ(iReturn) { // from class: X.0qNs
                    public final BaseCommonJavaMethod.IReturn LIZ;

                    @Override // X.C11UZ
                    public final void onFailed() {
                        BaseCommonJavaMethod.IReturn iReturn2 = this.LIZ;
                        if (iReturn2 != null) {
                            iReturn2.onFailed(0, "empty");
                        }
                    }

                    @Override // X.C11UZ
                    public final void onSuccess() {
                        BaseCommonJavaMethod.IReturn iReturn2 = this.LIZ;
                        if (iReturn2 != null) {
                            iReturn2.onSuccess(null);
                        }
                    }

                    {
                        this.LIZ = iReturn;
                    }

                    @Override // X.C11UZ
                    public final void onRawSuccess(JSONObject jSONObject3) {
                        BaseCommonJavaMethod.IReturn iReturn2 = this.LIZ;
                        if (iReturn2 != null) {
                            iReturn2.onRawSuccess(jSONObject3);
                        }
                    }
                });
                return;
            }
            if (!TextUtils.equals("download_management_list_app_ad", strOptString) || (jsAppDownloadManagerWrapper = this.a) == null) {
                return;
            }
            jsAppDownloadManagerWrapper.LJFF(jSONObject, new C11UZ(iReturn) { // from class: X.0qNs
                public final BaseCommonJavaMethod.IReturn LIZ;

                @Override // X.C11UZ
                public final void onFailed() {
                    BaseCommonJavaMethod.IReturn iReturn2 = this.LIZ;
                    if (iReturn2 != null) {
                        iReturn2.onFailed(0, "empty");
                    }
                }

                @Override // X.C11UZ
                public final void onSuccess() {
                    BaseCommonJavaMethod.IReturn iReturn2 = this.LIZ;
                    if (iReturn2 != null) {
                        iReturn2.onSuccess(null);
                    }
                }

                {
                    this.LIZ = iReturn;
                }

                @Override // X.C11UZ
                public final void onRawSuccess(JSONObject jSONObject3) {
                    BaseCommonJavaMethod.IReturn iReturn2 = this.LIZ;
                    if (iReturn2 != null) {
                        iReturn2.onRawSuccess(jSONObject3);
                    }
                }
            });
        }
    }
}
