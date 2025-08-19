package X;

import android.net.Uri;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0paa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521570paa {
    public static final Keva LIZ = Keva.getRepo("cube_cache_model_repo");
    public static final Gson LIZIZ = new Gson();
    public static final List<String> LIZJ = new ArrayList();
    public static LruCache<String, String> LIZLLL;

    public static Map LIZIZ(String str) {
        String str2;
        if (str == null) {
            return null;
        }
        LruCache<String, String> lruCache = LIZLLL;
        if (lruCache != null) {
            str2 = lruCache.get(str);
        } else {
            str2 = null;
        }
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str2)) {
            try {
                return (Map) LIZIZ.fromJson(str2, new TypeToken<Map<String, Object>>() { // from class: X.01ld
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cu.pre1.lyn61", "getLynxModelInMemoryCache$cube_base_release", "java/lang/Exception", ProfileManager.VERSION);
                LruCache<String, String> lruCache2 = LIZLLL;
                if (lruCache2 != null) {
                    lruCache2.remove(str);
                }
            }
        }
        return null;
    }

    public static Map LIZ(String str) {
        String str2;
        String queryParameter;
        String queryParameter2;
        LoaderUtil loaderUtil;
        if (str == null) {
            return null;
        }
        Keva keva = LIZ;
        String string = keva.getString(str, null);
        if (string == null) {
            C1GFB.LIZ.getClass();
            if (StringsKt__StringsKt.isBlank(str)) {
                str2 = null;
            } else {
                Uri uri = Uri.parse(str);
                try {
                    queryParameter = uri.getQueryParameter("bundle");
                    queryParameter2 = uri.getQueryParameter("channel");
                    loaderUtil = LoaderUtil.INSTANCE;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cu.ut.cub", "glybuncha2", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("Cube", "getLynxBundleChannel failed lynxSchema:".concat(str), e);
                }
                if (loaderUtil.isNotNullOrEmpty(queryParameter) && loaderUtil.isNotNullOrEmpty(queryParameter2)) {
                    str2 = queryParameter + '|' + queryParameter2;
                } else {
                    str2 = str;
                }
            }
            string = keva.getString(str2, null);
        }
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(string)) {
            try {
                return (Map) LIZIZ.fromJson(string, new TypeToken<Map<String, Object>>() { // from class: X.01lc
                }.getType());
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.cu.pre1.lyn61", "getLynxModelFromKey$cube_base_release", "java/lang/Exception", ProfileManager.VERSION);
                LIZ.storeString(str, "");
            }
        }
        return null;
    }
}
