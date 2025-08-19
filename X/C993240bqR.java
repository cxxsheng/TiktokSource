package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.CacheStrategy;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0bqR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993240bqR {
    public static final /* synthetic */ int LIZ = 0;

    public static final String LIZIZ(boolean z) {
        return z ? ProfileManager.VERSION : "0";
    }

    public static void LIZJ(long j, String schema, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(schema, "schema");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", "0");
        jSONObject.put("type", "preload_gecko");
        if (str == null) {
            str = "";
        }
        jSONObject.put("err_msg", str);
        jSONObject.put("duration", j);
        jSONObject.put("schema", schema);
        C1002310c54.LIZLLL("diamond_preload_resource", jSONObject);
    }

    public static void LIZ(String reason, CacheStrategy cacheStrategy, NearbyPageType pageType, String cacheMode) throws JSONException {
        NearbyHalfScreenStruct halfScreen;
        String str = "0";
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(cacheMode, "cacheMode");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", "0");
            jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
            jSONObject.put("page_type", pageType.getServerCode());
            if (cacheStrategy != CacheStrategy.STRICT) {
                str = ProfileManager.VERSION;
            }
            jSONObject.put("cache_strategy", str);
            jSONObject.put("cache_mode", cacheMode);
            NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(pageType);
            if (nearbyBottomDialogStructLJIIIZ != null && (halfScreen = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null) {
                Integer style = halfScreen.getStyle();
                String id = halfScreen.getId();
                jSONObject.put("has_half_screen", ProfileManager.VERSION);
                jSONObject.put("style", style);
                jSONObject.put("attach_view_id", id);
            }
            C1002310c54.LIZLLL("diamond_use_cache", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.dia.ca.mob.dia18", "gcaset1fa", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
