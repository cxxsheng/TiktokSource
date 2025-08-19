package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0axz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959480axz {

    @SerializedName("teen_mode_refund_url")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C959480axz) && Intrinsics.areEqual(this.LIZ, ((C959480axz) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenagerJumpWalletUrl(jumpWalletUrl=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C959480axz() {
        this(null);
    }

    public C959480axz(String str) {
        this.LIZ = str;
    }
}
