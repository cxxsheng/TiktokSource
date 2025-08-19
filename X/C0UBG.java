package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UBG, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UBG {

    @SerializedName("template_version")
    public final String LIZ;

    @SerializedName("features")
    public final ArrayList<String> LIZIZ;

    @SerializedName("platform")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UBG)) {
            return false;
        }
        C0UBG c0ubg = (C0UBG) obj;
        return Intrinsics.areEqual(this.LIZ, c0ubg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ubg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ubg.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ArrayList<String> arrayList = this.LIZIZ;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageTemplateLimit(template_version=");
        sb.append(this.LIZ);
        sb.append(", features=");
        sb.append(this.LIZIZ);
        sb.append(", platform=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UBG() {
        this("", null, null);
    }

    public C0UBG(String str, ArrayList<String> arrayList, String str2) {
        this.LIZ = str;
        this.LIZIZ = arrayList;
        this.LIZJ = str2;
    }
}
