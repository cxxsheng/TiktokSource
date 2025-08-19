package com.byted.cast.sink.api;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class CastInfo {
    public int audioSessionId;
    public int castType;
    public String clientID;
    public boolean handleInside;
    public int infoType;
    public String mediaAlbum;
    public String mediaAlbumUrl;
    public String mediaArtist;
    public String mediaTitle;
    public int mimeType;
    public int protocol;
    public int rotation;
    public SizeInfo sizeInfo;
    public int sourceDeviceType;
    public StartInfo startInfo;
    public double startPosition;
    public StopInfo stopInfo;
    public String token;
    public String url;

    public static class SizeInfo {
        public int height;
        public int width;
    }

    public static class StartInfo {
        public int bitRate;
        public int frameRate;
        public int height;
        public int type;
        public int width;
    }

    public static class StopInfo {
        public int stopDetail;
        public int stopReason;

        public StopInfo(int i, int i2) {
            this.stopReason = i;
            this.stopDetail = i2;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StopInfo{stopReason=");
            sb.append(this.stopReason);
            sb.append(", stopDetail=");
            sb.append(this.stopDetail);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public CastInfo() {
        this.handleInside = true;
        this.sourceDeviceType = -1;
    }

    public CastInfo(CastInfo castInfo) {
        this.handleInside = true;
        this.sourceDeviceType = -1;
        this.castType = castInfo.castType;
        this.protocol = castInfo.protocol;
        this.mimeType = castInfo.mimeType;
        this.rotation = castInfo.rotation;
        this.handleInside = true;
        this.clientID = castInfo.clientID;
        this.audioSessionId = castInfo.audioSessionId;
        this.infoType = castInfo.infoType;
        this.sourceDeviceType = castInfo.sourceDeviceType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CastInfo{clientID='");
        sb.append(this.clientID);
        sb.append('\'');
        sb.append(", token='");
        sb.append(this.token);
        sb.append('\'');
        sb.append(", stopInfo=");
        sb.append(this.stopInfo);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
