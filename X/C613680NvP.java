package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NvP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613680NvP {

    @SerializedName("room_id")
    public final String LIZ;

    @SerializedName("stream_data")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C613680NvP)) {
            return false;
        }
        C613680NvP c613680NvP = (C613680NvP) obj;
        return Intrinsics.areEqual(this.LIZ, c613680NvP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c613680NvP.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallLiveData(roomID=");
        sb.append(this.LIZ);
        sb.append(", streamData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C613680NvP() {
        this("0", "");
    }

    public C613680NvP(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
