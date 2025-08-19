package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FrN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407340FrN {

    @SerializedName("value")
    public final String LIZ;

    @SerializedName("stickers")
    public final List<C534680KrH> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407340FrN)) {
            return false;
        }
        C407340FrN c407340FrN = (C407340FrN) obj;
        return Intrinsics.areEqual(this.LIZ, c407340FrN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c407340FrN.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C534680KrH> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Mapping(value=");
        sb.append(this.LIZ);
        sb.append(", stickers=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C534680KrH> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C407340FrN() {
        this(null, null);
    }

    public C407340FrN(String str, List<C534680KrH> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
