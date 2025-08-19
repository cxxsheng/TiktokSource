package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07oP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2016607oP {

    @SerializedName("agreement_status")
    public final int LIZ;

    @SerializedName("ai_target")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2016607oP)) {
            return false;
        }
        C2016607oP c2016607oP = (C2016607oP) obj;
        return this.LIZ == c2016607oP.LIZ && Intrinsics.areEqual(this.LIZIZ, c2016607oP.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AISetAuthRequest(agreementStatus=");
        sb.append(this.LIZ);
        sb.append(", aiTarget=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2016607oP() {
        this(0, null);
    }

    public C2016607oP(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
