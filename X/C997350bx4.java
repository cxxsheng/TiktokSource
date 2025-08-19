package X;

import Y.ACListenerS35S0200000_22;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParamsProxy;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStartContext;
import com.bytedance.ies.ugc.aweme.photos.service.IEnterResultHandler;
import com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardType;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.NearbyC2Search;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerCacheManager;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerComponentExtension;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerDataExtension;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerFeedParam;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerMobExtension;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerMobUtils;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerPageUtils;
import com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerReqParam;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.SearchFeedParam;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.nearby.GrouponTransStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.ugc.aweme.NearbyFeedDualAnchorInfoStruct;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0bx4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997350bx4 extends AbstractC992160boh {
    public final AbstractC988070bi6 n;
    public C987930bhs o;
    public long p;
    public final C997370bx6 q;

    @Override // X.AbstractC992160boh
    public final void LJII(C988120biB model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // X.AbstractC992160boh, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final Aweme LJIJJ() {
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null) {
            return nearbyC2CardData.getAweme();
        }
        return null;
    }

    public final NearbyPageType LJJ() {
        return this.n.h.LIZ.getPageType();
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988140biD
    public final void onViewAttachedToWindow() {
        AwemeRawAd awemeRawAdLIZIZ;
        this.p = System.currentTimeMillis();
        Aweme awemeLJIJJ = LJIJJ();
        if (awemeLJIJJ != null && awemeLJIJJ.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LJIJJ())) != null) {
            ISendTrackService.LIZ.getClass();
            C930390aD4.LIZ().LIZ("show", awemeRawAdLIZIZ.getClickTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
            AdLogService.LJI().LJ("draw_ad", awemeRawAdLIZIZ, "show", null).LJIIIZ();
        }
    }

    @Override // X.AbstractC992160boh, X.InterfaceC988140biD
    public final void onViewDetachedFromWindow() {
        AwemeRawAd awemeRawAdLIZIZ;
        NearbyC2CardType nearbyC2CardTypeLIZ;
        super.onViewDetachedFromWindow();
        Aweme awemeLJIJJ = LJIJJ();
        if (awemeLJIJJ != null && awemeLJIJJ.isAd()) {
            long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(System.currentTimeMillis() - this.p, 0L);
            Aweme awemeLJIJJ2 = LJIJJ();
            if (awemeLJIJJ2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJIJJ2)) != null) {
                C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", awemeRawAdLIZIZ, "break", null);
                NearbyC2CardData nearbyC2CardData = this.f;
                if (nearbyC2CardData == null || (nearbyC2CardTypeLIZ = C986890bgC.LIZ(nearbyC2CardData)) == null) {
                    nearbyC2CardTypeLIZ = NearbyC2CardType.VIDEO_CARD;
                }
                c19818112ZcLJ.LIZJ(Integer.valueOf(nearbyC2CardTypeLIZ.ordinal()), "card_type");
                c19818112ZcLJ.LIZLLL(Long.valueOf(jCoerceAtLeast), "duration");
                c19818112ZcLJ.LJIIIZ();
            }
        }
    }

    public final void LJJI() {
        Aweme aweme;
        NearbyC2CardData nearbyC2CardData;
        Aweme aweme2;
        NearbyVideoAttribute nearbyVideoAttribute;
        Fragment fragment;
        Context contextRequireContext;
        NearbyC2CardData nearbyC2CardData2 = this.f;
        Aweme aweme3 = null;
        if (nearbyC2CardData2 != null) {
            aweme = nearbyC2CardData2.getAweme();
        } else {
            aweme = null;
        }
        if (C21629519e6.LJJJIL(aweme) && (nearbyC2CardData = this.f) != null && (aweme2 = nearbyC2CardData.getAweme()) != null && (nearbyVideoAttribute = aweme2.nearbyVideoAttribute) != null && nearbyVideoAttribute.openType == 1) {
            NearbyC2CardData nearbyC2CardData3 = this.f;
            if (nearbyC2CardData3 != null && nearbyC2CardData3.getAweme() != null) {
                C0YR2.LJI("play_time", "play_time", this.q, 0);
                C988120biB c988120biB = this.e;
                if (c988120biB != null && (fragment = c988120biB.a) != null && (contextRequireContext = fragment.requireContext()) != null) {
                    NearbyC2CardData nearbyC2CardData4 = this.f;
                    if (nearbyC2CardData4 != null) {
                        aweme3 = nearbyC2CardData4.getAweme();
                    }
                    NearbyPageType pageType = LJJ();
                    IEnterResultHandler iEnterResultHandler = new IEnterResultHandler() { // from class: X.0bx9
                        @Override // com.bytedance.ies.ugc.aweme.photos.service.IEnterResultHandler
                        public final void onEnterFail() {
                            this.LIZ.LJJII();
                        }
                    };
                    Intrinsics.checkNotNullParameter(pageType, "pageType");
                    if (aweme3 != null) {
                        C1079290e5E c1079290e5E = C1079290e5E.LIZIZ;
                        String strLJIIJ = C979750bUg.LJIIJ(pageType);
                        SlidesDetailParamsProxy.Builder builderLIZ = C1673300tXJ.LIZ(SlidesDetailParams.Companion);
                        builderLIZ.LJIIJ(7);
                        builderLIZ.LJII(15);
                        builderLIZ.LJIIIIZZ(15);
                        builderLIZ.LJI("click");
                        builderLIZ.LJFF(false);
                        builderLIZ.LJIILJJIL(1);
                        builderLIZ.LJIIL(C979750bUg.LJIIJ(pageType));
                        c1079290e5E.LIZ(new SlidesStartContext(contextRequireContext, aweme3, strLJIIJ, builderLIZ), iEnterResultHandler);
                    }
                    C988120biB c988120biB2 = this.e;
                    if (c988120biB2 != null) {
                        NearbyInnerMobUtils.LIZIZ(c988120biB2.d);
                    }
                    InterfaceC997150bwk interfaceC997150bwkLLJILJILJ = this.c.LLJILJILJ();
                    if (interfaceC997150bwkLLJILJILJ != null) {
                        interfaceC997150bwkLLJILJILJ.tryStop();
                    }
                    LJJIFFI(this.f);
                    return;
                }
                return;
            }
            return;
        }
        LJJII();
    }

    public final void LJJII() {
        Aweme aweme;
        C988120biB c988120biB;
        Fragment fragment;
        Context contextRequireContext;
        Integer numValueOf;
        int positionInModule$default;
        Aweme aweme2;
        String str;
        String str2;
        String str3;
        String str4;
        Integer numValueOf2;
        String code;
        int iIsLocalLifeVideo;
        Integer numValueOf3;
        String str5;
        PoiBackendType poiBackendType;
        String name;
        PoiBackendType poiBackendType2;
        String schema;
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null && (aweme = nearbyC2CardData.getAweme()) != null && (c988120biB = this.e) != null && (fragment = c988120biB.a) != null && (contextRequireContext = fragment.requireContext()) != null) {
            LJJIFFI(this.f);
            InterfaceC980900bWX interfaceC980900bWX = this.n.h.LJIIIZ;
            if (interfaceC980900bWX != null) {
                numValueOf = Integer.valueOf(interfaceC980900bWX.SC());
            } else {
                numValueOf = null;
            }
            NearbyC2CardData nearbyC2CardData2 = this.f;
            if (nearbyC2CardData2 != null) {
                positionInModule$default = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData2, null, 1, null);
            } else {
                positionInModule$default = 0;
            }
            NearbyC2CardData nearbyC2CardData3 = this.f;
            if (nearbyC2CardData3 != null) {
                aweme2 = nearbyC2CardData3.getAweme();
            } else {
                aweme2 = null;
            }
            if (C21629519e6.LJJJIL(aweme2)) {
                str = "d63017_i";
            } else {
                str = "d68993_i";
            }
            NearbyPageType pageType = LJJ();
            IDetailFeedListener iDetailFeedListener = new IDetailFeedListener() { // from class: X.0bx7
                @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                public final void onExit() {
                    IDetailFeedListener.DefaultImpls.onExit(this);
                }

                @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                public final void LJLIIL(Aweme aweme3) {
                    IDetailFeedListener.DefaultImpls.onFeedScroll(this, aweme3);
                }

                @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                public final void O1(DetailDataEvent detailDataEvent) {
                    IDetailFeedListener.DefaultImpls.onDataChange(this, detailDataEvent);
                }

                @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
                public final void LJIIJ(Aweme aweme3) {
                    Intrinsics.checkNotNullParameter(aweme3, "aweme");
                    String groupId = aweme3.getGroupId();
                    if (groupId != null && groupId.length() > 0) {
                        String gid = aweme3.getGroupId();
                        Intrinsics.checkNotNull(gid);
                        Intrinsics.checkNotNullParameter(gid, "gid");
                        NearbyC2Search.B = gid;
                    }
                    C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.CLICK_ITEM, null, null, null, null, false, null, 0, 508), this.a.LJJ());
                    NearbyInnerCacheManager.a.LIZ();
                }
            };
            NearbyInnerPageUtils.NearbyInnerRequestSource nearbyInnerRequestSource = NearbyInnerPageUtils.NearbyInnerRequestSource.NEARBY;
            C980760bWJ c980760bWJ = this.j;
            if (c980760bWJ != null) {
                str2 = c980760bWJ.c;
                str3 = c980760bWJ.a;
                str4 = c980760bWJ.b;
            } else {
                str2 = null;
                str3 = null;
                str4 = null;
            }
            View viewLJIIJ = LJIIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(positionInModule$default);
            String strLJIIIZ = LJIIIZ(viewLJIIJ, StringBuilderCache.release(sb));
            Intrinsics.checkNotNullParameter(pageType, "pageType");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - NearbyInnerPageUtils.LJFF > 1200) {
                NearbyInnerPageUtils.LJFF = jCurrentTimeMillis;
                NearbyInnerPageUtils.LIZ = aweme;
                NearbyInnerPageUtils.LIZIZ = str2;
                NearbyInnerPageUtils.LIZJ = str4;
                NearbyInnerPageUtils.LIZLLL = str3;
                C997430bxC.LIZ = System.currentTimeMillis();
                NearbyInnerFeedParam nearbyInnerFeedParam = new NearbyInnerFeedParam();
                nearbyInnerFeedParam.setAid(aweme.getAid());
                nearbyInnerFeedParam.setFromAwemeType(aweme.getAwemeType());
                nearbyInnerFeedParam.setEnterFrom(C979750bUg.LJIIJ(pageType));
                nearbyInnerFeedParam.setPageType(7);
                nearbyInnerFeedParam.setFeedTabId(numValueOf);
                if (nearbyInnerRequestSource != null) {
                    numValueOf2 = Integer.valueOf(nearbyInnerRequestSource.getValue());
                } else {
                    numValueOf2 = null;
                }
                nearbyInnerFeedParam.setSource(numValueOf2);
                nearbyInnerFeedParam.setNearbyInnerPageSearchType("from_nearby_inner_page");
                nearbyInnerFeedParam.setLiveEnterMethodValue("live_room");
                if (NearbyInnerPageUtils.LJ) {
                    NearbyFeedDualAnchorInfoStruct nearbyFeedDualAnchorInfoStruct = aweme.nearbyFeedDualAnchorInfo;
                    if (nearbyFeedDualAnchorInfoStruct != null && (schema = nearbyFeedDualAnchorInfoStruct.getSchema()) != null && schema.length() != 0) {
                        nearbyInnerFeedParam.setSchema(schema);
                    }
                    NearbyInnerPageUtils.LJ = false;
                }
                String aid = aweme.getAid();
                String str6 = "";
                if (aid == null) {
                    aid = "";
                }
                PoiStruct poiStruct = aweme.getPoiStruct();
                if (poiStruct == null || (poiBackendType2 = poiStruct.poiBackendType) == null || (code = poiBackendType2.getCode()) == null) {
                    code = "";
                }
                PoiStruct poiStruct2 = aweme.getPoiStruct();
                if (poiStruct2 != null && (poiBackendType = poiStruct2.poiBackendType) != null && (name = poiBackendType.getName()) != null) {
                    str6 = name;
                }
                PoiBackendType poiBackendType3 = new PoiBackendType(code, str6);
                NearbyFeedDualAnchorInfoStruct nearbyFeedDualAnchorInfoStruct2 = aweme.nearbyFeedDualAnchorInfo;
                if (nearbyFeedDualAnchorInfoStruct2 != null) {
                    iIsLocalLifeVideo = nearbyFeedDualAnchorInfoStruct2.isLocalLifeVideo();
                } else {
                    iIsLocalLifeVideo = 0;
                }
                nearbyInnerFeedParam.setNearbyReqParam(new NearbyInnerReqParam(aid, poiBackendType3, Integer.valueOf(iIsLocalLifeVideo), aweme.getNearbyItemInfo(), 1));
                nearbyInnerFeedParam.setSourceBtmToken(strLJIIIZ);
                nearbyInnerFeedParam.setNearbyPageType(pageType);
                nearbyInnerFeedParam.setSessionId(str2);
                if (Intrinsics.areEqual(nearbyInnerFeedParam.getEnterFrom(), "homepage_life") || Intrinsics.areEqual(nearbyInnerFeedParam.getEnterFrom(), "life_dual_idpt")) {
                    SearchFeedParam searchFeedParam = new SearchFeedParam();
                    searchFeedParam.setSearchStyle("life_mall_search");
                    nearbyInnerFeedParam.setSearchFeedParam(searchFeedParam);
                }
                HashMap<String, String> map = new HashMap<>();
                map.put("poi_city", C979750bUg.LIZIZ(pageType));
                boolean z = NearbyEnterStatusHelper.LIZLLL;
                GrouponTransStruct grouponTransStruct = aweme.getGrouponTransStruct();
                if (grouponTransStruct != null) {
                    numValueOf3 = Integer.valueOf(grouponTransStruct.LIZIZ());
                } else {
                    numValueOf3 = null;
                }
                NearbyEnterStatusHelper nearbyEnterStatusHelperLIZ = C975750bOE.LIZ(C979750bUg.LIZJ(numValueOf3));
                if (nearbyEnterStatusHelperLIZ != null && (str5 = nearbyEnterStatusHelperLIZ.LIZ().LIZJ) != null && str5.length() > 0) {
                    map.put("previous_enter_from", str5);
                }
                nearbyInnerFeedParam.logExtra = map;
                DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(contextRequireContext);
                detailFeedRouterBuildRoute.feedParam(nearbyInnerFeedParam);
                detailFeedRouterBuildRoute.listener(iDetailFeedListener, null);
                detailFeedRouterBuildRoute.componentExtension(NearbyInnerComponentExtension.class);
                detailFeedRouterBuildRoute.dataExtension(NearbyInnerDataExtension.class, aweme);
                detailFeedRouterBuildRoute.mobExtension(NearbyInnerMobExtension.class);
                detailFeedRouterBuildRoute.saveDataWhenRebuild(true);
                detailFeedRouterBuildRoute.withParam("override_transition", true);
                detailFeedRouterBuildRoute.withParam("override_enter_transition", R.anim.slide_in_right);
                detailFeedRouterBuildRoute.withParam("override_exit_transition", 0);
                detailFeedRouterBuildRoute.withParam("override_close_enter_transition", 0);
                detailFeedRouterBuildRoute.withParam("override_close_exit_transition", R.anim.slide_out_right);
                detailFeedRouterBuildRoute.withParam("override_silent_transition", R.anim.__res_0x7f0100e2);
                detailFeedRouterBuildRoute.open();
            }
            C988120biB c988120biB2 = this.e;
            if (c988120biB2 != null) {
                NearbyInnerMobUtils.LIZIZ(c988120biB2.d);
            }
            InterfaceC997150bwk interfaceC997150bwkLLJILJILJ = this.c.LLJILJILJ();
            if (interfaceC997150bwkLLJILJILJ != null) {
                interfaceC997150bwkLLJILJILJ.tryStop();
            }
        }
    }

    @Override // X.AbstractC992160boh
    public final void LJIIJJI(View itemView) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        try {
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cv8);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.c2.f.pre.nea135", "inv", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        View view = (View) objCreateFailure;
        if (view == null) {
            view = itemView;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS35S0200000_22(view, this, 13));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e5__res_0x7f0a257a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS35S0200000_22(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 14));
    }

    public final void LJJIFFI(NearbyC2CardData nearbyC2CardData) {
        Aweme aweme;
        String string;
        int positionInModule$default;
        Integer width;
        Integer height;
        Integer properWidth;
        Integer properHeight;
        Map<String, String> map;
        String str;
        C1B2O fragment;
        Map<String, String> mapJe;
        Aweme aweme2;
        Video video;
        UrlModel cover;
        Aweme aweme3;
        Video video2;
        UrlModel cover2;
        Aweme aweme4 = null;
        if (nearbyC2CardData != null) {
            aweme = nearbyC2CardData.getAweme();
        } else {
            aweme = null;
        }
        InterfaceC985880beZ interfaceC985880beZ = this.n.h.LIZIZ;
        if (interfaceC985880beZ != null) {
            interfaceC985880beZ.LIZJ(LJIIJ(), nearbyC2CardData);
        }
        if (aweme == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("card(");
        sb.append(aweme.getAid());
        sb.append(") click show_order(");
        NearbyC2CardData nearbyC2CardData2 = this.f;
        if (nearbyC2CardData2 != null) {
            string = Integer.valueOf(NearbyC2CardData.getPositionInModule$default(nearbyC2CardData2, null, 1, null)).toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(") des");
        sb.append(aweme.previewTitle);
        StringBuilderCache.release(sb);
        NearbyC2CardData nearbyC2CardData3 = this.f;
        if (nearbyC2CardData3 != null) {
            positionInModule$default = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData3, null, 1, null);
        } else {
            positionInModule$default = 0;
        }
        Map mapLJIIIIZZ = NearbyC2CardMobUtils.LJIIIIZZ(this.f, this.j, aweme, LJJ());
        mapLJIIIIZZ.put("show_order", String.valueOf(positionInModule$default + 1));
        mapLJIIIIZZ.put("is_picture_cut", ProfileManager.VERSION);
        StringBuilder sb2 = StringBuilderCache.get();
        if (nearbyC2CardData != null && (aweme3 = nearbyC2CardData.getAweme()) != null && (video2 = aweme3.getVideo()) != null && (cover2 = video2.getCover()) != null) {
            width = cover2.getWidth();
        } else {
            width = null;
        }
        sb2.append(width);
        sb2.append(':');
        NearbyC2CardData nearbyC2CardData4 = this.f;
        if (nearbyC2CardData4 != null && (aweme2 = nearbyC2CardData4.getAweme()) != null && (video = aweme2.getVideo()) != null && (cover = video.getCover()) != null) {
            height = cover.getHeight();
        } else {
            height = null;
        }
        sb2.append(height);
        mapLJIIIIZZ.put("raw_picture_scale", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        if (nearbyC2CardData != null) {
            properWidth = nearbyC2CardData.getProperWidth();
        } else {
            properWidth = null;
        }
        sb3.append(properWidth);
        sb3.append(':');
        NearbyC2CardData nearbyC2CardData5 = this.f;
        if (nearbyC2CardData5 != null) {
            properHeight = nearbyC2CardData5.getProperHeight();
        } else {
            properHeight = null;
        }
        sb3.append(properHeight);
        mapLJIIIIZZ.put("curr_picture_scale", StringBuilderCache.release(sb3));
        if (NearbyInnerPageUtils.LJ) {
            mapLJIIIIZZ.put("video_click_type", "anchor");
        } else {
            mapLJIIIIZZ.put("video_click_type", LiveAudienceAvatarConfig.DEFAULT);
        }
        InterfaceC980900bWX interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(this.n.h.LIZ);
        if (interfaceC980900bWXLIZ != null && (mapJe = interfaceC980900bWXLIZ.Je()) != null) {
            mapLJIIIIZZ.putAll(mapJe);
        }
        C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
        NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(LJJ());
        if (nearbyMobCommonManagerLIZ != null) {
            map = nearbyMobCommonManagerLIZ.LIZIZ(aweme);
        } else {
            map = new HashMap<>();
        }
        mapLJIIIIZZ.putAll(map);
        NearbyC2CardData nearbyC2CardData6 = this.f;
        if (nearbyC2CardData6 != null) {
            aweme4 = nearbyC2CardData6.getAweme();
        }
        if (C21629519e6.LJJJIL(aweme4)) {
            str = "c50067.d63017_i";
        } else {
            str = "c50067.d68993_i";
        }
        InterfaceC983780bbB interfaceC983780bbBLIZ = C981170bWy.LIZ(LJJ());
        if (interfaceC983780bbBLIZ != null && (fragment = interfaceC983780bbBLIZ.getFragment()) != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str);
            sb4.append(positionInModule$default);
            C1008860cFd.LJIIJJI(fragment, StringBuilderCache.release(sb4), mapLJIIIIZZ);
        }
        C1002310c54.LIZJ("fresh_client_click", mapLJIIIIZZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0bx6] */
    public C997350bx4(AbstractC988070bi6 viewHolder, InterfaceC997190bwo nearbyC2Context) {
        super(nearbyC2Context);
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        this.n = viewHolder;
        this.q = new C0YR1() { // from class: X.0bx6
            @Override // X.C0YR1
            public final String LIZ(Aweme aweme, String str, int i, InterfaceC621280OIh interfaceC621280OIh) {
                return "";
            }

            @Override // X.C0YR1
            public final boolean LIZJ(String str, Aweme aweme, int i) {
                return true;
            }

            @Override // X.C0YR1
            public final Map<String, String> LIZIZ(Aweme aweme, String str, int i, InterfaceC621280OIh interfaceC621280OIh) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (this.LIZ.LJJ() == NearbyPageType.TAB_NEARBY && aweme != null) {
                    C997350bx4 c997350bx4 = this.LIZ;
                    NearbyPageType nearbyPageTypeLJJ = c997350bx4.LJJ();
                    for (Map.Entry entry : ((LinkedHashMap) NearbyC2CardMobUtils.LJIIIIZZ(c997350bx4.f, c997350bx4.j, aweme, nearbyPageTypeLJJ)).entrySet()) {
                        Object value = entry.getValue();
                        if (value != null) {
                            linkedHashMap.put(entry.getKey(), value);
                        }
                    }
                }
                return linkedHashMap;
            }
        };
    }

    @Override // X.AbstractC992160boh
    public final void LJIILL(Fragment fragment, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        super.LJIILL(fragment, lifecycleOwner);
        this.o = (C987930bhs) ViewModelProviders.of(fragment).get(C987930bhs.class);
    }
}
