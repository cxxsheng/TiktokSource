package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963500b4T {

    @SerializedName("err_no")
    public final int LIZ;

    @SerializedName("err_tips")
    public final String LIZIZ;

    @SerializedName("data")
    public final C1136690fZo LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963500b4T)) {
            return false;
        }
        C963500b4T c963500b4T = (C963500b4T) obj;
        return this.LIZ == c963500b4T.LIZ && Intrinsics.areEqual(this.LIZIZ, c963500b4T.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c963500b4T.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C1136690fZo c1136690fZo = this.LIZJ;
        return iHashCode + (c1136690fZo != null ? c1136690fZo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DyliteAssistantResponse(errorNumber=");
        sb.append(this.LIZ);
        sb.append(", errorTips=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1136690fZo LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C963500b4T() {
        this(-1, null, null);
    }

    public final boolean LIZLLL() {
        if (this.LIZ == 0) {
            return true;
        }
        return false;
    }

    public C963500b4T(int i, String str, C1136690fZo c1136690fZo) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c1136690fZo;
    }
}
