package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02uG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C778902uG {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("open_on_page")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C778902uG)) {
            return false;
        }
        C778902uG c778902uG = (C778902uG) obj;
        return Intrinsics.areEqual(this.LIZ, c778902uG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c778902uG.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGuideLynxFullPageConfig(url=");
        sb.append(this.LIZ);
        sb.append(", openOnPage=");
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

    public C778902uG() {
        this(null, null);
    }

    public C778902uG(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
