package com.bytedance.android.ad.sheo.behavior.video;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior;
import com.bytedance.android.ad.sheo.model.FullscreenMode;
import com.bytedance.android.ad.sheo.model.SHVideoDisplayMode;
import com.bytedance.android.ad.sheo.model.SHVideoParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SHVideoBehaviorWrapper<T extends View> implements SHVideoBehavior<T> {
    public final SHVideoBehavior<T> behavior;
    public FullscreenMode fullscreenMode;
    public boolean isPlaying;
    public boolean pauseOnHide;
    public String poster;
    public SHVideoParams videoParams;

    public final FullscreenMode getFullscreenMode$sheo_core_release() {
        return this.fullscreenMode;
    }

    public final boolean getPauseOnHide$sheo_core_release() {
        return this.pauseOnHide;
    }

    public final String getPoster$sheo_core_release() {
        return this.poster;
    }

    public final SHVideoParams getVideoParams$sheo_core_release() {
        return this.videoParams;
    }

    public final boolean isPlaying$sheo_core_release() {
        return this.isPlaying;
    }

    @Override // com.bytedance.android.ad.sheo.behavior.SHBehavior
    public void release() {
        this.behavior.release();
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void pause() {
        this.isPlaying = false;
        this.behavior.pause();
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void play() {
        this.isPlaying = true;
        this.behavior.play();
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void stop() {
        this.isPlaying = false;
        this.behavior.stop();
    }

    @Override // com.bytedance.android.ad.sheo.behavior.SHBehavior
    public void onViewCreated(T t2) {
        SHVideoBehavior.DefaultImpls.onViewCreated(this, t2);
    }

    public final void setPauseOnHide(boolean z) {
        this.pauseOnHide = z;
    }

    public final void setPauseOnHide$sheo_core_release(boolean z) {
        this.pauseOnHide = z;
    }

    public final void setPlaying$sheo_core_release(boolean z) {
        this.isPlaying = z;
    }

    public final void setFullscreenMode(FullscreenMode fullscreenMode) {
        Intrinsics.checkNotNullParameter(fullscreenMode, "fullscreenMode");
        this.fullscreenMode = fullscreenMode;
    }

    public final void setFullscreenMode$sheo_core_release(FullscreenMode fullscreenMode) {
        Intrinsics.checkNotNullParameter(fullscreenMode, "<set-?>");
        this.fullscreenMode = fullscreenMode;
    }

    public final void setPoster(String poster) {
        Intrinsics.checkNotNullParameter(poster, "poster");
        this.poster = poster;
    }

    public final void setPoster$sheo_core_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.poster = str;
    }

    public final void setVideoParams$sheo_core_release(SHVideoParams sHVideoParams) {
        Intrinsics.checkNotNullParameter(sHVideoParams, "<set-?>");
        this.videoParams = sHVideoParams;
    }

    @Override // com.bytedance.android.ad.sheo.behavior.SHBehavior
    public T createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.behavior.createView(context);
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void registerVideoStatusListeners(ISHVideoStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.behavior.registerVideoStatusListeners(listener);
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void setAutoPlay(boolean z) {
        this.videoParams.setAutoPlay(z);
        this.behavior.setAutoPlay(z);
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void setAutoPrepare(boolean z) {
        this.videoParams.setAutoPrepare(z);
        this.behavior.setAutoPrepare(z);
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void setCacheSize(int i) {
        this.videoParams.setCacheSize(i);
        this.behavior.setCacheSize(i);
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void setDisplayMode(SHVideoDisplayMode displayMode) {
        Intrinsics.checkNotNullParameter(displayMode, "displayMode");
        this.videoParams.setDisplayMode(displayMode);
        this.behavior.setDisplayMode(displayMode);
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void setInitTime(float f) {
        this.videoParams.setInitTime(f);
        this.behavior.setInitTime(f);
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void setLoop(boolean z) {
        this.videoParams.setLoop(z);
        this.behavior.setLoop(z);
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void setMuted(boolean z) {
        this.videoParams.setMuted(z);
        this.behavior.setMuted(z);
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void setPreloadKey(String preloadKey) {
        Intrinsics.checkNotNullParameter(preloadKey, "preloadKey");
        this.videoParams.setPreloadKey(preloadKey);
        this.behavior.setPreloadKey(preloadKey);
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void setSubTag(String subTag) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        this.videoParams.setSubTag(subTag);
        this.behavior.setSubTag(subTag);
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void setTag(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.videoParams.setTag(tag);
        this.behavior.setTag(tag);
    }

    @Override // com.bytedance.android.ad.sheo.behavior.video.SHVideoBehavior
    public void setVideoParams(SHVideoParams videoParams) {
        Intrinsics.checkNotNullParameter(videoParams, "videoParams");
        this.videoParams = videoParams;
        this.behavior.setVideoParams(videoParams);
    }

    public SHVideoBehaviorWrapper(SHVideoBehavior<T> behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        this.behavior = behavior;
        this.videoParams = new SHVideoParams();
        this.fullscreenMode = FullscreenMode.Landscape;
        this.poster = "";
    }
}
