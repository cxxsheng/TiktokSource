package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qYV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1558720qYV extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1558720qYV(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "requestPermission";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(final JSONObject params, final InterfaceC537170KvI iReturn) throws JSONException {
        Activity activity;
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (jSONArrayOptJSONArray = params.optJSONArray("permission_list")) != null) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArrayOptJSONArray.get(i);
                if (obj instanceof Integer) {
                    String[] strArr = C442800HHv.LIZ.get(Integer.valueOf(((Number) obj).intValue()));
                    if (strArr != null) {
                        for (String str : strArr) {
                            arrayList.add(str);
                        }
                    }
                }
            }
            int size = arrayList.size();
            String[] strArr2 = new String[size];
            for (int i2 = 0; i2 < size; i2++) {
                strArr2[i2] = "";
            }
            String[] strArr3 = (String[]) arrayList.toArray(strArr2);
            if (strArr3 != null) {
                AwemePermissionUtils.LIZLLL(activity, strArr3, new C0L2B() { // from class: X.0qYU
                    @Override // X.C0L2B
                    public final void onPermissionDenied() throws JSONException {
                        InterfaceC537170KvI interfaceC537170KvI = iReturn;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", 0);
                        interfaceC537170KvI.onSuccess(jSONObject);
                    }

                    @Override // X.C0L2B
                    public final void onPermissionGranted() throws JSONException {
                        Object systemService;
                        Context context2;
                        InterfaceC537170KvI interfaceC537170KvI = iReturn;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", 1);
                        interfaceC537170KvI.onSuccess(jSONObject);
                        C1558720qYV c1558720qYV = this;
                        JSONObject jSONObject2 = params;
                        c1558720qYV.getClass();
                        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("permission_list");
                        if (jSONArrayOptJSONArray2 != null) {
                            int length2 = jSONArrayOptJSONArray2.length();
                            for (int i3 = 0; i3 < length2; i3++) {
                                if (Intrinsics.areEqual(jSONArrayOptJSONArray2.get(i3), (Object) 1)) {
                                    Context context3 = c1558720qYV.getContext();
                                    if (context3 != null) {
                                        systemService = context3.getSystemService("location");
                                    } else {
                                        systemService = null;
                                    }
                                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
                                    if (!((LocationManager) systemService).isProviderEnabled("gps") && (context2 = c1558720qYV.getContext()) != null) {
                                        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
                                        intent.addFlags(268435456);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, intent);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                    }
                });
            }
        }
    }
}
