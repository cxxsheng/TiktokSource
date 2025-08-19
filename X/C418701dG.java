package X;

import com.bytedance.android.btm.api.depend.ISettingDepend;
import com.bytedance.android.btm.api.depend.OnSettingUpdateCallback;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01dG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C418701dG implements ISettingDepend {
    @Override // com.bytedance.android.btm.api.depend.ISettingDepend
    public final void registerUpdateCallback(OnSettingUpdateCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.android.btm.api.depend.ISettingDepend
    public final String getSetting() {
        if (!C374301Qs.LIZ()) {
            JsonElement jsonElement = (JsonElement) SettingsManager.getInstance().getValueSafely("ecom_client_data_tracker_config", JsonObject.class, null);
            if (jsonElement == null) {
                return null;
            }
            return jsonElement.toString();
        }
        Keva repo = Keva.getRepo("ab_repo_cold_boot");
        if (repo.contains("ecom_client_data_tracker_config")) {
            return repo.getString("ecom_client_data_tracker_config", "{}");
        }
        return String.valueOf(SettingsManager.getInstance().getValueSafely("ecom_client_data_tracker_config", JsonObject.class, null));
    }
}
