package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19EH, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19EH {
    @JvmStatic
    public static final void LIZ(Bundle bundle, String refer, String eventName) throws JSONException {
        Long lValueOf;
        Long lValueOf2;
        String string;
        C19EI adLogService;
        Intrinsics.checkNotNullParameter(refer, "refer");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("tag", "live_ad");
        pairArr[1] = TuplesKt.to("category", "umeng");
        pairArr[2] = TuplesKt.to("refer", refer);
        pairArr[3] = TuplesKt.to("is_ad_event", ProfileManager.VERSION);
        JSONObject jSONObject = new JSONObject();
        String string2 = null;
        if (bundle != null) {
            lValueOf = Long.valueOf(bundle.getLong("anchor_id"));
        } else {
            lValueOf = null;
        }
        jSONObject.put("anchor_id", String.valueOf(lValueOf));
        if (bundle != null) {
            lValueOf2 = Long.valueOf(bundle.getLong("room_id"));
        } else {
            lValueOf2 = null;
        }
        jSONObject.put("room_id", String.valueOf(lValueOf2));
        pairArr[4] = TuplesKt.to("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        if (bundle != null) {
            string = bundle.getString("log_extra");
        } else {
            string = null;
        }
        pairArr[5] = TuplesKt.to("log_extra", string);
        if (bundle != null) {
            string2 = bundle.getString("creative_id");
        }
        pairArr[6] = TuplesKt.to("value", string2);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C19FI c19fi = C928880aAd.LIZ.LIZ;
        if (c19fi != null && (adLogService = c19fi.getAdLogService()) != null) {
            adLogService.onEventV3(eventName, mapMutableMapOf);
        }
    }
}
