package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fr4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407150Fr4 {

    @SerializedName("items")
    public C1061630dck[] LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C407150Fr4) && Intrinsics.areEqual(this.LIZ, ((C407150Fr4) obj).LIZ);
    }

    public final int hashCode() {
        C1061630dck[] c1061630dckArr = this.LIZ;
        if (c1061630dckArr == null) {
            return 0;
        }
        return Arrays.hashCode(c1061630dckArr);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongPressGroupData(items=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1061630dck[] LIZ() {
        return this.LIZ;
    }

    public C407150Fr4() {
        this(new C1061630dck[0]);
    }

    public C407150Fr4(C1061630dck[] c1061630dckArr) {
        this.LIZ = c1061630dckArr;
    }
}
