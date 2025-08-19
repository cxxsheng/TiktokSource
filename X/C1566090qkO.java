package X;

import android.text.TextUtils;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qkO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566090qkO extends AbstractC1152060fyb {
    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return "luckycatJumpAdApp";
    }

    @Override // X.AbstractC1151130fx6
    public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) throws JSONException {
        String string = xReadableMap.getString("open_url");
        String string2 = xReadableMap.getString("mid_page_schema");
        if (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("params is null, openUrl=");
            sb.append(string);
            sb.append(", midPageSchema=");
            sb.append(string2);
            C1160410gC4.LIZJ("luckycatJumpAdApp", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("params is null, openUrl=");
            sb2.append(string);
            sb2.append(", midPageSchema=");
            sb2.append(string2);
            XCoreBridgeMethod.onFailure$default(this, c1151110fx4, 0, StringBuilderCache.release(sb2), null, 8, null);
            return;
        }
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        InterfaceC1566080qkN adTrackConfig = luckyCatConfigManager.getAdTrackConfig();
        C776580URp c776580URpLIZ = adTrackConfig.LIZ(string);
        if (c776580URpLIZ.LIZ) {
            C1160410gC4.LIZJ("luckycatJumpAdApp", "jumpAdPageThirdApp onSuccess");
            LJ(1, 0, "third_app", "");
            XCoreBridgeMethod.onSuccess$default(this, c1151110fx4, new LinkedHashMap(), null, 4, null);
        } else {
            C1160410gC4.LIZJ("luckycatJumpAdApp", "jumpAdPageThirdApp onFail");
            LJ(0, c776580URpLIZ.LIZIZ, "third_app", c776580URpLIZ.LIZJ);
            adTrackConfig.LIZIZ(string2, new C1566100qkP(this, c1151110fx4));
        }
    }

    public static void LJ(int i, int i2, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_success", i);
        jSONObject.put("type", str);
        if (i == 0) {
            jSONObject.put("error_code", i2);
            jSONObject.put("error_msg", str2);
        }
        C1156380g5Z.onAppLogEvent("lucky_jump_ad_page_third_app", jSONObject);
    }
}
