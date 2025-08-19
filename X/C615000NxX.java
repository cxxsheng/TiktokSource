package X;

import android.net.Uri;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0NxX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615000NxX {
    public static final ConcurrentHashMap<String, C1532240prn> LIZ = new ConcurrentHashMap<>();

    public static String LIZIZ(String str) {
        GlobalConfigSettings.ResourceMeta resourceMeta;
        GlobalConfigSettings.CurrentLevelConfig config;
        Map<String, String> prefix2AccessKey;
        String str2;
        GlobalConfigSettings globalSettings = GeckoGlobalManager.inst().getGlobalSettings();
        if (globalSettings == null || (resourceMeta = globalSettings.getResourceMeta()) == null || (config = resourceMeta.getConfig()) == null || (prefix2AccessKey = config.getPrefix2AccessKey()) == null || (str2 = prefix2AccessKey.get(str)) == null) {
            return C1532150pre.LJ.LIZ();
        }
        return str2;
    }

    public static String LIZJ(String str) {
        if (str == null) {
            return C1532150pre.LJ.LIZ();
        }
        Uri uri = Uri.parse(str);
        Boolean boolValueOf = Boolean.valueOf(uri.isHierarchical());
        if (boolValueOf.booleanValue()) {
            boolValueOf.booleanValue();
            String queryParameter = uri.getQueryParameter("surl");
            if (queryParameter != null && queryParameter.length() != 0) {
                str = queryParameter;
            }
        }
        return LIZIZ(LIZ(str));
    }

    public static String LIZLLL(String str) {
        List listSplit$default;
        String str2 = GeckoGlobalManager.inst().getAccessKeyDirs().get(str);
        if (str2 == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"/"}, false, 0, 6, (Object) null)) == null) {
            return null;
        }
        return (String) CollectionsKt___CollectionsKt.last(listSplit$default);
    }

    public static String LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String path = Uri.parse(url).getPath();
        if (path == null) {
            path = "";
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null);
        if (listSplit$default.isEmpty() || listSplit$default.size() < 6) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('/');
        sb.append((String) listSplit$default.get(1));
        sb.append('/');
        sb.append((String) listSplit$default.get(2));
        sb.append('/');
        sb.append((String) listSplit$default.get(3));
        sb.append('/');
        sb.append((String) listSplit$default.get(4));
        sb.append('/');
        sb.append((String) listSplit$default.get(5));
        return StringBuilderCache.release(sb);
    }
}
