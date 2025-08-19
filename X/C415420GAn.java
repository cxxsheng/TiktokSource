package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GAn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C415420GAn {

    @SerializedName("auth_code")
    public final String LIZ;

    @SerializedName("alipay_uid")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C415420GAn)) {
            return false;
        }
        C415420GAn c415420GAn = (C415420GAn) obj;
        return Intrinsics.areEqual(this.LIZ, c415420GAn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c415420GAn.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckAuthAccountBean(auth_code=");
        sb.append(this.LIZ);
        sb.append(", alipay_uid=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C415420GAn() {
        this(null, null);
    }

    public C415420GAn(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
