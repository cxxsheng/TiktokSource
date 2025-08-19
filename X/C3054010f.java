package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.JsonObject;

@SettingsKey("scene_page_container")
/* renamed from: X.010f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3054010f {
    public static final JsonObject LIZ;

    static {
        new C3054010f();
        LIZ = (JsonObject) SettingsManager.getInstance().getValueSafely("scene_page_container", JsonObject.class, null);
    }
}
