package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777220UUb {

    @SerializedName("card_ids")
    public final List<String> LIZ;

    @SerializedName("is_valid")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777220UUb)) {
            return false;
        }
        C777220UUb c777220UUb = (C777220UUb) obj;
        return Intrinsics.areEqual(this.LIZ, c777220UUb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c777220UUb.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefreshGrouponInfo(cardIds=");
        sb.append(this.LIZ);
        sb.append(", isValid=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C777220UUb() {
        this(null, Boolean.FALSE);
    }

    public C777220UUb(List<String> list, Boolean bool) {
        this.LIZ = list;
        this.LIZIZ = bool;
    }
}
