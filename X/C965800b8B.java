package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965800b8B {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("home_page")
    public final C965810b8C LIZJ;

    @SerializedName("chat_page")
    public final C961090b0a LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965800b8B)) {
            return false;
        }
        C965800b8B c965800b8B = (C965800b8B) obj;
        return this.LIZ == c965800b8B.LIZ && Intrinsics.areEqual(this.LIZIZ, c965800b8B.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c965800b8B.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c965800b8B.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C965810b8C c965810b8C = this.LIZJ;
        int iHashCode2 = (iHashCode + (c965810b8C == null ? 0 : c965810b8C.hashCode())) * 31;
        C961090b0a c961090b0a = this.LIZLLL;
        return iHashCode2 + (c961090b0a != null ? c961090b0a.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetStaticDataResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", homePage=");
        sb.append(this.LIZJ);
        sb.append(", chatPage=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C961090b0a LIZ() {
        return this.LIZLLL;
    }

    public final C965810b8C LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C965800b8B() {
        this(0, null, null, null);
    }

    public C965800b8B(int i, String str, C965810b8C c965810b8C, C961090b0a c961090b0a) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c965810b8C;
        this.LIZLLL = c961090b0a;
    }
}
