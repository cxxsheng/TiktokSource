package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FnI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404810FnI {

    @SerializedName("image")
    public final C409830FvO LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    @SerializedName("count")
    public final Long LIZJ;

    @SerializedName("type")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404810FnI)) {
            return false;
        }
        C404810FnI c404810FnI = (C404810FnI) obj;
        return Intrinsics.areEqual(this.LIZ, c404810FnI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404810FnI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404810FnI.LIZJ) && this.LIZLLL == c404810FnI.LIZLLL;
    }

    public final int hashCode() {
        C409830FvO c409830FvO = this.LIZ;
        int iHashCode = (c409830FvO == null ? 0 : c409830FvO.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.LIZJ;
        return ((iHashCode2 + (l != null ? l.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AtmosphereContent(image=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", count=");
        sb.append(this.LIZJ);
        sb.append(", type=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZJ;
    }

    public final C409830FvO LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public C404810FnI() {
        this(null, null, null, 0);
    }

    public C404810FnI(C409830FvO c409830FvO, String str, Long l, int i) {
        this.LIZ = c409830FvO;
        this.LIZIZ = str;
        this.LIZJ = l;
        this.LIZLLL = i;
    }
}
