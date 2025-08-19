package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.timonbase.TMInjection;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.087b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21068087b {
    public static C2062007vj LIZ;
    public static boolean LIZIZ;

    public static void LIZIZ(JsonObject jsonObject) {
        boolean asBoolean;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        if (jsonObject != null && (jsonElement2 = jsonObject.get("enable_ttnet_pure_mode_filter")) != null) {
            asBoolean = jsonElement2.getAsBoolean();
        } else {
            asBoolean = false;
        }
        LIZIZ = asBoolean;
        if (jsonObject != null && (jsonElement = jsonObject.get("network_exemption_list")) != null) {
            LIZ = (C2062007vj) GsonProtectorUtils.fromJson(TMInjection.LIZ(), jsonElement, C2062007vj.class);
        }
    }

    public static boolean LIZ(String str, String str2, Map map) {
        C2062007vj c2062007vj;
        List list;
        Object next;
        C2062007vj c2062007vj2;
        List<String> listLIZIZ;
        C2062007vj c2062007vj3;
        List<String> listLIZLLL;
        C2062007vj c2062007vj4 = LIZ;
        if ((c2062007vj4 == null || !c2062007vj4.LIZ() || (c2062007vj3 = LIZ) == null || (listLIZLLL = c2062007vj3.LIZLLL()) == null || !listLIZLLL.contains(str)) && ((c2062007vj = LIZ) == null || !c2062007vj.LIZ() || (c2062007vj2 = LIZ) == null || (listLIZIZ = c2062007vj2.LIZIZ()) == null || !listLIZIZ.contains(str2))) {
            if (!LIZIZ || map == null || (list = (List) map.get("x-metasec-bypass-ttnet-features")) == null) {
                return false;
            }
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next, ProfileManager.VERSION)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            String str3 = (String) next;
            if (str3 == null || str3.length() <= 0) {
                return false;
            }
        }
        return true;
    }
}
