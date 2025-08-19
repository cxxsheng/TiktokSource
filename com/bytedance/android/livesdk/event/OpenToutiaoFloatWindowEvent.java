package com.bytedance.android.livesdk.event;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class OpenToutiaoFloatWindowEvent {
    public final FloatWindowSource LIZ;

    public enum FloatWindowSource {
        SMALL_WINDOW_BUTTON("small_window_button"),
        BACK_BUTTON("back_button"),
        POPUP("popup");

        public final String logString;

        public final String getLogString() {
            return this.logString;
        }

        FloatWindowSource(String str) {
            this.logString = str;
        }
    }

    public OpenToutiaoFloatWindowEvent(FloatWindowSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
    }
}
