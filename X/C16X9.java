package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16X9, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16X9 {

    @SerializedName("popup_type")
    public final int LIZ;

    @SerializedName("popup_schema")
    public final String LIZIZ;

    @SerializedName("life_govern_notice")
    public final C16XB LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16X9)) {
            return false;
        }
        C16X9 c16x9 = (C16X9) obj;
        return this.LIZ == c16x9.LIZ && Intrinsics.areEqual(this.LIZIZ, c16x9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16x9.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C16XB c16xb = this.LIZJ;
        return iHashCode + (c16xb != null ? c16xb.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticePopup(type=");
        sb.append(this.LIZ);
        sb.append(", popSchema=");
        sb.append(this.LIZIZ);
        sb.append(", notice=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C16XB LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C16X9() {
        this(0, "", null);
    }

    public C16X9(int i, String str, C16XB c16xb) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c16xb;
    }
}
