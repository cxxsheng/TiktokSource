package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J4s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C490350J4s {

    @SerializedName("download_url")
    public final String LIZ;

    @SerializedName("pre_url")
    public final String LIZIZ;

    @SerializedName("task_id")
    public final String LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C490350J4s)) {
            return false;
        }
        C490350J4s c490350J4s = (C490350J4s) obj;
        return Intrinsics.areEqual(this.LIZ, c490350J4s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c490350J4s.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c490350J4s.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c490350J4s.LIZLLL);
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
        sb.append("DownloadUrlResponse(downloadUrl=");
        sb.append(this.LIZ);
        sb.append(", preUrl=");
        sb.append(this.LIZIZ);
        sb.append(", taskId=");
        sb.append(this.LIZJ);
        sb.append(", title=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C490350J4s() {
        this(null, "minigame_page", null, "");
    }

    public C490350J4s(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
