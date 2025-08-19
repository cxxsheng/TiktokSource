package X;

import com.bytedance.android.ec.model.playback.ECReplayVideo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackRequest;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.ec.model.playback.ExplainReplaySubTitle;
import com.bytedance.android.ec.model.playback.LogExtraData;
import com.bytedance.android.ec.model.playback.PlaybackEventExtraData;
import com.bytedance.android.livesdk.livecommerce.playback.applog.ExplainPlayBackPDPEntryLogExtra;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OFk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C620530OFk {
    public static final /* synthetic */ int LJIIJ = 0;
    public final ExplainPlaybackRequest LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final LogExtraData LIZLLL;
    public final PlaybackEventExtraData LJ;
    public final ExplainPlayBackPDPEntryLogExtra LJFF;
    public final String LJI;
    public final ExplainPlaybackVideoInfo LJII;
    public final ECReplayVideo LJIIIIZZ;
    public final List<ExplainReplaySubTitle> LJIIIZ;

    public C620530OFk() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C620530OFk)) {
            return false;
        }
        C620530OFk c620530OFk = (C620530OFk) obj;
        return Intrinsics.areEqual(this.LIZ, c620530OFk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c620530OFk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c620530OFk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c620530OFk.LIZLLL) && Intrinsics.areEqual(this.LJ, c620530OFk.LJ) && Intrinsics.areEqual(this.LJFF, c620530OFk.LJFF) && Intrinsics.areEqual(this.LJI, c620530OFk.LJI) && Intrinsics.areEqual(this.LJII, c620530OFk.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c620530OFk.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c620530OFk.LJIIIZ);
    }

    public final int hashCode() {
        ExplainPlaybackRequest explainPlaybackRequest = this.LIZ;
        int iHashCode = (explainPlaybackRequest == null ? 0 : explainPlaybackRequest.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LogExtraData logExtraData = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (logExtraData == null ? 0 : logExtraData.hashCode())) * 31;
        PlaybackEventExtraData playbackEventExtraData = this.LJ;
        int iHashCode5 = (iHashCode4 + (playbackEventExtraData == null ? 0 : playbackEventExtraData.hashCode())) * 31;
        ExplainPlayBackPDPEntryLogExtra explainPlayBackPDPEntryLogExtra = this.LJFF;
        int iHashCode6 = (iHashCode5 + (explainPlayBackPDPEntryLogExtra == null ? 0 : explainPlayBackPDPEntryLogExtra.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ExplainPlaybackVideoInfo explainPlaybackVideoInfo = this.LJII;
        int iHashCode8 = (iHashCode7 + (explainPlaybackVideoInfo == null ? 0 : explainPlaybackVideoInfo.hashCode())) * 31;
        ECReplayVideo eCReplayVideo = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (eCReplayVideo == null ? 0 : eCReplayVideo.hashCode())) * 31;
        List<ExplainReplaySubTitle> list = this.LJIIIZ;
        return iHashCode9 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExplainPlaybackOriginParams(explainPlaybackRequest=");
        sb.append(this.LIZ);
        sb.append(", adLogExtra=");
        sb.append(this.LIZIZ);
        sb.append(", entranceInfoString=");
        sb.append(this.LIZJ);
        sb.append(", logExtraData=");
        sb.append(this.LIZLLL);
        sb.append(", playbackExtraData=");
        sb.append(this.LJ);
        sb.append(", pdpEntryLogExtra=");
        sb.append(this.LJFF);
        sb.append(", tracker=");
        sb.append(this.LJI);
        sb.append(", carriedVideoInfo=");
        sb.append(this.LJII);
        sb.append(", carriedVideoMbrInfo=");
        sb.append(this.LJIIIIZZ);
        sb.append(", carriedVideoSubTitle=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C620530OFk(ExplainPlaybackRequest explainPlaybackRequest, String str, String str2, LogExtraData logExtraData, PlaybackEventExtraData playbackEventExtraData, ExplainPlayBackPDPEntryLogExtra explainPlayBackPDPEntryLogExtra, String str3, ExplainPlaybackVideoInfo explainPlaybackVideoInfo, ECReplayVideo eCReplayVideo, List list, int i) {
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        playbackEventExtraData = (i & 16) != 0 ? null : playbackEventExtraData;
        explainPlayBackPDPEntryLogExtra = (i & 32) != 0 ? null : explainPlayBackPDPEntryLogExtra;
        str3 = (i & 64) != 0 ? null : str3;
        explainPlaybackVideoInfo = (i & 128) != 0 ? null : explainPlaybackVideoInfo;
        eCReplayVideo = (i & 256) != 0 ? null : eCReplayVideo;
        list = (i & 512) != 0 ? null : list;
        this.LIZ = explainPlaybackRequest;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = logExtraData;
        this.LJ = playbackEventExtraData;
        this.LJFF = explainPlayBackPDPEntryLogExtra;
        this.LJI = str3;
        this.LJII = explainPlaybackVideoInfo;
        this.LJIIIIZZ = eCReplayVideo;
        this.LJIIIZ = list;
    }
}
