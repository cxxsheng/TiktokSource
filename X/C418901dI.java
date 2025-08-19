package X;

import com.bytedance.android.btm.api.depend.ISettingDepend;
import com.bytedance.android.btm.api.depend.OnSettingUpdateCallback;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01dI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C418901dI implements ISettingDepend {
    @Override // com.bytedance.android.btm.api.depend.ISettingDepend
    public final String getSetting() {
        if (!C374301Qs.LIZ()) {
            JsonObject jsonObjectLIZ = C01CL.LIZ();
            if (jsonObjectLIZ != null) {
                return jsonObjectLIZ.toString();
            }
            return null;
        }
        Keva repo = Keva.getRepo("ab_repo_cold_boot");
        if (repo.contains("btm_sdk_config")) {
            return repo.getString("btm_sdk_config", "{}");
        }
        return String.valueOf(C01CL.LIZ());
    }

    @Override // com.bytedance.android.btm.api.depend.ISettingDepend
    public final void registerUpdateCallback(final OnSettingUpdateCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        SettingsManager.getInstance().registerConfigurationCallbacks(new ConfigurationCallbacks() { // from class: X.01dJ
            @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
            public final void onChanged() {
                callback.callback();
            }
        });
    }
}
