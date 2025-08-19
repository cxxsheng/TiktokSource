package com.byted.cast.common.sink;

import android.os.Parcel;
import com.byted.cast.common.bean.MediaAssetBean;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class CastInfo {
    public String aesIV;
    public String aesKey;
    public int audioSessionId;
    public int castType;
    public String clientID;
    public ClientInfo clientInfo;
    public String connectID;
    public String danmaku;
    public String extra;
    public boolean handleInside;
    public String header;
    public int infoType;
    public String key;
    public String localPath;
    public String loopMode;
    public String mediaAlbum;
    public String mediaAlbumUrl;
    public String mediaArtist;
    public MediaAssetBean mediaAssetBean;
    public String mediaTitle;
    public int mimeType;
    public int protocol;
    public SizeInfo sizeInfo;
    public int sourceDeviceType;
    public String speed;
    public StartInfo startInfo;
    public long startPosition;
    public StopInfo stopInfo;
    public String url;

    public static class SizeInfo {
        public int height;
        public int width;

        public SizeInfo() {
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SizeInfo{width=");
            sb.append(this.width);
            sb.append(", height=");
            sb.append(this.height);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public SizeInfo(Parcel parcel) {
            this.width = parcel.readInt();
            this.height = parcel.readInt();
        }
    }

    public static class StartInfo {
        public int bitRate;
        public int frameRate;
        public int height;
        public long startTime;
        public int type;
        public int width;

        public StartInfo() {
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StartInfo{width=");
            sb.append(this.width);
            sb.append(", height=");
            sb.append(this.height);
            sb.append(", frameRate=");
            sb.append(this.frameRate);
            sb.append(", bitRate=");
            sb.append(this.bitRate);
            sb.append(", type=");
            sb.append(this.type);
            sb.append(", startTime=");
            sb.append(this.startTime);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public StartInfo(long j) {
            this.startTime = j;
        }

        public StartInfo(Parcel parcel) {
            this.width = parcel.readInt();
            this.height = parcel.readInt();
            this.frameRate = parcel.readInt();
            this.bitRate = parcel.readInt();
            this.type = parcel.readInt();
            this.startTime = parcel.readLong();
        }
    }

    public static class StopInfo {
        public int stopDetail;
        public int stopReason;
        public long stopTime;

        public StopInfo() {
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StopInfo{stopReason=");
            sb.append(this.stopReason);
            sb.append(", stopDetail=");
            sb.append(this.stopDetail);
            sb.append(", stopTime=");
            sb.append(this.stopTime);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public StopInfo(Parcel parcel) {
            this.stopReason = parcel.readInt();
            this.stopDetail = parcel.readInt();
            this.stopTime = parcel.readLong();
        }

        public StopInfo(int i, int i2) {
            this.stopReason = i;
            this.stopDetail = i2;
        }
    }

    public CastInfo() {
        this.handleInside = true;
        this.sourceDeviceType = -1;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CastInfo{key='");
        sb.append(this.key);
        sb.append('\'');
        sb.append(", url='");
        sb.append(this.url);
        sb.append('\'');
        sb.append(", castType=");
        sb.append(this.castType);
        sb.append(", protocol=");
        sb.append(this.protocol);
        sb.append(", mimeType=");
        sb.append(this.mimeType);
        sb.append(", handleInside=");
        sb.append(this.handleInside);
        sb.append(", startPosition=");
        sb.append(this.startPosition);
        sb.append(", clientID='");
        sb.append(this.clientID);
        sb.append('\'');
        sb.append(", connectID='");
        sb.append(this.connectID);
        sb.append('\'');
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
        sb.append(", mediaAssetBean=");
        sb.append(this.mediaAssetBean);
        sb.append(", audioSessionId=");
        sb.append(this.audioSessionId);
        sb.append(", infoType=");
        sb.append(this.infoType);
        sb.append(", sourceDeviceType=");
        sb.append(this.sourceDeviceType);
        sb.append(", header='");
        sb.append(this.header);
        sb.append('\'');
        sb.append(", aesKey='");
        sb.append(this.aesKey);
        sb.append('\'');
        sb.append(", aesIV='");
        sb.append(this.aesIV);
        sb.append('\'');
        sb.append(", startInfo=");
        sb.append(this.startInfo);
        sb.append(", stopInfo=");
        sb.append(this.stopInfo);
        sb.append(", sizeInfo=");
        sb.append(this.sizeInfo);
        sb.append(", clientInfo=");
        sb.append(this.clientInfo);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public CastInfo(CastInfo castInfo) {
        this.handleInside = true;
        this.sourceDeviceType = -1;
        this.key = castInfo.key;
        this.url = castInfo.url;
        this.castType = castInfo.castType;
        this.protocol = castInfo.protocol;
        this.mimeType = castInfo.mimeType;
        this.handleInside = castInfo.handleInside;
        this.mediaAssetBean = castInfo.mediaAssetBean;
        this.startPosition = castInfo.startPosition;
        this.clientID = castInfo.clientID;
        this.mediaTitle = castInfo.mediaTitle;
        this.mediaArtist = castInfo.mediaArtist;
        this.mediaAlbum = castInfo.mediaAlbum;
        this.mediaAlbumUrl = castInfo.mediaAlbumUrl;
        this.audioSessionId = castInfo.audioSessionId;
        this.infoType = castInfo.infoType;
        this.sourceDeviceType = castInfo.sourceDeviceType;
        this.header = castInfo.header;
        this.aesKey = castInfo.aesKey;
        this.aesIV = castInfo.aesIV;
        this.speed = castInfo.speed;
        this.danmaku = castInfo.danmaku;
        this.localPath = castInfo.localPath;
        this.loopMode = castInfo.loopMode;
        this.extra = castInfo.extra;
    }

    public CastInfo(Parcel parcel) {
        this.handleInside = true;
        this.sourceDeviceType = -1;
        this.key = parcel.readString();
        this.url = parcel.readString();
        this.castType = parcel.readInt();
        this.protocol = parcel.readInt();
        this.mimeType = parcel.readInt();
        this.handleInside = parcel.readByte() != 0;
        this.startPosition = parcel.readLong();
        this.clientID = parcel.readString();
        this.connectID = parcel.readString();
        this.mediaTitle = parcel.readString();
        this.mediaArtist = parcel.readString();
        this.mediaAlbum = parcel.readString();
        this.mediaAlbumUrl = parcel.readString();
        this.mediaAssetBean = (MediaAssetBean) parcel.readParcelable(MediaAssetBean.class.getClassLoader());
        this.audioSessionId = parcel.readInt();
        this.infoType = parcel.readInt();
        this.sourceDeviceType = parcel.readInt();
        this.header = parcel.readString();
        this.aesKey = parcel.readString();
        this.aesIV = parcel.readString();
        this.startInfo = (StartInfo) parcel.readParcelable(StartInfo.class.getClassLoader());
        this.stopInfo = (StopInfo) parcel.readParcelable(StopInfo.class.getClassLoader());
        this.sizeInfo = (SizeInfo) parcel.readParcelable(SizeInfo.class.getClassLoader());
    }
}
