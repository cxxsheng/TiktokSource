package com.bytedance.android.ec.sdk.helper;

import com.bytedance.android.ec.base.service.ECServiceManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class HostServiceWrapper {
    public static final HostServiceWrapper INSTANCE = new HostServiceWrapper();

    @JvmStatic
    public static final /* synthetic */ <T> T wrap(T t2) {
        if (t2 == null) {
            ECServiceManager eCServiceManager = ECServiceManager.INSTANCE;
            Intrinsics.reifiedOperationMarker(4, "T");
            return (T) eCServiceManager.getService(Object.class);
        }
        return t2;
    }
}
