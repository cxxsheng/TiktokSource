package X;

import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.service.FeedPaymentTrackUtilService;
import com.ss.android.ugc.aweme.playlet.api.CampaignAdExtra;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0u5g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694610u5g implements IFeedPaymentTrackUtilService {
    public static final C1694610u5g LIZIZ = new C1694610u5g();
    public final /* synthetic */ IFeedPaymentTrackUtilService LIZ;

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final String LIZ(SeriesStructV2 seriesStructV2) {
        return this.LIZ.LIZ(seriesStructV2);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final CampaignAdExtra LIZIZ(FeedParam feedParam) {
        return this.LIZ.LIZIZ(feedParam);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final JSONObject LIZJ(Boolean bool, String str, String str2, String str3, String enterType, Long l, Long l2, boolean z, String str4, String str5) {
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        return this.LIZ.LIZJ(bool, str, str2, str3, enterType, l, l2, z, str4, str5);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final Map<String, String> LIZLLL(String str) {
        return this.LIZ.LIZLLL(str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final String LJ(Aweme aweme) {
        return this.LIZ.LJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final HashMap<String, String> LJFF(String queryParam) {
        Intrinsics.checkNotNullParameter(queryParam, "queryParam");
        return this.LIZ.LJFF(queryParam);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final HashMap<String, String> LJI(String queryParam) {
        Intrinsics.checkNotNullParameter(queryParam, "queryParam");
        return this.LIZ.LJI(queryParam);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final Map<String, String> LJII(String str) {
        return this.LIZ.LJII(str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final String LJIIIIZZ(FeedParam feedParam, String str) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return this.LIZ.LJIIIIZZ(feedParam, str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final String LJIIIZ(Aweme aweme) {
        return this.LIZ.LJIIIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final Map<String, String> LJIIJ(Aweme aweme, String str) {
        return this.LIZ.LJIIJ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final CampaignAdExtra LJIIJJI(String str) {
        return this.LIZ.LJIIJJI(str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final String LJIIL(Aweme aweme) {
        return this.LIZ.LJIIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final HashMap LJIILIIL(Aweme aweme, FeedParam feedParam, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return this.LIZ.LJIILIIL(aweme, feedParam, z);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final void LJIILJJIL(FeedParam feedParam, HashMap<String, String> targetMap, Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        Intrinsics.checkNotNullParameter(targetMap, "targetMap");
        this.LIZ.LJIILJJIL(feedParam, targetMap, aweme, z);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final Map<String, String> LJIILL(Aweme aweme) {
        return this.LIZ.LJIILL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final String LJIILLIIL(Aweme aweme) {
        return this.LIZ.LJIILLIIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final void LJIIZILJ(Aweme aweme, HashMap<String, String> targetMap) {
        Intrinsics.checkNotNullParameter(targetMap, "targetMap");
        this.LIZ.LJIIZILJ(aweme, targetMap);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final Map<String, String> LJIJ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return this.LIZ.LJIJ(feedParam);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final Map<String, String> LJIJI(FeedParam feedParam) {
        return this.LIZ.LJIJI(feedParam);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final String LJIJJ(Context context, String str, String str2, Aweme aweme, Object obj, TicketEntrance ticketEntrance, String str3) {
        Intrinsics.checkNotNullParameter(ticketEntrance, "ticketEntrance");
        return this.LIZ.LJIJJ(context, str, str2, aweme, obj, ticketEntrance, str3);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final Map<String, String> LJIJJLI(String str) {
        return this.LIZ.LJIJJLI(str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final void LJIL(Aweme aweme, HashMap<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.LJIL(aweme, params);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final Map<String, String> LJJ(String str, String str2, String str3) {
        return this.LIZ.LJJ(str, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final Map<String, String> LJJI(Object obj) {
        return this.LIZ.LJJI(obj);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final Map<String, String> LJJIFFI(FeedParam feedParam, String str) {
        return this.LIZ.LJJIFFI(feedParam, str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final String LJJII(C1695330u6q c1695330u6q) {
        return this.LIZ.LJJII(c1695330u6q);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final String LJJIII(Aweme aweme) {
        return this.LIZ.LJJIII(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
    public final String LJJIIJ(Aweme aweme) {
        return this.LIZ.LJJIIJ(aweme);
    }

    public C1694610u5g() {
        IFeedPaymentTrackUtilService iFeedPaymentTrackUtilServiceLJJIIJZLJL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedPaymentTrackUtilService.class, false);
        if (serviceFromMap != null) {
            iFeedPaymentTrackUtilServiceLJJIIJZLJL = (IFeedPaymentTrackUtilService) serviceFromMap;
        } else {
            iFeedPaymentTrackUtilServiceLJJIIJZLJL = FeedPaymentTrackUtilService.LJJIIJZLJL();
        }
        this.LIZ = iFeedPaymentTrackUtilServiceLJJIIJZLJL == null ? new IFeedPaymentTrackUtilService() { // from class: X.0u2z
            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final String LIZ(SeriesStructV2 seriesStructV2) {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final CampaignAdExtra LIZIZ(FeedParam feedParam) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final String LJ(Aweme aweme) {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final String LJIIIIZZ(FeedParam feedParam, String str) {
                Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                return "";
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final String LJIIIZ(Aweme aweme) {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final CampaignAdExtra LJIIJJI(String str) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final String LJIIL(Aweme aweme) {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final HashMap LJIILIIL(Aweme aweme, FeedParam feedParam, boolean z) {
                Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                return null;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final void LJIILJJIL(FeedParam feedParam, HashMap<String, String> targetMap, Aweme aweme, boolean z) {
                Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                Intrinsics.checkNotNullParameter(targetMap, "targetMap");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final String LJIILLIIL(Aweme aweme) {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final void LJIIZILJ(Aweme aweme, HashMap<String, String> targetMap) {
                Intrinsics.checkNotNullParameter(targetMap, "targetMap");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final String LJIJJ(Context context, String str, String str2, Aweme aweme, Object obj, TicketEntrance ticketEntrance, String str3) {
                Intrinsics.checkNotNullParameter(ticketEntrance, "ticketEntrance");
                return "";
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final void LJIL(Aweme aweme, HashMap<String, String> params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final String LJJII(C1695330u6q c1695330u6q) {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final String LJJIII(Aweme aweme) {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final String LJJIIJ(Aweme aweme) {
                return "";
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final Map<String, String> LIZLLL(String str) {
                return new LinkedHashMap();
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final Map<String, String> LJII(String str) {
                return new LinkedHashMap();
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final Map<String, String> LJIILL(Aweme aweme) {
                return MapsKt__MapsKt.emptyMap();
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final Map<String, String> LJIJI(FeedParam feedParam) {
                return new LinkedHashMap();
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final Map<String, String> LJIJJLI(String str) {
                return new LinkedHashMap();
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final Map<String, String> LJJI(Object obj) {
                return new LinkedHashMap();
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final HashMap<String, String> LJFF(String queryParam) {
                Intrinsics.checkNotNullParameter(queryParam, "queryParam");
                return new HashMap<>();
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final HashMap<String, String> LJI(String queryParam) {
                Intrinsics.checkNotNullParameter(queryParam, "queryParam");
                return new HashMap<>();
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final Map<String, String> LJIJ(FeedParam feedParam) {
                Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                return new LinkedHashMap();
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final Map<String, String> LJIIJ(Aweme aweme, String str) {
                return MapsKt__MapsKt.emptyMap();
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final Map<String, String> LJJIFFI(FeedParam feedParam, String str) {
                return new LinkedHashMap();
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final Map<String, String> LJJ(String str, String str2, String str3) {
                return new LinkedHashMap();
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IFeedPaymentTrackUtilService
            public final JSONObject LIZJ(Boolean bool, String str, String str2, String str3, String enterType, Long l, Long l2, boolean z, String str4, String str5) {
                Intrinsics.checkNotNullParameter(enterType, "enterType");
                return new JSONObject();
            }
        } : iFeedPaymentTrackUtilServiceLJJIIJZLJL;
    }
}
