package X;

import android.app.Activity;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fuA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1149310fuA extends XCoreBridgeMethod implements StatefulMethod {
    public final String a = "requestSystemPermission";

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final XBridgeMethod.Access getAccess() {
        return XBridgeMethod.Access.PRIVATE;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    public final void LIZ(XBridgeMethod.Callback callback, boolean z, boolean z2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("grant", Boolean.valueOf(z));
        linkedHashMap.put("notAsk", Boolean.valueOf(z2));
        C1149240fu3.LIZLLL(this.a, null, linkedHashMap);
        XCoreBridgeMethod.onSuccess$default(this, callback, linkedHashMap, null, 4, null);
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap params, final XBridgeMethod.Callback callback, XBridgePlatformType type) {
        final FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        C1149240fu3.LIZIZ(params, this.a);
        Activity topActivity = ActivityStack.getTopActivity();
        if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null) {
            if (Intrinsics.areEqual(XCollectionsKt.optString(params, "permission", ""), "location")) {
                SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
                if (companion.isLocationPermissionsGranted()) {
                    LIZ(callback, true, false);
                    return;
                }
                SimpleLocationHelper instance = companion.getINSTANCE();
                TokenCert tokenCertWith = TokenCert.Companion.with("bpea-social_f2f_campaign_request_location_permission");
                tokenCertWith.auth("iikc");
                instance.requestLocationPermissionWithCertification(fragmentActivity, tokenCertWith, new C0L2B() { // from class: X.0fuB
                    @Override // X.C0L2B
                    public final void onPermissionGranted() {
                        this.LIZ.LIZ(callback, true, false);
                    }

                    @Override // X.C0L2B
                    public final void onPermissionDenied() {
                        boolean z;
                        C1149310fuA c1149310fuA = this.LIZ;
                        XBridgeMethod.Callback callback2 = callback;
                        FragmentActivity fragmentActivity2 = fragmentActivity;
                        c1149310fuA.getClass();
                        String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
                        int i = 0;
                        while (true) {
                            z = true;
                            if (!ActivityCompat.shouldShowRequestPermissionRationale(fragmentActivity2, strArr[i])) {
                                break;
                            }
                            i++;
                            if (i >= 2) {
                                z = false;
                                break;
                            }
                        }
                        c1149310fuA.LIZ(callback2, false, z);
                    }
                });
                return;
            }
            C1149240fu3.LJ(this.a, "unsupport permission");
            XCoreBridgeMethod.onFailure$default(this, callback, 0, "unsupport permission", null, 8, null);
            return;
        }
        C1149240fu3.LJ(this.a, "no valid activity");
        XCoreBridgeMethod.onFailure$default(this, callback, 0, "no valid activity", null, 8, null);
    }
}
