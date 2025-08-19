package com.byted.cast.common.bean;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class MediaAssetBean {
    public String agentType;
    public String album;
    public String albumArtUrl;
    public String artist;
    public int audioTrack;
    public List<String> audioTrackList;
    public String cencKey;
    public String codec;
    public int commentCount;
    public String creator;
    public String customDlnaXmlElement;
    public String danmakuUrl;
    public String desc;
    public int diggCount;
    public long duration;
    public String extra;
    public String genre;
    public boolean isLike;
    public String lyrics;
    public int mediaType;
    public String mimeType;
    public int oversea;
    public String publisher;
    public String sceneId;
    public SkipInfo skipInfo;
    public long startPosition;
    public String storageMedium;
    public Subtitle subtitle;
    public String title;
    public String vid;
    public String writeStatus;

    public String getAgentType() {
        return this.agentType;
    }

    public String getAlbum() {
        return this.album;
    }

    public String getAlbumArtUrl() {
        return this.albumArtUrl;
    }

    public String getArtist() {
        return this.artist;
    }

    public int getAudioTrack() {
        return this.audioTrack;
    }

    public List<String> getAudioTrackList() {
        return this.audioTrackList;
    }

    public String getCencKey() {
        return this.cencKey;
    }

    public String getCodec() {
        return this.codec;
    }

    public int getCommentCount() {
        return this.commentCount;
    }

    public String getCreator() {
        return this.creator;
    }

    public String getCustomDlnaXmlElement() {
        return this.customDlnaXmlElement;
    }

    public String getDanmakuUrl() {
        return this.danmakuUrl;
    }

    public String getDesc() {
        return this.desc;
    }

    public int getDiggCount() {
        return this.diggCount;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getExtra() {
        return this.extra;
    }

    public String getLyrics() {
        return this.lyrics;
    }

    public int getMediaType() {
        return this.mediaType;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public int getOversea() {
        return this.oversea;
    }

    public String getPublisher() {
        return this.publisher;
    }

    public String getSceneId() {
        return this.sceneId;
    }

    public SkipInfo getSkipInfo() {
        return this.skipInfo;
    }

    public long getStartPosition() {
        return this.startPosition;
    }

    public Subtitle getSubtitle() {
        return this.subtitle;
    }

    public String getTitle() {
        return this.title;
    }

    public String getVid() {
        return this.vid;
    }

    public boolean isLike() {
        return this.isLike;
    }

    public JSONObject encode() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("dc:title", this.title);
            jSONObject.put("dc:creator", this.creator);
            jSONObject.put("dc:publisher", this.publisher);
            jSONObject.put("upnp:artist", this.artist);
            jSONObject.put("upnp:album", this.album);
            jSONObject.put("upnp:albumArtURI", this.albumArtUrl);
            jSONObject.put("upnp:storageMedium", this.storageMedium);
            jSONObject.put("upnp:writeStatus", this.writeStatus);
            jSONObject.put("upnp:genre", this.genre);
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return jSONObject;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaAssetBean{vid='");
        sb.append(this.vid);
        sb.append('\'');
        sb.append(", title='");
        sb.append(this.title);
        sb.append('\'');
        sb.append(", desc='");
        sb.append(this.desc);
        sb.append('\'');
        sb.append(", creator='");
        sb.append(this.creator);
        sb.append('\'');
        sb.append(", artist='");
        sb.append(this.artist);
        sb.append('\'');
        sb.append(", album='");
        sb.append(this.album);
        sb.append('\'');
        sb.append(", albumArtURI='");
        sb.append(this.albumArtUrl);
        sb.append('\'');
        sb.append(", danmakuUrl='");
        sb.append(this.danmakuUrl);
        sb.append('\'');
        sb.append(", lyrics='");
        sb.append(this.lyrics);
        sb.append('\'');
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", isLike=");
        sb.append(this.isLike);
        sb.append(", diggCount=");
        sb.append(this.diggCount);
        sb.append(", commentCount=");
        sb.append(this.commentCount);
        sb.append(", mimeType='");
        sb.append(this.mimeType);
        sb.append('\'');
        sb.append(", mediaType=");
        sb.append(this.mediaType);
        sb.append(", startPosition=");
        sb.append(this.startPosition);
        sb.append(", publisher='");
        sb.append(this.publisher);
        sb.append('\'');
        sb.append(", customDlnaXmlElement='");
        sb.append(this.customDlnaXmlElement);
        sb.append('\'');
        sb.append(", extra='");
        sb.append(this.extra);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAgentType(String str) {
        this.agentType = str;
    }

    public void setAlbum(String str) {
        this.album = str;
    }

    public void setAlbumArtUrl(String str) {
        this.albumArtUrl = str;
    }

    public void setArtist(String str) {
        this.artist = str;
    }

    public void setAudioTrack(int i) {
        this.audioTrack = i;
    }

    public void setAudioTrackList(List<String> list) {
        this.audioTrackList = list;
    }

    public void setCencKey(String str) {
        this.cencKey = str;
    }

    public void setCodec(String str) {
        this.codec = str;
    }

    public void setCommentCount(int i) {
        this.commentCount = i;
    }

    public void setCreator(String str) {
        this.creator = str;
    }

    public void setCustomDlnaXmlElement(String str) {
        this.customDlnaXmlElement = str;
    }

    public void setDanmakuUrl(String str) {
        this.danmakuUrl = str;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setDiggCount(int i) {
        this.diggCount = i;
    }

    public void setDuration(long j) {
        this.duration = j;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setLike(boolean z) {
        this.isLike = z;
    }

    public void setLyrics(String str) {
        this.lyrics = str;
    }

    public void setMediaType(int i) {
        this.mediaType = i;
    }

    public void setMimeType(String str) {
        this.mimeType = str;
    }

    public void setOversea(int i) {
        this.oversea = i;
    }

    public void setPublisher(String str) {
        this.publisher = str;
    }

    public void setSceneId(String str) {
        this.sceneId = str;
    }

    public void setSkipInfo(SkipInfo skipInfo) {
        this.skipInfo = skipInfo;
    }

    public void setStartPosition(long j) {
        this.startPosition = j;
    }

    public void setSubtitle(Subtitle subtitle) {
        this.subtitle = subtitle;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setVid(String str) {
        this.vid = str;
    }
}
