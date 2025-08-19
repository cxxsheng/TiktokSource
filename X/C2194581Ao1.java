package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.music.model.MusicDiversion;
import com.ss.android.ugc.aweme.music.model.MusicPreviewInfoStruct;
import com.ss.android.ugc.aweme.player.queue.MediaQuality;
import com.ss.android.ugc.aweme.player.queue.MediaType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ao1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2194581Ao1 {
    public InterfaceC2195631Api cacheInfo;
    public final Long dspStatus;
    public final long duration;
    public boolean isErrorRetry;
    public boolean isInPlaylist;
    public Float loudness;
    public final MusicDiversion musicDiversion;
    public final String originMusicId;
    public Float peak;
    public final long playDuration;
    public final MusicPreviewInfoStruct previewInfoStruct;
    public C1920200zxX riskInfo;
    public String sourceQueue;
    public Float targetLoudness;
    public final String id = "";
    public String playUri = "";
    public List<String> playUrl = new ArrayList();
    public final String coverUrl = "";
    public final String songName = "";
    public final String artistName = "";
    public final String albumName = "";
    public MediaQuality selectQuality = MediaQuality.AUDIO_DEFAULT;
    public MediaType mediaType = MediaType.DEFAULT;
    public final long createTime = SystemClock.elapsedRealtime();
    public final boolean reallyPlayable = true;

    public String getAlbumName() {
        return this.albumName;
    }

    public String getArtistName() {
        return this.artistName;
    }

    public final InterfaceC2195631Api getCacheInfo() {
        return this.cacheInfo;
    }

    public String getCoverUrl() {
        return this.coverUrl;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    public Long getDspStatus() {
        return this.dspStatus;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getId() {
        return this.id;
    }

    public final Float getLoudness() {
        return this.loudness;
    }

    public final MediaType getMediaType() {
        return this.mediaType;
    }

    public MusicDiversion getMusicDiversion() {
        return this.musicDiversion;
    }

    public String getOriginMusicId() {
        return this.originMusicId;
    }

    public final Float getPeak() {
        return this.peak;
    }

    public long getPlayDuration() {
        return this.playDuration;
    }

    public String getPlayUri() {
        return this.playUri;
    }

    public List<String> getPlayUrl() {
        return this.playUrl;
    }

    public MusicPreviewInfoStruct getPreviewInfoStruct() {
        return this.previewInfoStruct;
    }

    public boolean getReallyPlayable() {
        return this.reallyPlayable;
    }

    public final C1920200zxX getRiskInfo() {
        return this.riskInfo;
    }

    public final MediaQuality getSelectQuality() {
        return this.selectQuality;
    }

    public String getSongName() {
        return this.songName;
    }

    public String getSourceQueue() {
        return this.sourceQueue;
    }

    public final Float getTargetLoudness() {
        return this.targetLoudness;
    }

    public final boolean isErrorRetry() {
        return this.isErrorRetry;
    }

    public boolean isInPlaylist() {
        return this.isInPlaylist;
    }

    public Map<String, String> getExtras() {
        return new HashMap();
    }

    public HashMap<String, String> getLoggerExtras() {
        return new HashMap<>();
    }

    public final long getDisplayDuration() {
        if (getPlayDuration() > 0) {
            return getPlayDuration();
        }
        return getDuration();
    }

    public final void setCacheInfo(InterfaceC2195631Api interfaceC2195631Api) {
        this.cacheInfo = interfaceC2195631Api;
    }

    public final void setErrorRetry(boolean z) {
        this.isErrorRetry = z;
    }

    public void setInPlaylist(boolean z) {
        this.isInPlaylist = z;
    }

    public final void setLoudness(Float f) {
        this.loudness = f;
    }

    public final void setPeak(Float f) {
        this.peak = f;
    }

    public void setPlayUrl(List<String> list) {
        this.playUrl = list;
    }

    public final void setRiskInfo(C1920200zxX c1920200zxX) {
        this.riskInfo = c1920200zxX;
    }

    public void setSourceQueue(String str) {
        this.sourceQueue = str;
    }

    public final void setTargetLoudness(Float f) {
        this.targetLoudness = f;
    }

    public final void setMediaType(MediaType mediaType) {
        Intrinsics.checkNotNullParameter(mediaType, "<set-?>");
        this.mediaType = mediaType;
    }

    public void setPlayUri(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.playUri = str;
    }

    public final void setSelectQuality(MediaQuality mediaQuality) {
        Intrinsics.checkNotNullParameter(mediaQuality, "<set-?>");
        this.selectQuality = mediaQuality;
    }
}
