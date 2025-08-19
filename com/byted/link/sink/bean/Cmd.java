package com.byted.link.sink.bean;

import com.byted.cast.common.bean.DanmakuBean;
import com.byted.cast.common.bean.DramaBean;
import com.byted.cast.common.bean.Resolution;
import com.byted.cast.common.bean.SourceDeviceInfo;
import com.byted.cast.common.bean.Speed;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class Cmd {
    public String aesIV;
    public String aesKey;
    public int bullet;
    public String cmd;
    public String connectID;
    public DanmakuBean danmakuSetting;
    public SourceDeviceInfo deviceInfo;
    public String dramaId;
    public DramaBean[] dramaList;
    public String getMediaAlbumUrl;
    public String header;
    public String insertBeforeDramaId;
    public String ip;
    public int loopMode;
    public String mediaAlbum;
    public String mediaArtist;
    public String mediaTitle;
    public String message;
    public int mimeType;
    public String name;
    public int port;
    public int position;
    public String protocols;
    public int repeatMode;
    public Resolution resolution;
    public String sourceExtra;
    public String sourceIp;
    public float speed;
    public Speed speedInfo;
    public long startPosition;
    public int tag;
    public String types;
    public String url;
    public int version;
    public int volume;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cmd{cmd=");
        sb.append(this.cmd);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", ip=");
        sb.append(this.ip);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }
}
