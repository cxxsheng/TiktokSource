package com.bytedance.android.live.platformplayer.api;

/* loaded from: classes23.dex */
public interface ILivePlatformPlayerPhoneStateReceiver {

    /* loaded from: classes3.dex */
    public interface OnPhoneStateListener {
        void onModeChanged(int i);

        void onPhoneStateChangeListener(int i);
    }

    void listen();

    void unListen();
}
