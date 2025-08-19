package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.scene.Scene;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.common.config.ComplianceSettingsApiMonitorSettings;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.08Eu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2126908Eu {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (((C2050907tw) ComplianceSettingsApiMonitorSettings.LIZIZ.getValue()).LIZ() && !TTTokenManager.LIZ) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, scene);
            jSONObject.put("is_teen_mode_on", ComplianceServiceProvider.teenModeService().isTeenModeON());
            ApmAgent.monitorEvent("compliance_request_before_init_token", jSONObject, null, null);
        }
    }
}
