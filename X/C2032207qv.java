package X;

import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.07qv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2032207qv {
    @JvmStatic
    public static final Map<String, C2008207n3> LIZ(List<User> list, List<Long> list2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list != null && list2 != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                String uid = list.get(i).getUid();
                if (uid != null) {
                    linkedHashMap.put(uid, new C2008207n3(list2.get(i).longValue()));
                }
            }
        }
        return linkedHashMap;
    }
}
