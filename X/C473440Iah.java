package X;

import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Iah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473440Iah {
    public static C473460Iaj LIZ(JSONObject jSONObject) {
        String appId = jSONObject.optString("appId");
        String appName = jSONObject.optString("appName");
        String appIcon = jSONObject.optString("appIcon");
        String version = jSONObject.optString("version");
        String versionType = jSONObject.optString("versionType");
        String extra = jSONObject.optString(MiPushMessage.KEY_EXTRA);
        Intrinsics.checkNotNullExpressionValue(appId, "appId");
        Intrinsics.checkNotNullExpressionValue(appName, "appName");
        Intrinsics.checkNotNullExpressionValue(appIcon, "appIcon");
        Intrinsics.checkNotNullExpressionValue(version, "version");
        Intrinsics.checkNotNullExpressionValue(versionType, "versionType");
        Intrinsics.checkNotNullExpressionValue(extra, "extra");
        return new C473460Iaj(appId, appName, appIcon, version, versionType, extra);
    }
}
