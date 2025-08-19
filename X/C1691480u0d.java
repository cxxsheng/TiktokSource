package X;

import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0u0d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691480u0d extends C03O2 {
    public final Aweme LIZJ;
    public final FeedParam LIZLLL;

    @Override // X.C03O2
    public final Map<String, String> LIZIZ() {
        String seriesId;
        String seriesId2;
        HashMap<String, String> logExtra;
        HashMap map = new HashMap();
        FeedParam feedParam = this.LIZLLL;
        String str = null;
        if (feedParam != null) {
            seriesId = feedParam.getSeriesId();
        } else {
            seriesId = null;
        }
        Aweme aweme = this.LIZJ;
        if (aweme != null) {
            seriesId2 = aweme.getSeriesId();
        } else {
            seriesId2 = null;
        }
        if (!Intrinsics.areEqual(seriesId2, seriesId)) {
            return map;
        }
        AhaUtil.Companion.getClass();
        Json json = Json.INSTANCE;
        FeedParam feedParam2 = this.LIZLLL;
        if (feedParam2 != null && (logExtra = feedParam2.getLogExtra()) != null) {
            str = logExtra.get("anchor_log_extra");
        }
        JSONObject jSONObjectString2JSONObject = json.string2JSONObject(str);
        if (jSONObjectString2JSONObject != null) {
            LIZLLL("from_content_id", map, jSONObjectString2JSONObject);
            LIZLLL("from_content_type", map, jSONObjectString2JSONObject);
            LIZLLL("from_author_id", map, jSONObjectString2JSONObject);
        }
        return map;
    }

    public final void LIZLLL(String str, HashMap map, JSONObject jSONObject) {
        if (jSONObject.has(str)) {
            map.put(str, jSONObject.get(str).toString());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1691480u0d(String scene, FeedParam feedParam, Aweme aweme) {
        super(scene, CollectionsKt__CollectionsJVMKt.listOf(new C03O5(SetsKt__SetsKt.setOf((Object[]) new String[]{"from_content_id", "from_content_type", "from_author_id"}))));
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZJ = aweme;
        this.LIZLLL = feedParam;
    }
}
