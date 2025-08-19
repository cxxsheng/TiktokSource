package com.bytedance.android.ec.sdk;

import com.bytedance.android.ec.host.api.core.api.IECBulletService;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ECSdkExtensionsKt {
    @Deprecated(message = "use ECSdk.getservice()")
    public static final IECBulletService getIECBulletService(ECSdk eCSdk) {
        Intrinsics.checkNotNullParameter(eCSdk, "<this>");
        return (IECBulletService) eCSdk.getService(IECBulletService.class);
    }
}
