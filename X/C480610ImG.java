package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ImG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C480610ImG {
    public static final /* synthetic */ int LIZIZ = 0;
    public final boolean LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AntiAddictionInfo(antiAddiction=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C480610ImG(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZ = json.optBoolean("anti_addiction", false);
    }
}
