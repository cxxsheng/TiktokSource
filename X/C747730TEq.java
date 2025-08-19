package X;

import com.ss.android.ugc.aweme.shortvideo.videosync.data.model.VideoSyncData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ttm.player.MediaPlayer;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TEq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747730TEq {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final VideoSyncData LIZJ;

    public C747730TEq() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C747730TEq) {
            return CheckNpe.checkEqual(((C747730TEq) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoSyncSettingItemViewState:%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C747730TEq(int i) {
        this(false, false, new VideoSyncData(false, null, null, null, false, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME, null));
    }

    public C747730TEq(boolean z, boolean z2, VideoSyncData videoSyncData) {
        Intrinsics.checkNotNullParameter(videoSyncData, "videoSyncData");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = videoSyncData;
    }

    public static C747730TEq LIZ(C747730TEq c747730TEq, boolean z, boolean z2, VideoSyncData videoSyncData, int i) {
        if ((i & 1) != 0) {
            z = c747730TEq.LIZ;
        }
        if ((i & 2) != 0) {
            z2 = c747730TEq.LIZIZ;
        }
        if ((i & 4) != 0) {
            videoSyncData = c747730TEq.LIZJ;
        }
        c747730TEq.getClass();
        Intrinsics.checkNotNullParameter(videoSyncData, "videoSyncData");
        return new C747730TEq(z, z2, videoSyncData);
    }
}
