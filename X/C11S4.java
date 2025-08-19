package X;

import com.bytedance.android.gamecp.business.download.DownloadActionHelper;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.11S4, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11S4 {
    public static DownloadActionHelper LIZ(Integer num) {
        Map<String, DownloadActionHelper> map = DownloadActionHelper.LJI;
        String strValueOf = String.valueOf(num);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object downloadActionHelper = linkedHashMap.get(strValueOf);
        if (downloadActionHelper == null) {
            downloadActionHelper = new DownloadActionHelper();
            linkedHashMap.put(strValueOf, downloadActionHelper);
        }
        return (DownloadActionHelper) downloadActionHelper;
    }
}
