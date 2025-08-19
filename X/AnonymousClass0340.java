package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0340, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0340 {

    @SerializedName("lynx_schema")
    public String LIZ;

    @SerializedName("extra_modules")
    public List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0340)) {
            return false;
        }
        AnonymousClass0340 anonymousClass0340 = (AnonymousClass0340) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass0340.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass0340.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxInfo(lynxSchema=");
        sb.append(this.LIZ);
        sb.append(", extraModules=");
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

    public AnonymousClass0340() {
        this(null, null);
    }

    public AnonymousClass0340(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
