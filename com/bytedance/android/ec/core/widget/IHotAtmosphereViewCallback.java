package com.bytedance.android.ec.core.widget;

import com.bytedance.android.ec.model.response.ECHotAtmosphere;

/* loaded from: classes47.dex */
public interface IHotAtmosphereViewCallback {

    /* loaded from: classes7.dex */
    public static final class DefaultImpls {
        public static void onAtmosphereStartHide(IHotAtmosphereViewCallback iHotAtmosphereViewCallback) {
        }

        public static void onAttachedToWindow(IHotAtmosphereViewCallback iHotAtmosphereViewCallback) {
        }

        public static void onDetachedFromWindow(IHotAtmosphereViewCallback iHotAtmosphereViewCallback) {
        }

        public static void onFold(IHotAtmosphereViewCallback iHotAtmosphereViewCallback) {
        }
    }

    void LIZ(ECHotAtmosphere eCHotAtmosphere);

    void onAtmosphereStartHide();

    void onAttachedToWindow();

    void onDetachedFromWindow();

    void onFold();

    void onSwitchType(ECHotAtmosphere eCHotAtmosphere);
}
