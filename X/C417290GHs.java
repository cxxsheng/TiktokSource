package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GHs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417290GHs {

    @SerializedName("uri")
    public final String LIZ;

    @SerializedName("gender")
    public final int LIZIZ;

    @SerializedName("bbox")
    public final List<Integer> LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LIZLLL;

    @SerializedName("predict_year_level")
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C417290GHs)) {
            return false;
        }
        C417290GHs c417290GHs = (C417290GHs) obj;
        return Intrinsics.areEqual(this.LIZ, c417290GHs.LIZ) && this.LIZIZ == c417290GHs.LIZIZ && Intrinsics.areEqual(this.LIZJ, c417290GHs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c417290GHs.LIZLLL) && this.LJ == c417290GHs.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        List<Integer> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.LIZLLL;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiPortraitModelOriginalImageStruct(uri=");
        sb.append(this.LIZ);
        sb.append(", gender=");
        sb.append(this.LIZIZ);
        sb.append(", bbox=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(", age=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C417290GHs() {
        this("", -1, null, null, -1);
    }

    public C417290GHs(String uri, int i, List<Integer> list, String str, int i2) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = uri;
        this.LIZIZ = i;
        this.LIZJ = list;
        this.LIZLLL = str;
        this.LJ = i2;
    }
}
