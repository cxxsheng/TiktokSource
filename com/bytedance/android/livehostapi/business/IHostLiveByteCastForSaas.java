package com.bytedance.android.livehostapi.business;

import android.view.View;

/* loaded from: classes34.dex */
public interface IHostLiveByteCastForSaas {

    /* renamed from: com.bytedance.android.livehostapi.business.IHostLiveByteCastForSaas$-CC, reason: invalid class name */
    /* loaded from: classes44.dex */
    public final /* synthetic */ class CC {
        public static boolean $default$enable(IHostLiveByteCastForSaas iHostLiveByteCastForSaas) {
            return false;
        }

        public static View $default$getLoadingAnimationView(IHostLiveByteCastForSaas iHostLiveByteCastForSaas) {
            return null;
        }

        public static void $default$initCastSDK(IHostLiveByteCastForSaas iHostLiveByteCastForSaas) {
        }

        public static boolean $default$isCastSDKInit(IHostLiveByteCastForSaas iHostLiveByteCastForSaas) {
            return false;
        }

        public static void $default$startLoadingAnimation(IHostLiveByteCastForSaas iHostLiveByteCastForSaas) {
        }

        public static void $default$stopLoadingAnimation(IHostLiveByteCastForSaas iHostLiveByteCastForSaas) {
        }
    }

    boolean enable();

    View getLoadingAnimationView();

    void initCastSDK();

    boolean isCastSDKInit();

    void startLoadingAnimation();

    void stopLoadingAnimation();
}
