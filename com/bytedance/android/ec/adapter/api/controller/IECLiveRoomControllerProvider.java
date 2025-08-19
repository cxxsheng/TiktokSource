package com.bytedance.android.ec.adapter.api.controller;

/* loaded from: classes46.dex */
public interface IECLiveRoomControllerProvider {
    String businessType();

    IECLiveRoomController getController(String str, String str2, String str3);

    IECStartLivePreviewController getStartLivePreviewController();

    void substituteClearLiveRoomController(String str, String str2);
}
