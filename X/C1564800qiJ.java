package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.ad.feed.lynx.FeedLynxAdLightFeedbackServiceImpl;
import com.ss.android.ugc.aweme.ad.feed.lynx.IFeedLynxAdLightFeedbackService;
import com.ss.android.ugc.aweme.ad.lynx.card.AdLynxCardService;
import com.ss.android.ugc.aweme.ad.lynx.card.api.IAdLynxCardService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.SearchAlbumParams;
import com.ss.android.ugc.aweme.commercialize.service.preload.LandPageConfig;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.AdRouterHandlerDepend;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.AdRouterTask;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.refactor.wechat.RefactorWeChatAppUrlHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.landpage.AdLandPageServiceImpl;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qiJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1564800qiJ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(List list) {
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(new AbsAdRouterHandler() { // from class: X.0qYh
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJIIZ;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                IFeedLynxAdLightFeedbackService iFeedLynxAdLightFeedbackServiceLIZIZ = FeedLynxAdLightFeedbackServiceImpl.LIZIZ();
                if (iFeedLynxAdLightFeedbackServiceLIZIZ != null) {
                    iFeedLynxAdLightFeedbackServiceLIZIZ.LIZ();
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                return StringUtilsKt.isNonNullOrEmpty(this.LIZIZ.LIZJ.LIZ);
            }
        });
        AdRouterHandlerDepend adRouterHandlerDepend = AdRouterHandlerDepend.INSTANCE;
        arrayList.add(adRouterHandlerDepend.LJJIJL());
        arrayList.add(adRouterHandlerDepend.LJIJ());
        arrayList.add(adRouterHandlerDepend.LJII());
    }

    public static void LIZIZ(List list, C1554520qRj c1554520qRj) {
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(new RefactorWeChatAppUrlHandler());
        arrayList.add(new C1557640qWl());
        arrayList.add(new C1557610qWi());
        arrayList.add(new C1566380qkr());
        AdRouterHandlerDepend adRouterHandlerDepend = AdRouterHandlerDepend.INSTANCE;
        arrayList.add(adRouterHandlerDepend.LJIJJ());
        arrayList.add(new C1564860qiP());
        arrayList.add(adRouterHandlerDepend.LJJIZ());
        arrayList.add(new AbsAdRouterHandler() { // from class: X.0qVI
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJIIJ;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                if (LJ() == 34) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                SearchAlbumParams searchAlbumParams;
                AwemeRawAd awemeRawAdLIZIZ;
                SearchAlbumParams searchAlbumParams2;
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(LIZLLL());
                if (awemeRawAdLIZIZ2 != null) {
                    searchAlbumParams = awemeRawAdLIZIZ2.searchAlbumParams;
                } else {
                    searchAlbumParams = null;
                }
                boolean z = false;
                if (searchAlbumParams != null && (searchAlbumParams2 = awemeRawAdLIZIZ2.searchAlbumParams) != null && searchAlbumParams2.getSearchAlbumShouldOpenPage()) {
                    return true;
                }
                IAdContainerService iAdContainerServiceLIZ = AdContainerServiceProvider.LIZ();
                C1554290qRM c1554290qRM = new C1554290qRM();
                c1554290qRM.LIZ = LJFF();
                Aweme awemeLIZLLL = LIZLLL();
                c1554290qRM.LJIIIIZZ = awemeLIZLLL;
                if (awemeLIZLLL == null || (awemeLIZLLL.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) != null && awemeRawAdLIZIZ.getUseOrdinaryWeb())) {
                    z = true;
                }
                c1554290qRM.LJ = z;
                c1554290qRM.LJII = 5;
                return iAdContainerServiceLIZ.LJIILIIL(c1554290qRM.LIZ());
            }
        });
        arrayList.add(new AbsAdRouterHandler() { // from class: X.0qkC
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJIII;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                return C1569510qpu.LIZIZ(AwemeRawAdExtensions.LIZIZ(LIZLLL()));
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                IAdLynxCardService iAdLynxCardServiceLIZJ;
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdLynxCardService.class, false);
                if (serviceFromMap != null) {
                    iAdLynxCardServiceLIZJ = (IAdLynxCardService) serviceFromMap;
                } else {
                    iAdLynxCardServiceLIZJ = AdLynxCardService.LIZJ();
                }
                iAdLynxCardServiceLIZJ.LIZ(LJFF(), LIZLLL());
                return true;
            }
        });
        arrayList.add(new C1564840qiN());
        if (!c1554520qRj.LIZIZ.LJIILIIL) {
            arrayList.add(new AbsAdRouterHandler() { // from class: X.0qVF
                @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
                public final String LJI() {
                    return "xscreen";
                }

                @Override // X.InterfaceC1557670qWo
                public final boolean LIZ() {
                    Context contextLJFF = LJFF();
                    if (!(contextLJFF instanceof FragmentActivity)) {
                        return false;
                    }
                    IAdContainerService iAdContainerServiceLIZ = AdContainerServiceProvider.LIZ();
                    C1558850qYi c1558850qYi = this.LIZIZ.LIZ;
                    iAdContainerServiceLIZ.LJIILL(c1558850qYi.LIZ, c1558850qYi.LJIIJ, c1558850qYi.LJIIIZ).show(((FragmentActivity) contextLJFF).getSupportFragmentManager(), "xscreen_landpage");
                    return true;
                }

                @Override // X.InterfaceC1557670qWo
                public final boolean canHandle() {
                    Aweme aweme;
                    AwemeRawAd awemeRawAdLIZIZ;
                    AwemeRawAd awemeRawAdLIZIZ2;
                    C1558850qYi c1558850qYi = this.LIZIZ.LIZ;
                    if (c1558850qYi.LJI == 1 || (aweme = c1558850qYi.LIZ) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getConvertWillingnessType() != 8) {
                        return false;
                    }
                    IAdLandPageService.Companion.getClass();
                    InterfaceC1554110qR4 adLynxLandPageUtils = C1550160qKh.LIZ().getAdLynxLandPageUtils();
                    Aweme aweme2 = this.LIZIZ.LIZ.LIZ;
                    if (aweme2 != null) {
                        awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
                    } else {
                        awemeRawAdLIZIZ2 = null;
                    }
                    if (adLynxLandPageUtils.LIZIZ(awemeRawAdLIZIZ2) && !this.LIZIZ.LJIIIIZZ.LIZ) {
                        return true;
                    }
                    if (this.LIZIZ.LIZIZ.LIZ.length() == 0) {
                        return false;
                    }
                    return NetworkUtils.LIZJ(this.LIZIZ.LIZIZ.LIZ);
                }
            });
            ABManager aBManager = ABManager.getInstance();
            LandPageConfig landPageConfig = C1564900qiT.LIZ;
            LandPageConfig landPageConfig2 = (LandPageConfig) aBManager.getValueSafely(true, "ad_land_page_style_opt", 31744, LandPageConfig.class, landPageConfig);
            if (landPageConfig2 != null) {
                landPageConfig = landPageConfig2;
            }
            if (landPageConfig.isEnable()) {
                arrayList.add(new AbsAdRouterHandler() { // from class: X.0qVE
                    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
                    public final String LJI() {
                        return "HomepageHot";
                    }

                    @Override // X.InterfaceC1557670qWo
                    public final boolean LIZ() {
                        if (LJFF() instanceof FragmentActivity) {
                            IAdLandPageService iAdLandPageServiceLIZ = AdLandPageServiceImpl.LIZ();
                            Context contextLJFF = LJFF();
                            Aweme awemeLIZLLL = LIZLLL();
                            C1558850qYi c1558850qYi = this.LIZIZ.LIZ;
                            iAdLandPageServiceLIZ.showLandPageDialogFragment(contextLJFF, awemeLIZLLL, c1558850qYi.LJIIJ, c1558850qYi.LJIIIZ, "ad_homepage_hot_landpage");
                            return true;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC1557670qWo
                    public final boolean canHandle() {
                        String pageFrom;
                        AwemeRawAd awemeRawAdLIZIZ;
                        Aweme awemeLIZLLL = LIZLLL();
                        AwemeRawAd awemeRawAdLIZIZ2 = null;
                        if (awemeLIZLLL != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) != null) {
                            pageFrom = awemeRawAdLIZIZ.getPageFrom();
                        } else {
                            pageFrom = null;
                        }
                        if (!Intrinsics.areEqual(pageFrom, "homepage_hot")) {
                            return false;
                        }
                        IAdLandPageService.Companion.getClass();
                        InterfaceC1554110qR4 adLynxLandPageUtils = C1550160qKh.LIZ().getAdLynxLandPageUtils();
                        Aweme aweme = this.LIZIZ.LIZ.LIZ;
                        if (aweme != null) {
                            awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                        }
                        if (adLynxLandPageUtils.LIZIZ(awemeRawAdLIZIZ2) && !this.LIZIZ.LJIIIIZZ.LIZ) {
                            return true;
                        }
                        if (this.LIZIZ.LIZIZ.LIZ.length() == 0) {
                            return false;
                        }
                        return NetworkUtils.LIZJ(this.LIZIZ.LIZIZ.LIZ);
                    }

                    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
                    public final void LJIIJ(boolean z, C1554520qRj params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        if (z && params.LIZ.LIZIZ > 0) {
                            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                            String str = params.LJ.LIZ;
                            String strValueOf = String.valueOf(params.LIZ.LIZIZ);
                            C1558850qYi c1558850qYi = params.LIZ;
                            C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ(str, "open_url_h5", strValueOf, c1558850qYi.LIZJ, String.valueOf(c1558850qYi.LIZLLL), null);
                            c19818112ZcLIZ.LIZLLL(params.LJ.LIZIZ, "refer");
                            c19818112ZcLIZ.LJIIIZ();
                        }
                    }
                });
            }
            arrayList.add(adRouterHandlerDepend.LJJII());
            arrayList.add(adRouterHandlerDepend.LJJIIZ());
            arrayList.add(adRouterHandlerDepend.LJJIFFI());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.commercialize.utils.adrouter.AdRouterTask LIZJ(X.C1554520qRj r5, android.content.Context r6) {
        /*
            Method dump skipped, instructions count: 782
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1564800qiJ.LIZJ(X.0qRj, android.content.Context):com.ss.android.ugc.aweme.commercialize.utils.adrouter.AdRouterTask");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static AdRouterTask LIZLLL(Context context, C1554520qRj params, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("wechat_mp_info", Integer.valueOf(LivePhotoEditExperiments.DEFAULT)), TuplesKt.to("mp_url", 400), TuplesKt.to("open_url", 300), TuplesKt.to("lynx_url", Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT)), TuplesKt.to("web_url", 100));
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (mapMutableMapOf.containsKey(next)) {
                    mapMutableMapOf.put(next, Integer.valueOf(jSONObject.optInt(next)));
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : mapMutableMapOf.entrySet()) {
            arrayList.add(new Pair(entry.getValue(), entry.getKey()));
        }
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.02Bu
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Pair) t3).getFirst(), (Integer) ((Pair) t2).getFirst());
                }
            });
        }
        ALambdaS915S0100000_31 aLambdaS915S0100000_31 = new ALambdaS915S0100000_31(params, 163);
        C1564850qiO c1564850qiO = new C1564850qiO();
        c1564850qiO.LIZJ(params);
        c1564850qiO.LIZIZ(context);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) ((Pair) it.next()).getSecond();
            switch (str.hashCode()) {
                case -1773273785:
                    if (str.equals("lynx_url")) {
                        c1564850qiO.LIZ(AdRouterHandlerDepend.INSTANCE.LJ(aLambdaS915S0100000_31));
                        break;
                    } else {
                        break;
                    }
                case -1068009261:
                    if (str.equals("mp_url")) {
                        c1564850qiO.LIZ(new C1566380qkr());
                        break;
                    } else {
                        break;
                    }
                case -504306182:
                    if (str.equals("open_url")) {
                        c1564850qiO.LIZ(new C1557640qWl());
                        c1564850qiO.LIZ(new C1557610qWi());
                        break;
                    } else {
                        break;
                    }
                case 610126257:
                    if (str.equals("wechat_mp_info")) {
                        c1564850qiO.LIZ(new RefactorWeChatAppUrlHandler());
                        break;
                    } else {
                        break;
                    }
                case 1223751172:
                    if (str.equals("web_url")) {
                        c1564850qiO.LIZ(AdRouterHandlerDepend.INSTANCE.LJJIFFI());
                        break;
                    } else {
                        break;
                    }
            }
        }
        AdRouterHandlerDepend adRouterHandlerDepend = AdRouterHandlerDepend.INSTANCE;
        c1564850qiO.LIZ(adRouterHandlerDepend.LJJIIZ());
        c1564850qiO.LIZ(adRouterHandlerDepend.LJIILL(aLambdaS915S0100000_31));
        return c1564850qiO.LIZ;
    }

    public static boolean LJ(Context context, Aweme aweme, String str, int i) {
        if (aweme == null || context == null) {
            return false;
        }
        C1554520qRj c1554520qRjLJIIIIZZ = C1555220qSr.LIZ.LJIIIIZZ(aweme, "draw_ad");
        c1554520qRjLJIIIIZZ.LIZ.LJI = i;
        if (str != null && str.length() > 0) {
            C1554600qRr c1554600qRr = c1554520qRjLJIIIIZZ.LIZJ;
            c1554600qRr.getClass();
            c1554600qRr.LIZ = str;
        }
        C1564850qiO c1564850qiO = new C1564850qiO();
        c1564850qiO.LIZJ(c1554520qRjLJIIIIZZ);
        c1564850qiO.LIZIZ(context);
        List handlers = CollectionsKt__CollectionsKt.mutableListOf(new C1557640qWl(), new C1557610qWi());
        Intrinsics.checkNotNullParameter(handlers, "handlers");
        c1564850qiO.LIZ.LIZIZ.addAll(handlers);
        return c1564850qiO.LIZ.execute();
    }
}
