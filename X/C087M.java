package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.087M, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C087M {

    @SerializedName("schemaTypes")
    public final Integer[] LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C087M) && Intrinsics.areEqual(this.LIZ, ((C087M) obj).LIZ);
    }

    public final int hashCode() {
        Integer[] numArr = this.LIZ;
        if (numArr == null) {
            return 0;
        }
        return Arrays.hashCode(numArr);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(schemaTypes=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer[] LIZ() {
        return this.LIZ;
    }

    public C087M() {
        this(null);
    }

    public C087M(Integer[] numArr) {
        this.LIZ = numArr;
    }
}
