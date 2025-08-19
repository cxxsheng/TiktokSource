package X;

import com.bytedance.android.ec.model.playback.ECReplayVideo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.ec.model.playback.ExplainReplaySubTitle;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OFQ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OFQ {
    public final ExplainPlaybackVideoInfo LIZ;
    public final ECReplayVideo LIZIZ;
    public final int LIZJ;
    public final List<ExplainReplaySubTitle> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OFQ)) {
            return false;
        }
        C0OFQ c0ofq = (C0OFQ) obj;
        return Intrinsics.areEqual(this.LIZ, c0ofq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ofq.LIZIZ) && this.LIZJ == c0ofq.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0ofq.LIZLLL);
    }

    public final int hashCode() {
        ExplainPlaybackVideoInfo explainPlaybackVideoInfo = this.LIZ;
        int iHashCode = (explainPlaybackVideoInfo == null ? 0 : explainPlaybackVideoInfo.hashCode()) * 31;
        ECReplayVideo eCReplayVideo = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (eCReplayVideo == null ? 0 : eCReplayVideo.hashCode())) * 31) + this.LIZJ) * 31;
        List<ExplainReplaySubTitle> list = this.LIZLLL;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoInfoEntity(videoInfo=");
        sb.append(this.LIZ);
        sb.append(", videoInfoV2=");
        sb.append(this.LIZIZ);
        sb.append(", replayVideoStartTime=");
        sb.append(this.LIZJ);
        sb.append(", subTitle=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0OFQ(ExplainPlaybackVideoInfo explainPlaybackVideoInfo, ECReplayVideo eCReplayVideo, int i, List<ExplainReplaySubTitle> list) {
        this.LIZ = explainPlaybackVideoInfo;
        this.LIZIZ = eCReplayVideo;
        this.LIZJ = i;
        this.LIZLLL = list;
    }
}
