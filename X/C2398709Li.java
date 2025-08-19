package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lvideo.filter.model.FilterCategoryResponse;
import com.ss.android.ugc.aweme.lvideo.filter.model.FilterResultResponse;
import com.ss.android.ugc.aweme.lvideo.filter.model.LoadMoreStatus;
import com.ss.android.ugc.aweme.lvideo.filter.repo.TheaterFilterApi;
import com.ss.android.ugc.aweme.lvideo.filter.repo.TheaterFilterRepository$queryFilms$2;
import com.ss.android.ugc.aweme.lvideo.filter.repo.TheaterFilterRepository$queryFilms$3;
import com.ss.android.ugc.aweme.lvideo.filter.utils.RetorfitUtilsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* renamed from: X.09Li, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2398709Li {
    public final Lazy LIZ;
    public final C2399009Ll LIZIZ;
    public final C2399109Lm LIZJ;
    public final HashMap<String, C15WW> LIZLLL;
    public LoadMoreStatus LJ;
    public String LJFF;
    public int LJI;
    public int LJII;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09Ll] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.09Lm] */
    public C2398709Li() {
        Lazy lazyLIZ = RetorfitUtilsKt.LIZ(TheaterFilterApi.class);
        this.LIZ = lazyLIZ;
        final TheaterFilterApi theaterFilterApi = (TheaterFilterApi) lazyLIZ.getValue();
        this.LIZIZ = new FlowUseCase<C2399309Lo, FilterCategoryResponse>(theaterFilterApi) { // from class: X.09Ll
            public final TheaterFilterApi LIZIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
                Intrinsics.checkNotNullParameter(theaterFilterApi, "api");
                this.LIZIZ = theaterFilterApi;
            }

            @Override // com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase
            public final Flow<C09I5<FilterCategoryResponse>> LIZ(C2399309Lo c2399309Lo) {
                C2399309Lo parameters = c2399309Lo;
                Intrinsics.checkNotNullParameter(parameters, "parameters");
                return ResultKt.LIZ(this.LIZIZ.filterCategory(parameters.LIZ, parameters.LIZIZ));
            }
        };
        final TheaterFilterApi theaterFilterApi2 = (TheaterFilterApi) lazyLIZ.getValue();
        this.LIZJ = new FlowUseCase<C2399209Ln, FilterResultResponse>(theaterFilterApi2) { // from class: X.09Lm
            public final TheaterFilterApi LIZIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
                Intrinsics.checkNotNullParameter(theaterFilterApi2, "api");
                this.LIZIZ = theaterFilterApi2;
            }

            @Override // com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase
            public final Flow<C09I5<FilterResultResponse>> LIZ(C2399209Ln c2399209Ln) {
                C2399209Ln parameters = c2399209Ln;
                Intrinsics.checkNotNullParameter(parameters, "parameters");
                return ResultKt.LIZ(this.LIZIZ.filterResult(parameters.LIZ, parameters.LIZIZ, parameters.LIZJ, parameters.LIZLLL));
            }
        };
        this.LIZLLL = new HashMap<>();
        this.LJ = LoadMoreStatus.IDLE;
        this.LJFF = "";
    }

    public final boolean LIZ(C15WW filterCategory) {
        int iIntValue;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(filterCategory, "filterCategory");
        HashMap<String, C15WW> map = this.LIZLLL;
        Integer numLIZ = filterCategory.LIZ();
        int iIntValue2 = 0;
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        C15WW c15ww = map.get(String.valueOf(iIntValue));
        if (c15ww != null) {
            strLIZIZ = c15ww.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (Intrinsics.areEqual(strLIZIZ, filterCategory.LIZIZ())) {
            return false;
        }
        HashMap<String, C15WW> map2 = this.LIZLLL;
        Integer numLIZ2 = filterCategory.LIZ();
        if (numLIZ2 != null) {
            iIntValue2 = numLIZ2.intValue();
        }
        map2.put(String.valueOf(iIntValue2), filterCategory);
        return true;
    }

    public final Flow LIZIZ(int i, boolean z) {
        String strRelease;
        StringBuilder sb;
        C2399209Ln c2399209Ln;
        if (z) {
            strRelease = this.LJFF;
        } else {
            Set<Map.Entry<String, C15WW>> setEntrySet = this.LIZLLL.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10));
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((C15WW) ((Map.Entry) it.next()).getValue()).LIZIZ());
            }
            Iterator it2 = arrayList.iterator();
            strRelease = "";
            int i2 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) next;
                if (i2 == 0) {
                    sb = StringBuilderCache.get();
                    sb.append(strRelease);
                } else {
                    sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(',');
                }
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
                i2 = i3;
            }
        }
        this.LJFF = strRelease;
        if (!z) {
            c2399209Ln = new C2399209Ln(strRelease, 0, 0, i);
        } else {
            c2399209Ln = new C2399209Ln(strRelease, this.LJI, this.LJII, i);
        }
        return FlowKt.onCompletion(FlowKt.onStart(ResultKt.LJI(LIZIZ(c2399209Ln), new ALambdaS888S0100000_4(this, 546)), new TheaterFilterRepository$queryFilms$2(z, this, null)), new TheaterFilterRepository$queryFilms$3(z, this, null));
    }
}
