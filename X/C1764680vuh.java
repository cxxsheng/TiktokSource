package X;

import com.ss.android.vesdk.VEConfigCenter;
import java.util.Map;

/* renamed from: X.0vuh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764680vuh {
    public static final C1764680vuh LIZ = new C1764680vuh();
    public static boolean LIZIZ;

    public static void LIZ() {
        Map<String, Object> mapLJI = ((C1766030vws) C704300RdB.LIZJ()).LIZIZ.LJI();
        VEConfigCenter vEConfigCenter = VEConfigCenter.getInstance();
        for (Map.Entry<String, Object> entry : mapLJI.entrySet()) {
            entry.getKey().equals("ve_enable_set_preview_surface_priority");
            vEConfigCenter.updateValue(entry.getKey(), entry.getValue());
        }
    }
}
