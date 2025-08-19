package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qYO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1558650qYO extends BaseCommonJavaMethod {
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1558650qYO(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
    }

    public final void LJIIIIZZ(JSONObject jSONObject) {
        Object systemService;
        Context actContext;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("permission_list");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                if (Intrinsics.areEqual(jSONArrayOptJSONArray.get(i), (Object) 1)) {
                    Context actContext2 = getActContext();
                    if (actContext2 != null) {
                        systemService = actContext2.getSystemService("location");
                    } else {
                        systemService = null;
                    }
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
                    if (!((LocationManager) systemService).isProviderEnabled("gps") && (actContext = getActContext()) != null) {
                        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
                        intent.addFlags(268435456);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(actContext, intent);
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(final JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
        Activity activity;
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null || iReturn == null) {
            return;
        }
        Context actContext = getActContext();
        if ((actContext instanceof Activity) && (activity = (Activity) actContext) != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("permission_list")) != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArrayOptJSONArray.get(i);
                if (obj instanceof Integer) {
                    ArrayList<String> arrayList2 = C686002fH.LIZ.get(Integer.valueOf(((Number) obj).intValue()));
                    if (arrayList2 != null) {
                        Iterator<String> it = arrayList2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next());
                        }
                    }
                }
            }
            int size = arrayList.size();
            String[] strArr = new String[size];
            for (int i2 = 0; i2 < size; i2++) {
                strArr[i2] = "";
            }
            String[] strArr2 = (String[]) arrayList.toArray(strArr);
            if (strArr2 != null) {
                if (EzPermission.isAllGranted(activity, (String[]) Arrays.copyOf(strArr2, strArr2.length))) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", 1);
                    iReturn.onSuccess(jSONObject2);
                    LJIIIIZZ(jSONObject);
                    return;
                }
                EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with("bpea-crossplatform_general_request_permission"));
                ezPermissionRequestBuilderWith.permissions((String[]) Arrays.copyOf(strArr2, strArr2.length));
                ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0qYP
                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                    public final void onResult(boolean z, List<String> list, List<String> list2) throws JSONException {
                        Intrinsics.checkNotNullParameter(list, "<unused var>");
                        Intrinsics.checkNotNullParameter(list2, "<unused var>");
                        if (z) {
                            BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("code", 1);
                            iReturn2.onSuccess(jSONObject3);
                            this.LJIIIIZZ(jSONObject);
                            return;
                        }
                        BaseCommonJavaMethod.IReturn iReturn3 = iReturn;
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("code", 0);
                        iReturn3.onSuccess(jSONObject4);
                    }
                });
            }
        }
    }
}
