package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.hamlet.api.WorldEngineType;
import com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12R7, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12R7 {
    public static String LIZ(String str, String str2) {
        String strRelease;
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("com.bytedance.hamlet###");
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        } else if (DebugHelper.LIZ() && C12QW.LIZIZ("use_qa_apk")) {
            strRelease = "com.bytedance.hamlet###104_test_4";
        } else {
            strRelease = "com.bytedance.hamlet###104_test_2";
        }
        if (str2 != null && str2.length() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("###");
            sb2.append(str2);
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }

    public static String LIZIZ(Boolean bool, String worldId, String trackFrom, int i, String str, String str2, String str3, String str4, String str5, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(trackFrom, "trackFrom");
        if (worldId == null || worldId.length() == 0) {
            worldId = "100001";
        }
        Intrinsics.checkNotNullParameter(worldId, "worldId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_type", i);
        if (str != null) {
            jSONObject.put("sec_uid", str);
        }
        if (str2 != null) {
            jSONObject.put("conversation_id", str2);
        }
        String string = new Uri.Builder().scheme("aweme").authority("hamlet_world").path("/play").appendQueryParameter("world_id", worldId).appendQueryParameter("track_from", trackFrom).appendQueryParameter("biz_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPetWorldSchema:");
        sb.append(string);
        LogUtil.LIZ("WorldTestActivity", StringBuilderCache.release(sb));
        Uri.Builder builderBuildUpon = Uri.parse(string).buildUpon();
        if (z) {
            if (bool == null) {
                builderBuildUpon.appendQueryParameter("apk_url", C19797212Rb.LIZ());
                builderBuildUpon.appendQueryParameter("cloud_game_url", LIZ(str3, str4));
            } else if (bool.booleanValue()) {
                builderBuildUpon.appendQueryParameter("engine_type", WorldEngineType.NATIVE.getValue());
                builderBuildUpon.appendQueryParameter("apk_url", C19797212Rb.LIZ());
            } else {
                builderBuildUpon.appendQueryParameter("engine_type", WorldEngineType.CLOUD_GAME.getValue());
                builderBuildUpon.appendQueryParameter("cloud_game_url", LIZ(str3, str4));
            }
        }
        if (StringExtKt.isNotNullOrEmpty(str5)) {
            builderBuildUpon.appendQueryParameter("lynx_source", str5);
        }
        String string2 = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getSchema:");
        sb2.append(string2);
        LogUtil.LIZ("WorldTestActivity", StringBuilderCache.release(sb2));
        return string2;
    }
}
