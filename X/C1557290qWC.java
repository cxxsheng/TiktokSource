package X;

import android.text.TextUtils;
import com.bytedance.webx.seclink.SecLinkFacade;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qWC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557290qWC {
    public final InterfaceC900103Wy LIZ = null;

    public final Map<String, Object> LIZ(String scene, String url) {
        Map<String, Object> mapLIZ;
        InterfaceC900103Wy interfaceC900103Wy;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(url, "url");
        InterfaceC900103Wy interfaceC900103Wy2 = this.LIZ;
        Map<String, Object> mapLIZ2 = null;
        if (interfaceC900103Wy2 != null) {
            mapLIZ = interfaceC900103Wy2.LIZ(scene, url);
        } else {
            mapLIZ = null;
        }
        C1557180qW1 c1557180qW1 = SecLinkFacade.LIZIZ;
        if (c1557180qW1 != null && (interfaceC900103Wy = c1557180qW1.LJIIIIZZ) != null) {
            mapLIZ2 = interfaceC900103Wy.LIZ(scene, url);
        }
        if (mapLIZ != null && mapLIZ.size() > 0) {
            if (mapLIZ2 != null && mapLIZ2.size() > 0) {
                for (Map.Entry<String, Object> entry : mapLIZ2.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (!TextUtils.isEmpty(key) && value != null && !mapLIZ.containsKey(key)) {
                        mapLIZ.put(key, value);
                    }
                }
            }
            return mapLIZ;
        }
        return mapLIZ2;
    }
}
