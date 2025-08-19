package X;

import android.net.Uri;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0paZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521560paZ {
    public static final Gson LIZ = new Gson();
    public static final List<String> LIZIZ = new ArrayList();
    public static LruCache<String, String> LIZJ;

    public static Map LIZIZ(String str) {
        String str2;
        if (str == null) {
            return null;
        }
        LruCache<String, String> lruCache = LIZJ;
        if (lruCache != null) {
            str2 = lruCache.get(str);
        } else {
            str2 = null;
        }
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str2)) {
            try {
                return (Map) LIZ.fromJson(str2, new TypeToken<Map<String, Object>>() { // from class: X.01m5
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.cu.pre1.lyn61", "getLynxModelInMemoryCache$cube_saas_release", "java/lang/Exception", ProfileManager.VERSION);
                LruCache<String, String> lruCache2 = LIZJ;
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
        C1533980pub.LIZLLL().LJIIJJI();
        C1516470pSM c1516470pSM = C1516470pSM.LIZ;
        C1GFA.LIZ.getClass();
        if (StringsKt__StringsKt.isBlank(str)) {
            str2 = null;
        } else {
            Uri uri = Uri.parse(str);
            try {
                queryParameter = uri.getQueryParameter("bundle");
                queryParameter2 = uri.getQueryParameter("channel");
                loaderUtil = LoaderUtil.INSTANCE;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.cu.ut.cub", "glybuncha2", "java/lang/Exception", ProfileManager.VERSION);
                C2333271GEw.LIZJ("getLynxBundleChannel failed lynxSchema:".concat(str), e);
            }
            if (loaderUtil.isNotNullOrEmpty(queryParameter) && loaderUtil.isNotNullOrEmpty(queryParameter2)) {
                str2 = queryParameter + '|' + queryParameter2;
            } else {
                str2 = str;
            }
        }
        String strLIZ = c1516470pSM.LIZ("cube_cache_model_repo", str);
        if (strLIZ == null) {
            if (str2 != null) {
                strLIZ = c1516470pSM.LIZ("cube_cache_model_repo", str2);
            } else {
                strLIZ = null;
            }
        }
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(strLIZ)) {
            try {
                return (Map) LIZ.fromJson(strLIZ, new TypeToken<Map<String, Object>>() { // from class: X.01m4
                }.getType());
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.lo.cu.pre1.lyn61", "getLynxModelFromKey$cube_saas_release", "java/lang/Exception", ProfileManager.VERSION);
                c1516470pSM.LIZIZ("cube_cache_model_repo", str, "");
            }
        }
        return null;
    }
}
