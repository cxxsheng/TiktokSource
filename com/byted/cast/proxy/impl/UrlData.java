package com.byted.cast.proxy.impl;

/* loaded from: classes41.dex */
public class UrlData {
    public String iv;
    public String mediaType;
    public String originUrl;
    public String outputResolution;
    public String token;

    public String getIv() {
        return this.iv;
    }

    public String getMediaType() {
        return this.mediaType;
    }

    public String getOriginUrl() {
        return this.originUrl;
    }

    public String getOutputResolution() {
        return this.outputResolution;
    }

    public String getToken() {
        return this.token;
    }

    public UrlData deepCopy() {
        return new UrlData(this.originUrl, this.token, this.iv, this.mediaType, this.outputResolution);
    }

    public void setIv(String str) {
        this.iv = str;
    }

    public void setMediaType(String str) {
        this.mediaType = str;
    }

    public void setOriginUrl(String str) {
        this.originUrl = str;
    }

    public void setOutputResolution(String str) {
        this.outputResolution = str;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public UrlData(String str, String str2, String str3, String str4, String str5) {
        this.originUrl = str;
        this.token = str2;
        this.iv = str3;
        this.mediaType = str4;
        this.outputResolution = str5;
    }
}
