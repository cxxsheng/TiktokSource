package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xY8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1827570xY8 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("body")
    public final String LIZIZ;

    @SerializedName("confirm")
    public final String LIZJ;

    @SerializedName("refuse")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1827570xY8)) {
            return false;
        }
        C1827570xY8 c1827570xY8 = (C1827570xY8) obj;
        return Intrinsics.areEqual(this.LIZ, c1827570xY8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1827570xY8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1827570xY8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1827570xY8.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BusyDialog(title=");
        sb.append(this.LIZ);
        sb.append(", body=");
        sb.append(this.LIZIZ);
        sb.append(", confirm=");
        sb.append(this.LIZJ);
        sb.append(", refuse=");
        sb.append(this.LIZLLL);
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
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C1827570xY8(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
