package X;

import com.ss.android.ugc.aweme.commercialize.rank.FeedAdVideoStrategyConfig;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13Cg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20013513Cg implements InterfaceC20013313Ce {
    public static final C20013513Cg LIZ = new C20013513Cg();
    public static final LinkedHashMap<String, JSONObject> LIZIZ = new LinkedHashMap<>(((C20013413Cf) FeedAdVideoStrategyConfig.LIZIZ.getValue()).LIZ(), 0.75f, true);

    @Override // X.InterfaceC20013313Ce
    public final JSONObject LIZIZ(String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        return LIZIZ.get(itemId);
    }

    @Override // X.InterfaceC20013313Ce
    public final void LIZ(String itemId, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        LIZIZ.put(itemId, jSONObject);
    }
}
