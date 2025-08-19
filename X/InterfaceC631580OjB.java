package X;

import com.bytedance.ieslivestreamsdk.audio.AudioDeviceModule;

/* renamed from: X.0OjB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC631580OjB {
    void enableAudioStrangPlayerMode(boolean z);

    void enableAudioStrangeVoice(boolean z);

    void initAudioDrivePicture();

    void initAudioStrangeVoice(AudioDeviceModule.AudioRenderSink audioRenderSink);

    void pauseAudioDrivePicture(boolean z);

    void startAudioDrivePicture(AudioDeviceModule.AudioRenderSink audioRenderSink, boolean z, boolean z2, boolean z3, boolean z4, float f, float f2);

    void stopAudioDrivePicture();

    void updateAudioDrivePicture(boolean z, boolean z2, boolean z3, boolean z4);

    void updateAudioDrivePicture(boolean z, boolean z2, boolean z3, boolean z4, float f, float f2);
}
