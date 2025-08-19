package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.11U1, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11U1 {
    public static final String LIZIZ = C11U1.class.getSimpleName();
    public final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();

    public final void LJII() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : this.LIZ.entrySet()) {
            sb.append(entry.getKey());
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(entry.getValue());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (sb.length() > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("当前存储的数据为:");
            sb2.append(sb.substring(0, sb.length() - 1));
            C11W1.LJ("OrderDownload", "printUrls", StringBuilderCache.release(sb2));
            return;
        }
        C11W1.LJ("OrderDownload", "printUrls", "当前还没有记录url和taskkey的映射记录");
    }

    public static boolean LIZIZ(C11UM c11um) {
        if ((c11um instanceof C11UI) && c11um.getExtra() != null) {
            JSONObject extra = c11um.getExtra();
            String str = LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DownloadModel中传递的extra信息为:");
            sb.append(extra);
            C11W1.LJ(str, "checkEnableTaskKeyForOrderDownload", StringBuilderCache.release(sb));
            if (extra != null && TextUtils.equals(extra.optString("biz"), "booking_official_notification")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static String LJ(JSONObject jSONObject) {
        String strLJI = LJI(jSONObject, 11);
        if (!TextUtils.isEmpty(strLJI)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJI);
            sb.append(11);
            return DownloadUtils.md5Hex(StringBuilderCache.release(sb));
        }
        return null;
    }

    public final String LIZLLL(String str) throws NoSuchAlgorithmException {
        String lastPathSegment = Uri.parse(str).getLastPathSegment();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(1000);
        sb.append(lastPathSegment);
        String strMd5Hex = DownloadUtils.md5Hex(StringBuilderCache.release(sb));
        if (this.LIZ.containsValue(strMd5Hex)) {
            return strMd5Hex;
        }
        return null;
    }

    public final String LJFF(String str) {
        LJII();
        if (TextUtils.isEmpty(str) || this.LIZ.isEmpty() || !LIZJ(this.LIZ.keySet(), str)) {
            return null;
        }
        return this.LIZ.get(str);
    }

    public static boolean LIZJ(Set set, String str) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals((String) it.next(), str)) {
                return true;
            }
        }
        return false;
    }

    public static String LJI(JSONObject jSONObject, int i) {
        if (jSONObject != null) {
            if (i != 11) {
                if (i == 1000) {
                    String strOptString = jSONObject.optString("filtered_download_url");
                    if (TextUtils.isEmpty(strOptString)) {
                        C11W1.LJ(LIZIZ, "parseOrderDownloadObj", "未获取到需要的参数,不符合预期");
                    } else {
                        return strOptString;
                    }
                }
            } else {
                String strOptString2 = jSONObject.optString("task_group");
                if (!TextUtils.isEmpty(strOptString2)) {
                    return strOptString2;
                }
            }
        }
        return "";
    }

    public final void LIZ(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && !LIZJ(this.LIZ.keySet(), str2)) {
            C11W1.LJ(LIZIZ, "addDownloadUrlToTaskKey", "添加下载链接与taskkey的映射关系");
            this.LIZ.put(str2, str);
            LJII();
        }
    }
}
