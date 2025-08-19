package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FvL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409800FvL {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("time_stamp")
    public final String LIZIZ;

    @SerializedName("detail")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409800FvL)) {
            return false;
        }
        C409800FvL c409800FvL = (C409800FvL) obj;
        return Intrinsics.areEqual(this.LIZ, c409800FvL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c409800FvL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c409800FvL.LIZJ);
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
        sb.append("ChapterInfo(tile=");
        sb.append(this.LIZ);
        sb.append(", timeStamp=");
        sb.append(this.LIZIZ);
        sb.append(", detail=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C409800FvL() {
        this("", "", "");
    }

    public C409800FvL(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
