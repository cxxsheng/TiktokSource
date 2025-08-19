package X;

import com.livecore.base.tinyjson.annotations.Serialized;

/* renamed from: X.0OZU, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0OZU {

    @Serialized("delayScreenMicPackage")
    public int delayScreenMicPackage;

    @Serialized("audioUsingHighQuality")
    public boolean useHighQuality;

    @Serialized("audioCaptureDevice")
    public int device = 5;

    @Serialized("gameInnerVolume")
    public float gameInnerVolume = 0.1f;

    @Serialized("audioCaptureSample")
    public int sample = 44100;

    @Serialized("audioCaptureChannel")
    public int channel = 1;
    public int LIZ = 16;

    @Serialized("audioCaptureSampleOnVoIP")
    public int sampleOnVoIP = 16000;

    @Serialized("audioCaptureChannelOnVoIP")
    public int channelOnVoIP = 1;
}
