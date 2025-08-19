package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qrm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570670qrm implements IJavaMethod {
    public final WeakReference<Context> a;
    public final IESJsBridge b;
    public String c;

    public final Context LIZ() {
        WeakReference<Context> weakReference = this.a;
        if (weakReference != null) {
            for (Context baseContext = weakReference.get(); baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
                if ((baseContext instanceof Activity) || !(baseContext instanceof ContextWrapper)) {
                    return baseContext;
                }
            }
        }
        return null;
    }

    public C1570670qrm(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
        this.a = weakReference;
        this.b = iESJsBridge;
    }

    public static void LIZLLL(JSONObject jSONObject, LocationResult locationResult) throws JSONException {
        if (locationResult == null) {
            jSONObject.put("code", 0);
            jSONObject.put("latitude", 0.0d);
            jSONObject.put("longitude", 0.0d);
        } else {
            jSONObject.put("code", 1);
            jSONObject.put("latitude", locationResult.getLatitude());
            jSONObject.put("longitude", locationResult.getLongitude());
        }
    }

    public final void LIZIZ(JSONObject jSONObject, LocationResult locationResult) throws JSONException {
        if (locationResult == null) {
            jSONObject.put("code", 0);
            jSONObject.put("latitude", 0.0d);
            jSONObject.put("longitude", 0.0d);
        } else {
            jSONObject.put("code", 1);
            jSONObject.put("latitude", locationResult.getLatitude());
            jSONObject.put("longitude", locationResult.getLongitude());
        }
        IESJsBridge iESJsBridge = this.b;
        if (iESJsBridge != null) {
            iESJsBridge.invokeJsCallback(this.c, jSONObject);
        }
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, final JSONObject jSONObject) throws JSONException {
        if (jsMsg == null) {
            LIZLLL(jSONObject, null);
            return;
        }
        this.c = jsMsg.callback_id;
        if (LIZ() != null && (LIZ() instanceof Activity)) {
            if (!SimpleLocationHelper.isLocationPermissionsGranted()) {
                SimpleLocationHelper.Companion.getINSTANCE().requestLocationPermissionWithCertification((Activity) LIZ(), TokenCert.with("bpea-getCurrentLocation_crossplatform_depre_requestpermission"), new C0L2B() { // from class: X.0qrn
                    @Override // X.C0L2B
                    public final void onPermissionDenied() {
                        try {
                            this.LIZIZ.LIZIZ(new JSONObject(), null);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.GetCurrentLocationMethod$1", "onPermissionDenied", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }

                    @Override // X.C0L2B
                    public final void onPermissionGranted() throws JSONException {
                        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
                        companion.getINSTANCE().tryToLocate(TokenCert.with("bpea-getCurrentLocation_crossplatform_depre_getLocation"), null);
                        LocationResult locationFromCache = companion.getINSTANCE().getLocationFromCache(TokenCert.with("bpea-getCurrentLocation_crossplatform_depre_getLocation_cache"));
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            if (locationFromCache != null) {
                                this.LIZIZ.LIZIZ(jSONObject2, locationFromCache);
                                return;
                            }
                            jSONObject2.put("code", 2);
                            jSONObject2.put("latitude", 0);
                            jSONObject2.put("longitude", 0);
                            C1570670qrm c1570670qrm = this.LIZIZ;
                            IESJsBridge iESJsBridge = c1570670qrm.b;
                            if (iESJsBridge != null) {
                                iESJsBridge.invokeJsCallback(c1570670qrm.c, jSONObject);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.GetCurrentLocationMethod$1", "onPermissionGranted", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                return;
            } else {
                LIZLLL(jSONObject, SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(TokenCert.with("bpea-getCurrentLocation_crossplatform_depre_has_permission_location_cache")));
                return;
            }
        }
        LIZLLL(jSONObject, SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(TokenCert.with("bpea-getCurrentLocation_crossplatform_depre_context_null_cache")));
    }
}
