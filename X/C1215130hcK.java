package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hcK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1215130hcK {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("btn_title")
    public final String LIZIZ;

    @SerializedName("jump_url")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1215130hcK)) {
            return false;
        }
        C1215130hcK c1215130hcK = (C1215130hcK) obj;
        return Intrinsics.areEqual(this.LIZ, c1215130hcK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1215130hcK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1215130hcK.LIZJ);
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
        sb.append("TipsInfo(title=");
        sb.append(this.LIZ);
        sb.append(", btnTitle=");
        sb.append(this.LIZIZ);
        sb.append(", jumpUrl=");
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

    public C1215130hcK() {
        this(null, null, null);
    }

    public C1215130hcK(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
