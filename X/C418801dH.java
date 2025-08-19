package X;

import com.bytedance.android.btm.api.depend.ISettingDepend;
import com.bytedance.android.btm.api.depend.OnSettingUpdateCallback;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01dH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C418801dH implements ISettingDepend {
    @Override // com.bytedance.android.btm.api.depend.ISettingDepend
    public final String getSetting() {
        if (!C374301Qs.LIZ()) {
            JsonObject jsonObjectLIZ = C01CM.LIZ();
            if (jsonObjectLIZ != null) {
                return jsonObjectLIZ.toString();
            }
            return null;
        }
        Keva repo = Keva.getRepo("ab_repo_cold_boot");
        if (repo.contains("ecom_bcm_config")) {
            return repo.getString("ecom_bcm_config", "{}");
        }
        return String.valueOf(C01CM.LIZ());
    }

    @Override // com.bytedance.android.btm.api.depend.ISettingDepend
    public final void registerUpdateCallback(final OnSettingUpdateCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        SettingsManager.getInstance().registerConfigurationCallbacks(new ConfigurationCallbacks() { // from class: X.01dK
            @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
            public final void onChanged() {
                callback.callback();
            }
        });
    }
}
