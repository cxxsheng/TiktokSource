package X;

import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0Apk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278930Apk implements InterfaceC278940Apl {
    public final Map<String, InterfaceC278920Apj> LIZ;
    public final C278740ApR LIZIZ;

    public C278930Apk() {
        HashMap map = new HashMap();
        this.LIZ = map;
        C278740ApR c278740ApR = new C278740ApR();
        this.LIZIZ = c278740ApR;
        map.put("new_style", c278740ApR);
    }

    public final boolean LIZ(Map<String, String> map) {
        Map<String, InterfaceC278920Apj> map2 = this.LIZ;
        if (map2 == null) {
            return false;
        }
        Set setKeySet = ((HashMap) map2).keySet();
        if (CollectionUtils.isEmpty(setKeySet)) {
            return false;
        }
        String str = (String) ((HashMap) map).remove("intercept");
        if (StringUtils.isEmpty(str) || !setKeySet.contains(str) || ((HashMap) this.LIZ).get(str) == null) {
            return false;
        }
        return ((InterfaceC278920Apj) ((HashMap) this.LIZ).get(str)).intercept(map);
    }
}
