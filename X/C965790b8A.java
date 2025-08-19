package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965790b8A {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("home_page")
    public final C965820b8D LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965790b8A)) {
            return false;
        }
        C965790b8A c965790b8A = (C965790b8A) obj;
        return this.LIZ == c965790b8A.LIZ && Intrinsics.areEqual(this.LIZIZ, c965790b8A.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c965790b8A.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C965820b8D c965820b8D = this.LIZJ;
        return iHashCode + (c965820b8D != null ? c965820b8D.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetDynamicDataResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", homePage=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C965820b8D LIZ() {
        return this.LIZJ;
    }

    public C965790b8A() {
        this(0, null, null);
    }

    public C965790b8A(int i, String str, C965820b8D c965820b8D) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c965820b8D;
    }
}
