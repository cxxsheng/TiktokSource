package com.byted.cast.common.bean;

import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* loaded from: classes43.dex */
public class GetStateSetting {
    public int firstQueryStateDelayTime = LivePhotoEditExperiments.DEFAULT;
    public int queryStateInterval = 1000;
    public int queryStateErrorRetryCount = 10;
    public int queryStopStateRetryCount = 10;
    public boolean shouldStopStateTaskBeforePlay = true;

    public int getFirstQueryStateDelayTime() {
        return this.firstQueryStateDelayTime;
    }

    public int getQueryStateErrorRetryCount() {
        return this.queryStateErrorRetryCount;
    }

    public int getQueryStateInterval() {
        return this.queryStateInterval;
    }

    public int getQueryStopStateRetryCount() {
        return this.queryStopStateRetryCount;
    }

    public boolean isShouldStopStateTaskBeforePlay() {
        return this.shouldStopStateTaskBeforePlay;
    }

    public void setFirstQueryStateDelayTime(int i) {
        this.firstQueryStateDelayTime = i;
    }

    public void setQueryStateErrorRetryCount(int i) {
        this.queryStateErrorRetryCount = i;
    }

    public void setQueryStateInterval(int i) {
        this.queryStateInterval = i;
    }

    public void setQueryStopStateRetryCount(int i) {
        this.queryStopStateRetryCount = i;
    }

    public void setShouldStopStateTaskBeforePlay(boolean z) {
        this.shouldStopStateTaskBeforePlay = z;
    }
}
