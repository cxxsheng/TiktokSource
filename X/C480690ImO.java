package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ImO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480690ImO {
    public static final /* synthetic */ int LIZLLL = 0;
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VerifyInfo(needVerify=");
        sb.append(this.LIZ);
        sb.append(", isAdult=");
        sb.append(this.LIZIZ);
        sb.append(", verifyImg='");
        sb.append(this.LIZJ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C480690ImO(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = json.optInt("need_verify", -1);
        this.LIZIZ = json.optInt("is_adult", 1);
        this.LIZJ = json.optString("verify_img");
    }
}
