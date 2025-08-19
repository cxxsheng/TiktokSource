package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XFH, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XFH {

    @SerializedName("version")
    public final long LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("start_time")
    public final long LIZJ;

    @SerializedName("end_time")
    public final long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XFH)) {
            return false;
        }
        C0XFH c0xfh = (C0XFH) obj;
        return this.LIZ == c0xfh.LIZ && Intrinsics.areEqual(this.LIZIZ, c0xfh.LIZIZ) && this.LIZJ == c0xfh.LIZJ && this.LIZLLL == c0xfh.LIZLLL;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j2 = this.LIZJ;
        long j3 = this.LIZLLL;
        return ((((i + iHashCode) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) ((j3 >>> 32) ^ j3));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubTitleConfig(version=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", startTime=");
        sb.append(this.LIZJ);
        sb.append(", endTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public C0XFH() {
        this(0L, "", 0L, 0L);
    }

    public C0XFH(long j, String str, long j2, long j3) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = j2;
        this.LIZLLL = j3;
    }
}
