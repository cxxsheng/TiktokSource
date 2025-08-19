package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.subjects.MaybeSubject;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pU6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1517550pU6 {
    public C1537200pzn LIZ;
    public final ConcurrentHashMap<String, MaybeSubject<JSONObject>> LIZIZ = new ConcurrentHashMap<>();

    public final MaybeSubject<JSONObject> LIZ(String callbackId) {
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        MaybeSubject<JSONObject> maybeSubject = this.LIZIZ.get(callbackId);
        if (maybeSubject != null) {
            return maybeSubject;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failed to find call with __callback_id: ");
        sb.append(callbackId);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public static JSONObject LIZIZ(String callbackId, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("__params");
        if (jSONObjectOptJSONObject != null) {
            return C607202Ih.LIZ(TuplesKt.to("result", jSONObjectOptJSONObject), TuplesKt.to("__callback_id", callbackId), TuplesKt.to("__type", "jsb"));
        }
        return new JSONObject();
    }
}
