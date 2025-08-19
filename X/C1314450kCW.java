package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0kCW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1314450kCW {

    @SerializedName("aweme_id")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1314450kCW)) {
            return false;
        }
        C1314450kCW c1314450kCW = (C1314450kCW) obj;
        return Intrinsics.areEqual(this.LIZ, c1314450kCW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1314450kCW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1314450kCW.LIZJ);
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
        sb.append("UserCustomStyle(awemeId=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", content=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C1314450kCW() {
        this("", "", "");
    }

    public final boolean LIZLLL() {
        if (this.LIZ != null && (!StringsKt__StringsKt.isBlank(r0)) && !Intrinsics.areEqual(this.LIZ, "0")) {
            return true;
        }
        return false;
    }

    public C1314450kCW(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
