package X;

import com.bytedance.forest.pollyfill.CDNFetchDepender;
import com.bytedance.forest.pollyfill.ForestNetAPI;
import com.bytedance.forest.utils.OfflineUtil;
import java.io.File;
import java.util.List;
import java.util.Map;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0pp9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530600pp9 {
    public static boolean LIZ(String str, ForestNetAPI.HttpResponse httpResponse, File file, C1530850ppY c1530850ppY, int i) {
        long jLJFF;
        int iIntValue;
        Map<String, String> map;
        String str2;
        Integer intOrNull;
        if (file != null && !CDNFetchDepender.LIZIZ(str, file, c1530850ppY)) {
            return false;
        }
        List<String> list = OfflineUtil.LIZ;
        Long lLIZLLL = OfflineUtil.LIZLLL(httpResponse);
        if (lLIZLLL != null) {
            jLJFF = lLIZLLL.longValue();
        } else {
            jLJFF = OfflineUtil.LJFF(httpResponse);
        }
        long jLJFF2 = OfflineUtil.LJFF(httpResponse);
        if (httpResponse != null && (map = httpResponse.LIZJ) != null && (str2 = map.get("age")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        if (System.currentTimeMillis() <= Math.max(jLJFF, jLJFF2 + ((i - iIntValue) * 1000))) {
            return false;
        }
        return true;
    }
}
