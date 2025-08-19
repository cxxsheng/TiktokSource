package com.bytedance.android.ec.core.bullet.utils;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LynxUtils {
    public static final LynxUtils INSTANCE = new LynxUtils();

    public final Bundle createLynxBundle(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("initial_data", str);
        return bundle;
    }

    public final Bundle addLynxBundle(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putString("initial_data", str);
        return bundle;
    }
}
