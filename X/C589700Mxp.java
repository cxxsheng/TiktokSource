package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Mxp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C589700Mxp {
    public static final String LJII() {
        HybridAppInfoService hybridAppInfoService = HybridAppInfoService.INSTANCE;
        hybridAppInfoService.getClass();
        if (HybridAppInfoService.LJIIIZ()) {
            return "ecom_mall_dylite";
        }
        String appId = hybridAppInfoService.getAppId();
        if (appId == null) {
            appId = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ecom_mall_");
        sb.append(appId);
        return StringBuilderCache.release(sb);
    }

    public static final String LJIIJJI(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str;
    }

    public static final void LJFF(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final void LJIILJJIL(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
    }

    public static final int LIZLLL(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) TypedValue.applyDimension(1, number.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    public static final <T> String LJIIJ(List<T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        StringBuilder sb = new StringBuilder();
        for (T t2 : list) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(t2);
            sb2.append("  ");
            sb.append(StringBuilderCache.release(sb2));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String LJIILIIL(String str) {
        try {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
                return str;
            }
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("surl");
            if (queryParameter == null) {
                return uri.getQueryParameter("url");
            }
            return queryParameter;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.t.UtilsKt", "urlFromSchema", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static final List<View> LIZJ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            IntRange intRangeUntil = RangesKt___RangesKt.until(0, viewGroup.getChildCount());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(viewGroup.getChildAt(((IntIterator) it).nextInt()));
            }
            return CollectionsKt___CollectionsKt.toList(arrayList);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final int LIZIZ(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public static final boolean LJI(long j, Long l) {
        if (l != null && (System.currentTimeMillis() - j) / 1000 >= l.longValue()) {
            return true;
        }
        return false;
    }

    public static final String LJIIIZ(String key, Map map) {
        String str;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (map.containsKey(key)) {
            Object obj = map.get(key);
            if ((obj instanceof String) && (str = (String) obj) != null) {
                return str;
            }
        }
        return "";
    }

    public static final void LJIIL(Exception exc, String str) {
        if (!HybridAppInfoService.INSTANCE.isLocalTest()) {
            EnsureManager.ensureNotReachHere(exc, str);
            return;
        }
        throw new RuntimeException(str, exc);
    }

    public static final Object LJ(Object obj, String key, Map map) {
        Object obj2;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(obj, "default");
        if (map.containsKey(key) && (obj2 = map.get(key)) != null) {
            return obj2;
        }
        return obj;
    }

    public static final <T, R> void LIZ(Map<T, List<R>> map, T t2, R r) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (map.containsKey(t2)) {
            List list = (List) ((LinkedHashMap) map).get(t2);
            if (list != null) {
                list.add(r);
                return;
            }
            return;
        }
        map.put(t2, CollectionsKt__CollectionsKt.mutableListOf(r));
    }

    public static final int LJIIIIZZ(Map<String, ? extends Object> map, String key, int i) {
        Integer num;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (map.containsKey(key)) {
            Object obj = map.get(key);
            if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                return num.intValue();
            }
            return i;
        }
        return i;
    }
}
