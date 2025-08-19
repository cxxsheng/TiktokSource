package com.bytedance.android.ec.sdk.helper;

import android.content.Context;
import com.bytedance.android.ec.host.api.net.IECHostNetService;
import com.bytedance.retrofit2.Converter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECNetworkService implements IECHostNetService {
    public static final ECNetworkService INSTANCE = new ECNetworkService();

    private final IECHostNetService getService() {
        return ECBaseHostService.INSTANCE.getIECHostNetService();
    }

    @Override // com.bytedance.android.ec.host.api.net.IECHostNetService
    public String getNetworkAccessType(Context context) {
        String networkAccessType = getService().getNetworkAccessType(context);
        Intrinsics.checkNotNullExpressionValue(networkAccessType, "getNetworkAccessType(...)");
        return networkAccessType;
    }

    @Override // com.bytedance.android.ec.host.api.net.IECHostNetService
    public <T> T create(String str, Class<T> cls) {
        return (T) getService().create(str, cls);
    }

    @Override // com.bytedance.android.ec.host.api.net.IECHostNetService
    public <T> T create(String str, Class<T> cls, Converter.Factory factory) {
        return (T) getService().create(str, cls, factory);
    }
}
