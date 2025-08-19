package com.bytedance.android.ec.sdk.helper;

import com.bytedance.android.ec.host.api.sp.IECSPService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECSPService implements IECSPService {
    public static final ECSPService INSTANCE = new ECSPService();

    private final IECSPService getService() {
        return ECBaseHostService.INSTANCE.getIECSPService();
    }

    @Override // com.bytedance.android.ec.host.api.sp.IECSPService
    public void erase(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        getService().erase(key);
    }

    @Override // com.bytedance.android.ec.host.api.sp.IECSPService
    public boolean getBoolean(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getService().getBoolean(key, z);
    }

    @Override // com.bytedance.android.ec.host.api.sp.IECSPService
    public int getInt(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getService().getInt(key, i);
    }

    @Override // com.bytedance.android.ec.host.api.sp.IECSPService, X.C0N4J
    public long getLong(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getService().getLong(key, j);
    }

    @Override // com.bytedance.android.ec.host.api.sp.IECSPService
    public void setBoolean(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        getService().setBoolean(key, z);
    }

    @Override // com.bytedance.android.ec.host.api.sp.IECSPService
    public void setInt(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        getService().setInt(key, i);
    }

    @Override // com.bytedance.android.ec.host.api.sp.IECSPService, X.C0N4J
    public void setLong(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        getService().setLong(key, j);
    }

    @Override // com.bytedance.android.ec.host.api.sp.IECSPService, X.C0N4J
    public String getString(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(str, "default");
        return getService().getString(key, str);
    }

    @Override // com.bytedance.android.ec.host.api.sp.IECSPService
    public List<String> getStringList(String key, List<String> list) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(list, "default");
        return getService().getStringList(key, list);
    }

    @Override // com.bytedance.android.ec.host.api.sp.IECSPService, X.C0N4J
    public void putString(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        getService().putString(key, value);
    }

    @Override // com.bytedance.android.ec.host.api.sp.IECSPService
    public void setStringList(String key, List<String> value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        getService().setStringList(key, value);
    }

    public final long getLongForUid(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strValueOf = String.valueOf(ECBaseHostService.INSTANCE.getIECHostUserService().getHostUid());
        IECSPService service = getService();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append('_');
        sb.append(strValueOf);
        return service.getLong(StringBuilderCache.release(sb), j);
    }

    public final void setLongForUid(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strValueOf = String.valueOf(ECBaseHostService.INSTANCE.getIECHostUserService().getHostUid());
        IECSPService service = getService();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append('_');
        sb.append(strValueOf);
        service.setLong(StringBuilderCache.release(sb), j);
    }
}
