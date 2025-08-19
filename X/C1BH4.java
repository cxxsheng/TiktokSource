package X;

import X.C1290650ja8;
import X.C1294110jfi;
import X.C14HE;
import X.C19343610fH;
import X.C1BH6;
import X.C1BH7;
import X.C1BHE;
import X.C555740Lk9;
import X.C565840M1b;
import X.C826310WMw;
import X.C920003bv;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.c2feed.api.C2RecommendApi;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecFirstCacheReplaceOpt;
import com.ss.android.ugc.aweme.c2feed.flow.C2RecommendOuterFlow;
import com.ss.android.ugc.aweme.c2feed.helper.AbsVideoCoverShrinkUtil;
import com.ss.android.ugc.aweme.c2feed.helper.DataUtils;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.services.IFeedDebugService;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BH4, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BH4 {
    public static Function0 LIZ(final boolean z, final boolean z2, final boolean z3, final C1BHE c1bhe, int i) {
        Lazy<C2RecommendApi> lazy = C2RecommendOuterFlow.W;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z3 = false;
        }
        if ((i & 8) != 0) {
            c1bhe = null;
        }
        return new Function0<FeedItemList>() { // from class: com.ss.android.ugc.aweme.c2feed.flow.C2RecommendOuterFlow$Companion$getPrefetchRequestAct$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FeedItemList invoke() {
                String strLIZ;
                String feedDebugMockInfo;
                int i2;
                SsResponse<FeedItemList> ssResponseExecute;
                HashMap<String, Object> map = new HashMap<>();
                map.put("is_outer_first_req", Boolean.valueOf(!z));
                boolean z4 = false;
                map.put("use_cache_type", 0);
                C1BH6 c1bh6 = new C1BH6(0);
                boolean z5 = z;
                boolean z6 = z2;
                c1bh6.d = 0L;
                c1bh6.e = 0L;
                Lazy lazy2 = DataUtils.LIZ;
                c1bh6.i = Double.valueOf(DataUtils.LIZ());
                c1bh6.l = Integer.valueOf(C19343610fH.LIZIZ.LIZIZ().LIZIZ());
                c1bh6.f4600m = Integer.valueOf(C1294110jfi.LIZIZ());
                int i3 = C14HE.LJIIL;
                C920003bv.LIZ.getClass();
                c1bh6.p = Integer.valueOf(C14HE.LJIILL());
                if (((Boolean) DataUtils.LIZIZ.getValue()).booleanValue()) {
                    strLIZ = C826310WMw.LIZ();
                    Intrinsics.checkNotNullExpressionValue(strLIZ, "get(...)");
                } else {
                    strLIZ = "";
                }
                c1bh6.r = strLIZ;
                IFeedDebugService iFeedDebugServiceFeedDebug = LocalTest.get().feedDebug();
                if (iFeedDebugServiceFeedDebug != null) {
                    feedDebugMockInfo = iFeedDebugServiceFeedDebug.getFeedDebugMockInfo();
                } else {
                    feedDebugMockInfo = null;
                }
                c1bh6.s = feedDebugMockInfo;
                c1bh6.u = 1;
                c1bh6.v = null;
                c1bh6.w = null;
                c1bh6.y = null;
                c1bh6.x = null;
                c1bh6.z = null;
                c1bh6.C = DataUtils.LJ();
                c1bh6.F = 0;
                c1bh6.f4598J = null;
                c1bh6.A = AbsVideoCoverShrinkUtil.LIZ(C565840M1b.LIZJ);
                c1bh6.L = Boolean.valueOf(!z5);
                c1bh6.N = Boolean.valueOf(z6);
                boolean z7 = z;
                int iIntValue = ((Number) C2RecFirstCacheReplaceOpt.LIZ.getValue()).intValue();
                int i4 = 4;
                if (1 <= iIntValue && iIntValue < 4) {
                    z4 = true;
                } else {
                    i4 = 1;
                }
                c1bh6.a = i4;
                c1bh6.f = 12;
                c1bh6.b = "homepage_square";
                if (z7) {
                    i2 = 25;
                } else if (z4) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                c1bh6.k = i2;
                c1bh6.LIZIZ(map);
                if (z3) {
                    Lazy<C2RecommendApi> lazy3 = C2RecommendOuterFlow.W;
                    Call<C1290650ja8> callLIZIZ = C1BH7.LIZIZ(C2RecommendOuterFlow.W.getValue(), c1bh6, "homepage_square");
                    C1BHE c1bhe2 = c1bhe;
                    Intrinsics.checkNotNullParameter(callLIZIZ, "<this>");
                    ssResponseExecute = C1BH7.LIZ(callLIZIZ, c1bh6, c1bhe2);
                } else {
                    Lazy<C2RecommendApi> lazy4 = C2RecommendOuterFlow.W;
                    ssResponseExecute = C1BH7.LIZJ(C2RecommendOuterFlow.W.getValue(), c1bh6, "homepage_square").execute();
                }
                C555740Lk9.LIZ(c1bh6, ssResponseExecute);
                if (ssResponseExecute == null) {
                    return null;
                }
                return ssResponseExecute.body();
            }
        };
    }
}
