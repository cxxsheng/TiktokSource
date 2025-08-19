package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0utN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725420utN {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("schema")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1725420utN)) {
            return false;
        }
        C1725420utN c1725420utN = (C1725420utN) obj;
        return Intrinsics.areEqual(this.LIZ, c1725420utN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1725420utN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1725420utN.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(text=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", schema=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1725420utN() {
        this(" {0} 让聊天更好玩", "设置弹一弹", "aweme://im/tickle/setting");
    }

    public C1725420utN(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
