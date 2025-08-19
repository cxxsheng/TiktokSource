package com.byted.mgl.merge.service.api.privacy.audio;

import android.media.AudioRecord;

/* loaded from: classes30.dex */
public interface IPrivacyAudio {
    void release(AudioRecord audioRecord, String str);

    void startRecording(AudioRecord audioRecord, String str);

    void stop(AudioRecord audioRecord, String str);
}
