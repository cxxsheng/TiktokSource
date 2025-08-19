package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.JsonObject;

@SettingsKey("blender_prefetch_settings")
/* renamed from: X.010c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3051010c {
    public static final JsonObject LIZ = (JsonObject) SettingsManager.getInstance().getValueSafely("blender_prefetch_settings", JsonObject.class, null);
}
