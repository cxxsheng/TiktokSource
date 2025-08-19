package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jit, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504000Jit {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("extraVary")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C504000Jit)) {
            return false;
        }
        C504000Jit c504000Jit = (C504000Jit) obj;
        return Intrinsics.areEqual(this.LIZ, c504000Jit.LIZ) && Intrinsics.areEqual(this.LIZIZ, c504000Jit.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(url=");
        sb.append(this.LIZ);
        sb.append(", extraVary=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C504000Jit() {
        this(null, null);
    }

    public C504000Jit(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
