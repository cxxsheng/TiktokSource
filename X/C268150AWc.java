package X;

import com.bytedance.android.livesdk.link.model.IBaseUserInfo;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.IMultiTeamInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0AWc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268150AWc {
    public static final C268150AWc LIZ = new C268150AWc();

    public static Map LIZ(Map map) {
        IBaseUserInfo userInfo;
        String userId;
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (IBattleUserInfo iBattleUserInfo : map.values()) {
            if (iBattleUserInfo.getMultiPkTeamId() != 0 && (userInfo = iBattleUserInfo.getUserInfo()) != null && (userId = userInfo.getUserId()) != null) {
                map2.put(userId, Long.valueOf(iBattleUserInfo.getMultiPkTeamId()));
            }
        }
        return map2;
    }

    public static Map LIZIZ(Map map) {
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            long jLongValue = ((Number) entry.getKey()).longValue();
            List<String> anchorUidList = ((IMultiTeamInfo) entry.getValue()).getAnchorUidList();
            if (anchorUidList != null) {
                Iterator it = CollectionsKt___CollectionsKt.toList(anchorUidList).iterator();
                while (it.hasNext()) {
                    map2.put(it.next(), Long.valueOf(jLongValue));
                }
            }
        }
        return map2;
    }
}
