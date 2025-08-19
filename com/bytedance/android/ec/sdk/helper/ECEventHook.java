package com.bytedance.android.ec.sdk.helper;

import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECEventHook {
    public static final ECEventHook INSTANCE = new ECEventHook();
    public static final CopyOnWriteArrayList<IECEventHookPlugin> LIZ = new CopyOnWriteArrayList<>();

    public final void registerEventHookPlugin(IECEventHookPlugin plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        LIZ.add(plugin);
    }
}
