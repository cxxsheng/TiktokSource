package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uoo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C787950Uoo {

    @SerializedName("append_queries")
    public final C989030bje[] LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C787950Uoo) && Intrinsics.areEqual(this.LIZ, ((C787950Uoo) obj).LIZ);
    }

    public final int hashCode() {
        C989030bje[] c989030bjeArr = this.LIZ;
        if (c989030bjeArr == null) {
            return 0;
        }
        return Arrays.hashCode(c989030bjeArr);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiamondLynxOptConfig(appendQueries=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C989030bje[] LIZ() {
        return this.LIZ;
    }

    public C787950Uoo() {
        this(null);
    }

    public C787950Uoo(C989030bje[] c989030bjeArr) {
        this.LIZ = c989030bjeArr;
    }
}
