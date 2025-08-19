package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wal, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830200Wal {

    @SerializedName("entrance_id")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("left_icon")
    public final C829430WYw LIZJ;

    @SerializedName("schema")
    public final String LIZLLL;

    @SerializedName("empty_describe")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C830200Wal)) {
            return false;
        }
        C830200Wal c830200Wal = (C830200Wal) obj;
        return Intrinsics.areEqual(this.LIZ, c830200Wal.LIZ) && Intrinsics.areEqual(this.LIZIZ, c830200Wal.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c830200Wal.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c830200Wal.LIZLLL) && Intrinsics.areEqual(this.LJ, c830200Wal.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C829430WYw c829430WYw = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c829430WYw == null ? 0 : c829430WYw.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FootEntry(entranceId=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", leftIcon=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(", emptyDesc=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final C829430WYw LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C830200Wal() {
        this(null, null, null, null, null);
    }

    public C830200Wal(String str, String str2, C829430WYw c829430WYw, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c829430WYw;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
