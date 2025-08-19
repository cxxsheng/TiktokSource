package com.bytedance.android.ad.sdk.api.video;

import X.C21475018uH;
import X.C21479518v0;
import X.C643390P5i;
import android.view.View;

/* loaded from: classes40.dex */
public interface IAdVideoView {
    String getCurrentResolution();

    C643390P5i getCurrentVideoFormatInfo();

    C21479518v0 getCurrentVideoSRInfo();

    View getView();

    void mute(boolean z);

    void pause();

    void play();

    void release();

    void setDisplayMode(AdVideoDisplayMode adVideoDisplayMode);

    void setEntity(C21475018uH c21475018uH);

    void setSpeed(float f);

    void stop();
}
