package X;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.JsonObject;

@SettingsKey("timon_base_opt_config")
/* renamed from: X.01RT, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01RT {

    @Group(isDefault = true)
    public static final JsonObject LIZ;

    static {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("sample_rate_config_opt", Boolean.FALSE);
        LIZ = jsonObject;
    }
}
