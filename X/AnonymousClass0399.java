package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0399, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0399 {

    @SerializedName("white_scopes")
    public final List<C1790020wZZ> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AnonymousClass0399) && Intrinsics.areEqual(this.LIZ, ((AnonymousClass0399) obj).LIZ);
    }

    public final int hashCode() {
        List<C1790020wZZ> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlackListData(whiteScopes=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1790020wZZ> LIZ() {
        return this.LIZ;
    }

    public AnonymousClass0399() {
        this(null);
    }

    public AnonymousClass0399(List<C1790020wZZ> list) {
        this.LIZ = list;
    }
}
