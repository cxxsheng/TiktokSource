package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.xiaomi.mipush.sdk.Constants;

@SettingsKey("search_widget_update_live_interval")
/* renamed from: X.00nR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C227000nR {
    public static final long LIZ = SettingsManager.getInstance().getLongValue("search_widget_update_live_interval", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
}
