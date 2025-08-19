package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;

@SettingsKey("aweme_ad_event_secure_config")
/* renamed from: X.018r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3274018r {

    @Group(isDefault = true)
    public static final JsonObject LIZ = new JsonObject();

    public static JsonObject LIZ() {
        try {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            JsonObject jsonObject = LIZ;
            JsonObject jsonObject2 = (JsonObject) c385001UvLJ.LJII("aweme_ad_event_secure_config", "com/ss/android/ugc/aweme/commercialize/setting/AdEventSecureConfigSettings", JsonObject.class, jsonObject, "ExpGroup2");
            if (jsonObject2 != null) {
                return jsonObject2;
            }
            return jsonObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.set.ade2", "gcon", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
