package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0832, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0832 {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("children")
    public final List<AnonymousClass0832> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0832)) {
            return false;
        }
        AnonymousClass0832 anonymousClass0832 = (AnonymousClass0832) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass0832.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass0832.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<AnonymousClass0832> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OptionListItemParams(name=");
        sb.append(this.LIZ);
        sb.append(", children=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<AnonymousClass0832> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public AnonymousClass0832(String str, List<AnonymousClass0832> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
