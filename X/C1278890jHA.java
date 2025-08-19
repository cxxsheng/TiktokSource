package X;

import android.content.Context;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0jHA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1278890jHA {
    public final InterfaceC1278900jHB LIZ;

    public C1278890jHA(Context context, C1278920jHD c1278920jHD) {
        this.LIZ = c1278920jHD;
    }

    public static Map LIZ(C1278890jHA c1278890jHA, String str, Map map) {
        c1278890jHA.getClass();
        HashMap map2 = new HashMap(16);
        map2.put("appkey", C21690519nw.LIZ);
        map2.put("adzoneid", String.valueOf(map.get("adzoneid")));
        map2.put("taokeAppkey", String.valueOf(map.get("taokeAppkey")));
        map2.put("deviceModel", Build.MODEL);
        map2.put("os", "android" + Build.VERSION.RELEASE);
        map2.put("pcv", "1.0");
        map2.put("sdkVersion", "");
        map2.put("mcid", "");
        map2.put("unid", String.valueOf(map.get("unionId")));
        String strValueOf = String.valueOf(map.get("sellerId"));
        if (str.contains("shop_id")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("user_id=");
            sb.append(strValueOf);
            str = str.replaceFirst("shop_id=\\d+", StringBuilderCache.release(sb));
        }
        map2.put("url", str);
        return map2;
    }
}
