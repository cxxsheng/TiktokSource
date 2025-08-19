package X;

import com.bytedance.android.push.permission.boot.model.DialogClickType;
import com.bytedance.android.push.permission.boot.model.DialogType;
import com.bytedance.android.push.permission.boot.model.FrequencyControlResult;
import com.bytedance.android.push.permission.boot.model.SdkSupportType;
import com.bytedance.android.service.manager.permission.boot.PermissionBootRequestParam;
import org.json.JSONObject;

/* renamed from: X.0Hfl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public interface InterfaceC451100Hfl {
    void onAuthClickEvent(C451060Hfh c451060Hfh, DialogType dialogType, DialogClickType dialogClickType);

    void onAuthKillAppEvent(C450990Hfa c450990Hfa);

    void onAuthRequestEvent(C451000Hfb c451000Hfb, FrequencyControlResult frequencyControlResult, C451060Hfh c451060Hfh);

    void onAuthShowEvent(PermissionBootRequestParam permissionBootRequestParam, DialogType dialogType, C451060Hfh c451060Hfh, SdkSupportType sdkSupportType, JSONObject jSONObject);

    void onAuthStatusChangeEvent(C451060Hfh c451060Hfh, String str);
}
