package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ukw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720190ukw {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("confirm")
    public String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZJ;

    @SerializedName("interval")
    public int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1720190ukw)) {
            return false;
        }
        C1720190ukw c1720190ukw = (C1720190ukw) obj;
        return this.LIZ == c1720190ukw.LIZ && Intrinsics.areEqual(this.LIZIZ, c1720190ukw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1720190ukw.LIZJ) && this.LIZLLL == c1720190ukw.LIZLLL;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMStrangerUnfoldBar(enable=");
        sb.append(this.LIZ);
        sb.append(", confirm=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", internal=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C1720190ukw() {
        this(false, "折叠会话", "当前会话已折叠在陌生人消息中", 7);
    }

    public C1720190ukw(boolean z, String str, String str2, int i) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i;
    }
}
