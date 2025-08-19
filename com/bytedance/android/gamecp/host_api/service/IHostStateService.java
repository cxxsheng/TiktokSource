package com.bytedance.android.gamecp.host_api.service;

/* loaded from: classes35.dex */
public interface IHostStateService extends IBaseHostService {

    public interface OnNetworkStateListener {
        void onNetworkStateChanged(int i, int i2);
    }

    void registerNetworkStateListener(OnNetworkStateListener onNetworkStateListener);

    void unregisterNetworkStateListener(OnNetworkStateListener onNetworkStateListener);
}
