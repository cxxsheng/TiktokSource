package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NxB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C614780NxB {

    @SerializedName("pos")
    public final List<C2580909xE> LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZIZ;

    @SerializedName("word_record")
    public final C614800NxD LIZJ;

    @SerializedName("extra_info")
    public final C370601Ph LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C614780NxB)) {
            return false;
        }
        C614780NxB c614780NxB = (C614780NxB) obj;
        return Intrinsics.areEqual(this.LIZ, c614780NxB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c614780NxB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c614780NxB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c614780NxB.LIZLLL);
    }

    public final int hashCode() {
        List<C2580909xE> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C614800NxD c614800NxD = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c614800NxD == null ? 0 : c614800NxD.hashCode())) * 31;
        C370601Ph c370601Ph = this.LIZLLL;
        return iHashCode3 + (c370601Ph != null ? c370601Ph.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoreSearchSugItemDTO(pos=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(", wordRecord=");
        sb.append(this.LIZJ);
        sb.append(", extraInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final C370601Ph LIZIZ() {
        return this.LIZLLL;
    }

    public final List<C2580909xE> LIZJ() {
        return this.LIZ;
    }

    public final C614800NxD LIZLLL() {
        return this.LIZJ;
    }

    public C614780NxB() {
        this(null, null, null, null);
    }

    public C614780NxB(List<C2580909xE> list, String str, C614800NxD c614800NxD, C370601Ph c370601Ph) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = c614800NxD;
        this.LIZLLL = c370601Ph;
    }
}
