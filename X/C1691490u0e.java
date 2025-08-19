package X;

import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0u0e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691490u0e extends C03O2 {
    public final FeedParam LIZJ;

    @Override // X.C03O2
    public final Map<String, String> LIZIZ() {
        String str;
        HashMap<String, String> logExtra;
        String str2;
        HashMap<String, String> logExtra2;
        HashMap map = new HashMap();
        AhaUtil.Companion companion = AhaUtil.Companion;
        companion.getClass();
        Json json = Json.INSTANCE;
        FeedParam feedParam = this.LIZJ;
        String str3 = "";
        if (feedParam == null || (logExtra2 = feedParam.getLogExtra()) == null || (str = logExtra2.get("log_extra")) == null) {
            str = "";
        }
        JSONObject jSONObjectString2JSONObject = json.string2JSONObject(str);
        if (jSONObjectString2JSONObject != null) {
            LIZLLL("is_ad", map, jSONObjectString2JSONObject);
            LIZLLL("ad_id", map, jSONObjectString2JSONObject);
            LIZLLL("is_soft_ad", map, jSONObjectString2JSONObject);
            LIZLLL("is_double_stock", map, jSONObjectString2JSONObject);
            LIZLLL("from_hot_group_id", map, jSONObjectString2JSONObject);
            LIZLLL("play_video_type", map, jSONObjectString2JSONObject);
            LIZLLL("playlet_category_name", map, jSONObjectString2JSONObject);
        }
        companion.getClass();
        FeedParam feedParam2 = this.LIZJ;
        if (feedParam2 != null && (logExtra = feedParam2.getLogExtra()) != null && (str2 = logExtra.get("track_params")) != null) {
            str3 = str2;
        }
        JSONObject jSONObjectString2JSONObject2 = json.string2JSONObject(str3);
        if (jSONObjectString2JSONObject2 != null) {
            LIZLLL("feed_group_id", map, jSONObjectString2JSONObject2);
            LIZLLL("play_video_type", map, jSONObjectString2JSONObject2);
        }
        return map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1691490u0e(FeedParam feedParam, String scene) {
        super(scene, CollectionsKt__CollectionsJVMKt.listOf(new C03O5(SetsKt__SetsKt.setOf((Object[]) new String[]{"is_ad", "ad_id", "is_soft_ad", "is_double_stock", "from_hot_group_id", "play_video_type", "feed_group_id"}))));
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZJ = feedParam;
    }

    public final void LIZLLL(String str, HashMap map, JSONObject jSONObject) {
        if (jSONObject.has(str)) {
            map.put(str, jSONObject.get(str).toString());
        }
    }
}
