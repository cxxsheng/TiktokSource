package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.commerce.sdk.intercepter.TransferInterceptorConfig;

@SettingsKey("ec_transfer_redirect")
/* renamed from: X.0cjj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027520cjj {
    public static TransferInterceptorConfig LIZ;

    public static TransferInterceptorConfig LIZ() {
        TransferInterceptorConfig transferInterceptorConfig = LIZ;
        if (transferInterceptorConfig != null) {
            return transferInterceptorConfig;
        }
        TransferInterceptorConfig transferInterceptorConfig2 = (TransferInterceptorConfig) SettingsManager.getInstance().getValueSafely("ec_transfer_redirect", TransferInterceptorConfig.class, null);
        LIZ = transferInterceptorConfig2;
        return transferInterceptorConfig2;
    }
}
