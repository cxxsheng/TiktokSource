package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.commerce.sdk.weaknet.ECWeakNetConfig;

@SettingsKey("ec_weak_net_settings")
/* renamed from: X.01Jc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C354501Jc {
    public static final ECWeakNetConfig LIZ = (ECWeakNetConfig) SettingsManager.getInstance().getValueSafely("ec_weak_net_settings", ECWeakNetConfig.class, null);
}
