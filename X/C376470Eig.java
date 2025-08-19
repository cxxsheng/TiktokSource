package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Eig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C376470Eig {

    @SerializedName("table_name")
    public String LIZ;

    @SerializedName("report_at")
    public long LIZIZ;

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(tableName:");
        sb.append(this.LIZ);
        sb.append(", reportAt:");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
