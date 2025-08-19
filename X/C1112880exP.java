package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0exP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1112880exP {
    public static final HashMap<Integer, C1112880exP> LIZIZ = new HashMap<>();
    public Keva LIZ;

    public final long LIZ() {
        Keva keva = this.LIZ;
        if (keva == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keva");
            keva = null;
        }
        return keva.getLong("install_time", 0L);
    }

    public final void LJFF() throws JSONException {
        Keva keva = this.LIZ;
        Keva keva2 = null;
        if (keva == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keva");
            keva = null;
        }
        keva.storeLong("uninstall_time", System.currentTimeMillis());
        JSONObject jSONObject = new JSONObject();
        Keva keva3 = this.LIZ;
        if (keva3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keva");
            keva3 = null;
        }
        Map<String, ?> all = keva3.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_widget_uninstall_status", jSONObject, "com.ss.android.ugc.aweme.marketing.impl.ECWidgetInstallMonitor", "com.ss.android.ugc.aweme.marketing.impl.ECWidgetInstallMonitor", "postUninstallEvent", "()V", "0");
        Keva keva4 = this.LIZ;
        if (keva4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keva");
        } else {
            keva2 = keva4;
        }
        keva2.clear();
    }

    public final void LIZLLL(String str) {
        Keva keva = this.LIZ;
        Keva keva2 = null;
        if (keva == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keva");
            keva = null;
        }
        keva.storeBoolean("first_refresh_success", true);
        Keva keva3 = this.LIZ;
        if (keva3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keva");
        } else {
            keva2 = keva3;
        }
        keva2.storeString("red_dot_text", str);
    }

    public final void LIZIZ(String clickTarget) {
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        Keva keva = this.LIZ;
        Keva keva2 = null;
        if (keva == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keva");
            keva = null;
        }
        long j = keva.getLong("click_times", 0L) + 1;
        Keva keva3 = this.LIZ;
        if (keva3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keva");
            keva3 = null;
        }
        keva3.storeString("last_click_target", clickTarget);
        Keva keva4 = this.LIZ;
        if (keva4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keva");
        } else {
            keva2 = keva4;
        }
        keva2.storeLong("click_times", j);
    }

    public final void LJ(int i) {
        Keva keva = this.LIZ;
        Keva keva2 = null;
        if (keva == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keva");
            keva = null;
        }
        keva.storeBoolean("first_refresh_success", true);
        Keva keva3 = this.LIZ;
        if (keva3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keva");
            keva3 = null;
        }
        keva3.storeInt("card_type", i);
        Keva keva4 = this.LIZ;
        if (keva4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keva");
        } else {
            keva2 = keva4;
        }
        keva2.storeString("card_image_url", "");
    }

    public final void LIZJ(String installName, String str) {
        Intrinsics.checkNotNullParameter(installName, "installName");
        Keva keva = this.LIZ;
        Keva keva2 = null;
        if (keva == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keva");
            keva = null;
        }
        keva.storeString("install_name", installName);
        Keva keva3 = this.LIZ;
        if (keva3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keva");
            keva3 = null;
        }
        if (str == null) {
            str = "manual";
        }
        keva3.storeString("install_channel", str);
        Keva keva4 = this.LIZ;
        if (keva4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keva");
        } else {
            keva2 = keva4;
        }
        keva2.storeLong("install_time", System.currentTimeMillis());
    }
}
