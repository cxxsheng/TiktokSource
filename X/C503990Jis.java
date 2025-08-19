package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jis, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503990Jis {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("extraVary")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C503990Jis)) {
            return false;
        }
        C503990Jis c503990Jis = (C503990Jis) obj;
        return Intrinsics.areEqual(this.LIZ, c503990Jis.LIZ) && Intrinsics.areEqual(this.LIZIZ, c503990Jis.LIZIZ);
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

    public C503990Jis(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
