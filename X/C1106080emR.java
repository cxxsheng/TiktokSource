package X;

import android.content.Context;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0emR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106080emR extends AbstractC1106090emS {
    public static final C1106080emR LIZ = new C1106080emR();

    public final boolean LIZ(Context context, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        String strOptString = jSONObject.optString("key");
        Keva repo = Keva.getRepo("crossPlatformStorageItem");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        String string = repo.getString(strOptString, "0");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strOptString);
        sb.append("_expired");
        long j = repo.getLong(StringBuilderCache.release(sb), -1L);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("storage_value", string);
        jSONObject3.put("expired", j);
        jSONObject2.put("data", jSONObject3);
        return true;
    }
}
