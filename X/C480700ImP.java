package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ImP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480700ImP {
    public static final /* synthetic */ int LIZLLL = 0;
    public final int LIZ;
    public final String LIZIZ;
    public final C480690ImO LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IndependentStartInfo(status=");
        sb.append(this.LIZ);
        sb.append(", failMsg='");
        sb.append(this.LIZIZ);
        sb.append("', verifyInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C480700ImP(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = json.optInt("status", -1);
        this.LIZIZ = json.optString("fail_message");
        JSONObject jSONObjectOptJSONObject = json.optJSONObject("verify_info");
        this.LIZJ = new C480690ImO(jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject);
    }
}
