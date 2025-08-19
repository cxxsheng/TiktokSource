package com.bytedance.android.gamecp.base.core.service.depend;

/* loaded from: classes35.dex */
public interface IGameDownloadListener {
    void LJIJJ(int i);

    void LJJI(String str);

    void LJJLIIIIJ(ProgressData progressData);

    void LJJLIIIJJI(ProgressData progressData);

    void LLJJ(int i);

    void R(int i);

    void onCancel();

    void onError(int i);

    void onInstalled(InstalledFinishData installedFinishData);

    void onReady();

    void onUpdate();
}
