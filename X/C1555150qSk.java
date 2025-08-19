package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555150qSk {

    @SerializedName("tag")
    public final String LIZ;

    @SerializedName("refer")
    public final String LIZIZ;

    @SerializedName("forbidden_open_3rd_app")
    public final boolean LIZJ;

    @SerializedName("forbidden_open_form")
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1555150qSk)) {
            return false;
        }
        C1555150qSk c1555150qSk = (C1555150qSk) obj;
        return Intrinsics.areEqual(this.LIZ, c1555150qSk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1555150qSk.LIZIZ) && this.LIZJ == c1555150qSk.LIZJ && this.LIZLLL == c1555150qSk.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenAdRouterModel(tag=");
        sb.append(this.LIZ);
        sb.append(", refer=");
        sb.append(this.LIZIZ);
        sb.append(", forbiddenOpen3rdApp=");
        sb.append(this.LIZJ);
        sb.append(", forbiddenOpenForm=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C1555150qSk() {
        this(null, "", false, false);
    }

    public C1555150qSk(String str, String str2, boolean z, boolean z2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
