package X;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0NzI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616090NzI {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final AtomicLong LIZIZ = new AtomicLong(0);
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final ConcurrentHashMap<String, ConcurrentHashMap<String, C616100NzJ>> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, ConcurrentHashMap<String, C616100NzJ>> LJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, ConcurrentHashMap<String, C616100NzJ>> LJFF = new ConcurrentHashMap<>();
    public static final ReentrantReadWriteLock LJI = new ReentrantReadWriteLock();
    public static final Set<String> LJII = new LinkedHashSet();
    public static final List<String> LJIIIIZZ;
    public static final List<String> LJIIIZ;
    public static final boolean LJIIJ;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object value;
        Object value2;
        Object value3;
        Object value4;
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ec_na_mall_header", "ec_na_mall_topbar", "ec_na_mall_background", "ec_na_mall_combined", "ec_na_mall_product", "ec_na_mall_top_category_tab", "ec_na_mall_live_product", "ec_na_mall_live_cover", "ec_na_mall_live_avatar"});
        LJIIIIZZ = listListOf;
        LJIIIZ = listListOf;
        Object hostSettings = Boolean.FALSE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value4 = iShoppingPerfOptService.getValue("ec_first_screen_image_monitor_enable", hostSettings, true)) == null) {
                value4 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_first_screen_image_monitor_enable", value4, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_first_screen_image_monitor_enable", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        boolean zBooleanValue = ((Boolean) hostSettings).booleanValue();
        LJIIJ = zBooleanValue;
        if (zBooleanValue) {
            Object hostSettings2 = "";
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService3 == null || (value3 = iShoppingPerfOptService3.getValue("ec_first_screen_image_filter", "", true)) == null) {
                    value3 = "";
                }
                hostSettings2 = OptSettingManager.getHostSettings("ec_first_screen_image_filter", value3, "");
            } else {
                IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService4 != null && (value2 = iShoppingPerfOptService4.getValue("ec_first_screen_image_filter", "", true)) != null) {
                    hostSettings2 = value2;
                }
            }
            String str = (String) hostSettings2;
            if (str.length() > 0) {
                LJIIIZ = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            } else {
                LJIIIZ = listListOf;
            }
            for (Object obj : LJIIIZ) {
                LIZLLL.put(obj, new ConcurrentHashMap());
                LJ.put(obj, new ConcurrentHashMap());
                LJFF.put(obj, new ConcurrentHashMap());
            }
            LIZLLL.put("ec_na_mall_other", new ConcurrentHashMap<>());
            LJ.put("ec_na_mall_other", new ConcurrentHashMap<>());
            LJFF.put("ec_na_mall_other", new ConcurrentHashMap<>());
        }
    }

    public static void LIZ(int i, String str, String str2) {
        ConcurrentHashMap<String, C616100NzJ> concurrentHashMap;
        C616100NzJ c616100NzJ;
        ConcurrentHashMap<String, ConcurrentHashMap<String, C616100NzJ>> concurrentHashMap2;
        ConcurrentHashMap<String, C616100NzJ> concurrentHashMap3;
        C616100NzJ c616100NzJ2;
        if (LIZ.get()) {
            ConcurrentHashMap<String, C616100NzJ> concurrentHashMap4 = LJFF.get(str2);
            if (concurrentHashMap4 == null || (concurrentHashMap3 = (concurrentHashMap2 = LJ).get(str2)) == null || (c616100NzJ2 = concurrentHashMap3.get(str)) == null) {
                return;
            }
            c616100NzJ2.LIZ = System.currentTimeMillis() - LIZIZ.get();
            c616100NzJ2.LIZIZ = i;
            concurrentHashMap4.putIfAbsent(str, c616100NzJ2);
            Collection<ConcurrentHashMap<String, C616100NzJ>> collectionValues = concurrentHashMap2.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it = collectionValues.iterator();
            int size = 0;
            int size2 = 0;
            while (it.hasNext()) {
                size2 += ((ConcurrentHashMap) it.next()).size();
            }
            Collection<ConcurrentHashMap<String, C616100NzJ>> collectionValues2 = LIZLLL.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
            Iterator<T> it2 = collectionValues2.iterator();
            int size3 = 0;
            while (it2.hasNext()) {
                size3 += ((ConcurrentHashMap) it2.next()).size();
            }
            Collection<ConcurrentHashMap<String, C616100NzJ>> collectionValues3 = LJFF.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues3, "<get-values>(...)");
            Iterator<T> it3 = collectionValues3.iterator();
            while (it3.hasNext()) {
                size += ((ConcurrentHashMap) it3.next()).size();
            }
            if (size2 == size3 + size) {
                LIZJ.set(true);
                return;
            }
            return;
        }
        ConcurrentHashMap<String, C616100NzJ> concurrentHashMap5 = LIZLLL.get(str2);
        if (concurrentHashMap5 == null || (concurrentHashMap = LJ.get(str2)) == null || (c616100NzJ = concurrentHashMap.get(str)) == null) {
            return;
        }
        c616100NzJ.LIZIZ = i;
        concurrentHashMap5.putIfAbsent(str, c616100NzJ);
    }
}
