package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.experiment.ProfileCollectEntranceExpManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;

@ABKey("profile_favorite_migrate_strategy")
/* renamed from: X.10Ly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19274310Ly {
    @JvmStatic
    public static final boolean LIZ() {
        int iLIZIZ = LIZIZ();
        if (1 <= iLIZIZ && iLIZIZ < 4) {
            return true;
        }
        return false;
    }

    public static int LIZIZ() {
        Map<String, Integer> map = ProfileCollectEntranceExpManager.LIZ;
        String curUserId = AccountProxyService.userService().getCurUserId();
        Map<String, Integer> map2 = ProfileCollectEntranceExpManager.LIZ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map2;
        if (linkedHashMap.keySet().contains(curUserId)) {
            Integer num = (Integer) linkedHashMap.get(curUserId);
            if (num == null) {
                return 0;
            }
            return num.intValue();
        }
        String strLIZ = ProfileCollectEntranceExpManager.LIZ("profile_collect_entrance_exp");
        int intValue = ABManager.getInstance().getIntValue(true, "profile_favorite_migrate_strategy", 31744, 0);
        Lazy lazy = ProfileCollectEntranceExpManager.LIZJ;
        int i = ((Keva) lazy.getValue()).getInt(strLIZ, intValue);
        if (i != intValue) {
            ((Keva) lazy.getValue()).storeInt(strLIZ, intValue);
        }
        map2.put(curUserId, Integer.valueOf(i));
        return i;
    }
}
