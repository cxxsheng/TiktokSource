package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dhZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064620dhZ {

    @SerializedName("groups")
    public C407150Fr4[] LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1064620dhZ) && Intrinsics.areEqual(this.LIZ, ((C1064620dhZ) obj).LIZ);
    }

    public final int hashCode() {
        C407150Fr4[] c407150Fr4Arr = this.LIZ;
        if (c407150Fr4Arr == null) {
            return 0;
        }
        return Arrays.hashCode(c407150Fr4Arr);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(groups=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C407150Fr4[] LIZ() {
        return this.LIZ;
    }

    public C1064620dhZ() {
        this(new C407150Fr4[0]);
    }

    public C1064620dhZ(C407150Fr4[] c407150Fr4Arr) {
        this.LIZ = c407150Fr4Arr;
    }
}
