package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C361301Ls {

    @SerializedName("interest_list")
    public final List<Object> LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C361301Ls)) {
            return false;
        }
        C361301Ls c361301Ls = (C361301Ls) obj;
        return Intrinsics.areEqual(this.LIZ, c361301Ls.LIZ) && this.LIZIZ == c361301Ls.LIZIZ;
    }

    public final int hashCode() {
        List<Object> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewUserInterestPageStruct(interest_list=");
        sb.append(this.LIZ);
        sb.append(", isDefault=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C361301Ls(List<Object> list, boolean z) {
        this.LIZ = list;
        this.LIZIZ = z;
    }
}
