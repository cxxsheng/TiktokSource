package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("local_data_center_downgrade_config")
/* renamed from: X.0Eix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C376640Eix {
    public static final /* synthetic */ int LIZ = 0;

    public static JsonObject LIZJ() {
        return (JsonObject) SettingsManager.getInstance().getValueSafely("local_data_center_downgrade_config", JsonObject.class, null);
    }

    public static String LIZ() {
        JsonElement jsonElement;
        try {
            JsonObject jsonObjectLIZJ = LIZJ();
            if (jsonObjectLIZJ != null && (jsonElement = jsonObjectLIZJ.get("delete_data_center")) != null) {
                return jsonElement.getAsString();
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use.ex.loc44", "gdeldbve", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LIZIZ(String table) {
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(table, "table");
        try {
            JsonObject jsonObjectLIZJ = LIZJ();
            if (jsonObjectLIZJ != null && (jsonElement = jsonObjectLIZJ.get(O.C("delete_table_", table))) != null) {
                return jsonElement.getAsString();
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use.ex.loc44", "gdeltab1ve", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
