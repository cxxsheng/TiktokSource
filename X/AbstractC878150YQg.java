package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YQg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC878150YQg implements C0YR1 {
    public abstract String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam);

    public Map LJ(Aweme aweme, ItemMobParam itemMobParam) {
        return null;
    }

    @Override // X.C0YR1
    public boolean LIZJ(String str, Aweme aweme, int i) {
        String str2;
        if (TextUtils.equals(str, "search_result") || TextUtils.equals(str, "general_search") || TextUtils.equals(str, "anchor") || TextUtils.equals(str, "search_result_live") || TextUtils.equals(str, "search_ecommerce") || TextUtils.equals(str, "others_homepage") || TextUtils.equals(str, "compilation_detail") || TextUtils.equals(str, "compilation_play") || TextUtils.equals(str, "playlist_detail") || TextUtils.equals(str, "search_order_center") || TextUtils.equals(str, "search_good_things") || TextUtils.equals(str, "challenge") || C0YR4.LIZ.contains(str) || TextUtils.equals(str, "homepage_search_result") || TextUtils.equals(str, "fullpage_general") || Intrinsics.areEqual(str, "search_image") || Intrinsics.areEqual(str, "general_search_scan") || Intrinsics.areEqual(str, "order_list_search") || Intrinsics.areEqual(str, "search_order_center_order_list_search") || TextUtils.equals(str, "search_experience") || TextUtils.equals(str, "search_question_scan") || TextUtils.equals(str, "search_result_lifeservice_video")) {
            return true;
        }
        if (!TextUtils.equals(str, "trending_page")) {
            return false;
        }
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        if (iSearchCommonMobParamProviderLIZ != null) {
            str2 = iSearchCommonMobParamProviderLIZ.LIZ().LIZ;
        } else {
            str2 = "";
        }
        C878160YQh.LIZ.getClass();
        ItemMobParam itemMobParamLIZIZ = C878160YQh.LIZIZ();
        if (!TextUtils.isEmpty(str2) && itemMobParamLIZIZ != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0YR1
    public final String LIZ(Aweme aweme, String str, int i, InterfaceC621280OIh interfaceC621280OIh) {
        ItemMobParam itemMobParam;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ;
        Map<String, Object> mapLIZIZ;
        Object obj;
        Object obj2;
        ItemMobParam itemMobParam2 = null;
        if (interfaceC621280OIh != null && (interfaceC621280OIh instanceof ItemMobParam)) {
            itemMobParam = (ItemMobParam) interfaceC621280OIh;
            if (itemMobParam == null) {
            }
            return LIZLLL(aweme, str, i, itemMobParam);
        }
        itemMobParam = null;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity == null || !(currentActivity instanceof AnonymousClass1463) || (iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ()) == null || (mapLIZIZ = iSearchCommonMobParamProviderLIZ.LIZIZ()) == null || (obj = mapLIZIZ.get(ItemMobParam.LJLIL.getClass().getSimpleName())) == null || !(obj instanceof WeakReference) || (obj2 = ((Reference) obj).get()) == null || !(obj2 instanceof ItemMobParam) || (itemMobParam = (ItemMobParam) obj2) == null) && aweme != null && aweme.getAid() != null) {
            C878160YQh.LIZ.getClass();
            WeakReference<ItemMobParam> weakReference = C878160YQh.LJJJJ.get(aweme.getAid());
            if (weakReference != null) {
                itemMobParam2 = weakReference.get();
            }
            itemMobParam = itemMobParam2;
        }
        return LIZLLL(aweme, str, i, itemMobParam);
    }

    @Override // X.C0YR1
    public final Map<String, String> LIZIZ(Aweme aweme, String str, int i, InterfaceC621280OIh interfaceC621280OIh) {
        ItemMobParam itemMobParam;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ;
        Map<String, Object> mapLIZIZ;
        Object obj;
        Object obj2;
        if (interfaceC621280OIh != null && (interfaceC621280OIh instanceof ItemMobParam)) {
            itemMobParam = (ItemMobParam) interfaceC621280OIh;
            if (itemMobParam == null) {
            }
            return LJ(aweme, itemMobParam);
        }
        itemMobParam = null;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null && (currentActivity instanceof AnonymousClass1463) && (iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ()) != null && (mapLIZIZ = iSearchCommonMobParamProviderLIZ.LIZIZ()) != null && (obj = mapLIZIZ.get(ItemMobParam.LJLIL.getClass().getSimpleName())) != null && (obj instanceof WeakReference) && (obj2 = ((Reference) obj).get()) != null && (obj2 instanceof ItemMobParam)) {
            itemMobParam = (ItemMobParam) obj2;
        }
        return LJ(aweme, itemMobParam);
    }
}
