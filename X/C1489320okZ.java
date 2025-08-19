package X;

import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* renamed from: X.0okZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1489320okZ {
    public static final HashMap<String, GeckoClient> LIZ = new HashMap<>();

    static {
        new LinkedHashMap();
    }

    public static GeckoClient LIZ(String str) {
        GeckoClient geckoClient;
        if (str != null && str.length() != 0) {
            HashMap<String, GeckoClient> map = LIZ;
            synchronized (map) {
                GeckoClient geckoClientFromRegister = map.get(str);
                if (geckoClientFromRegister == null) {
                    geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(str);
                    map.put(str, geckoClientFromRegister);
                }
                geckoClient = geckoClientFromRegister;
            }
            return geckoClient;
        }
        return null;
    }
}
