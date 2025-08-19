package com.bytedance.android.ec.common.api.abilities;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public interface ShareCallback {

    public static final class DefaultImpls {
        public static void logCallback(ShareCallback shareCallback) {
        }

        public static void logWithEventParams(ShareCallback shareCallback, Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
        }
    }

    void logCallback();

    void logWithEventParams(Bundle bundle);
}
