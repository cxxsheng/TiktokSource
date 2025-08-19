package X;

import com.bytedance.ies.bullet.service.base.IKitViewService;
import org.json.JSONObject;

/* renamed from: X.0kNN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1321180kNN {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(IKitViewService iKitViewService, JSONObject jSONObject) {
        if (iKitViewService == null || jSONObject == null) {
            return;
        }
        iKitViewService.sendEvent("notification", jSONObject);
    }
}
