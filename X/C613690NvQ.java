package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NvQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613690NvQ {

    @SerializedName("room_id")
    public final String LIZ;

    @SerializedName("stream_data")
    public final String LIZIZ;

    @SerializedName("qualities")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C613690NvQ)) {
            return false;
        }
        C613690NvQ c613690NvQ = (C613690NvQ) obj;
        return Intrinsics.areEqual(this.LIZ, c613690NvQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c613690NvQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c613690NvQ.LIZJ);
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
        sb.append("MallLiveData(roomID=");
        sb.append(this.LIZ);
        sb.append(", streamData=");
        sb.append(this.LIZIZ);
        sb.append(", qualities=");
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

    public C613690NvQ() {
        this("0", "", null);
    }

    public C613690NvQ(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
