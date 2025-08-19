package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.075F, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C075F implements C075G {
    public final String LIZ;

    public C075F(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
    }

    @Override // X.C075G
    public final void LIZ(Map<String, String> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.put("from_content_type", "live_replay");
        linkedHashMap.put("is_vs", ProfileManager.VERSION);
        linkedHashMap.put("buyticket_module_form", "paidlive_window_tryend_card_replay");
        C1721806hx.LIZIZ.LJ("livesdk_paidlive_buyticket_module_show", linkedHashMap, new Object[0]);
    }

    public final Map<String, String> LIZIZ(Map<String, String> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (map != null) {
            linkedHashMap2.putAll(map);
        }
        linkedHashMap2.put("from_content_type", "live_replay");
        linkedHashMap.putAll(linkedHashMap2);
        if (TextUtils.equals(this.LIZ, "search_card")) {
            linkedHashMap.put("ticket_entrance", "paidlive_window_tryend_card_replay");
        }
        return linkedHashMap;
    }

    public final void LIZJ(Map<String, String> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.put("from_content_type", "live_replay");
        linkedHashMap.put("is_vs", ProfileManager.VERSION);
        linkedHashMap.put("buyticket_module_form", "paidlive_window_tryend_card_replay");
        C1721806hx.LIZIZ.LJ("livesdk_paidlive_buyticket_module_click", linkedHashMap, new Object[0]);
    }
}
