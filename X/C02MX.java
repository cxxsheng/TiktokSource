package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.videosync.data.model.VideoSyncData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02MX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02MX {

    @SerializedName("data")
    public final VideoSyncData LIZ;

    @SerializedName("status_code")
    public final int LIZIZ;

    @SerializedName("status_msg")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02MX)) {
            return false;
        }
        C02MX c02mx = (C02MX) obj;
        return Intrinsics.areEqual(this.LIZ, c02mx.LIZ) && this.LIZIZ == c02mx.LIZIZ && Intrinsics.areEqual(this.LIZJ, c02mx.LIZJ);
    }

    public final int hashCode() {
        VideoSyncData videoSyncData = this.LIZ;
        int iHashCode = (((videoSyncData == null ? 0 : videoSyncData.hashCode()) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LimitAppGroupsResponse(data=");
        sb.append(this.LIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final VideoSyncData LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C02MX() {
        this(null, 0, null);
    }

    public C02MX(VideoSyncData videoSyncData, int i, String str) {
        this.LIZ = videoSyncData;
        this.LIZIZ = i;
        this.LIZJ = str;
    }
}
