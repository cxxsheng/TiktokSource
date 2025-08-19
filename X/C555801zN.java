package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01zN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C555801zN {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("duration")
    public final Long LIZIZ;

    @SerializedName("ts_expire_ms")
    public final Long LIZJ;

    @SerializedName("toast_key")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C555801zN)) {
            return false;
        }
        C555801zN c555801zN = (C555801zN) obj;
        return Intrinsics.areEqual(this.LIZ, c555801zN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c555801zN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c555801zN.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c555801zN.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedbackToast(text=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", ts_expire_ms=");
        sb.append(this.LIZJ);
        sb.append(", toast_key=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C555801zN() {
        this(null, null, null, null);
    }

    public C555801zN(String str, Long l, Long l2, String str2) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = l2;
        this.LIZLLL = str2;
    }
}
