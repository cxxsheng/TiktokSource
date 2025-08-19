package X;

import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0HuX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460260HuX {
    public static List<Header> LIZ(Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            if (entry != null) {
                arrayList.add(new Header((String) entry.getKey(), (String) entry.getValue()));
            }
        }
        return arrayList;
    }

    public static C460270HuY LIZIZ(Map<String, Object> map, Map<String, String> map2) {
        byte[] bytes;
        String strLIZLLL = C19800512Si.LIZLLL(map);
        if (strLIZLLL == null) {
            bytes = null;
        } else {
            bytes = strLIZLLL.getBytes(StandardCharsets.UTF_8);
        }
        TypedByteArray typedByteArray = new TypedByteArray("application/json; charset=utf-8", bytes, new String[0]);
        HashMap map3 = new HashMap();
        map3.putAll(map2);
        return new C460270HuY(LIZ(map3), typedByteArray);
    }

    public static void LIZJ(int i, String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("request_url", str);
        map.put("error_code", String.valueOf(i));
        map.put(PushMessageHelper.ERROR_MESSAGE, str2);
        map.put("log_id", str3);
    }
}
