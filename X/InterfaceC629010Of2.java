package X;

import org.json.JSONObject;

/* renamed from: X.0Of2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC629010Of2 {
    C629190OfK LIZ();

    void LJFF(JSONObject jSONObject);

    void LJI(C628860Oen c628860Oen);

    void LLF(int i);

    long getAverageExposureTime();

    long getAvgFps();

    long getISOInfo();

    float getInCaptureRealFps();

    JSONObject getRealCameraStatus();

    int setExposureCompensation(float f);

    int setFocusAreas(int i, int i2, int i3, int i4);

    void startLiveOneKeyProcess();

    int startZoom(boolean z, float f);

    void stopCameraRhythmAlgorithm();

    void stopLiveOneKeyProcess();
}
