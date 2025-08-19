package com.byted.cast.proxy;

/* loaded from: classes41.dex */
public enum CastProxyMediaType {
    M3U8("m3u8"),
    FLV("flv"),
    MP4("mp4");

    public final String extension;

    public String getExtension() {
        return this.extension;
    }

    CastProxyMediaType(String str) {
        this.extension = str;
    }
}
