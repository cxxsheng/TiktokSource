package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777370UUq {

    @SerializedName("task_id")
    public Integer LIZ;

    @SerializedName("configs")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777370UUq)) {
            return false;
        }
        C777370UUq c777370UUq = (C777370UUq) obj;
        return Intrinsics.areEqual(this.LIZ, c777370UUq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c777370UUq.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ABCloneBean(task_id=");
        sb.append(this.LIZ);
        sb.append(", configs=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C777370UUq(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
