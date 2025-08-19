package cn.ever.cloud.android.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class VideoInfo {
    public final String assetId;
    public final VideoPlayInfo p360;
    public final VideoPlayInfo p480;
    public final VideoPlayInfo p720;
    public final int status;

    private Object[] getObjects() {
        return new Object[]{this.assetId, Integer.valueOf(this.status), this.p360, this.p480, this.p720};
    }

    public final VideoInfo copy(String assetId, int i, VideoPlayInfo videoPlayInfo, VideoPlayInfo videoPlayInfo2, VideoPlayInfo videoPlayInfo3) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        return new VideoInfo(assetId, i, videoPlayInfo, videoPlayInfo2, videoPlayInfo3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VideoInfo) {
            return CheckNpe.checkEqual(((VideoInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VideoInfo:%s,%s,%s,%s,%s", getObjects());
    }

    public final String getAssetId() {
        return this.assetId;
    }

    public final VideoPlayInfo getP360() {
        return this.p360;
    }

    public final VideoPlayInfo getP480() {
        return this.p480;
    }

    public final VideoPlayInfo getP720() {
        return this.p720;
    }

    public final int getStatus() {
        return this.status;
    }

    public VideoInfo(String assetId, int i, VideoPlayInfo videoPlayInfo, VideoPlayInfo videoPlayInfo2, VideoPlayInfo videoPlayInfo3) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        this.assetId = assetId;
        this.status = i;
        this.p360 = videoPlayInfo;
        this.p480 = videoPlayInfo2;
        this.p720 = videoPlayInfo3;
    }
}
