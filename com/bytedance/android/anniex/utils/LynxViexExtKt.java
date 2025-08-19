package com.bytedance.android.anniex.utils;

import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.tasm.LynxView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LynxViexExtKt {
    public static final void sendGlobalEventInternal(LynxView lynxView, String name, JavaOnlyArray params) {
        Intrinsics.checkNotNullParameter(lynxView, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        if (lynxView.enableJSRuntime()) {
            lynxView.sendGlobalEvent(name, params);
        } else {
            lynxView.triggerEventBus(name, params);
        }
    }
}
