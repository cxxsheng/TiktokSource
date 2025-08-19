package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.083n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20976083n {

    @SerializedName("args")
    public C20975083m LIZ;

    public final C20975083m LIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(args=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
