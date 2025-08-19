package com.bytedance.android.ec.model;

/* loaded from: classes16.dex */
public interface ECVideoFloatManagerListener {

    /* loaded from: classes53.dex */
    public static final class DefaultImpls {
        public static void onClick(ECVideoFloatManagerListener eCVideoFloatManagerListener) {
        }

        public static void onClose(ECVideoFloatManagerListener eCVideoFloatManagerListener, boolean z) {
        }

        public static void onMuteButtonClick(ECVideoFloatManagerListener eCVideoFloatManagerListener, boolean z) {
        }

        public static void onReturnClick(ECVideoFloatManagerListener eCVideoFloatManagerListener) {
        }

        public static void onShow(ECVideoFloatManagerListener eCVideoFloatManagerListener) {
        }
    }

    void onClick();

    void onClose(boolean z);

    void onMuteButtonClick(boolean z);

    void onReturnClick();

    void onShow();
}
