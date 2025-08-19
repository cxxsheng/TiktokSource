package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.util.ECHybridCookieStoreConfig;

@SettingsKey("ec_hybrid_cookie_store_config")
/* renamed from: X.0O3Z, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O3Z {
    public static final ECHybridCookieStoreConfig LIZ = (ECHybridCookieStoreConfig) SettingsManager.getInstance().getValueSafely("ec_hybrid_cookie_store_config", ECHybridCookieStoreConfig.class, null);
}
