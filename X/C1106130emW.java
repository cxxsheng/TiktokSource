package X;

import android.content.Context;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0emW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106130emW extends AbstractC1106090emS {
    public static final C1106130emW LIZ = new C1106130emW();

    public final boolean LIZ(Context context, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        String strOptString = jSONObject.optString("key");
        if (strOptString == null) {
            strOptString = "storage_key";
        }
        Keva repo = Keva.getRepo("crossPlatformStorageItem");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        repo.erase(strOptString);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strOptString);
        sb.append("_expired");
        repo.erase(StringBuilderCache.release(sb));
        jSONObject2.put("data", new JSONObject());
        return true;
    }
}
