package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fsl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408200Fsl {

    @SerializedName("action_name")
    public final String LIZ;

    @SerializedName("version")
    public final Long LIZIZ;

    @SerializedName("enter_from")
    public final String LIZJ;

    @SerializedName("aweme_list")
    public final List<C03BE> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408200Fsl)) {
            return false;
        }
        C408200Fsl c408200Fsl = (C408200Fsl) obj;
        return Intrinsics.areEqual(this.LIZ, c408200Fsl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c408200Fsl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c408200Fsl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c408200Fsl.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C03BE> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NativeToPitayaMessage(actionName=");
        sb.append(this.LIZ);
        sb.append(", timeStamp=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", awemeList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C408200Fsl() {
        this(null, null, null, null);
    }

    public C408200Fsl(String str, Long l, String str2, List<C03BE> list) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = str2;
        this.LIZLLL = list;
    }
}
