package X;

import android.app.Activity;
import android.content.Context;
import org.json.JSONObject;

/* renamed from: X.0qC6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1544830qC6 {
    String getJSSDKConfigUrl();

    String getPlayNameMobile();

    String getSSLocalScheme();

    boolean hasPlatformBinded();

    boolean isApiSuccess(JSONObject jSONObject);

    boolean isPlatformBinded(String str);

    void onEvent(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject);

    boolean startAdsAppActivity(Activity activity, String str);
}
