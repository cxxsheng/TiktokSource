package com.byted.mgl.merge.service.api.privacy.media;

import android.media.MediaRecorder;

/* loaded from: classes8.dex */
public interface IPrivacyMedia {
    void release(MediaRecorder mediaRecorder, String str);

    void start(MediaRecorder mediaRecorder, String str);

    void stop(MediaRecorder mediaRecorder, String str);
}
