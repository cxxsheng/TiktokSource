package X;

import Y.ACListenerS79S0100000_42;
import Y.ACallableS415S0100000_28;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.api.FeedBottomBarTradeDouApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.ui.bottom.widget.helper.PoiFeedHelper;
import com.ss.android.ugc.aweme.feed.utils.TradeDouDurationManager;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.bean.PoiFeedPoiRankReqStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiFeedDouInnerCardConf;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedResStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.StandardBarInfoStruct;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.16DU, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16DU extends FeedKtAsyncPresenter {
    public int A;
    public Integer B;
    public Integer C;
    public String D;
    public long F;
    public PoiFeedDouInnerCardConf I;
    public StandardBarInfoStruct q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f4263t;
    public String u;
    public UrlModel v;
    public String w;
    public String x;
    public int y;
    public boolean z = true;
    public final CompositeDisposable E = new CompositeDisposable();
    public boolean G = true;
    public C16DY H = new C16DY();

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        Task.call(new ACallableS415S0100000_28(this, 9), MobClickHelper.getExecutorService());
        QExecutor.INSTANCE.main().post(new Runnable() { // from class: X.0kW3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewLJJIJL = this.a.getQuery().LJJIJL();
                if (viewLJJIJL != null && viewLJJIJL.getVisibility() == 0) {
                    Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
                    final C16DU c16du = this.a;
                    handlerLIZIZ.post(new Runnable() { // from class: X.16DZ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Lazy lazy = PoiFeedHelper.LIZ;
                            if (PoiFeedHelper.LIZJ(c16du.H.LJIIL())) {
                                C16DV c16dv = C16DV.LIZ;
                                Aweme awemeLJJIJLIJ = c16du.LJJIJLIJ();
                                c16dv.getClass();
                                C16DV.LJFF(awemeLJJIJLIJ, false);
                            }
                        }
                    });
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        this.E.clear();
        this.G = false;
        this.F = 0L;
        TradeDouDurationManager.LJFF = 0L;
        TradeDouDurationManager.LJI = 0L;
        TradeDouDurationManager.LJ = 0L;
        TradeDouDurationManager.LJIIIZ = 0;
        TradeDouDurationManager.LJII = "";
        TradeDouDurationManager.LJIIJ = 0;
        TradeDouDurationManager.LJIIIIZZ = "";
        this.x = null;
        this.w = null;
        C16D1.LIZ.postValue(null);
    }

    public final JSONObject LJJJJLI() {
        String aid;
        String authorUid;
        String str;
        String code;
        String str2;
        PoiStruct poiStruct;
        PoiStruct poiStruct2;
        PoiBackendType poiBackendType;
        PoiStruct poiStruct3;
        C1289540jYL c1289540jYL = new C1289540jYL();
        if (LJJJ()) {
            c1289540jYL.LIZIZ("enter_from", LJJIZ().getEventType());
        }
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String city = null;
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = null;
        }
        c1289540jYL.LIZIZ("group_id", aid);
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            authorUid = awemeLJJIJLIJ2.getAuthorUid();
        } else {
            authorUid = null;
        }
        c1289540jYL.LIZIZ("author_id", authorUid);
        c1289540jYL.LIZ(this.B, "is_name_l3");
        c1289540jYL.LIZ(this.C, "text_id");
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 != null && (poiStruct3 = awemeLJJIJLIJ3.getPoiStruct()) != null) {
            str = poiStruct3.poiId;
        } else {
            str = null;
        }
        c1289540jYL.LIZIZ("poi_id", str);
        Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
        if (awemeLJJIJLIJ4 == null || (poiStruct2 = awemeLJJIJLIJ4.getPoiStruct()) == null || (poiBackendType = poiStruct2.poiBackendType) == null || (code = poiBackendType.getCode()) == null) {
            code = "";
        }
        c1289540jYL.LIZIZ("poi_backend_type", code);
        Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
        if (awemeLJJIJLIJ5 != null && (poiStruct = awemeLJJIJLIJ5.getPoiStruct()) != null) {
            city = poiStruct.getCity();
        }
        if (StringsKt__StringsJVMKt.equals(city, C1006140cBF.LIZJ(), true)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        c1289540jYL.LIZIZ("poi_device_samecity", str2);
        return c1289540jYL.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        if (LJJJ()) {
            this.g = LJJIZ().getAweme();
        }
        getQuery().LJIIJ(R.id.z0q).LJJIJLIJ(8);
        getQuery().LJIIJ(R.id.kk0).LJJIJLIJ(0);
        getQuery().LJIIJ(R.id.z0k).LJJIJLIJ(0);
        getQuery().LJIIJ(R.id.kj8).LJJIJLIJ(0);
    }

    public final void LJJJJZ(EventMapBuilder eventMapBuilder) {
        String str;
        String code;
        PoiStruct poiStruct;
        PoiBackendType poiBackendType;
        PoiStruct poiStruct2;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (poiStruct2 = awemeLJJIJLIJ.getPoiStruct()) != null) {
            str = poiStruct2.poiId;
        } else {
            str = null;
        }
        eventMapBuilder.appendParam("poi_id", str);
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 == null || (poiStruct = awemeLJJIJLIJ2.getPoiStruct()) == null || (poiBackendType = poiStruct.poiBackendType) == null || (code = poiBackendType.getCode()) == null) {
            code = "";
        }
        eventMapBuilder.appendParam("poi_backend_type", code);
        eventMapBuilder.appendParam("rank_code", this.H.LJII());
        eventMapBuilder.appendParam("genre", this.H.LIZJ());
        eventMapBuilder.appendParam("tab", this.H.LJIILIIL());
        eventMapBuilder.appendParam("detail_rank", this.H.LIZIZ());
        C16D0 c16d0 = PoiRankFeedResStruct.Companion;
        Integer numValueOf = Integer.valueOf(this.H.LJIIJ());
        c16d0.getClass();
        eventMapBuilder.appendParam("leaderboard_type", C16D0.LIZ(numValueOf));
        eventMapBuilder.appendParam("ip_name", this.H.LIZLLL());
        eventMapBuilder.appendParam("ip_theme", this.H.LJ());
    }

    public static boolean LJJJJLL(C16DU c16du, TextView textView) {
        c16du.getClass();
        CharSequence text = textView.getText();
        if (text == null) {
            return false;
        }
        int width = textView.getWidth();
        if (width == 0) {
            c16du.getView().measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            width = c16du.getView().getMeasuredWidth();
        }
        int paddingLeft = (width - textView.getPaddingLeft()) - textView.getPaddingRight();
        Rect rect = new Rect();
        textView.getPaint().getTextBounds(text.toString(), 0, text.length(), rect);
        if (rect.width() <= paddingLeft) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(final View view, QModel qModel) throws Throwable {
        List<StandardBarInfoStruct> list;
        String str;
        Object objCreateFailure;
        int i;
        String str2;
        String aid;
        String str3;
        String str4;
        PoiStruct poiStruct;
        Intrinsics.checkNotNullParameter(view, "view");
        if (LJJIJLIJ() == null) {
            return;
        }
        TradeDouDurationManager.LJFF = 0L;
        TradeDouDurationManager.LJI = 0L;
        TradeDouDurationManager.LJ = 0L;
        TradeDouDurationManager.LJIIIZ = 0;
        TradeDouDurationManager.LJII = "";
        TradeDouDurationManager.LJIIJ = 0;
        TradeDouDurationManager.LJIIIIZZ = "";
        this.x = null;
        this.w = null;
        C16D1.LIZ.postValue(null);
        getQuery().LJFF(new ACListenerS79S0100000_42(this, 25));
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (list = awemeLJJIJLIJ.standardBarInfoList) != null) {
            for (StandardBarInfoStruct standardBarInfoStruct : list) {
                if (standardBarInfoStruct.bizScene == 4) {
                    this.q = standardBarInfoStruct;
                    getQuery().LJJ(new ALambdaS553S0200000_28(this, view, 41));
                    StandardBarInfoStruct standardBarInfoStruct2 = this.q;
                    if (standardBarInfoStruct2 != null) {
                        str = standardBarInfoStruct2.extra;
                    } else {
                        str = null;
                    }
                    this.u = str;
                    if (str != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(str);
                            this.r = jSONObject.optString("city_code");
                            this.s = jSONObject.optString("related_food_sub_text");
                            if (jSONObject.optInt("related_food_is_dish") == 1) {
                                i = 0;
                            } else {
                                i = 1;
                            }
                            this.B = i;
                            this.C = Integer.valueOf(jSONObject.optInt("related_food_text_id"));
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.pre.fee192", "oasbi", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1865boximpl(objCreateFailure);
                    }
                    Lazy lazy = PoiFeedHelper.LIZ;
                    Intrinsics.checkNotNull(standardBarInfoStruct);
                    C16DY c16dyLIZIZ = PoiFeedHelper.LIZIZ(standardBarInfoStruct);
                    this.H = c16dyLIZIZ;
                    final int iLJIIL = c16dyLIZIZ.LJIIL();
                    Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                    if (awemeLJJIJLIJ2 == null || (poiStruct = awemeLJJIJLIJ2.getPoiStruct()) == null || (str2 = poiStruct.poiId) == null) {
                        str2 = "";
                    }
                    boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
                    GsonBuilder gsonBuilder = new GsonBuilder();
                    gsonBuilder.disableHtmlEscaping();
                    Gson gsonCreate = gsonBuilder.create();
                    Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
                    if (awemeLJJIJLIJ3 != null) {
                        aid = awemeLJJIJLIJ3.getAid();
                    } else {
                        aid = null;
                    }
                    String strLJII = this.H.LJII();
                    StandardBarInfoStruct standardBarInfoStruct3 = this.q;
                    if (standardBarInfoStruct3 != null) {
                        str3 = standardBarInfoStruct3.extra;
                    } else {
                        str3 = null;
                    }
                    String json = GsonProtectorUtils.toJson(gsonCreate, new PoiFeedPoiRankReqStruct(null, strLJII, aid, str3, null));
                    final long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (PoiFeedHelper.LIZJ(iLJIIL)) {
                        str4 = null;
                    } else {
                        str4 = json;
                        json = null;
                    }
                    FeedBottomBarTradeDouApi.LIZ.getClass();
                    Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(FeedBottomBarTradeDouApi.class);
                    Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                    ((FeedBottomBarTradeDouApi) objCreate).requestPoiTradeGoodsFoodsRecommendBottomBar(iLJIIL, str2, zIsLocationEnabled, str4, json).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C965780b89>() { // from class: X.0cO7
                        @Override // io.reactivex.SingleObserver
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                            this.a.E.add(d);
                        }

                        @Override // io.reactivex.SingleObserver
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            this.a.LJJJLL(Long.valueOf(jElapsedRealtime2), "0", e.getMessage());
                        }

                        @Override // io.reactivex.SingleObserver
                        public final void onSuccess(C965780b89 c965780b89) {
                            C964880b6h c964880b6hLJI;
                            UrlModel urlModelLIZ;
                            String strLIZJ;
                            String strLIZIZ;
                            boolean zBooleanValue;
                            String strLIZJ2;
                            Object objCreateFailure2;
                            C965780b89 resp = c965780b89;
                            Intrinsics.checkNotNullParameter(resp, "resp");
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                            Integer numLJ = resp.LJ();
                            if (numLJ != null && numLJ.intValue() == 0) {
                                this.a.LJJJLL(Long.valueOf(jElapsedRealtime2), ProfileManager.VERSION, resp.LJFF());
                            } else {
                                this.a.LJJJLL(Long.valueOf(jElapsedRealtime2), "0", resp.LJFF());
                            }
                            Lazy lazy2 = PoiFeedHelper.LIZ;
                            if (PoiFeedHelper.LIZJ(iLJIIL)) {
                                c964880b6hLJI = resp.LIZLLL();
                            } else {
                                c964880b6hLJI = resp.LJI();
                            }
                            C16DU c16du = this.a;
                            String strLIZJ3 = null;
                            if (c964880b6hLJI != null) {
                                urlModelLIZ = c964880b6hLJI.LIZ();
                            } else {
                                urlModelLIZ = null;
                            }
                            c16du.v = urlModelLIZ;
                            C16DU c16du2 = this.a;
                            if (c964880b6hLJI != null) {
                                strLIZJ = c964880b6hLJI.LIZJ();
                            } else {
                                strLIZJ = null;
                            }
                            c16du2.w = strLIZJ;
                            C16DU c16du3 = this.a;
                            if (c964880b6hLJI != null) {
                                strLIZIZ = c964880b6hLJI.LIZIZ();
                            } else {
                                strLIZIZ = null;
                            }
                            c16du3.x = strLIZIZ;
                            String strLIZJ4 = resp.LIZJ();
                            if (strLIZJ4 != null) {
                                C16DU c16du4 = this.a;
                                try {
                                    JSONObject jSONObject2 = new JSONObject(strLIZJ4);
                                    c16du4.y = jSONObject2.optInt("food_feed_ui");
                                    c16du4.A = jSONObject2.optInt("food_feed_theme");
                                    objCreateFailure2 = Unit.INSTANCE;
                                    Result.m1866constructorimpl(objCreateFailure2);
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.q.pre.FeedBottomBarPoiTradeDouPresenter$requestFeedBottomBar$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure2 = ResultKt.createFailure(th2);
                                    Result.m1866constructorimpl(objCreateFailure2);
                                }
                                Result.m1865boximpl(objCreateFailure2);
                            }
                            this.a.I = resp.LIZ();
                            C16DU c16du5 = this.a;
                            Boolean boolLIZIZ = resp.LIZIZ();
                            if (boolLIZIZ != null) {
                                zBooleanValue = boolLIZIZ.booleanValue();
                            } else {
                                zBooleanValue = true;
                            }
                            c16du5.z = zBooleanValue;
                            final AsyncQuery asyncQueryLJIIJ = this.a.getQuery().LJIIJ(R.id.z0q);
                            if (c964880b6hLJI != null) {
                                strLIZJ2 = c964880b6hLJI.LIZJ();
                            } else {
                                strLIZJ2 = null;
                            }
                            if (!TextUtils.isEmpty(strLIZJ2)) {
                                C16DU c16du6 = this.a;
                                Resources resources = c16du6.getQContext().context().getResources();
                                Object[] objArr = new Object[2];
                                objArr[0] = " ";
                                if (c964880b6hLJI != null) {
                                    strLIZJ3 = c964880b6hLJI.LIZJ();
                                }
                                objArr[1] = strLIZJ3;
                                c16du6.f4263t = resources.getString(R.string.__res_0x7f111bc9, objArr);
                                asyncQueryLJIIJ.LJJIJLIJ(0);
                                asyncQueryLJIIJ.LJJIII(this.a.f4263t);
                                Lazy lazy3 = PoiFeedHelper.LIZ;
                                if (PoiFeedHelper.LIZJ(iLJIIL)) {
                                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z0q);
                                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kk0);
                                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof TextView)) {
                                        final C16DU c16du7 = this.a;
                                        TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new Runnable() { // from class: X.0cO8
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                if (C16DU.LJJJJLL(c16du7, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) || C16DU.LJJJJLL(c16du7, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2)) {
                                                    asyncQueryLJIIJ.LJJIJLIJ(8);
                                                }
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            asyncQueryLJIIJ.LJJIJLIJ(8);
                        }
                    });
                }
            }
        }
        getQuery().LJIIJ(R.id.z0k).LJIILIIL(R.drawable.__res_0x7f0813e6);
    }

    public final void LJJJLL(Long l, String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("request_id", "");
        eventMapBuilderNewBuilder.appendParam("result", str);
        eventMapBuilderNewBuilder.appendParam("error_msg", str2);
        eventMapBuilderNewBuilder.appendParam("total_duration", l);
        String str3 = TradeDouDurationManager.LIZ;
        eventMapBuilderNewBuilder.appendParam("scene_type", this.H.LJIIL());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("trade_dou_discount_feedbar_performance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBarPoiTradeDouPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBarPoiTradeDouPresenter", "netFeedBarDurationMob", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "0");
    }

    public final void LJJJLIIL(int i, String str, String str2, String str3, Long l) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("request_id", str);
        eventMapBuilderNewBuilder.appendParam("result", str2);
        eventMapBuilderNewBuilder.appendParam("error_msg", str3);
        eventMapBuilderNewBuilder.appendParam("total_duration", l);
        eventMapBuilderNewBuilder.appendParam("is_preload_request", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("aweme_count", i);
        String str4 = TradeDouDurationManager.LIZ;
        eventMapBuilderNewBuilder.appendParam("scene_type", this.H.LJIIL());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dou_discount_feed_network_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBarPoiTradeDouPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBarPoiTradeDouPresenter", "netDurationMob", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;I)V", "0");
    }
}
