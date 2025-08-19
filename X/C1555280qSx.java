package X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle;
import com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.discover.absettings.EcomSearchAdCardBcmSupport;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live_ad.ab.SearchLiveAdPrePullStreamOptAB;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qSx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555280qSx extends AbstractC1506330pC0 {
    public boolean a;
    public boolean b;
    public String c;
    public final String d;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1555280qSx(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.c = "";
        this.d = "openAdRouter";
    }

    public final void LIZJ(Aweme aweme, C1555130qSi c1555130qSi) {
        String strLJFF;
        View viewRealView;
        IKitViewService kitView;
        IKitViewService kitView2;
        String strLIZIZ;
        View viewRealView2;
        IKitViewService kitView3;
        View viewRealView3 = null;
        String string = null;
        viewRealView3 = null;
        if (c1555130qSi != null && (strLIZIZ = c1555130qSi.LIZIZ()) != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            IBulletContainer kitContainerApi = getKitContainerApi();
            if (kitContainerApi != null && (kitView3 = kitContainerApi.getKitView()) != null) {
                viewRealView2 = kitView3.realView();
            } else {
                viewRealView2 = null;
            }
            PageFinder pageFinderVia = PageFinder.via(viewRealView2);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            BcmParams bcmParams = new BcmParams();
            JsonObject jsonObjectLIZ = c1555130qSi.LIZ();
            if (jsonObjectLIZ != null) {
                string = jsonObjectLIZ.toString();
            }
            bcmParams.merge(string);
            btmSDK.createJumpSourceBtmToken(strLIZIZ, pageFinderVia, bcmParams);
            return;
        }
        IAdOpenUtilsService iAdOpenUtilsServiceLIZ = AdOpenUtilsService.LIZ();
        if (iAdOpenUtilsServiceLIZ == null) {
            return;
        }
        if (c1555130qSi != null) {
            strLJFF = c1555130qSi.LJFF();
        } else {
            strLJFF = null;
        }
        IBulletContainer kitContainerApi2 = getKitContainerApi();
        if (kitContainerApi2 != null && (kitView2 = kitContainerApi2.getKitView()) != null) {
            viewRealView = kitView2.realView();
        } else {
            viewRealView = null;
        }
        String strLJJIJL = iAdOpenUtilsServiceLIZ.LJJIJL(viewRealView, aweme, strLJFF);
        if (strLJJIJL == null) {
            return;
        }
        BtmSDK btmSDK2 = BtmSDK.INSTANCE;
        IBulletContainer kitContainerApi3 = getKitContainerApi();
        if (kitContainerApi3 != null && (kitView = kitContainerApi3.getKitView()) != null) {
            viewRealView3 = kitView.realView();
        }
        PageFinder pageFinderVia2 = PageFinder.via(viewRealView3);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
        btmSDK2.createJumpSourceBtmToken(strLJJIJL, pageFinderVia2, null);
    }

    public final C1554520qRj LIZIZ(Aweme aweme, C1555130qSi c1555130qSi) {
        String couponToken;
        boolean z;
        String strLJFF;
        IAdOpenUtilsService iAdOpenUtilsServiceLIZ;
        String strLJFF2;
        View viewRealView;
        IKitViewService kitView;
        IKitViewService kitView2;
        String strLIZIZ;
        View viewRealView2;
        IKitViewService kitView3;
        String lynxRawData;
        Object objCreateFailure;
        String strOptString;
        Object objCreateFailure2;
        String strOptString2;
        AwemeRawAd awemeRawAdLIZIZ;
        String couponToken2;
        IBulletContainer kitContainerApi;
        AdExtraParamsBundle adExtraParamsBundle;
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        View viewRealView3 = null;
        String string = null;
        viewRealView3 = null;
        if (awemeRawAdLIZIZ2 != null) {
            couponToken = awemeRawAdLIZIZ2.getCouponToken();
        } else {
            couponToken = null;
        }
        if (couponToken != null && couponToken.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            try {
                kitContainerApi = getKitContainerApi();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.ad.ope21", "gadrou1p", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (kitContainerApi != null && (adExtraParamsBundle = (AdExtraParamsBundle) kitContainerApi.extraSchemaModelOfType(AdExtraParamsBundle.class)) != null) {
                Gson gson = C345870DaQ.LIZIZ.LIZ;
                StringParam stringParam = adExtraParamsBundle.LJJIII;
                if (stringParam == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rawAdData");
                    stringParam = null;
                }
                String value = stringParam.getValue();
                if (value == null) {
                    value = "";
                }
                couponToken2 = ((AwemeRawAd) gson.fromJson(value, AwemeRawAd.class)).getCouponToken();
            } else {
                couponToken2 = null;
            }
            awemeRawAdLIZIZ.setCouponToken(couponToken2);
        }
        C21400218iD.LIZJ();
        C1554350qRS c1554350qRS = C1554350qRS.LIZ;
        if (c1555130qSi != null) {
            strLJFF = c1555130qSi.LJFF();
        } else {
            strLJFF = null;
        }
        C1554520qRj c1554520qRjLIZ = c1554350qRS.LIZ(aweme, strLJFF, "result_ad");
        c1554520qRjLIZ.LJIIIZ = getContextProviderFactory();
        if (c1555130qSi != null) {
            String strLJI = c1555130qSi.LJI();
            if (strLJI != null && strLJI.length() != 0) {
                C1554560qRn c1554560qRn = c1554520qRjLIZ.LJ;
                String strLJI2 = c1555130qSi.LJI();
                c1554560qRn.getClass();
                Intrinsics.checkNotNullParameter(strLJI2, "<set-?>");
                c1554560qRn.LIZ = strLJI2;
            }
            c1554520qRjLIZ.LIZJ.LIZJ = c1555130qSi.LIZLLL();
            c1554520qRjLIZ.LJI.LIZIZ = c1555130qSi.LJ();
            String strLIZJ = c1555130qSi.LIZJ();
            if (strLIZJ != null) {
                c1554520qRjLIZ.LJFF.LJIILIIL = strLIZJ;
            }
        }
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 != null && (lynxRawData = awemeRawAdLIZIZ3.getLynxRawData()) != null && lynxRawData.length() > 0) {
            try {
                objCreateFailure = new JSONObject(lynxRawData);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.br.ad.ope21", "gadrou1p", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            JSONObject jSONObject = (JSONObject) objCreateFailure;
            if (jSONObject != null && (strOptString = jSONObject.optString("card_data")) != null && strOptString.length() > 0) {
                try {
                    objCreateFailure2 = new JSONObject(strOptString);
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bul.br.ad.ope21", "gadrou1p", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                JSONObject jSONObject2 = (JSONObject) objCreateFailure2;
                if (jSONObject2 != null && (strOptString2 = jSONObject2.optString("compliance_data")) != null && strOptString2.length() > 0) {
                    c1554520qRjLIZ.LJFF.LJIILIIL = strOptString2;
                }
            }
        }
        if (c1555130qSi != null && (strLIZIZ = c1555130qSi.LIZIZ()) != null) {
            C1558850qYi c1558850qYi = c1554520qRjLIZ.LIZ;
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            IBulletContainer kitContainerApi2 = getKitContainerApi();
            if (kitContainerApi2 != null && (kitView3 = kitContainerApi2.getKitView()) != null) {
                viewRealView2 = kitView3.realView();
            } else {
                viewRealView2 = null;
            }
            PageFinder pageFinderVia = PageFinder.via(viewRealView2);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            BcmParams bcmParams = new BcmParams();
            JsonObject jsonObjectLIZ = c1555130qSi.LIZ();
            if (jsonObjectLIZ != null) {
                string = jsonObjectLIZ.toString();
            }
            bcmParams.merge(string);
            c1558850qYi.LJIIJJI = btmSDK.createJumpSourceBtmToken(strLIZIZ, pageFinderVia, bcmParams);
        } else if (AwemeRawAdExtensions.LIZIZ(aweme) != null && (iAdOpenUtilsServiceLIZ = AdOpenUtilsService.LIZ()) != null) {
            if (c1555130qSi != null) {
                strLJFF2 = c1555130qSi.LJFF();
            } else {
                strLJFF2 = null;
            }
            IBulletContainer kitContainerApi3 = getKitContainerApi();
            if (kitContainerApi3 != null && (kitView2 = kitContainerApi3.getKitView()) != null) {
                viewRealView = kitView2.realView();
            } else {
                viewRealView = null;
            }
            String strLJJIJL = iAdOpenUtilsServiceLIZ.LJJIJL(viewRealView, aweme, strLJFF2);
            if (strLJJIJL != null) {
                C1558850qYi c1558850qYi2 = c1554520qRjLIZ.LIZ;
                BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                IBulletContainer kitContainerApi4 = getKitContainerApi();
                if (kitContainerApi4 != null && (kitView = kitContainerApi4.getKitView()) != null) {
                    viewRealView3 = kitView.realView();
                }
                PageFinder pageFinderVia2 = PageFinder.via(viewRealView3);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                c1558850qYi2.LJIIJJI = btmSDK2.createJumpSourceBtmToken(strLJJIJL, pageFinderVia2, null);
                return c1554520qRjLIZ;
            }
        }
        return c1554520qRjLIZ;
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        String value;
        AdExtraParamsBundle adExtraParamsBundle;
        C1555130qSi c1555130qSi;
        AwemeRawAd awemeRawAd;
        AwemeRawAd awemeRawAdLIZIZ;
        String creativeIdStr;
        Aweme awemeLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String openUrl = null;
        if (params.has("raw_ad_data")) {
            value = params.optString("raw_ad_data");
        } else {
            IBulletContainer kitContainerApi = getKitContainerApi();
            if (kitContainerApi != null && (adExtraParamsBundle = (AdExtraParamsBundle) kitContainerApi.extraSchemaModelOfType(AdExtraParamsBundle.class)) != null) {
                StringParam stringParam = adExtraParamsBundle.LJJIII;
                if (stringParam == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rawAdData");
                    stringParam = null;
                }
                value = stringParam.getValue();
                if (value == null) {
                    value = "";
                }
            } else {
                value = null;
            }
        }
        try {
            c1555130qSi = (C1555130qSi) C345870DaQ.LIZIZ.LIZ.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params), C1555130qSi.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.ad.ope21", "h", "java/lang/Exception", ProfileManager.VERSION);
            c1555130qSi = null;
        }
        this.a = params.optBoolean("slideable");
        String strOptString = params.optString("product_id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        this.c = strOptString;
        this.b = params.optBoolean("open_ecom_list_panel");
        if (value != null) {
            Context context = (Context) getContextProviderFactory().provideInstance(Context.class);
            try {
                if (context != null) {
                    try {
                        awemeRawAd = (AwemeRawAd) C345870DaQ.LIZIZ.LIZ.fromJson(value, AwemeRawAd.class);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.br.ad.ope21", "opadlan1pag", "java/lang/Exception", ProfileManager.VERSION);
                        awemeRawAd = null;
                    }
                    Aweme aweme = new Aweme();
                    AwemeRawAdExtensions.LJIJI(aweme, awemeRawAd);
                    aweme.setAd(true);
                    if (EcomSearchAdCardBcmSupport.LIZ()) {
                        LIZJ(aweme, c1555130qSi);
                    }
                    if (awemeRawAd != null && awemeRawAd.getAdStyleType() == 11) {
                        if (c1555130qSi != null) {
                            openUrl = c1555130qSi.LJI();
                        }
                        if (Intrinsics.areEqual(openUrl, "result_ad") && ((Boolean) SearchLiveAdPrePullStreamOptAB.LIZ.getValue()).booleanValue()) {
                            C21560919Jk c21560919JkLIZJ = C21560919Jk.LIZJ();
                            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                            if (awemeRawAdLIZIZ2 != null && (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) != null) {
                                String str = (String) ((ConcurrentHashMap) c21560919JkLIZJ.LIZ).get(creativeIdStr);
                                if (str != null && (awemeLIZ = c21560919JkLIZJ.LIZ(str)) != null && awemeLIZ.getAuthor() != null) {
                                    aweme.setAuthor(awemeLIZ.getAuthor());
                                }
                            } else {
                                c21560919JkLIZJ.getClass();
                            }
                        }
                        C196Y c196y = C196Y.LIZIZ;
                        c196y.LJIIIIZZ(aweme, "homepage_hot");
                        if (this.c.length() > 0 && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                            awemeRawAdLIZIZ.setLiveProductId(this.c);
                        }
                        c196y.LJIIIZ(aweme);
                        C1555220qSr.LIZ.LIZJ(context, aweme);
                        return;
                    }
                    if (awemeRawAd != null) {
                        if (awemeRawAd.getLiveCardType() != 3 && awemeRawAd.getLiveCardType() != 4) {
                            if (awemeRawAd.searchAlbumParams != null) {
                                if (awemeRawAd != null) {
                                    openUrl = awemeRawAd.getOpenUrl();
                                }
                                if (AbstractC1566370qkq.LJIIJJI(openUrl)) {
                                    C1555320qT1.LIZ(LIZIZ(aweme, c1555130qSi), context).execute();
                                    return;
                                }
                            }
                        } else {
                            C1555220qSr.LIZ.LIZJ(context, aweme);
                            return;
                        }
                    }
                    if (this.b) {
                        final String str2 = this.c;
                        EventBusWrapper.post(new Object(str2) { // from class: X.0qT0
                            {
                                Intrinsics.checkNotNullParameter(str2, "productId");
                            }
                        });
                    } else {
                        if (this.a || (awemeRawAd != null && awemeRawAd.isEnterRoom())) {
                            EventBusWrapper.post(new C2049507ti(awemeRawAd, this.c, false));
                            return;
                        }
                        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                        if (awemeRawAdLIZIZ3 != null) {
                            awemeRawAdLIZIZ3.setRealUserProfileAdType(0);
                        }
                        C1555320qT1.LIZ(LIZIZ(aweme, c1555130qSi), context).execute();
                    }
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bul.br.ad.ope21", "opadlan1pag", "java/lang/Exception", ProfileManager.VERSION);
                e3.getLocalizedMessage();
            }
        }
    }
}
