package X;

import Y.ACListenerS539S0100000_10;
import Y.ACListenerS562S0100000_42;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import androidx.core.app.ActivityCompat;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15Mk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20549515Mk implements InterfaceC1489010ok4, LocationCallback, ActivityResultListener {
    public InterfaceC1489130okG a;
    public Context b;
    public boolean c;
    public boolean d;
    public int e;

    public final void LIZJ() {
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        if (companion.isLocationEnabled()) {
            if (this.d) {
                companion.getINSTANCE().tryToLocate(TokenCert.Companion.with("bpea-getCurrentGCJLocation_silent_forcelocate_true_nocache"), this);
                return;
            } else {
                LJ(TokenCert.Companion.with("bpea-getCurrentGCJLocation_jsb_getLocationFromCache"));
                return;
            }
        }
        LIZLLL(null, 0);
    }

    public final void LIZIZ() {
        Context context = this.b;
        if (context instanceof Activity) {
            SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
            int i = 1;
            if (!companion.isLocationPermissionsGranted()) {
                this.e = 1;
                companion.getINSTANCE().requestLocationPermissionWithCertification((Activity) context, TokenCert.Companion.with("bpea-getCurrentGCJLocation_request_permission"), new C0L2B() { // from class: X.15MS
                    @Override // X.C0L2B
                    public final void onPermissionGranted() {
                        C20549515Mk c20549515Mk = this.LIZ;
                        if (c20549515Mk.d) {
                            SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(TokenCert.Companion.with("bpea-getCurrentGCJLocation_jsb_tryLocate_immediately"), c20549515Mk);
                        } else {
                            c20549515Mk.LJ(TokenCert.Companion.with("bpea-getCurrentGCJLocation_jsb_getLocationFromCache_onResponseCache"));
                        }
                    }

                    @Override // X.C0L2B
                    public final void onPermissionDenied() {
                        Activity activity;
                        C20549515Mk c20549515Mk = this.LIZ;
                        Object obj = c20549515Mk.b;
                        if ((obj instanceof Activity) && (activity = (Activity) obj) != null) {
                            String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
                            if (ActivityCompat.shouldShowRequestPermissionRationale(activity, strArr[0]) && ActivityCompat.shouldShowRequestPermissionRationale(activity, strArr[1])) {
                                c20549515Mk.LIZLLL(null, 0);
                                return;
                            }
                            if (obj instanceof IActivityResult) {
                                ((IActivityResult) obj).setActivityResultListener(c20549515Mk);
                            } else if (obj instanceof C14RO) {
                                Object baseContext = ((ContextWrapper) obj).getBaseContext();
                                if (baseContext instanceof IActivityResult) {
                                    ((IActivityResult) baseContext).setActivityResultListener(c20549515Mk);
                                }
                            }
                            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(new AlertDialog.Builder(activity, R.style.Theme_AppCompat_Light_Dialog).setMessage(R.string.__res_0x7f11545f).setPositiveButton(R.string.__res_0x7f1169cf, new ACListenerS539S0100000_10(activity, 6)).setNegativeButton(R.string.__res_0x7f1169ce, new ACListenerS562S0100000_42(c20549515Mk, 22)));
                        }
                    }
                });
                return;
            } else {
                if (this.d) {
                    companion.getINSTANCE().tryToLocate(TokenCert.Companion.with("bpea-getCurrentGCJLocation_jsb_handleAlreadyGranted_forceLocate"), this);
                    return;
                }
                LocationResult locationFromCache = companion.getINSTANCE().getLocationFromCache(TokenCert.Companion.with("bpea-getCurrentGCJLocation_jsb_handleAlreadyGranted_getCache"));
                if (locationFromCache == null || !locationFromCache.isValid()) {
                    i = 0;
                }
                LIZLLL(locationFromCache, i);
                return;
            }
        }
        LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.location.LocationCallback
    public final void onLocationError(LocationException locationException) {
        Intrinsics.checkNotNullParameter(locationException, "locationException");
        LIZLLL(null, 0);
    }

    @Override // com.ss.android.ugc.aweme.location.LocationCallback
    public final void onLocationSuccess(LocationResult locationResult) {
        int i = 0;
        if (locationResult != null && locationResult.isValid()) {
            i = 1;
        }
        LIZLLL(locationResult, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.bytedance.bpea.cert.token.TokenCert r4) {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.location.SimpleLocationHelper$Companion r0 = com.ss.android.ugc.aweme.location.SimpleLocationHelper.Companion
            com.ss.android.ugc.aweme.location.SimpleLocationHelper r0 = r0.getINSTANCE()
            com.ss.android.ugc.aweme.location.LocationResult r2 = r0.getLocationFromCache(r4)
            if (r2 == 0) goto L17
            boolean r1 = r2.isValid()
            r0 = 1
            if (r1 != r0) goto L17
        L13:
            r3.LIZLLL(r2, r0)
            return
        L17:
            r0 = 0
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20549515Mk.LJ(com.bytedance.bpea.cert.token.TokenCert):void");
    }

    public final void LIZLLL(LocationResult locationResult, int i) {
        String str;
        String string;
        String city;
        String string2;
        if (this.c) {
            return;
        }
        String strLIZJ = C1006140cBF.LIZJ();
        if (SimpleLocationHelper.Companion.isLocationEnabled()) {
            str = "0";
        } else {
            str = "";
        }
        InterfaceC1489130okG interfaceC1489130okG = this.a;
        if (interfaceC1489130okG != null) {
            JSONObject jSONObject = new JSONObject();
            if (locationResult == null || (string = Double.valueOf(locationResult.getLatitude()).toString()) == null) {
                string = str;
            }
            jSONObject.put("latitude", string);
            if (locationResult != null && (string2 = Double.valueOf(locationResult.getLongitude()).toString()) != null) {
                str = string2;
            }
            jSONObject.put("longitude", str);
            jSONObject.put("is_pop_select", this.e);
            jSONObject.put("city_code", strLIZJ);
            jSONObject.put("city_name", C1006140cBF.LJFF());
            if (locationResult != null) {
                city = locationResult.getCity();
            } else {
                city = null;
            }
            jSONObject.put("real_city_name", city);
            jSONObject.put("code", i);
            interfaceC1489130okG.onRawSuccess(jSONObject);
        }
        this.c = true;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        if (i != 1911) {
            return true;
        }
        SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
        if (companion.isLocationEnabled()) {
            if (this.d) {
                companion.getINSTANCE().tryToLocate(TokenCert.Companion.with("bpea-getCurrentGCJLocation_jsb_onActivityResult_trylocate_immediately"), this);
                return true;
            }
            LJ(TokenCert.Companion.with("bpea-getCurrentGCJLocation_jsb_activityresult_getcache"));
            return true;
        }
        LIZLLL(null, 0);
        return true;
    }

    @Override // X.InterfaceC1489010ok4
    public final void LIZ(Context context, JSONObject jSONObject, InterfaceC1489130okG iBridgeCallback, Map<String, Object> map, ContextProviderFactory contextProviderFactory) {
        boolean z;
        Intrinsics.checkNotNullParameter(iBridgeCallback, "iBridgeCallback");
        if (jSONObject == null) {
            return;
        }
        try {
            this.b = context;
            this.a = iBridgeCallback;
            boolean z2 = true;
            if (jSONObject.optInt("silent") == 1) {
                z = true;
            } else {
                z = false;
            }
            if (jSONObject.optInt("forceLocate") != 1) {
                z2 = false;
            }
            this.d = z2;
            this.c = false;
            if (!z) {
                LIZIZ();
            } else {
                LIZJ();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.met.get39", "h", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
