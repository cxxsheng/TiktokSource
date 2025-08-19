package X;

import X.C1572660quz;
import X.RunnableC1572680qv1;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.core.app.ActivityOptionsCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.bridge.IWebJsBridge;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.core.webview.WebViewContainer;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.commercialize.feed.mask.AdWebMaskLayoutHolder$mHandler$2;
import com.ss.android.ugc.aweme.commercialize.utils.AdDataUtilsServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.FeedAdLynxOptScene;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.AdImageInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0quz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1572660quz {
    public final View LIZ;
    public final Context LIZIZ;
    public final C21615119bm LIZJ;
    public final AdFeedUIControlVM LIZLLL;
    public final AdFeedPlayerVM LJ;
    public Aweme LJFF;
    public InterfaceC1556820qVR LJI;
    public C04EX LJII;
    public Bitmap LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public String LJIILJJIL;
    public IWebJsBridge LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final RunnableC1572700qv3 LJIJ;
    public final Lazy LJIJI;
    public boolean LJIJJ;

    static {
        new Object() { // from class: X.0qvE
        };
    }

    public final FrameLayout LIZ() {
        Object value = this.LJIIZILJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final void LJ() {
        if (LIZ().getVisibility() == 0) {
            LIZ().setVisibility(4);
        }
    }

    public final Bundle LIZJ() {
        AwemeRawAd awemeRawAdLIZIZ;
        UrlModel clickTrackUrlList;
        List<String> urlList;
        Bundle bundleLJIILLIIL = AdDataUtilsServiceImpl.LJJ().LJIILLIIL(this.LJFF);
        if (bundleLJIILLIIL != null) {
            bundleLJIILLIIL.putInt("bundle_webview_background", 0);
        }
        if (this.LJIIIZ && bundleLJIILLIIL != null) {
            bundleLJIILLIIL.putBoolean("is_from_web_mask", true);
        }
        Aweme aweme = this.LJFF;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (clickTrackUrlList = awemeRawAdLIZIZ.getClickTrackUrlList()) != null && (urlList = clickTrackUrlList.getUrlList()) != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = urlList.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            if (bundleLJIILLIIL != null) {
                bundleLJIILLIIL.putString("track_url_list", jSONArray.toString());
            }
        }
        return bundleLJIILLIIL;
    }

    public final void LIZLLL() {
        C1673830tYA<String> c1673830tYA;
        String aid;
        C1673830tYA<C21401418iP> c1673830tYA2;
        if (this.LJI != null && LIZ().getVisibility() == 0 && !this.LJIJJ) {
            C04EX c04ex = this.LJII;
            if (c04ex != null && LIZ().indexOfChild(c04ex) != -1) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(LIZ(), this.LJII);
            }
            AdFeedUIControlVM adFeedUIControlVM = this.LIZLLL;
            String aid2 = null;
            if (adFeedUIControlVM != null && (c1673830tYA2 = adFeedUIControlVM.e) != null) {
                c1673830tYA2.setValue(new C21401418iP(false, (String) null, 6));
            }
            LIZ().setAlpha(1.0f);
            this.LJIJJ = true;
            IWebJsBridge iWebJsBridge = this.LJIILL;
            if (iWebJsBridge != null) {
                iWebJsBridge.sendJsEvent("webViewDidHide", null);
            }
            ViewPropertyAnimator viewPropertyAnimatorWithEndAction = LIZ().animate().alpha(0.0f).setDuration(200L).withEndAction(new Runnable() { // from class: X.0qv6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ().setVisibility(4);
                    this.a.LJIJJ = false;
                }
            });
            Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorWithEndAction, "withEndAction(...)");
            viewPropertyAnimatorWithEndAction.start();
            AdFeedPlayerVM adFeedPlayerVM = this.LJ;
            if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.o) != null) {
                Aweme aweme = this.LJFF;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                c1673830tYA.setValue(aid);
            }
            Aweme aweme2 = this.LJFF;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            EventBusWrapper.post(new C545990LMs(false, aid2));
            C21403518ik.LIZ.getClass();
            C21403518ik.LIZLLL = false;
        }
    }

    @Subscribe
    public final void onEvent(C1566480ql1 c1566480ql1) {
        LIZLLL();
    }

    @Subscribe
    public final void onEvent(C775810UOq loadEvent) {
        Intrinsics.checkNotNullParameter(loadEvent, "loadEvent");
        this.LJIILIIL = loadEvent.LIZ;
    }

    @Subscribe
    public final void onEvent(C1567880qnH adCardStatus) {
        Intrinsics.checkNotNullParameter(adCardStatus, "adCardStatus");
        if (adCardStatus.LIZIZ == 5) {
            this.LJIIL = adCardStatus.LIZ;
            String str = adCardStatus.LIZLLL;
            if (str != null && str.length() > 0) {
                String formType = adCardStatus.LIZLLL;
                Intrinsics.checkNotNullExpressionValue(formType, "formType");
                this.LJIILJJIL = formType;
            }
        }
    }

    public final Map<String, String> LIZIZ(String str) {
        JSONObject cardData;
        CardStruct cardStructLJIL = AdDataUtilsServiceImpl.LJJ().LJIL(this.LJFF);
        if (cardStructLJIL != null && (cardData = cardStructLJIL.getCardData()) != null) {
            HashMap map = new HashMap();
            switch (cardData.optInt("style_type", -1)) {
                case 0:
                case 1:
                    map.put("background_type", "download");
                    break;
                case 2:
                case 3:
                case 6:
                case 10:
                case 11:
                case 12:
                    map.put("background_type", "landingpage");
                    break;
                case 4:
                case 5:
                    map.put("background_type", "commerce");
                    break;
            }
            if (str != null) {
                map.put("fail_reason", str);
            }
            if (this.LJIILJJIL.length() > 0 && TextUtils.isEmpty(str)) {
                map.put("form_type", this.LJIILJJIL);
            }
            return map;
        }
        return null;
    }

    @Subscribe
    public final void onEvent(C2015707oG maskImagePositionEvent) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(maskImagePositionEvent, "maskImagePositionEvent");
        boolean zOptBoolean = maskImagePositionEvent.LIZ.optBoolean("is_animate");
        AwemeRawAd awemeRawAdLIZIZ = null;
        if (this.LJIIIZ && zOptBoolean && !this.LJIIJ) {
            JSONObject jSONObject = maskImagePositionEvent.LIZ;
            int iOptInt = jSONObject.optInt("x");
            int iOptInt2 = jSONObject.optInt("y");
            int iOptInt3 = jSONObject.optInt("img_width");
            int iOptInt4 = jSONObject.optInt("img_height");
            float fDip2Px = UIUtils.dip2Px(this.LIZIZ, iOptInt3);
            float fDip2Px2 = UIUtils.dip2Px(this.LIZIZ, iOptInt4);
            float fDip2Px3 = UIUtils.dip2Px(this.LIZIZ, iOptInt);
            float fDip2Px4 = UIUtils.dip2Px(this.LIZIZ, iOptInt2 - 0.5f);
            C04EX c04ex = this.LJII;
            if (c04ex != null) {
                layoutParams = c04ex.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = (int) fDip2Px;
            layoutParams2.height = (int) fDip2Px2;
            layoutParams2.topMargin = (int) fDip2Px4;
            layoutParams2.leftMargin = (int) fDip2Px3;
            C04EX c04ex2 = this.LJII;
            if (c04ex2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c04ex2, layoutParams2);
            }
            EventBusWrapper.postSticky(new C1547800qGt(this.LJIIIIZZ));
            ((Handler) this.LJIILLIIL.getValue()).post(this.LJIJ);
        }
        if ((!this.LJIIIZ || this.LJIIJ) && zOptBoolean) {
            IAdContainerService iAdContainerServiceLIZ = AdContainerServiceProvider.LIZ();
            Context context = this.LIZIZ;
            Aweme aweme = this.LJFF;
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            }
            iAdContainerServiceLIZ.LIZ(context, LIZJ(), awemeRawAdLIZIZ);
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0qv3] */
    public C1572660quz(Context context, View rootView, C21615119bm adViewController, AdFeedUIControlVM adFeedUIControlVM, AdFeedPlayerVM adFeedPlayerVM) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adViewController, "adViewController");
        this.LIZ = rootView;
        this.LIZIZ = context;
        this.LIZJ = adViewController;
        this.LIZLLL = adFeedUIControlVM;
        this.LJ = adFeedPlayerVM;
        this.LJIILJJIL = "";
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy((AdWebMaskLayoutHolder$mHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.commercialize.feed.mask.AdWebMaskLayoutHolder$mHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AdWebMaskLayoutHolder$mHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.ss.android.ugc.aweme.commercialize.feed.mask.AdWebMaskLayoutHolder$containerLayout$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FrameLayout invoke() {
                return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0.LIZ, R.id._3a_res_0x7f0a04e9);
            }
        });
        this.LJIJ = new Runnable() { // from class: X.0qv3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AwemeRawAd awemeRawAdLIZIZ;
                C04EX c04ex;
                IAdContainerService iAdContainerServiceLIZ = AdContainerServiceProvider.LIZ();
                C1572660quz c1572660quz = this.a;
                Context context2 = c1572660quz.LIZIZ;
                Aweme aweme = c1572660quz.LJFF;
                Bundle bundle = null;
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                Bundle bundleLIZJ = this.a.LIZJ();
                C1572660quz c1572660quz2 = this.a;
                Context context3 = c1572660quz2.LIZIZ;
                if ((context3 instanceof Activity) && (c04ex = c1572660quz2.LJII) != null) {
                    Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type android.app.Activity");
                    ActivityOptionsCompat activityOptionsCompatMakeSceneTransitionAnimation = ActivityOptionsCompat.makeSceneTransitionAnimation((Activity) context3, c04ex, "web_mask_to_lynx_landing_page_transition");
                    if (activityOptionsCompatMakeSceneTransitionAnimation != null) {
                        bundle = activityOptionsCompatMakeSceneTransitionAnimation.toBundle();
                    }
                }
                iAdContainerServiceLIZ.LJIILLIIL(context2, awemeRawAdLIZIZ, bundleLIZJ, bundle);
            }
        };
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new Function0<RunnableC1572680qv1>() { // from class: com.ss.android.ugc.aweme.commercialize.feed.mask.AdWebMaskLayoutHolder$runnable$2
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [X.0qv1] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ RunnableC1572680qv1 invoke() {
                final C1572660quz c1572660quz = this.this$0;
                return new Runnable() { // from class: X.0qv1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int preloadBeforeVideoEnd;
                        String cardUrl;
                        int width;
                        int height;
                        int iIntValue;
                        C18UZ c18uz;
                        Integer numValueOf;
                        C18UZ c18uz2;
                        Integer numValueOf2;
                        Video video;
                        Video video2;
                        long currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
                        long duration = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration();
                        CardStruct cardStructLJIL = AdDataUtilsServiceImpl.LJJ().LJIL(c1572660quz.LJFF);
                        int iIntValue2 = 0;
                        if (cardStructLJIL != null) {
                            preloadBeforeVideoEnd = cardStructLJIL.getPreloadBeforeVideoEnd();
                        } else {
                            preloadBeforeVideoEnd = 0;
                        }
                        if (duration - currentPosition <= preloadBeforeVideoEnd) {
                            final C1572660quz c1572660quz2 = c1572660quz;
                            c1572660quz2.LJIIJJI = 0;
                            c1572660quz2.LJIIL = 0;
                            CardStruct cardStructLJIL2 = AdDataUtilsServiceImpl.LJJ().LJIL(c1572660quz2.LJFF);
                            if (cardStructLJIL2 != null && (cardUrl = cardStructLJIL2.getCardUrl()) != null) {
                                C1552850qP2 c1552850qP2 = new C1552850qP2(cardUrl, c1572660quz2.LIZJ(), FeedAdLynxOptScene.AD_MASK);
                                c1552850qP2.LIZ();
                                Bundle bundleLIZIZ = c1552850qP2.LIZIZ();
                                Uri uriLIZIZ = BulletUriBuilder.LIZIZ(cardUrl, CollectionsKt__CollectionsJVMKt.listOf("ad_commerce"), bundleLIZIZ, new C1526730piu(AppContextManager.INSTANCE.getApplicationContext()));
                                Aweme aweme = c1572660quz2.LJFF;
                                if (aweme != null && (video2 = aweme.getVideo()) != null) {
                                    width = video2.getWidth();
                                } else {
                                    width = 0;
                                }
                                Aweme aweme2 = c1572660quz2.LJFF;
                                if (aweme2 != null && (video = aweme2.getVideo()) != null) {
                                    height = video.getHeight();
                                } else {
                                    height = 0;
                                }
                                AdFeedPlayerVM adFeedPlayerVM2 = c1572660quz2.LJ;
                                if (adFeedPlayerVM2 != null && (c18uz2 = adFeedPlayerVM2.C) != null && (numValueOf2 = Integer.valueOf(c18uz2.Z0())) != null) {
                                    iIntValue = numValueOf2.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                AdFeedPlayerVM adFeedPlayerVM3 = c1572660quz2.LJ;
                                if (adFeedPlayerVM3 != null && (c18uz = adFeedPlayerVM3.C) != null && (numValueOf = Integer.valueOf(c18uz.LIZ())) != null) {
                                    iIntValue2 = numValueOf.intValue();
                                }
                                Object obj = new Object(width, height, iIntValue, iIntValue2, c1572660quz2.LIZIZ.getResources().getDisplayMetrics().density) { // from class: X.02yb

                                    @SerializedName("original_width")
                                    public final int LIZ;

                                    @SerializedName("original_height")
                                    public final int LIZIZ;

                                    @SerializedName("scaled_width")
                                    public final int LIZJ;

                                    @SerializedName("scaled_height")
                                    public final int LIZLLL;

                                    @SerializedName("density")
                                    public final float LJ;

                                    public final Object[] LIZ() {
                                        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Float.valueOf(this.LJ)};
                                    }

                                    public final boolean equals(Object obj2) {
                                        if (this == obj2) {
                                            return true;
                                        }
                                        if (obj2 instanceof C805802yb) {
                                            return CheckNpe.checkEqual(((C805802yb) obj2).LIZ(), LIZ());
                                        }
                                        return false;
                                    }

                                    public final int hashCode() {
                                        return Objects.hash(LIZ());
                                    }

                                    public final String toString() {
                                        return CheckNpe.toStringFormat("VideoPositionInfo:%s,%s,%s,%s,%s", LIZ());
                                    }

                                    {
                                        this.LIZ = width;
                                        this.LIZIZ = height;
                                        this.LIZJ = iIntValue;
                                        this.LIZLLL = iIntValue2;
                                        this.LJ = f;
                                    }
                                };
                                ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                                contextProviderFactory.registerHolder(C805802yb.class, obj);
                                InterfaceC1556820qVR interfaceC1556820qVR = c1572660quz2.LJI;
                                if (interfaceC1556820qVR != null) {
                                    interfaceC1556820qVR.LJIL(uriLIZIZ, bundleLIZIZ, contextProviderFactory, new IBulletLifeCycle.Base() { // from class: X.0qv0
                                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                                        public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
                                            Intrinsics.checkNotNullParameter(uri, "uri");
                                            Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
                                        }

                                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                                        public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                                            Intrinsics.checkNotNullParameter(uri, "uri");
                                        }

                                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                                        public final void onLoadFail(Uri uri, Throwable e) {
                                            Intrinsics.checkNotNullParameter(uri, "uri");
                                            Intrinsics.checkNotNullParameter(e, "e");
                                            c1572660quz2.LJIIJJI = -1;
                                        }

                                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                                        public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                                            IWebKitViewService iWebKitViewService;
                                            IWebJsBridge mWebJsBridge;
                                            WebViewContainer webViewContainer;
                                            Object objCreateFailure;
                                            Intrinsics.checkNotNullParameter(uri, "uri");
                                            View viewRealView = null;
                                            if (iKitViewService instanceof IWebKitViewService) {
                                                iWebKitViewService = (IWebKitViewService) iKitViewService;
                                            } else {
                                                iWebKitViewService = null;
                                            }
                                            C1572660quz c1572660quz3 = c1572660quz2;
                                            if (iWebKitViewService != null) {
                                                mWebJsBridge = iWebKitViewService.getMWebJsBridge();
                                            } else {
                                                mWebJsBridge = null;
                                            }
                                            c1572660quz3.LJIILL = mWebJsBridge;
                                            if (AnonymousClass1938.LJIIIIZZ(c1572660quz2.LJFF)) {
                                                c1572660quz2.getClass();
                                                C1690690tzM.LIZJ().getClass();
                                                ISimPlayer iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
                                                if (iSimPlayerLJI != null) {
                                                    iSimPlayerLJI.setLoop(false);
                                                }
                                                if (iWebKitViewService != null) {
                                                    viewRealView = iWebKitViewService.realView();
                                                }
                                                if ((viewRealView instanceof SSWebView) && (webViewContainer = (WebViewContainer) viewRealView) != null) {
                                                    try {
                                                        webViewContainer.getSettings().setMediaPlaybackRequiresUserGesture(false);
                                                        objCreateFailure = Unit.INSTANCE;
                                                        Result.m1866constructorimpl(objCreateFailure);
                                                    } catch (Throwable th) {
                                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.mas.AdWebMaskLayoutHolder$loadUrl$1", "okivc", "java/lang/Throwable", ProfileManager.VERSION);
                                                        objCreateFailure = ResultKt.createFailure(th);
                                                        Result.m1866constructorimpl(objCreateFailure);
                                                    }
                                                    Result.m1865boximpl(objCreateFailure);
                                                }
                                            }
                                            InterfaceC1556820qVR interfaceC1556820qVR2 = c1572660quz2.LJI;
                                            if (interfaceC1556820qVR2 != null) {
                                                interfaceC1556820qVR2.setEnableScrollControl(true);
                                                interfaceC1556820qVR2.setCanScrollVertically(false);
                                            }
                                        }

                                        /* JADX WARN: Type inference failed for: r2v1, types: [X.0U1Y, X.0qv4] */
                                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                                        public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                                            AwemeRawAd awemeRawAdLIZIZ;
                                            UrlModel imageUrl;
                                            List<String> urlList;
                                            AwemeRawAd awemeRawAdLIZIZ2;
                                            AdImageInfo adImageInfo;
                                            AwemeRawAd awemeRawAdLIZIZ3;
                                            AdImageInfo adImageInfo2;
                                            UrlModel imageUrl2;
                                            List<String> urlList2;
                                            Intrinsics.checkNotNullParameter(uri, "uri");
                                            C1572660quz c1572660quz3 = c1572660quz2;
                                            c1572660quz3.LJIIJJI = 2;
                                            Aweme aweme3 = c1572660quz3.LJFF;
                                            if (aweme3 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && awemeRawAdLIZIZ.getAdImageInfo() != null) {
                                                Aweme aweme4 = c1572660quz2.LJFF;
                                                if (aweme4 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme4)) != null && (adImageInfo2 = awemeRawAdLIZIZ3.getAdImageInfo()) != null && (imageUrl2 = adImageInfo2.getImageUrl()) != null && (urlList2 = imageUrl2.getUrlList()) != null && urlList2.size() == 0) {
                                                    return;
                                                }
                                                C1572660quz c1572660quz4 = c1572660quz2;
                                                c1572660quz4.LJIIIZ = true;
                                                c1572660quz4.LJII = new C04EX(c1572660quz2.LIZIZ);
                                                final C1572660quz c1572660quz5 = c1572660quz2;
                                                Aweme aweme5 = c1572660quz5.LJFF;
                                                if (aweme5 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme5)) != null && (adImageInfo = awemeRawAdLIZIZ2.getAdImageInfo()) != null) {
                                                    imageUrl = adImageInfo.getImageUrl();
                                                } else {
                                                    imageUrl = null;
                                                }
                                                final C1572660quz c1572660quz6 = c1572660quz2;
                                                final ?? r2 = new C0U1Y<Bitmap>() { // from class: X.0qv4
                                                    @Override // X.C0U1Y
                                                    public final void LIZ(Exception exc) {
                                                        c1572660quz6.LJIIJ = true;
                                                        if (exc != null) {
                                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exc);
                                                        }
                                                    }

                                                    @Override // X.C0U1Y
                                                    public final void LIZIZ(Bitmap bitmap) {
                                                        final Bitmap bitmap2 = bitmap;
                                                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                                        QmiHandler.setName2(transmitHandler, "AdWebMaskLayoutHolder$loadUrl$1$onLoadUriSuccess$1_onSuccess");
                                                        final C1572660quz c1572660quz7 = c1572660quz6;
                                                        transmitHandler.post(new Runnable() { // from class: X.0qv5
                                                            public CallbackRunnable _d_p;

                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                C1572660quz c1572660quz8 = c1572660quz7;
                                                                Bitmap bitmap3 = bitmap2;
                                                                c1572660quz8.LJIIIIZZ = bitmap3;
                                                                C04EX c04ex = c1572660quz8.LJII;
                                                                if (c04ex != null) {
                                                                    c04ex.setImageBitmap(bitmap3);
                                                                }
                                                            }
                                                        });
                                                    }
                                                };
                                                if (imageUrl == null || (urlList = imageUrl.getUrlList()) == null || urlList.isEmpty()) {
                                                    r2.LIZ(null);
                                                }
                                                Lighten.load(C2227308hI.LIZ(imageUrl)).loadBitmap(new DummyImageLoadListener() { // from class: X.0qvF
                                                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                                    public final void onFailed(Throwable th) {
                                                        r2.LIZ((Exception) th);
                                                    }

                                                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                                                    public final void onCompleted(Bitmap bitmap) {
                                                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                                                        if (bitmap != null) {
                                                            c1572660quz5.getClass();
                                                            Matrix matrix = new Matrix();
                                                            matrix.setScale(0.65f, 0.65f);
                                                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                                                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "let(...)");
                                                        } else {
                                                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
                                                        }
                                                        r2.LIZIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                                    }
                                                });
                                                C04EX c04ex = c1572660quz2.LJII;
                                                if (c04ex != null) {
                                                    c04ex.setTransitionName("web_mask_to_lynx_landing_page_transition");
                                                }
                                                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(1, 1);
                                                layoutParams.topMargin = 0;
                                                layoutParams.leftMargin = 0;
                                                C04EX c04ex2 = c1572660quz2.LJII;
                                                if (c04ex2 != null) {
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c04ex2, layoutParams);
                                                }
                                                c1572660quz2.LIZ().addView(c1572660quz2.LJII);
                                            }
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        ((Handler) c1572660quz.LJIILLIIL.getValue()).postDelayed(this, 200L);
                    }
                };
            }
        });
    }
}
