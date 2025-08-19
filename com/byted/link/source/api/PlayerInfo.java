package com.byted.link.source.api;

import com.byted.cast.common.bean.DramaBean;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* loaded from: classes43.dex */
public class PlayerInfo {
    public String aesIV;
    public String aesKey;
    public int bullet;
    public DramaBean[] dramaList;
    public String header;
    public String localPath;
    public int loopMode;
    public String mediaAlbum;
    public String mediaAlbumUrl;
    public String mediaArtist;
    public String mediaTitle;
    public BDLinkServiceInfo serviceInfo;
    public float speed;
    public String startDramaId;
    public long startPosition;
    public int tag;
    public int type;
    public String url;

    public String getAesIV() {
        return this.aesIV;
    }

    public String getAesKey() {
        return this.aesKey;
    }

    public int getBullet() {
        return this.bullet;
    }

    public DramaBean[] getDramaList() {
        return this.dramaList;
    }

    public String getHeader() {
        return this.header;
    }

    public String getLocalPath() {
        return this.localPath;
    }

    public int getLoopMode() {
        return this.loopMode;
    }

    public String getMediaAlbum() {
        return this.mediaAlbum;
    }

    public String getMediaAlbumUrl() {
        return this.mediaAlbumUrl;
    }

    public String getMediaArtist() {
        return this.mediaArtist;
    }

    public String getMediaTitle() {
        return this.mediaTitle;
    }

    public BDLinkServiceInfo getServiceInfo() {
        return this.serviceInfo;
    }

    public float getSpeed() {
        return this.speed;
    }

    public String getStartDramaId() {
        return this.startDramaId;
    }

    public long getStartPosition() {
        return this.startPosition;
    }

    public int getTag() {
        return this.tag;
    }

    public int getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerInfo{url='");
        sb.append(this.url);
        sb.append('\'');
        sb.append(", localPath='");
        sb.append(this.localPath);
        sb.append('\'');
        sb.append(", serviceInfo=");
        sb.append(this.serviceInfo);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", startPosition=");
        sb.append(this.startPosition);
        sb.append(", mediaTitle='");
        sb.append(this.mediaTitle);
        sb.append('\'');
        sb.append(", mediaArtist='");
        sb.append(this.mediaArtist);
        sb.append('\'');
        sb.append(", mediaAlbum='");
        sb.append(this.mediaAlbum);
        sb.append('\'');
        sb.append(", mediaAlbumUrl='");
        sb.append(this.mediaAlbumUrl);
        sb.append('\'');
        sb.append(", loopMode=");
        sb.append(this.loopMode);
        sb.append(", aesKey='");
        sb.append(this.aesKey);
        sb.append('\'');
        sb.append(", aesIV='");
        sb.append(this.aesIV);
        sb.append('\'');
        sb.append(", speed=");
        sb.append(this.speed);
        sb.append(", bullet=");
        sb.append(this.bullet);
        sb.append(", header='");
        sb.append(this.header);
        sb.append('\'');
        sb.append(", tag=");
        sb.append(this.tag);
        sb.append(", dramaList=");
        sb.append(Arrays.toString(this.dramaList));
        sb.append(", startDramaId='");
        sb.append(this.startDramaId);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAesIV(String str) {
        this.aesIV = str;
    }

    public void setAesKey(String str) {
        this.aesKey = str;
    }

    public void setBullet(int i) {
        this.bullet = i;
    }

    public void setDramaList(DramaBean[] dramaBeanArr) {
        this.dramaList = dramaBeanArr;
    }

    public void setHeader(String str) {
        this.header = str;
    }

    public void setLocalPath(String str) {
        this.localPath = str;
    }

    public void setLoopMode(int i) {
        this.loopMode = i;
    }

    public void setMediaAlbum(String str) {
        this.mediaAlbum = str;
    }

    public void setMediaAlbumUrl(String str) {
        this.mediaAlbumUrl = str;
    }

    public void setMediaArtist(String str) {
        this.mediaArtist = str;
    }

    public void setMediaTitle(String str) {
        this.mediaTitle = str;
    }

    public void setServiceInfo(BDLinkServiceInfo bDLinkServiceInfo) {
        this.serviceInfo = bDLinkServiceInfo;
    }

    public void setSpeed(float f) {
        this.speed = f;
    }

    public void setStartDramaId(String str) {
        this.startDramaId = str;
    }

    public void setStartPosition(long j) {
        this.startPosition = j;
    }

    public void setTag(int i) {
        this.tag = i;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setStartPosition(long j, int i) {
        this.startPosition = j;
        this.tag = i;
    }
}
