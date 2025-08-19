package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.hunter.component.HunterDataManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedEventCardClientData;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Yyd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895960Yyd extends C0YEH implements C0YD6 {
    public static final /* synthetic */ int LJIIZILJ = 0;
    public final String LJ;
    public final String LJFF;
    public final C895940Yyb LJI;
    public final BaseListPresenter<C895940Yyb> LJII;
    public final C0YZE LJIIIIZZ;
    public int LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;

    @Override // X.C0YEH
    public final void LIZ() {
        BaseListPresenter<C895940Yyb> baseListPresenter = this.LJII;
        C895970Yye c895970Yye = new C895970Yye(0);
        c895970Yye.LIZIZ = this.LJI.b;
        c895970Yye.LIZJ = (String) this.LJIIJJI.getValue();
        c895970Yye.LIZ = (String) this.LJIILIIL.getValue();
        c895970Yye.LIZLLL = this.LJ;
        c895970Yye.LJ = Integer.valueOf(this.LJIIIZ);
        c895970Yye.LJFF = Integer.valueOf(((Number) this.LJIIJ.getValue()).intValue());
        c895970Yye.LJI = "goods_inner_load_more";
        c895970Yye.LJII = "ecom_general_inner";
        c895970Yye.LJIIIIZZ = this.LJFF;
        c895970Yye.LJIIIZ = (String) this.LJIIL.getValue();
        c895970Yye.LJIIJ = (String) this.LJIILJJIL.getValue();
        c895970Yye.LJIIJJI = (String) this.LJIILL.getValue();
        c895970Yye.LJIIL = ISearchService.Companion.LIZ(ISearchService.LIZ).getSearchSessionId();
        c895970Yye.LJIILIIL = (String) this.LJIILLIIL.getValue();
        baseListPresenter.sendRequest(4, c895970Yye);
        this.LJI.addNotifyListener(this.LJIIIIZZ);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0YZE] */
    public C895960Yyd(String str, String str2, final JSONObject jSONObject, List list) {
        super(jSONObject);
        this.LJ = str;
        this.LJFF = str2;
        C895940Yyb c895940Yyb = new C895940Yyb(list);
        this.LJI = c895940Yyb;
        BaseListPresenter<C895940Yyb> baseListPresenter = new BaseListPresenter<>();
        this.LJII = baseListPresenter;
        this.LJIIIIZZ = new InterfaceC410620Fwf() { // from class: X.0YZE
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v0, types: [T, java.util.ArrayList] */
            @Override // X.InterfaceC410620Fwf
            public final void onSuccess() throws JSONException {
                String str3;
                FeedEventCardInfo feedEventCardInfo;
                FeedEventCardClientData feedEventCardClientData;
                JSONObject jSONObject2;
                FeedEventCardInfo feedEventCardInfo2;
                FeedEventCardInfo feedEventCardInfo3;
                C895960Yyd c895960Yyd = this.a;
                c895960Yyd.LJI.clearNotifyListener(c895960Yyd.LJIIIIZZ);
                C895960Yyd c895960Yyd2 = this.a;
                c895960Yyd2.LIZJ = c895960Yyd2.LJI.isHasMore();
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                SearchCommodityAggregateResponse searchCommodityAggregateResponse = (SearchCommodityAggregateResponse) this.a.LJI.getData();
                if (searchCommodityAggregateResponse != null) {
                    C895960Yyd c895960Yyd3 = this.a;
                    List<SearchAggregateCommodity> items = searchCommodityAggregateResponse.getItems();
                    if (items != null) {
                        ?? arrayList = new ArrayList();
                        Iterator<T> it = items.iterator();
                        while (it.hasNext()) {
                            Aweme aweme = ((SearchAggregateCommodity) it.next()).getAweme();
                            if (aweme != null) {
                                arrayList.add(aweme);
                            }
                        }
                        objectRef.element = arrayList;
                        ArrayList arrayList2 = new ArrayList();
                        int i = 0;
                        for (Object obj : items) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) obj;
                            Aweme aweme2 = searchAggregateCommodity.getAweme();
                            if (aweme2 != null && aweme2.getAwemeType() == 156) {
                                EventTrackingUtils.getSearchParamsFromPipeline(searchAggregateCommodity.getAweme(), AppMonitor.INSTANCE.getCurrentActivity());
                                Aweme aweme3 = searchAggregateCommodity.getAweme();
                                List<Aweme> awemeList = null;
                                if (aweme3 != null && (feedEventCardInfo3 = aweme3.feedEventCardInfo) != null) {
                                    str3 = feedEventCardInfo3.feData;
                                } else {
                                    str3 = null;
                                }
                                try {
                                    JSONObject jSONObject3 = new JSONObject(str3);
                                    Object objOpt = jSONObject3.opt("logExtraDict");
                                    if ((objOpt instanceof JSONObject) && (jSONObject2 = (JSONObject) objOpt) != null) {
                                        jSONObject2.put("rank", c895960Yyd3.LJIIIZ + i);
                                        jSONObject3.put("logExtraDict", jSONObject2);
                                        Aweme aweme4 = searchAggregateCommodity.getAweme();
                                        if (aweme4 != null && (feedEventCardInfo2 = aweme4.feedEventCardInfo) != null) {
                                            feedEventCardInfo2.feData = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                                        }
                                    }
                                    String strOptString = jSONObject3.optString("cache_key");
                                    Aweme aweme5 = searchAggregateCommodity.getAweme();
                                    if (aweme5 != null && (feedEventCardInfo = aweme5.feedEventCardInfo) != null && (feedEventCardClientData = feedEventCardInfo.clientData) != null) {
                                        awemeList = feedEventCardClientData.getAwemeList();
                                    }
                                    if (strOptString != null && awemeList != null) {
                                        HunterDataManager.INSTANCE.relateAwemesForKey(awemeList, strOptString);
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.de.sea384", "osu", "java/lang/Exception", ProfileManager.VERSION);
                                    EnsureManager.ensureNotReachHere(e, "SearchCommerceHandler");
                                }
                            }
                            arrayList2.add(Unit.INSTANCE);
                            i = i2;
                        }
                        c895960Yyd3.LJIIIZ += items.size();
                    }
                }
                C895960Yyd c895960Yyd4 = this.a;
                List<? extends Aweme> listEmptyList = (List) objectRef.element;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                c895960Yyd4.LIZIZ(listEmptyList);
            }

            @Override // X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                C895960Yyd c895960Yyd = this.a;
                c895960Yyd.LJI.clearNotifyListener(c895960Yyd.LJIIIIZZ);
                this.a.LIZIZ(CollectionsKt__CollectionsKt.emptyList());
            }
        };
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.search.detail.SearchCommerceHandler$count$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int iIntValue;
                Number number;
                JSONObject jSONObject2 = jSONObject;
                Object objOpt = null;
                if (jSONObject2 != null) {
                    objOpt = jSONObject2.opt("count");
                }
                if ((objOpt instanceof Number) && (number = (Number) objOpt) != null) {
                    iIntValue = number.intValue();
                } else {
                    iIntValue = 10;
                }
                return Integer.valueOf(iIntValue);
            }
        });
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(jSONObject, 939));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(jSONObject, 937));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(jSONObject, 940));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(jSONObject, 935));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(jSONObject, 936));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(jSONObject, 938));
        baseListPresenter.bindModel(c895940Yyb);
        this.LIZJ = true;
    }
}
