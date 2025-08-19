package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.022d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5652022d {

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    @SerializedName("expire_time")
    public final Long LIZJ;

    @SerializedName("status")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5652022d)) {
            return false;
        }
        C5652022d c5652022d = (C5652022d) obj;
        return Intrinsics.areEqual(this.LIZ, c5652022d.LIZ) && Intrinsics.areEqual(this.LIZIZ, c5652022d.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c5652022d.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c5652022d.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskPagePreloadConfig(path=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", expireTime=");
        sb.append(this.LIZJ);
        sb.append(", status=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZLLL;
    }

    public C5652022d() {
        this(null, null, null, null);
    }

    public C5652022d(String str, String str2, Long l, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = l;
        this.LIZLLL = num;
    }
}
