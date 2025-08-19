package X;

import com.GlobalProxyLancet;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.19sK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21717719sK {
    public static int LIZ = -1;
    public static String LIZIZ;
    public static String LIZJ;
    public static String LIZLLL;
    public static String LJ;
    public static String LJFF;
    public static int LJI;
    public static int LJII;

    public static String LIZ() {
        HashMap map = new HashMap();
        map.put(Constants.APP_ID, Integer.valueOf(LIZ));
        map.put("app_name", LIZIZ);
        map.put("screen_width", Integer.valueOf(LJI));
        map.put("screen_height", Integer.valueOf(LJII));
        String str = LJ;
        if (str != null && !str.isEmpty()) {
            map.put("did", LJ);
        }
        String str2 = LIZLLL;
        if (str2 != null && !str2.isEmpty()) {
            map.put(Constants.EXTRA_KEY_APP_VERSION, LIZLLL);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
    }
}
