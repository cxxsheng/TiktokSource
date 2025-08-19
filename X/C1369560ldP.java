package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.internal.utils.FilterConfig;
import com.ss.android.ugc.aweme.filter.repository.internal.utils.FilterConfigExtra;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0ldP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1369560ldP {
    public static final HashMap<Integer, Boolean> LIZ = new HashMap<>();
    public static final HashMap<Integer, FilterConfig> LIZIZ = new HashMap<>();
    public static Gson LIZJ = new Gson();

    public static final String LIZJ(FilterBean filterBean) {
        List<FilterConfig.FilterConfigItem> items;
        Intrinsics.checkNotNullParameter(filterBean, "<this>");
        FilterConfig filterConfigLIZ = LIZ(filterBean);
        if (filterConfigLIZ != null && (items = filterConfigLIZ.getItems()) != null && (!items.isEmpty())) {
            return items.get(0).getTag();
        }
        return "Filter_intensity";
    }

    public static final float LIZLLL(FilterBean filterBean) {
        List<FilterConfig.FilterConfigItem> items;
        FilterConfig.FilterConfigItem filterConfigItem;
        int max;
        Intrinsics.checkNotNullParameter(filterBean, "<this>");
        FilterConfig filterConfigLIZ = LIZ(filterBean);
        if (filterConfigLIZ == null || (items = filterConfigLIZ.getItems()) == null || (filterConfigItem = (FilterConfig.FilterConfigItem) CollectionsKt___CollectionsKt.firstOrNull((List) items)) == null || (max = filterConfigItem.getMax() - filterConfigItem.getMin()) == 0) {
            return 0.0f;
        }
        return filterConfigItem.getValue() / max;
    }

    public static final FilterConfig LIZ(FilterBean filterBean) {
        boolean z;
        FilterConfigExtra filterConfigExtra;
        String filterconfig;
        Intrinsics.checkNotNullParameter(filterBean, "<this>");
        HashMap<Integer, FilterConfig> map = LIZIZ;
        FilterConfig filterConfig = map.get(Integer.valueOf(filterBean.getId()));
        if (filterConfig != null) {
            return filterConfig;
        }
        String extra = filterBean.getExtra();
        if (extra != null && !StringsKt__StringsKt.isBlank(extra)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            if (LIZJ == null) {
                LIZJ = new Gson();
            }
            Gson gson = LIZJ;
            if (gson == null || (filterConfigExtra = (FilterConfigExtra) gson.fromJson(extra, FilterConfigExtra.class)) == null || (filterconfig = filterConfigExtra.getFilterconfig()) == null) {
                return null;
            }
            FilterConfig filterConfig2 = (FilterConfig) gson.fromJson(filterconfig, FilterConfig.class);
            map.put(Integer.valueOf(filterBean.getId()), filterConfig2);
            return filterConfig2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fi.rep.in.ut.fil28", "extfilcon", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final boolean LJ(FilterBean filterBean) {
        Intrinsics.checkNotNullParameter(filterBean, "<this>");
        HashMap<Integer, Boolean> map = LIZ;
        Boolean bool = map.get(Integer.valueOf(filterBean.getId()));
        if (bool != null) {
            return bool.booleanValue();
        }
        String filterFolder = filterBean.getFilterFolder();
        if (filterFolder == null) {
            return false;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(filterFolder, "config.json"));
            Throwable th = null;
            try {
                boolean zHas = new JSONObject(FileUtils.LJIILIIL(fileInputStream, null)).has("effect");
                map.put(Integer.valueOf(filterBean.getId()), Boolean.valueOf(zHas));
                CloseableKt.closeFinally(fileInputStream, null);
                return zHas;
            } finally {
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fi.rep.in.ut.fil28", "iscom6", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static final String LIZIZ(FilterBean filterBean, float f) {
        Intrinsics.checkNotNullParameter(filterBean, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(filterBean.getFilterFolder());
        sb.append(':');
        sb.append(LIZJ(filterBean));
        sb.append(':');
        sb.append(f);
        return StringBuilderCache.release(sb);
    }
}
