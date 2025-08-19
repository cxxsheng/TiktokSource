package X;

import Y.ACallableS416S0100000_29;
import com.google.common.base.Supplier;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lbR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368340lbR extends AbstractC413570G3k<C1368300lbN> implements C0G4H {
    public final Supplier<C0GDR> LIZ;
    public final Supplier<String> LIZIZ;

    @Override // X.C0G4Y
    public final Observable<C1368300lbN> LJFF() {
        Observable<C1368300lbN> observableDefer = Observable.defer(new ACallableS416S0100000_29(this, 1));
        Intrinsics.checkNotNullExpressionValue(observableDefer, "defer(...)");
        return observableDefer;
    }

    public static C1368300lbN LJI(EffectChannelResponse effectChannelResponse) {
        List<EffectCategoryResponse> categoryResponseList;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (effectChannelResponse != null && (categoryResponseList = effectChannelResponse.getCategoryResponseList()) != null) {
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(categoryResponseList, 10));
            for (EffectCategoryResponse effectCategoryResponse : categoryResponseList) {
                List<Effect> totalEffects = effectCategoryResponse.getTotalEffects();
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(totalEffects, 10));
                Iterator<T> it = totalEffects.iterator();
                while (it.hasNext()) {
                    arrayList4.add(C1368750lc6.LIZ((Effect) it.next(), effectCategoryResponse.getKey()));
                }
                arrayList3.add(TuplesKt.to(effectCategoryResponse, arrayList4));
            }
            arrayList.addAll(arrayList3);
            ArrayList arrayList5 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList5, (Iterable) ((Pair) it2.next()).getSecond());
            }
            arrayList2.addAll(arrayList5);
        }
        return new C1368300lbN(new C1368260lbJ(arrayList2, arrayList), false);
    }

    public C1368340lbR(Supplier<C0GDR> effectPlatform, Supplier<String> panelSupplier) {
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(panelSupplier, "panelSupplier");
        this.LIZ = effectPlatform;
        this.LIZIZ = panelSupplier;
    }
}
