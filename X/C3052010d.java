package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.JsonObject;

@SettingsKey("ecommerce_instant_channel_aweme_channel")
/* renamed from: X.010d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3052010d {
    public static final JsonObject LIZ = (JsonObject) SettingsManager.getInstance().getValueSafely("ecommerce_instant_channel_aweme_channel", JsonObject.class, null);
}
