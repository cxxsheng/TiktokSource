package X;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.JsonObject;

@SettingsKey("timon_pipeline_opt_config")
/* renamed from: X.01RX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01RX {

    @Group(isDefault = true)
    public static final JsonObject LIZ;

    static {
        JsonObject jsonObject = new JsonObject();
        Boolean bool = Boolean.TRUE;
        jsonObject.addProperty("pipeline_opt", bool);
        jsonObject.addProperty("entity_opt", Boolean.FALSE);
        jsonObject.addProperty("psm_opt", bool);
        LIZ = jsonObject;
    }
}
