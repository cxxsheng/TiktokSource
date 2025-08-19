package com.bytedance.android.ad.sheo.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SHVideoParams {
    public boolean autoPlay;
    public boolean autoPrepare;
    public int cacheSize;
    public float initTime;
    public boolean loop;
    public boolean muted;
    public String videoModel = "";
    public String videoId = "";
    public String token = "";
    public String domain = "";
    public String playUrl = "";
    public String preloadKey = "";
    public String tag = "";
    public String subTag = "";
    public SHVideoDisplayMode displayMode = SHVideoDisplayMode.AspectFit;

    public final boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final boolean getAutoPrepare() {
        return this.autoPrepare;
    }

    public final int getCacheSize() {
        return this.cacheSize;
    }

    public final SHVideoDisplayMode getDisplayMode() {
        return this.displayMode;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final float getInitTime() {
        return this.initTime;
    }

    public final boolean getLoop() {
        return this.loop;
    }

    public final boolean getMuted() {
        return this.muted;
    }

    public final String getPlayUrl() {
        return this.playUrl;
    }

    public final String getPreloadKey() {
        return this.preloadKey;
    }

    public final String getSubTag() {
        return this.subTag;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final String getVideoModel() {
        return this.videoModel;
    }

    public final void setAutoPlay(boolean z) {
        this.autoPlay = z;
    }

    public final void setAutoPrepare(boolean z) {
        this.autoPrepare = z;
    }

    public final void setCacheSize(int i) {
        this.cacheSize = i;
    }

    public final void setInitTime(float f) {
        this.initTime = f;
    }

    public final void setLoop(boolean z) {
        this.loop = z;
    }

    public final void setMuted(boolean z) {
        this.muted = z;
    }

    public final void setDisplayMode(SHVideoDisplayMode sHVideoDisplayMode) {
        Intrinsics.checkNotNullParameter(sHVideoDisplayMode, "<set-?>");
        this.displayMode = sHVideoDisplayMode;
    }

    public final void setDomain(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.domain = str;
    }

    public final void setPlayUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.playUrl = str;
    }

    public final void setPreloadKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.preloadKey = str;
    }

    public final void setSubTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subTag = str;
    }

    public final void setTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tag = str;
    }

    public final void setToken(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.token = str;
    }

    public final void setVideoId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoId = str;
    }

    public final void setVideoModel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoModel = str;
    }
}
