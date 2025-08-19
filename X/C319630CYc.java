package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319630CYc {

    @SerializedName("is_show_wallet")
    public final Boolean LIZ;

    @SerializedName("wallet_jump_url")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319630CYc)) {
            return false;
        }
        C319630CYc c319630CYc = (C319630CYc) obj;
        return Intrinsics.areEqual(this.LIZ, c319630CYc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319630CYc.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WalletInfo(isShow=");
        sb.append(this.LIZ);
        sb.append(", jumpUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public C319630CYc() {
        this(Boolean.FALSE, "");
    }

    public C319630CYc(Boolean bool, String str) {
        this.LIZ = bool;
        this.LIZIZ = str;
    }
}
