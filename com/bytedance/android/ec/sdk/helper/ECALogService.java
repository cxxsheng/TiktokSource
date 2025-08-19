package com.bytedance.android.ec.sdk.helper;

import com.bytedance.android.ec.host.api.alog.IECHostALogService;
import com.bytedance.android.ec.sdk.Configs;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;

@Deprecated(message = "use ECLogService instead.")
/* loaded from: classes7.dex */
public final class ECALogService implements IECHostALogService {
    public static final ECALogService INSTANCE = new ECALogService();

    private final IECHostALogService getService() {
        IECHostALogService iECHostALogService = ECBaseHostService.INSTANCE.getIECHostALogService();
        if (iECHostALogService == null) {
            return new IECHostALogService() { // from class: X.0O7M
                @Override // com.bytedance.android.ec.host.api.alog.IECHostALogService
                public final void log(int i, String str, String str2) {
                    Configs.INSTANCE.getDebug();
                }
            };
        }
        return iECHostALogService;
    }

    public final void logASSERT(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EC_SDK_");
        sb.append(str);
        log(7, StringBuilderCache.release(sb), str2);
    }

    public final void logDebug(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EC_SDK_");
        sb.append(str);
        log(3, StringBuilderCache.release(sb), str2);
    }

    public final void logERROR(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EC_SDK_");
        sb.append(str);
        log(6, StringBuilderCache.release(sb), str2);
    }

    public final void logINFO(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EC_SDK_");
        sb.append(str);
        log(4, StringBuilderCache.release(sb), str2);
    }

    public final void logVerbose(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EC_SDK_");
        sb.append(str);
        log(2, StringBuilderCache.release(sb), str2);
    }

    public final void logWARN(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EC_SDK_");
        sb.append(str);
        log(5, StringBuilderCache.release(sb), str2);
    }

    @Override // com.bytedance.android.ec.host.api.alog.IECHostALogService
    public void log(int i, String str, String str2) {
        getService().log(i, str, str2);
    }
}
