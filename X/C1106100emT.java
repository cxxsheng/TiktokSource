package X;

import android.content.Context;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0emT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106100emT extends AbstractC1106090emS {
    public static final C1106100emT LIZ = new C1106100emT();

    public final boolean LIZ(Context context, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        String strOptString = jSONObject.optString("key");
        String strOptString2 = jSONObject.optString("value");
        long jOptLong = jSONObject.optLong("expired");
        Keva repo = Keva.getRepo("crossPlatformStorageItem");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        repo.storeString(strOptString, strOptString2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strOptString);
        sb.append("_expired");
        repo.storeLong(StringBuilderCache.release(sb), jOptLong);
        jSONObject2.put("data", new JSONObject());
        return true;
    }
}
