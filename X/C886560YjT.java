package X;

import android.app.Activity;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.absettings.SearchDulRecommendCardConfigExp;
import com.ss.android.ugc.aweme.discover.absettings.SearchDulRecommendCardConfigExpTest;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.PopularRecommendConfig;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendRequestData;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YjT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886560YjT implements InterfaceC886490YjM {
    public final InterfaceC886530YjQ LIZ;
    public final C886610YjY LIZIZ;

    @Override // X.InterfaceC886490YjM
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC886930Yk4
    public final void onAttach() {
    }

    @Override // X.InterfaceC886930Yk4
    public final void onDetach() {
    }

    public final int LJIIIIZZ() {
        int iHashCode;
        long jLongValue;
        int iLIZ;
        Integer numValueOf;
        String blockReason = null;
        if (!SearchDulRecommendCardConfigExp.LIZ()) {
            return 1;
        }
        if (this.LIZ.LJJJLIIL() != 2) {
            this.LIZ.LJJJLZIJ().e("card is not a single column card");
            return 2;
        }
        if (!this.LIZ.isAttached()) {
            this.LIZ.LJJJLZIJ().e("card is not attached");
            return 3;
        }
        PopularRecommendConfig config = this.LIZ.getConfig();
        if (config != null && config.getPopularRecommendStrategy() == 1) {
            InterfaceC886480YjL interfaceC886480YjLLJJJLZIJ = this.LIZ.LJJJLZIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("card's config is disabled, reason is ");
            PopularRecommendConfig config2 = this.LIZ.getConfig();
            if (config2 != null) {
                blockReason = config2.getBlockReason();
            }
            sb.append(blockReason);
            interfaceC886480YjLLJJJLZIJ.e(StringBuilderCache.release(sb));
            return 4;
        }
        if (!Intrinsics.areEqual(this.LIZ.LJJJIL().LJIIJ, "general")) {
            return 9;
        }
        int iLIZ2 = C886690Yjg.LIZ(this.LIZ.LJJJJI());
        if (!C886980Yk9.LIZ(iLIZ2) && iLIZ2 != 554751) {
            boolean zIsShowing = this.LIZ.LJJLIIIJILLIZJL().isShowing();
            boolean zLIZ = this.LIZ.LJJLIIIJILLIZJL().LIZ();
            if (!zIsShowing && !zLIZ) {
                Activity activityLIZ = ContextExtKt.LIZ(this.LIZ.getContext());
                if (activityLIZ != null) {
                    iHashCode = activityLIZ.hashCode();
                } else {
                    iHashCode = 0;
                }
                Long l = (Long) ((LinkedHashMap) C1176270gbe.LJIIIIZZ).get(Integer.valueOf(iHashCode));
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                Set<Integer> setLIZIZ = SearchDulRecommendCardConfigExp.LIZIZ().LIZIZ();
                if (setLIZIZ != null && CollectionsKt___CollectionsKt.contains(setLIZIZ, this.LIZ.getDocType())) {
                    iLIZ = SearchDulRecommendCardConfigExp.LIZIZ().LIZLLL();
                } else {
                    iLIZ = SearchDulRecommendCardConfigExp.LIZIZ().LIZ();
                }
                if (jCurrentTimeMillis < iLIZ * 1000) {
                    return 11;
                }
                Object data = this.LIZ.getData();
                if (data instanceof SearchMixFeed) {
                    numValueOf = Integer.valueOf(((SearchMixFeed) data).getDoubleColumnLayoutType());
                } else if (data instanceof DynamicCardData) {
                    numValueOf = Integer.valueOf(((DynamicCardData) data).getDoubleColumnLayoutType());
                } else {
                    return 10;
                }
                if (numValueOf != null && numValueOf.intValue() == 3) {
                    C886610YjY c886610YjY = this.LIZIZ;
                    if (c886610YjY.LIZ()) {
                        return 0;
                    }
                    C886650Yjc c886650YjcLIZ = c886610YjY.LIZJ.LIZ();
                    if (c886650YjcLIZ.LIZ) {
                        return 0;
                    }
                    c886610YjY.LIZIZ("DoubleCardWaterfallHelper isIntercept = true");
                    return c886650YjcLIZ.LIZIZ;
                }
                return 10;
            }
            InterfaceC886480YjL interfaceC886480YjLLJJJLZIJ2 = this.LIZ.LJJJLZIJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("card is showing, showing");
            sb2.append(zIsShowing);
            sb2.append(" fakeShowing");
            sb2.append(zLIZ);
            interfaceC886480YjLLJJJLZIJ2.e(StringBuilderCache.release(sb2));
            return 6;
        }
        return 5;
    }

    public C886560YjT(C886710Yji cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.LIZ = cardContext;
        this.LIZIZ = new C886610YjY(cardContext);
    }

    @Override // X.InterfaceC886490YjM
    public final boolean LIZIZ(PopularRecommendRequestData requestData) {
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        int iLJIIIIZZ = LJIIIIZZ();
        if (iLJIIIIZZ != 0) {
            LJII("interceptFetch", iLJIIIIZZ, requestData);
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC886490YjM
    public final boolean LIZJ(PopularRecommendRequestData requestData) {
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        int iLJIIIIZZ = LJIIIIZZ();
        if (iLJIIIIZZ != 0) {
            LJII("interceptTrigger", iLJIIIIZZ, requestData);
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC886490YjM
    public final boolean LJ(PopularRecommendRequestData requestData) {
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        int iLJIIIIZZ = LJIIIIZZ();
        if (iLJIIIIZZ != 0) {
            LJII("interceptShow", iLJIIIIZZ, requestData);
            return true;
        }
        return false;
    }

    public final void LJII(String step, int i, PopularRecommendRequestData requestData) {
        String strLIZ;
        String blockReason;
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        InterfaceC886480YjL interfaceC886480YjLLJJJLZIJ = this.LIZ.LJJJLZIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(step);
        sb.append(": code = ");
        sb.append(i);
        interfaceC886480YjLLJJJLZIJ.e(StringBuilderCache.release(sb));
        if (SearchTool.LJIIJJI() && SearchDulRecommendCardConfigExpTest.LIZ().LIZ()) {
            String strLIZ2 = C886920Yk3.LIZ(i);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("step:");
            sb2.append(step);
            sb2.append(", msg: ");
            sb2.append(strLIZ2);
            SearchTool.LJIILL(StringBuilderCache.release(sb2));
            InterfaceC886480YjL interfaceC886480YjLLJJJLZIJ2 = this.LIZ.LJJJLZIJ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("wsy_logger, DoublePopularRecommendInterceptor -->  step = ");
            sb3.append(step);
            sb3.append(", msg = ");
            sb3.append(strLIZ2);
            sb3.append(", code = ");
            sb3.append(i);
            interfaceC886480YjLLJJJLZIJ2.e(StringBuilderCache.release(sb3));
        }
        if (i != 0 && i != 1 && i != 2) {
            if (i == 4) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("server shield by recom_extra_info.suggest_words_config, reason is ");
                PopularRecommendConfig config = this.LIZ.getConfig();
                if (config != null) {
                    blockReason = config.getBlockReason();
                } else {
                    blockReason = null;
                }
                sb4.append(blockReason);
                strLIZ = StringBuilderCache.release(sb4);
            } else {
                strLIZ = C886920Yk3.LIZ(i);
            }
            LJIIIZ(requestData, strLIZ, null, null, null);
        }
    }

    public final void LJIIIZ(PopularRecommendRequestData requestData, String str, String str2, String str3, String str4) {
        String string;
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        String cardId = this.LIZ.getCardId();
        String strLJJJLL = this.LIZ.LJJJLL();
        Integer docType = this.LIZ.getDocType();
        if (docType != null) {
            string = docType.toString();
        } else {
            string = null;
        }
        C886190Yis.LIZ(cardId, strLJJJLL, string, requestData.LJIIIIZZ(), requestData.LJIIL(), requestData.LJIILIIL(), null, "5", requestData.LJIILL(), str, str2, str3, str4, "a1128.b9768.c308479.d0");
    }
}
