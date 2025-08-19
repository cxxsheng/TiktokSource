package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ca0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320130Ca0 {

    @SerializedName("bizType")
    public long LIZ;

    @SerializedName("storeUrl")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C320130Ca0)) {
            return false;
        }
        C320130Ca0 c320130Ca0 = (C320130Ca0) obj;
        return this.LIZ == c320130Ca0.LIZ && Intrinsics.areEqual(this.LIZIZ, c320130Ca0.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoreInfoStruct(bizType=");
        sb.append(this.LIZ);
        sb.append(", storeUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public C320130Ca0() {
        this(0L, "");
    }

    public C320130Ca0(long j, String str) {
        this.LIZ = j;
        this.LIZIZ = str;
    }
}
