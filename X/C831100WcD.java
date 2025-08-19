package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WcD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C831100WcD {

    @SerializedName("data_type")
    public final int LIZ;

    @SerializedName("card_data")
    public final Object LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C831100WcD)) {
            return false;
        }
        C831100WcD c831100WcD = (C831100WcD) obj;
        return this.LIZ == c831100WcD.LIZ && Intrinsics.areEqual(this.LIZIZ, c831100WcD.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Object obj = this.LIZIZ;
        return i + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecentlyHistoryBean(dataType=");
        sb.append(this.LIZ);
        sb.append(", cardData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Object LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C831100WcD(int i, Object obj) {
        this.LIZ = i;
        this.LIZIZ = obj;
    }
}
