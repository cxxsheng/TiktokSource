package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.ability.ModelTransformer;
import com.bytedance.android.ec.hybrid.list.ability.ViewHolderCreator;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.window.shop.holder.factory.WindowHybridHolderCreatorSource$makeTransformedModelTransformer$1;
import com.bytedance.android.window.shop.repository.tab.datasource.mapping.WindowDataMapper;
import com.vivo.push.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS951S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0NIx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C595960NIx {
    public static final Set<Integer> LIZ = SetsKt__SetsKt.setOf((Object[]) new Integer[]{3002, 2503, 3003, 3004, 3005});
    public static final Set<Integer> LIZIZ;

    static {
        Set of = SetsKt__SetsKt.setOf((Object[]) new Integer[]{101, 103, Integer.valueOf(BuildConfig.VERSION_CODE), 208});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(of, 10));
        Iterator it = of.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(C0NJ1.LIZ(((Number) it.next()).intValue())));
        }
        LIZIZ = CollectionsKt___CollectionsKt.toSet(arrayList);
    }

    public static void LIZ(final Fragment fragment, final C606080Nj9 config, String sceneId) {
        ViewHolderCreator viewHolderCreator;
        Object windowHybridHolderCreatorSource$makeTransformedModelTransformer$1;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        Map<Integer, Function2<Fragment, C606080Nj9, C0NL6<? extends C0NPE>>> mapLIZIZ = C596430NKs.LIZ.LIZIZ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Integer, Function2<Fragment, C606080Nj9, C0NL6<? extends C0NPE>>> entry : mapLIZIZ.entrySet()) {
            linkedHashMap.put(Integer.valueOf(entry.getKey().intValue()), new ALambdaS951S0100000_14(entry.getValue(), (Function2<? super ECUIPromotion, ? super Integer, Unit>) 42));
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            int iIntValue = ((Number) entry2.getKey()).intValue();
            Function2 function2 = (Function2) entry2.getValue();
            C595980NIz c595980NIz = WindowDataMapper.LJI.get(Integer.valueOf(iIntValue));
            if (c595980NIz != null) {
                arrayList.add(new C595970NIy(iIntValue, c595980NIz.LIZ, c595980NIz.LIZIZ, function2));
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C595970NIy c595970NIy = (C595970NIy) it.next();
            final Function2<Fragment, C606080Nj9, C0NL6<? extends C0NPE>> function22 = c595970NIy.LIZLLL;
            int i = c595970NIy.LIZ;
            Set<Integer> set = LIZ;
            if (set.contains(Integer.valueOf(i))) {
                viewHolderCreator = new ViewHolderCreator() { // from class: X.0NIu
                    @Override // com.bytedance.android.ec.hybrid.list.ability.ViewHolderCreator
                    public final BaseViewHolder createViewHolder(ViewGroup parent) {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        return function22.invoke(fragment, config);
                    }
                };
            } else {
                viewHolderCreator = new ViewHolderCreator() { // from class: X.0NIv
                    @Override // com.bytedance.android.ec.hybrid.list.ability.ViewHolderCreator
                    public final BaseViewHolder createViewHolder(ViewGroup parent) {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        return function22.invoke(fragment, config);
                    }
                };
            }
            Function1 function1 = c595970NIy.LIZJ;
            Intrinsics.checkNotNull(function1, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, com.bytedance.android.window.shop.repository.tab.entity.ShopWindowItemVO>");
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(function1, 1);
            final Function1 function12 = function1;
            final Class<DTO> cls = c595970NIy.LIZIZ;
            if (set.contains(Integer.valueOf(c595970NIy.LIZ))) {
                windowHybridHolderCreatorSource$makeTransformedModelTransformer$1 = new ModelTransformer() { // from class: X.0NIw
                    @Override // com.bytedance.android.ec.hybrid.list.ability.ModelTransformer
                    public final Object modelTransform(String str) {
                        Object objFromJson;
                        if (str == null || (objFromJson = GsonUtil.fromJson(str, cls)) == null) {
                            return null;
                        }
                        return function12.invoke(objFromJson);
                    }
                };
            } else {
                windowHybridHolderCreatorSource$makeTransformedModelTransformer$1 = new WindowHybridHolderCreatorSource$makeTransformedModelTransformer$1(cls, function12);
            }
            IntRange intRange = C0NJ1.LIZ;
            int iLIZ = C0NJ1.LIZ(c595970NIy.LIZ);
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Boolean[]{Boolean.TRUE, Boolean.FALSE});
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
            Iterator it2 = listListOf.iterator();
            while (it2.hasNext()) {
                boolean zBooleanValue = ((Boolean) it2.next()).booleanValue();
                IntRange intRange2 = C0NJ1.LIZ;
                arrayList2.add(Integer.valueOf(C0NJ1.LIZLLL(Integer.valueOf(iLIZ), zBooleanValue)));
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10)), 16));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                Object next = it3.next();
                ((Number) next).intValue();
                linkedHashMap2.put(next, viewHolderCreator);
            }
            ECHybridListEngine.Companion.registerNativeHolder(sceneId, fragment, TuplesKt.to(Integer.valueOf(iLIZ), windowHybridHolderCreatorSource$makeTransformedModelTransformer$1), linkedHashMap2);
        }
    }
}
