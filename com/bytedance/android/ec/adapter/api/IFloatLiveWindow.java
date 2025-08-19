package com.bytedance.android.ec.adapter.api;

/* loaded from: classes16.dex */
public interface IFloatLiveWindow {

    public static final class DefaultImpls {
        public static void finish(IFloatLiveWindow iFloatLiveWindow) {
        }

        public static boolean isAutoFloatEnable(IFloatLiveWindow iFloatLiveWindow) {
            return true;
        }
    }

    void finish();

    boolean isAutoFloatEnable();
}
