package Y;

import X.AbstractC1684650tpc;
import X.C0YC6;
import X.C0Z0A;
import X.C0Z9Z;
import X.C1171180gTR;
import X.C1175280ga3;
import X.C1181130gjU;
import X.C1183260gmv;
import X.C862610Xlw;
import X.C862700Xm5;
import X.C862710Xm6;
import X.C866850Xsm;
import X.C868340XvB;
import X.C872840Y5v;
import X.C872870Y5y;
import X.C880680YZz;
import X.C880740Ya5;
import X.C882720YdH;
import X.C885900YiP;
import X.C886100Yij;
import X.C886520YjP;
import X.C886580YjV;
import X.C886590YjW;
import X.C895310Yxa;
import X.C899150Z9a;
import X.InterfaceC889860Yon;
import android.content.res.Resources;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ai.data.AiStreamCommandArgs;
import com.ss.android.ugc.aweme.ai.data.LayerId;
import com.ss.android.ugc.aweme.ai.data.Location;
import com.ss.android.ugc.aweme.ai.presenter.ECAiSearchResultListPresenter;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.player.widget.tag.presenter.SearchVideoJxTagMobPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardMaskPresenter;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchApiResult;
import com.ss.android.ugc.aweme.discover.model.ShoppingCart;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendRequestData;
import com.ss.android.ugc.aweme.discover.model.suggest.TrendingSource;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.playlet.uimodule.presenter.IPlayletSeriesICPPresenter;
import com.ss.android.ugc.aweme.playlet.uimodule.presenter.PlayletSeriesICPPresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.drawer.AiDrawerHistoryStatusManager;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.xsearch.videocomponent.SearchVideoComponentFrameLayout;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class AObserverS251S0100000_21 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException, Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:484:0x076c, code lost:
    
        r0 = 32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x05d6 A[PHI: r10
      0x05d6: PHI (r10v30 androidx.recyclerview.widget.RecyclerView) = 
      (r10v29 androidx.recyclerview.widget.RecyclerView)
      (r10v32 androidx.recyclerview.widget.RecyclerView)
      (r10v32 androidx.recyclerview.widget.RecyclerView)
     binds: [B:376:0x05d2, B:207:0x038f, B:209:0x0395] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:380:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0775  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x091b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a9  */
    /* JADX WARN: Type inference failed for: r10v25, types: [com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView] */
    /* JADX WARN: Type inference failed for: r10v26, types: [X.0gtx, com.ss.android.ugc.aweme.search.filter.good.GoodDropdownPanelView] */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r10v39 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$15(Y.AObserverS251S0100000_21 r21, java.lang.Object r22) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS251S0100000_21.onChanged$15(Y.AObserverS251S0100000_21, java.lang.Object):void");
    }

    public AObserverS251S0100000_21(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$12(AObserverS251S0100000_21 aObserverS251S0100000_21, Object obj) {
        ((Boolean) obj).booleanValue();
        PlayletSeriesICPPresenter playletSeriesICPPresenter = (PlayletSeriesICPPresenter) aObserverS251S0100000_21.l0;
        playletSeriesICPPresenter.getClass();
        IPlayletSeriesICPPresenter.DefaultImpls.LIZ(playletSeriesICPPresenter);
    }

    public static final void onChanged$0(AObserverS251S0100000_21 aObserverS251S0100000_21, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((AbstractC1684650tpc) aObserverS251S0100000_21.l0).X(null, "didRotate");
        }
    }

    public static final void onChanged$13(AObserverS251S0100000_21 aObserverS251S0100000_21, Object obj) {
        ((Number) obj).floatValue();
        PlayletSeriesICPPresenter playletSeriesICPPresenter = (PlayletSeriesICPPresenter) aObserverS251S0100000_21.l0;
        IPlayletSeriesICPPresenter.DefaultImpls.LIZLLL(playletSeriesICPPresenter, QPresenterKt.LIZ(playletSeriesICPPresenter));
    }

    public static final void onChanged$14(AObserverS251S0100000_21 aObserverS251S0100000_21, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((AiDrawerHistoryStatusManager) aObserverS251S0100000_21.l0).LIZLLL(0);
        } else {
            ((AiDrawerHistoryStatusManager) aObserverS251S0100000_21.l0).LIZLLL(1);
        }
    }

    public static final void onChanged$6(AObserverS251S0100000_21 aObserverS251S0100000_21, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C862610Xlw c862610Xlw = (C862610Xlw) aObserverS251S0100000_21.l0;
        Long l = c862610Xlw.i;
        if (l != null) {
            c862610Xlw.c0(System.currentTimeMillis() - l.longValue());
        }
    }

    public static final void onChanged$7(AObserverS251S0100000_21 aObserverS251S0100000_21, Object obj) {
        C882720YdH c882720YdH = (C882720YdH) aObserverS251S0100000_21.l0;
        C1175280ga3 c1175280ga3 = (C1175280ga3) obj;
        TabFeedModel tabFeedModelLLLZI = c882720YdH.LLLZI();
        if (tabFeedModelLLLZI != null && c1175280ga3.LIZIZ == 3 && c1175280ga3.LIZ == tabFeedModelLLLZI) {
            c882720YdH.F.LJIILL();
        }
    }

    public static final void onChanged$9(AObserverS251S0100000_21 aObserverS251S0100000_21, Object obj) {
        ((Boolean) obj).booleanValue();
        ((C866850Xsm) aObserverS251S0100000_21.l0).m2("search_result_click", "click_video");
    }

    public static final void onChanged$10(AObserverS251S0100000_21 aObserverS251S0100000_21, Object obj) {
        TabFeedModel tabFeedModel;
        C880740Ya5 c880740Ya5 = (C880740Ya5) aObserverS251S0100000_21.l0;
        C1175280ga3 c1175280ga3 = (C1175280ga3) obj;
        TabFeedModel tabFeedModel2 = c880740Ya5.g;
        if (tabFeedModel2 != null && c1175280ga3.LIZIZ == 3 && (tabFeedModel = c1175280ga3.LIZ) != null && TextUtils.equals(tabFeedModel.tabType, tabFeedModel2.tabType)) {
            c880740Ya5.e.LJIILL();
        }
    }

    public static final void onChanged$11(AObserverS251S0100000_21 aObserverS251S0100000_21, Object obj) {
        TabFeedModel tabFeedModel;
        C880680YZz c880680YZz = (C880680YZz) aObserverS251S0100000_21.l0;
        C1175280ga3 c1175280ga3 = (C1175280ga3) obj;
        TabFeedModel tabFeedModel2 = c880680YZz.g;
        if (tabFeedModel2 != null && c1175280ga3.LIZIZ == 3 && (tabFeedModel = c1175280ga3.LIZ) != null && TextUtils.equals(tabFeedModel.tabType, tabFeedModel2.tabType)) {
            c880680YZz.e.LJIILL();
        }
    }

    public static final void onChanged$18(AObserverS251S0100000_21 aObserverS251S0100000_21, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setupView][expandVideo] send tap event ");
        sb.append(((SearchVideoComponentFrameLayout) aObserverS251S0100000_21.l0).getLogMsgIdentifier());
        C1181130gjU.LIZ("SearchVideoComponentFl", StringBuilderCache.release(sb));
        Function2<String, Map<String, ? extends Object>, Unit> eventChangeListener = ((SearchVideoComponentFrameLayout) aObserverS251S0100000_21.l0).getEventChangeListener();
        if (eventChangeListener != null) {
            eventChangeListener.invoke("tap", MapsKt__MapsKt.emptyMap());
        }
    }

    public static final void onChanged$22(AObserverS251S0100000_21 aObserverS251S0100000_21, Object obj) {
        C872840Y5v c872840Y5v = (C872840Y5v) aObserverS251S0100000_21.l0;
        c872840Y5v.getClass();
        if ("on_ear_phone_unplug".equals(obj)) {
            C872870Y5y c872870Y5y = (C872870Y5y) c872840Y5v.S;
            if (c872870Y5y.LJIILJJIL().isPlaying()) {
                c872870Y5y.LJIJI();
                c872840Y5v.LJJLJLI(1);
                C0YC6.LIZIZ(c872840Y5v.G, "play", c872840Y5v.u2());
                return;
            }
            C0YC6.LIZIZ(c872840Y5v.G, "pause", c872840Y5v.u2());
        }
    }

    public static final void onChanged$8(AObserverS251S0100000_21 aObserverS251S0100000_21, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            SearchCardMaskPresenter searchCardMaskPresenter = (SearchCardMaskPresenter) aObserverS251S0100000_21.l0;
            searchCardMaskPresenter.n0(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((SearchCardMaskPresenter) aObserverS251S0100000_21.l0).getView(), R.id.qjv), searchCardMaskPresenter.f0());
        } else {
            SearchCardMaskPresenter searchCardMaskPresenter2 = (SearchCardMaskPresenter) aObserverS251S0100000_21.l0;
            searchCardMaskPresenter2.i0(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((SearchCardMaskPresenter) aObserverS251S0100000_21.l0).getView(), R.id.qjv), searchCardMaskPresenter2.f0());
        }
    }

    public static final void onChanged$19(AObserverS251S0100000_21 aObserverS251S0100000_21, Object obj) {
        C886100Yij it = (C886100Yij) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ) {
            C885900YiP c885900YiP = (C885900YiP) aObserverS251S0100000_21.l0;
            c885900YiP.getClass();
            PopularRecommendRequestData popularRecommendRequestDataLIZ = new C886580YjV(TrendingSource.CLICK_VIDEO_BACK.getKey(), C886520YjP.LIZ(c885900YiP.LIZ, true), c885900YiP.LIZ.LJJLI(), C886590YjW.LIZ(c885900YiP.LIZ)).LIZ();
            if (c885900YiP.LIZ.LJJJJL().LIZJ(popularRecommendRequestDataLIZ)) {
                c885900YiP.LIZ.LJJJLZIJ().e("doRequest has been intercepted");
            } else {
                c885900YiP.LIZ.LJJJJLI().LJFF(popularRecommendRequestDataLIZ);
            }
        }
    }

    public static final void onChanged$21(AObserverS251S0100000_21 aObserverS251S0100000_21, Object obj) {
        C868340XvB c868340XvB = (C868340XvB) aObserverS251S0100000_21.l0;
        c868340XvB.getClass();
        if ("on_ear_phone_unplug".equals(obj)) {
            try {
                if (c868340XvB.q4().isPlaying()) {
                    c868340XvB.pauseVideo();
                    c868340XvB.LJJLJLI(1);
                    C0YC6.LIZIZ(c868340XvB.b, "play", c868340XvB.W2());
                    return;
                }
                C0YC6.LIZIZ(c868340XvB.b, "pause", c868340XvB.W2());
            } catch (NullPointerException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.flo4.vh.fol16", "lam84earphounp1", "java/lang/NullPointerException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "npe in player");
            }
        }
    }

    public static final void onChanged$3(AObserverS251S0100000_21 aObserverS251S0100000_21, Object it) {
        String nickname;
        Aweme aweme;
        User author;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchVideoTagPresenter.: renderFirstFrame 3s after nick=");
        SearchCardParams searchCardParams = ((C862710Xm6) aObserverS251S0100000_21.l0).h;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        ((C862710Xm6) aObserverS251S0100000_21.l0).i = Flowable.LJJIL(3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).LJJIJ(new AConsumerS108S0100000_21(new ALambdaS905S0100000_21((C862710Xm6) aObserverS251S0100000_21.l0, 15), 0));
    }

    public static final void onChanged$4(AObserverS251S0100000_21 aObserverS251S0100000_21, Object obj) {
        boolean z;
        TabInfo value = (TabInfo) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        SearchVideoJxTagMobPresenter searchVideoJxTagMobPresenter = (SearchVideoJxTagMobPresenter) aObserverS251S0100000_21.l0;
        int i = searchVideoJxTagMobPresenter.o;
        if (i != -1) {
            boolean zBooleanValue = true;
            if (value.LIZ == i) {
                z = true;
            } else {
                z = false;
            }
            Boolean bool = (Boolean) ((LinkedHashMap) searchVideoJxTagMobPresenter.f8654m).get("tab");
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
            if (zBooleanValue != z) {
                ((SearchVideoJxTagMobPresenter) aObserverS251S0100000_21.l0).f8654m.put("tab", Boolean.valueOf(z));
                ((SearchVideoJxTagMobPresenter) aObserverS251S0100000_21.l0).c0();
            }
        }
    }

    public static final void onChanged$5(AObserverS251S0100000_21 aObserverS251S0100000_21, Object it) {
        String nickname;
        Aweme aweme;
        User author;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchVideoHotSearchTagPresenter.: playingObserver 3s after nick=");
        SearchCardParams searchCardParams = ((C862700Xm5) aObserverS251S0100000_21.l0).h;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        ((C862700Xm5) aObserverS251S0100000_21.l0).i = Flowable.LJJIL(3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).LJJIJ(new AConsumerS108S0100000_21(new ALambdaS888S0100000_4((C862700Xm5) aObserverS251S0100000_21.l0, 140), 1));
    }

    public static final void onChanged$17(AObserverS251S0100000_21 aObserverS251S0100000_21, Object obj) {
        ShoppingCart shoppingCart;
        String enterFrom;
        String keyword;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int iIntValue = ((Number) it.getFirst()).intValue();
        SearchApiResult searchApiResult = (SearchApiResult) it.getSecond();
        if (iIntValue == 1) {
            GlobalDoodleConfig globalDoodleConfig = searchApiResult.getGlobalDoodleConfig();
            SmartImageView smartImageView = null;
            if (globalDoodleConfig != null) {
                shoppingCart = globalDoodleConfig.shoppingCart;
            } else {
                shoppingCart = null;
            }
            C0Z9Z c0z9z = (C0Z9Z) aObserverS251S0100000_21.l0;
            if (shoppingCart == null) {
                FrameLayout frameLayout = c0z9z.c;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
                c0z9z.LLJJL();
                return;
            }
            c0z9z.LLJJL();
            c0z9z.e = true;
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ != null) {
                ecommerceServiceLIZIZ.LJJIJIL();
                C899150Z9a.LIZ.LIZ(c0z9z.h);
            }
            ECSearchParam eCSearchParam = c0z9z.f;
            if (eCSearchParam != null) {
                enterFrom = eCSearchParam.getEnterFrom();
            } else {
                enterFrom = null;
            }
            String strLIZIZ = C1171180gTR.LIZIZ(0);
            ECSearchParam eCSearchParam2 = c0z9z.f;
            if (eCSearchParam2 != null) {
                keyword = eCSearchParam2.getKeyword();
            } else {
                keyword = null;
            }
            C0Z0A.LJ(enterFrom, strLIZIZ, keyword);
            String cartSchema = shoppingCart.getCartSchema();
            String iconUrl = shoppingCart.getIconUrl();
            FrameLayout frameLayout2 = c0z9z.c;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
            }
            FrameLayout frameLayout3 = c0z9z.c;
            if (frameLayout3 != null) {
                smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, R.id.bw2);
            }
            c0z9z.d = smartImageView;
            if (smartImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS33S1100000_21(c0z9z, cartSchema, 2));
            }
            SmartImageView smartImageView2 = c0z9z.d;
            if (smartImageView2 == null) {
                return;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsJVMKt.listOf(iconUrl)));
            lightenImageRequestBuilderLoad.callerId("SearchFragment");
            lightenImageRequestBuilderLoad.into(smartImageView2);
            lightenImageRequestBuilderLoad.display();
        }
    }

    public static final void onChanged$2(AObserverS251S0100000_21 aObserverS251S0100000_21, Object obj) throws JSONException {
        String layerId;
        Location location;
        String cardId;
        String cardId2;
        Object obj2;
        InterfaceC889860Yon interfaceC889860Yon;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((ECAiSearchResultListPresenter) aObserverS251S0100000_21.l0).getFragment().isAdded()) {
            AiStreamCommandArgs aiStreamCommandArgs = (AiStreamCommandArgs) it.getFirst();
            Object second = it.getSecond();
            Location location2 = aiStreamCommandArgs.getLocation();
            Object objFindViewHolderForAdapterPosition = null;
            if (location2 != null) {
                layerId = location2.getLayerId();
            } else {
                layerId = null;
            }
            if (Intrinsics.areEqual(layerId, LayerId.FeedLayer.getValue()) && (location = aiStreamCommandArgs.getLocation()) != null && (cardId = location.getCardId()) != null && cardId.length() != 0) {
                ECAiSearchResultListPresenter eCAiSearchResultListPresenter = (ECAiSearchResultListPresenter) aObserverS251S0100000_21.l0;
                eCAiSearchResultListPresenter.getClass();
                Location location3 = aiStreamCommandArgs.getLocation();
                if (location3 == null || (cardId2 = location3.getCardId()) == null) {
                    cardId2 = "null";
                }
                C1183260gmv c1183260gmv = eCAiSearchResultListPresenter.b;
                if (c1183260gmv == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    c1183260gmv = null;
                }
                List<SearchAggregateCommodity> items = c1183260gmv.getItems();
                if (items != null) {
                    Iterator<SearchAggregateCommodity> it2 = items.iterator();
                    int i = 0;
                    while (it2.hasNext()) {
                        Map<String, Object> cardBizInfo = it2.next().getCardBizInfo();
                        if (cardBizInfo == null || (obj2 = cardBizInfo.get("card_id")) == null) {
                            obj2 = "";
                        }
                        if (Intrinsics.areEqual(obj2, cardId2)) {
                            if (i != -1) {
                                RecyclerView recyclerView = eCAiSearchResultListPresenter.d;
                                if (recyclerView != null) {
                                    objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                                }
                                if ((objFindViewHolderForAdapterPosition instanceof InterfaceC889860Yon) && (interfaceC889860Yon = (InterfaceC889860Yon) objFindViewHolderForAdapterPosition) != null) {
                                    try {
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("data", new JSONArray((Collection) CollectionsKt__CollectionsKt.mutableListOf(second)));
                                        jSONObject.put("isFullUpdate", 0);
                                        interfaceC889860Yon.LJJJJLI("appendStreamContent", jSONObject);
                                        return;
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ai.pre.ECAiSearchResultListPresenter", "appendContentToCard", "java/lang/Exception", ProfileManager.VERSION);
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        i++;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$1(Y.AObserverS251S0100000_21 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS251S0100000_21.onChanged$1(Y.AObserverS251S0100000_21, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c2  */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.ss.android.ugc.aweme.search.common.result.ribbon.ECSearchResultFeedbackPresenter$preHandleFeelGood$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$16(Y.AObserverS251S0100000_21 r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS251S0100000_21.onChanged$16(Y.AObserverS251S0100000_21, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:254:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x05ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$20(Y.AObserverS251S0100000_21 r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 1672
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS251S0100000_21.onChanged$20(Y.AObserverS251S0100000_21, java.lang.Object):void");
    }
}
