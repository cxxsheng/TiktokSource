package com.bytedance.android.format.live.rips.api;

import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes46.dex */
public interface IFormatLiveAudioUiApi extends ExposeApi {
    boolean isSlideUpReleaseState();

    void notifyAlready60s();

    void onSpeechEngineStop(int i);

    void onSpeechRecognize(String str, boolean z, int i);

    void onTouch(View view, MotionEvent motionEvent);

    void setCountDownFrom10s(long j);

    void setVolumeLevel(float f);
}
