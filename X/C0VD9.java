package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VD9, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VD9 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("title_extra_info")
    public final String LIZIZ;

    @SerializedName("btn_extra_info")
    public final String LIZJ;

    @SerializedName("tag_text")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VD9)) {
            return false;
        }
        C0VD9 c0vd9 = (C0VD9) obj;
        return Intrinsics.areEqual(this.LIZ, c0vd9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vd9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0vd9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0vd9.LIZLLL);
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
        sb.append("TextDataBean(title=");
        sb.append(this.LIZ);
        sb.append(", titleExtraInfo=");
        sb.append(this.LIZIZ);
        sb.append(", btnExtraInfo=");
        sb.append(this.LIZJ);
        sb.append(", tagText=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C0VD9() {
        this("", "", "", "");
    }

    public C0VD9(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
