package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LC8, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LC8 {

    @SerializedName("publish_id")
    public long LIZ;

    @SerializedName("video_url")
    public String LIZIZ;

    @SerializedName("remain_time")
    public long LIZJ;

    @SerializedName("current_progress_percent")
    public long LIZLLL;

    @SerializedName("status")
    public int LJ;

    @SerializedName(MiPushMessage.KEY_TOPIC)
    public String LJFF;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LC8) {
            return CheckNpe.checkEqual(((C0LC8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GetPublishVideoProgressResponse:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C0LC8() {
        this(0L, "", 0L, 0L, 0, "");
    }

    public C0LC8(long j, String videoUrl, long j2, long j3, int i, String topic) {
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        Intrinsics.checkNotNullParameter(topic, "topic");
        this.LIZ = j;
        this.LIZIZ = videoUrl;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = i;
        this.LJFF = topic;
    }
}
