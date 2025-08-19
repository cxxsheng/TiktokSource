package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02FQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02FQ {

    @SerializedName("event_type")
    public final String LIZ;

    @SerializedName("opt")
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02FQ)) {
            return false;
        }
        C02FQ c02fq = (C02FQ) obj;
        return Intrinsics.areEqual(this.LIZ, c02fq.LIZ) && this.LIZIZ == c02fq.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedFirstPlayConfig(eventType=");
        sb.append(this.LIZ);
        sb.append(", opt=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C02FQ() {
        this(null, 0);
    }

    public C02FQ(String str) {
        this(str, 0);
    }

    public C02FQ(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
