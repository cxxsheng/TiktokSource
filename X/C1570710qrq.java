package X;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qrq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570710qrq extends AbstractC1506330pC0 {
    public final String a;
    public IBridgeMethod.Access b;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.b = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1570710qrq(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "getCurrentLocation";
        this.b = IBridgeMethod.Access.SECURE;
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            if (getContext() instanceof Activity) {
                SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
                if (!companion.isLocationPermissionsGranted()) {
                    companion.getINSTANCE().requestLocationPermissionWithCertification((Activity) getContext(), TokenCert.Companion.with("bpea-getCurrentLocation_jsb_bullet_request_permission"), new C0L2B() { // from class: X.0qro
                        @Override // X.C0L2B
                        public final void onPermissionDenied() {
                            try {
                                C1570710qrq c1570710qrq = this.LIZ;
                                InterfaceC537170KvI interfaceC537170KvI = iReturn;
                                c1570710qrq.getClass();
                                C1570710qrq.LIZIZ(interfaceC537170KvI, null, 0);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.com.GetLocationMethod$handle$1", "onPermissionDenied", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }

                        @Override // X.C0L2B
                        public final void onPermissionGranted() {
                            SimpleLocationHelper.Companion companion2 = SimpleLocationHelper.Companion;
                            SimpleLocationHelper instance = companion2.getINSTANCE();
                            TokenCert.Companion companion3 = TokenCert.Companion;
                            LocationResult locationFromCache = instance.getLocationFromCache(companion3.with("bpea-getCurrentLocation_jsb_bullet_has_permission_getCache"));
                            companion2.getINSTANCE().tryToLocate(companion3.with("bpea-getCurrentLocation_jsb_bullet_request_permission_tryLocation"), null);
                            try {
                                C1570710qrq c1570710qrq = this.LIZ;
                                InterfaceC537170KvI interfaceC537170KvI = iReturn;
                                c1570710qrq.getClass();
                                C1570710qrq.LIZIZ(interfaceC537170KvI, locationFromCache, 2);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.com.GetLocationMethod$handle$1", "onPermissionGranted", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    });
                    return;
                }
                SimpleLocationHelper instance = companion.getINSTANCE();
                TokenCert.Companion companion2 = TokenCert.Companion;
                LocationResult locationFromCache = instance.getLocationFromCache(companion2.with("bpea-getCurrentLocation_jsb_bullet_already_permission_getCache"));
                companion.getINSTANCE().tryToLocate(companion2.with("bpea-getCurrentLocation_jsb_bullet_else_has_permission_tryLocation"), null);
                LIZIZ(iReturn, locationFromCache, 0);
                return;
            }
            SimpleLocationHelper.Companion companion3 = SimpleLocationHelper.Companion;
            SimpleLocationHelper instance2 = companion3.getINSTANCE();
            TokenCert.Companion companion4 = TokenCert.Companion;
            LocationResult locationFromCache2 = instance2.getLocationFromCache(companion4.with("bpea-getCurrentLocation_jsb_bullet_context_is_null_getCache"));
            companion3.getINSTANCE().tryToLocate(companion4.with("bpea-getCurrentLocation_jsb_bullet_contextnull_special_tryLocation"), null);
            LIZIZ(iReturn, locationFromCache2, 0);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.com.get20", "h", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZIZ(InterfaceC537170KvI interfaceC537170KvI, LocationResult locationResult, int i) throws JSONException {
        if (locationResult == null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("latitude", 0);
            jSONObject.put("longitude", 0);
            LIZJ(interfaceC537170KvI, 0.0d, 0.0d, i, jSONObject);
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("latitude", locationResult.getLatitude());
        jSONObject2.put("longitude", locationResult.getLongitude());
        jSONObject2.put("province", locationResult.getProvince());
        jSONObject2.put("locality", locationResult.getCity());
        jSONObject2.put("sub_locality", locationResult.getDistrict());
        LIZJ(interfaceC537170KvI, locationResult.getLatitude(), locationResult.getLongitude(), 1, jSONObject2);
    }

    public static void LIZJ(InterfaceC537170KvI interfaceC537170KvI, double d, double d2, int i, JSONObject jSONObject) {
        interfaceC537170KvI.onRawSuccess(new JSONObject().put("data", jSONObject).put("latitude", d).put("longitude", d2).put("code", i));
    }
}
