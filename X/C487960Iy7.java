package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Iy7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C487960Iy7 {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PayCheckInfo(orderId='");
        sb.append(this.LIZ);
        sb.append("', status=");
        sb.append(this.LIZIZ);
        sb.append(", schema='");
        sb.append(this.LIZJ);
        sb.append("', failureMsg='");
        sb.append(this.LIZLLL);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C487960Iy7(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = json.optString("order_id", "");
        this.LIZIZ = json.optInt("check_status", 2);
        this.LIZJ = json.optString("schema", "");
        this.LIZLLL = json.optString("failure_extra", "");
    }
}
