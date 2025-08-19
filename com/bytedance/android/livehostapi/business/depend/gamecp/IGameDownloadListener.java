package com.bytedance.android.livehostapi.business.depend.gamecp;

/* loaded from: classes35.dex */
public interface IGameDownloadListener {
    void LIZ(ProgressData progressData);

    void LIZIZ(ProgressData progressData);

    void LJIJJ(int i);

    void LJJI(String str);

    void onCancel();

    void onError(int i);

    void onInstalled(InstalledFinishData installedFinishData);

    void onReady();

    void onUpdate();
}
