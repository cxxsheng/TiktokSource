package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Ze, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19818312Ze {

    @SerializedName("is_enable")
    public final boolean LIZ;

    @SerializedName("tag")
    public final String LIZIZ;

    @SerializedName("label")
    public final String LIZJ;

    @SerializedName("cid")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19818312Ze)) {
            return false;
        }
        C19818312Ze c19818312Ze = (C19818312Ze) obj;
        return this.LIZ == c19818312Ze.LIZ && Intrinsics.areEqual(this.LIZIZ, c19818312Ze.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19818312Ze.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19818312Ze.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DebugAdLogModel(isEnable=");
        sb.append(this.LIZ);
        sb.append(", tag=");
        sb.append(this.LIZIZ);
        sb.append(", label=");
        sb.append(this.LIZJ);
        sb.append(", cid=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public C19818312Ze() {
        this(false, null, null, null);
    }

    public C19818312Ze(boolean z, String str, String str2, String str3) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
