package X;

import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import org.json.JSONObject;

/* renamed from: X.0oDS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1468790oDS {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z) {
        String strLIZIZ;
        if (C1654106Sy.LIZ.getValue().booleanValue()) {
            RxBus.LIZJ().LIZ(new C1468870oDa());
            return;
        }
        if (z) {
            return;
        }
        C1468800oDT c1468800oDT = C1468800oDT.LIZ;
        if (c1468800oDT.getValue().LIZ() == 1 && (strLIZIZ = c1468800oDT.getValue().LIZIZ()) != null && strLIZIZ.length() != 0) {
            ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).sendEventToAllJsBridges("live_mini_app_close_choose_page", new JSONObject());
            return;
        }
        Integer value = AnonymousClass0836.LIZ.getValue();
        if (value != null && value.intValue() == 1) {
            RxBus.LIZJ().LIZ(new C1468870oDa());
        } else {
            RxBus.LIZJ().LIZ(new C1424200n3X(false));
        }
    }
}
