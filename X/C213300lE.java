package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("nearby_sale_channel_enable")
/* renamed from: X.00lE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C213300lE {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("nearby_sale_channel_enable", true);
}
