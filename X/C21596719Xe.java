package X;

import Y.AObjectS47S0000000_44;
import Y.AObjectS522S0100000_44;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.collection.RenamedLruCache;
import androidx.core.app.ComponentActivity;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotosFlowPageOpenOpt3AB;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.ab.AnchorInflateOpt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AnchorStyleBusinessSenseAdaptation;
import com.ss.android.ugc.aweme.base.ui.FeedAnchorLayout;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor;
import com.ss.android.ugc.aweme.base.ui.anchor.FeedPaidLiveAnchor;
import com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commercialize.views.AnchorLightWebPageViewServiceImpl;
import com.ss.android.ugc.aweme.commercialize.views.IAnchorLightWebPageViewService;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.degrade.experiment.AwemeFeedAnchorEnabledExp;
import com.ss.android.ugc.aweme.downgradeimpl.ShoppingAnchorServiceDowngradeImpl;
import com.ss.android.ugc.aweme.experiment.FeedUiOptAB;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.anchor.VideoDiaryAnchor;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.FeedVideoPlayerCtrlModeConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.utils.FeedAnchorState;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.growth_shopping_api.IShoppingAnchorService;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import com.ss.android.ugc.aweme.nunki.NunkiAnchorAB;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.anchor.AnchorType;
import com.ss.android.ugc.aweme.poi.anchor.poi.flavor.PoiFeedAnchor;
import com.ss.android.ugc.aweme.poi.service.IPoiCreateInstanceService;
import com.ss.android.ugc.aweme.power.degrade.DegradeManager;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.aweme.AwemeAigcStruct;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19Xe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21596719Xe implements Observer<Aweme> {
    public final /* synthetic */ String a;
    public final /* synthetic */ Aweme b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ FeedAnchorLayout d;

    @Override // io.reactivex.Observer
    public final void onComplete() {
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v224, types: [X.16EY] */
    /* JADX WARN: Type inference failed for: r0v228, types: [X.16EZ] */
    @Override // io.reactivex.Observer
    public final void onNext(Aweme aweme) {
        C21598819Xz c21598819Xz;
        FeedAnchorLayout feedAnchorLayout;
        LinearLayout linearLayout;
        DmtTextView dmtTextView;
        Intent intent;
        Bundle extras;
        AwemeAigcStruct awemeAigcStruct;
        AnchorInfo anchorInfo;
        Integer type;
        VideoItemParams videoItemParams;
        int iLJJIJIL;
        Aweme aweme2 = aweme;
        if (aweme2 != null) {
            String aid = this.d.d.getAid();
            if (aid != null && aid.equals(aweme2.getAid())) {
                RenamedLruCache<String, Long> renamedLruCache = C2131108Gk.LIZ;
                C2131108Gk.LIZ(this.b.getAid(), FeedAnchorState.ONNEXTBEGIN);
                FeedAnchorLayout feedAnchorLayout2 = this.d;
                AbstractC21596919Xg abstractC21596919Xg = feedAnchorLayout2.k;
                C21598619Xx c21598619Xx = C21598619Xx.c;
                if (abstractC21596919Xg != c21598619Xx && abstractC21596919Xg != (c21598819Xz = C21598819Xz.c) && abstractC21596919Xg != null) {
                    if (feedAnchorLayout2.d.getAnchorInfo() != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("anchorType is ");
                        sb.append(this.d.d.getAnchorInfo().getType());
                        CrashlyticsWrapper.log("FeedAnchorLayout", StringBuilderCache.release(sb));
                    }
                    final FeedAnchorLayout feedAnchorLayout3 = this.d;
                    feedAnchorLayout3.getClass();
                    if (abstractC21596919Xg != c21598619Xx && abstractC21596919Xg != c21598819Xz && (!feedAnchorLayout3.l || feedAnchorLayout3.getChildCount() == 0)) {
                        AbstractC21596919Xg abstractC21596919Xg2 = feedAnchorLayout3.k;
                        if (abstractC21596919Xg2 == C19WK.c) {
                            IPoiCreateInstanceService iPoiCreateInstanceServiceLJJJJIZL = PoiCreateInstanceImpl.LJJJJIZL();
                            if ("graphic_minidetail".equals(feedAnchorLayout3.v) && PhotosFlowPageOpenOpt3AB.LIZ.getPoiAnchorLayoutOpt()) {
                                iLJJIJIL = iPoiCreateInstanceServiceLJJJJIZL.LJIIL(AnchorType.Poi);
                            } else {
                                iLJJIJIL = iPoiCreateInstanceServiceLJJJJIZL.LJJIJIL(AnchorType.Poi);
                            }
                            feedAnchorLayout3.LJIIJJI(iLJJIJIL, "feed_poi_tag");
                            iPoiCreateInstanceServiceLJJJJIZL.LIZIZ(AnchorType.Poi, feedAnchorLayout3);
                        } else if (abstractC21596919Xg2 != C19YN.c && abstractC21596919Xg2 != C19YO.c) {
                            if (abstractC21596919Xg2 == C19Y4.c) {
                                feedAnchorLayout3.LJIIJJI(C1027220cjF.LIZIZ().getECInstantAnchorLayoutId(0), "ec_instant");
                                CrashlyticsWrapper.log("FeedAnchorLayout", "init view for ec_instant");
                            } else if (abstractC21596919Xg2 == C19Y2.c) {
                                feedAnchorLayout3.LJIIJJI(C1027220cjF.LIZIZ().getECTakeoutAnchorLayoutId(0), "ec_delivery");
                                CrashlyticsWrapper.log("FeedAnchorLayout", "init view for ec_delivery");
                            } else if (abstractC21596919Xg2 == C19Y7.c) {
                                IPoiCreateInstanceService iPoiCreateInstanceServiceLJJJJIZL2 = PoiCreateInstanceImpl.LJJJJIZL();
                                AnchorType anchorType = AnchorType.Goods;
                                feedAnchorLayout3.LJIIJJI(iPoiCreateInstanceServiceLJJJJIZL2.LJJIJIL(anchorType), "feed_poi_trade_tag");
                                iPoiCreateInstanceServiceLJJJJIZL2.LIZIZ(anchorType, feedAnchorLayout3);
                            } else if (abstractC21596919Xg2 == C19YP.c) {
                                ShoppingAnchorServiceDowngradeImpl.LJIIL().LJIIIIZZ();
                                feedAnchorLayout3.LJIIJJI(-1, "lite_guang");
                            } else if (abstractC21596919Xg2 == C19Y5.c) {
                                IPoiCreateInstanceService iPoiCreateInstanceServiceLJJJJIZL3 = PoiCreateInstanceImpl.LJJJJIZL();
                                AnchorType anchorType2 = AnchorType.Category;
                                feedAnchorLayout3.LJIIJJI(iPoiCreateInstanceServiceLJJJJIZL3.LJJIJIL(anchorType2), null);
                                iPoiCreateInstanceServiceLJJJJIZL3.LIZIZ(anchorType2, feedAnchorLayout3);
                            } else if (abstractC21596919Xg2 == C19YK.c) {
                                int feedAnchorMicroGameLayout = MainServiceImpl.createIMainServicebyMonsterPlugin(false).getFeedAnchorMicroGameLayout();
                                Lazy lazy = AnchorInflateOpt.LIZIZ;
                                if (((C0UR3) lazy.getValue()).LIZIZ() && ((C0UR3) lazy.getValue()).LIZ() != null) {
                                    feedAnchorLayout3.LJIIJJI(feedAnchorMicroGameLayout, "mini_game");
                                } else {
                                    try {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(feedAnchorLayout3, 0);
                                        TransmitHandler transmitHandler = C1672400tVr.LIZ;
                                        feedAnchorLayout3.getContext();
                                        if (C1672400tVr.LIZ("feed_minigame_tag")) {
                                            AbstractC1680290tia abstractC1680290tia = (AbstractC1680290tia) Nita.INSTANCE.getNitaView("feed_minigame_tag");
                                            Activity activity = (Activity) feedAnchorLayout3.getContext();
                                            abstractC1680290tia.getClass();
                                            feedAnchorLayout3.addView(C1680320tid.LIZ(abstractC1680290tia, feedAnchorMicroGameLayout, activity, true));
                                        } else {
                                            feedAnchorLayout3.addView(((X2CItemFeed) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(feedAnchorLayout3.c, feedAnchorMicroGameLayout));
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.fee44", "inv", "java/lang/Exception", ProfileManager.VERSION);
                                        LayoutInflater.from(feedAnchorLayout3.c).inflate(feedAnchorMicroGameLayout, feedAnchorLayout3);
                                    }
                                }
                            } else {
                                int i = FeedUiOptAB.LIZJ() ? R.layout.__res_0x7f0d08db : R.layout.__res_0x7f0d08da;
                                Lazy lazy2 = AnchorInflateOpt.LIZIZ;
                                if (((C0UR3) lazy2.getValue()).LIZIZ() && ((C0UR3) lazy2.getValue()).LIZ() != null) {
                                    feedAnchorLayout3.LJIIJJI(i, "anchor");
                                } else {
                                    try {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(feedAnchorLayout3, 0);
                                        TransmitHandler transmitHandler2 = C1672400tVr.LIZ;
                                        feedAnchorLayout3.getContext();
                                        if (C1672400tVr.LIZ("feed_anchor_tag")) {
                                            AbstractC1680290tia abstractC1680290tia2 = (AbstractC1680290tia) Nita.INSTANCE.getNitaView("feed_anchor_tag");
                                            Activity activity2 = (Activity) feedAnchorLayout3.getContext();
                                            abstractC1680290tia2.getClass();
                                            feedAnchorLayout3.addView(C1680320tid.LIZ(abstractC1680290tia2, i, activity2, true));
                                        } else {
                                            feedAnchorLayout3.addView(((X2CItemFeed) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(feedAnchorLayout3.c, i));
                                        }
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ba.ui.fee44", "inv", "java/lang/Exception", ProfileManager.VERSION);
                                        LayoutInflater.from(feedAnchorLayout3.c).inflate(i, feedAnchorLayout3);
                                    }
                                }
                            }
                        } else {
                            CrashlyticsWrapper.log("FeedAnchorLayout", "init view for shop anchor");
                            int shopFeedsAnchorLayoutId = C1027220cjF.LIZIZ().getShopFeedsAnchorLayoutId(Integer.valueOf(feedAnchorLayout3.d.getAnchorStyleType()));
                            if (FeedUiOptAB.LIZJ()) {
                                shopFeedsAnchorLayoutId = C1027220cjF.LIZIZ().getShopFeedsAnchorLayoutIdAdapt();
                            }
                            Lazy lazy3 = AnchorInflateOpt.LIZIZ;
                            if (((C0UR3) lazy3.getValue()).LIZIZ() && ((C0UR3) lazy3.getValue()).LIZ() != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(feedAnchorLayout3);
                                feedAnchorLayout3.LJIIJJI(shopFeedsAnchorLayoutId, "feed_shop_tag");
                            } else {
                                try {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(feedAnchorLayout3, 0);
                                    TransmitHandler transmitHandler3 = C1672400tVr.LIZ;
                                    feedAnchorLayout3.getContext();
                                    if (C1672400tVr.LIZ("feed_shop_tag")) {
                                        AbstractC1680290tia abstractC1680290tia3 = (AbstractC1680290tia) Nita.INSTANCE.getNitaView("feed_shop_tag");
                                        Activity activity3 = (Activity) feedAnchorLayout3.getContext();
                                        abstractC1680290tia3.getClass();
                                        feedAnchorLayout3.addView(C1680320tid.LIZ(abstractC1680290tia3, shopFeedsAnchorLayoutId, activity3, true));
                                        CrashlyticsWrapper.log("FeedAnchorLayout", "init view for shop anchor, use nitaview");
                                    } else {
                                        feedAnchorLayout3.addView(((X2CItemFeed) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(feedAnchorLayout3.c, shopFeedsAnchorLayoutId));
                                        CrashlyticsWrapper.log("FeedAnchorLayout", "init view for shop anchor, use x2CItemFeed");
                                    }
                                } catch (Exception e3) {
                                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ba.ui.fee44", "inv", "java/lang/Exception", ProfileManager.VERSION);
                                    LayoutInflater.from(feedAnchorLayout3.c).inflate(shopFeedsAnchorLayoutId, feedAnchorLayout3);
                                    CrashlyticsWrapper.log("FeedAnchorLayout", "init view for shop anchor catch err");
                                }
                            }
                        }
                        feedAnchorLayout3.setOrientation(1);
                        LinearLayout linearLayout2 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedAnchorLayout3, R.id.t5__res_0x7f0a8427);
                        feedAnchorLayout3.f8668m = linearLayout2;
                        if (linearLayout2 != null) {
                            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(linearLayout2, new View.OnTouchListener() { // from class: X.14DI
                                public final /* synthetic */ float a = 0.85f;
                                public final /* synthetic */ View b = null;
                                public final /* synthetic */ float c = 1.0f;

                                @Override // android.view.View.OnTouchListener
                                public final boolean onTouch(View view, MotionEvent motionEvent) {
                                    int action = motionEvent.getAction();
                                    if (action != 0) {
                                        if (action != 1 && action != 3) {
                                            return false;
                                        }
                                        view.setAlpha(this.c);
                                        View view2 = this.b;
                                        if (view2 == null) {
                                            return false;
                                        }
                                        view2.setAlpha(this.c);
                                        return false;
                                    }
                                    view.setAlpha(this.a);
                                    View view3 = this.b;
                                    if (view3 == null) {
                                        return false;
                                    }
                                    view3.setAlpha(this.a);
                                    return false;
                                }
                            });
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(feedAnchorLayout3.f8668m, feedAnchorLayout3);
                            ViewCompat.setAccessibilityDelegate(feedAnchorLayout3.f8668m, new AccessibilityDelegateCompat() { // from class: X.16CT
                                @Override // androidx.core.view.AccessibilityDelegateCompat
                                public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                                    super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                                    accessibilityNodeInfoCompat.setTooltipText(feedAnchorLayout3.getResources().getText(R.string.__res_0x7f11017e));
                                }
                            });
                        }
                    }
                    try {
                        FeedAnchorLayout feedAnchorLayout4 = this.d;
                        if (feedAnchorLayout4.r instanceof BaseFeedsAnchor) {
                            feedAnchorLayout4.r = null;
                        }
                        feedAnchorLayout4.r = feedAnchorLayout4.LJ(abstractC21596919Xg);
                        FeedAnchorLayout feedAnchorLayout5 = this.d;
                        InterfaceC21598119Xs interfaceC21598119Xs = feedAnchorLayout5.r;
                        if ((interfaceC21598119Xs instanceof BaseFeedsAnchor) && (videoItemParams = feedAnchorLayout5.u) != null) {
                            ((BaseFeedsAnchor) interfaceC21598119Xs).setFragment(videoItemParams.feedItemFragment);
                        }
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ba.ui.FeedAnchorLayout$2", "onex", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e4);
                        this.d.r = null;
                    }
                    if (this.d.r == null) {
                        PoiMobServiceImpl.LJJIJIL().LJJIJIIJI(this.a, 1090, aweme2, "FeedTagLayout2.bindView.next");
                    }
                    FeedAnchorLayout feedAnchorLayout6 = this.d;
                    InterfaceC21598119Xs interfaceC21598119Xs2 = feedAnchorLayout6.r;
                    if (interfaceC21598119Xs2 != null) {
                        interfaceC21598119Xs2.LIZ(feedAnchorLayout6.y);
                    }
                    if (this.d.r != null) {
                        DegradeManager degradeManagerLIZLLL = DegradeManager.LIZLLL();
                        String simpleName = this.d.r.getClass().getSimpleName();
                        C13LJ c13lj = degradeManagerLIZLLL.LIZIZ.get(9);
                        if (c13lj != null && c13lj.LJII(simpleName)) {
                            ALog.d("FeedAnchorLayout", "power degrade anchor:".concat(this.d.r.getClass().getSimpleName()));
                            C18C4.LIZ("[" + aweme2.getAid() + "]:anchor is hide by degradation power");
                            this.d.r = null;
                        }
                    }
                    if (!NunkiOptAB.LIZ()) {
                        if (BizDegradeStrategy.LIZ("enable_feed_anchor_degrade") && this.d.r != null && !((Set) AwemeFeedAnchorEnabledExp.LIZJ.getValue()).contains(this.d.r.getClass().getSimpleName())) {
                            this.d.r = null;
                            PoiMobServiceImpl.LJJIJIL().LJJIJIIJI(this.a, 1080, aweme2, "FeedTagLayout2.bindView.next");
                            C18C4.LIZ("[" + aweme2.getAid() + "]:anchor is hide by NunkiOptAB");
                        }
                    } else {
                        AObjectS522S0100000_44 aObjectS522S0100000_44 = new AObjectS522S0100000_44(this, 3);
                        InterfaceC21598119Xs interfaceC21598119Xs3 = this.d.r;
                        String simpleName2 = interfaceC21598119Xs3 == null ? "" : interfaceC21598119Xs3.getClass().getSimpleName();
                        if (((Boolean) NunkiAnchorAB.LIZ.getValue()).booleanValue()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(simpleName2);
                            sb2.append("N");
                            NunkiKt.LIZLLL(StringBuilderCache.release(sb2), aObjectS522S0100000_44, new AObjectS47S0000000_44(8));
                        } else {
                            NunkiKt.LIZLLL(simpleName2, aObjectS522S0100000_44, new AObjectS47S0000000_44(7));
                        }
                    }
                    if ((this.d.r instanceof VideoDiaryAnchor) && (!MainPageExperimentServiceImpl.LJI().LIZLLL())) {
                        C18C4.LIZ("[" + aweme2.getAid() + "]:anchor is hide by video diary");
                        this.d.r = null;
                    }
                    if (abstractC21596919Xg == C19YS.c) {
                        IToolsTemplateService iToolsTemplateService = (IToolsTemplateService) ServiceManagerExt.getOrNull(IToolsTemplateService.class);
                        if (aweme2.getAnchorInfo() == null || iToolsTemplateService == null || !iToolsTemplateService.checkEnableMusicBeatTemplateAnchorShow(aweme2.getAuthorUid()) || !iToolsTemplateService.checkMusicBeatTemplateAnchorFeatureBits(aweme2.getAnchorInfo().getExtra())) {
                            this.d.r = null;
                            ToolsLogUtil.i(C0RK7.LIZIZ, "MusicBeatTemplateAnchor hide");
                            C18C4.LIZ("[" + aweme2.getAid() + "]:anchor is hide by music beat");
                        }
                    }
                    FeedAnchorLayout feedAnchorLayout7 = this.d;
                    Aweme aweme3 = this.b;
                    feedAnchorLayout7.getClass();
                    QUIModuleBusinessScene mUiModuleBusinessScene = feedAnchorLayout7.y;
                    Intrinsics.checkNotNullParameter(aweme3, "aweme");
                    Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
                    if (mUiModuleBusinessScene == QUIModuleBusinessScene.FEED_PLAYER_CTRL && (anchorInfo = aweme3.getAnchorInfo()) != null && (type = anchorInfo.getType()) != null) {
                        List<Integer> listLJI = FeedVideoPlayerCtrlModeConfig.LIZ().LJI();
                        if (listLJI == null) {
                            listLJI = FeedVideoPlayerCtrlModeConfig.LIZIZ;
                        }
                        if (!listLJI.contains(type)) {
                            C18C4.LIZ("[" + aweme2.getAid() + "]:anchor is hide by feed player control");
                            this.d.r = null;
                        }
                    }
                    FeedAnchorLayout feedAnchorLayout8 = this.d;
                    Activity activity4 = feedAnchorLayout8.f;
                    if (activity4 != null && feedAnchorLayout8.d != null && (intent = activity4.getIntent()) != null && (extras = intent.getExtras()) != null && (awemeAigcStruct = feedAnchorLayout8.d.aigcInfo) != null && "h5_aigc_activity".equals(extras.getString("enter_from", "")) && awemeAigcStruct.isStickerAigc == 1) {
                        C18C4.LIZ("[" + aweme2.getAid() + "]:anchor is hide by AIGC activity");
                        this.d.r = null;
                    }
                    if (PlayletServiceProvider.INSTANCE.getPlayletHelper().LJIJJLI(this.d.e) && !(this.d.r instanceof FeedPaidLiveAnchor)) {
                        C18C4.LIZ("[" + aweme2.getAid() + "]:anchor is hide by playlet page");
                        this.d.r = null;
                    }
                    FeedAnchorLayout feedAnchorLayout9 = this.d;
                    if (feedAnchorLayout9.r == null) {
                        C21598619Xx c21598619Xx2 = C21598619Xx.c;
                        C1318760kJT c1318760kJT = feedAnchorLayout9.f8669t;
                        if (c1318760kJT != null) {
                            c1318760kJT.bl1(0, "show_poi_distance");
                        }
                        FeedAnchorLayout feedAnchorLayout10 = this.d;
                        if (feedAnchorLayout10.getVisibility() != 8) {
                            feedAnchorLayout10.setVisibility(8);
                        }
                        feedAnchorLayout10.setPoiTagVisible(false);
                        aweme2.setAnchorType(0);
                        this.d.LJIIL(c21598619Xx2);
                        C18C4.LIZ("[" + aweme2.getAid() + "]:anchor is hide by no feedsAnchor");
                        return;
                    }
                    Aweme aweme4 = feedAnchorLayout9.d;
                    C946670adK.LIZ(feedAnchorLayout9.u, aweme4 != null ? aweme4.getAid() : "", C792430Uw2.LIZIZ);
                    C1318760kJT c1318760kJT2 = this.d.f8669t;
                    if (c1318760kJT2 != null) {
                        c1318760kJT2.bl1(Integer.valueOf(abstractC21596919Xg.a), "show_poi_distance");
                    }
                    this.d.LJIIL(abstractC21596919Xg);
                    FeedAnchorLayout feedAnchorLayout11 = this.d;
                    LinearLayout linearLayout3 = feedAnchorLayout11.f8668m;
                    if (linearLayout3 != null) {
                        feedAnchorLayout11.r.LJIIL();
                        linearLayout3.setBackgroundResource(R.drawable.__res_0x7f0812dc);
                    }
                    this.d.setVisibility(0);
                    this.d.setPoiTagVisible(true);
                    InterfaceC21598119Xs interfaceC21598119Xs4 = this.d.r;
                    if (interfaceC21598119Xs4 instanceof C16CL) {
                        ((C16CL) interfaceC21598119Xs4).LJIIIZ(new AnonymousClass1681() { // from class: X.16EY
                            @Override // X.AnonymousClass1681
                            public void onEvent(int i2, Aweme aweme5) {
                                InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.LIZ.d.s;
                                if (interfaceC2238708j8 != null) {
                                    interfaceC2238708j8.onInternalEvent(new C21629419e5(i2, aweme5));
                                }
                            }
                        });
                        FeedAnchorLayout feedAnchorLayout12 = this.d;
                        ((C16CL) feedAnchorLayout12.r).LJIILL(feedAnchorLayout12.v);
                        FeedAnchorLayout feedAnchorLayout13 = this.d;
                        if (feedAnchorLayout13.w != null) {
                            ((C16CL) feedAnchorLayout13.r).LJIIJ(new InterfaceC1914010znY() { // from class: X.16EZ
                                @Override // X.InterfaceC1914010znY
                                public final void onShowHeightChange(float f, float f2) {
                                    OnShowHeightChangeListener onShowHeightChangeListener = this.LIZ.d.w;
                                    if (onShowHeightChangeListener != null) {
                                        onShowHeightChangeListener.onShowHeightChange(f, f2);
                                    }
                                }
                            });
                        }
                    }
                    if (C1027220cjF.LIZIZ().isShopFeedsAnchor(this.d.r)) {
                        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
                        FeedAnchorLayout feedAnchorLayout14 = this.d;
                        iCommerceServiceLIZIZ.shopFeedsAnchorSetMOnInternalEventListener(feedAnchorLayout14.r, feedAnchorLayout14.s);
                    }
                    C16B6 anchorMobParams = this.d.getAnchorMobParams();
                    FeedAnchorLayout feedAnchorLayout15 = this.d;
                    InterfaceC21598119Xs interfaceC21598119Xs5 = feedAnchorLayout15.r;
                    if (interfaceC21598119Xs5 != null) {
                        if (feedAnchorLayout15.y == QUIModuleBusinessScene.COMMENT) {
                            final Aweme aweme5 = this.b;
                            interfaceC21598119Xs5.setAnchorIconInjector(new InterfaceC1030230co6() { // from class: X.0dpx
                                @Override // X.InterfaceC1030230co6
                                public final UrlModel LIZ(UrlModel urlModel) {
                                    Aweme aweme6 = aweme5;
                                    CommentService.LIZ.getClass();
                                    return CommentServiceImpl.LLLL().LLLILZ(urlModel, aweme6);
                                }
                            });
                        }
                        if ("graphic_minidetail".equals(this.d.v)) {
                            InterfaceC21598119Xs interfaceC21598119Xs6 = this.d.r;
                            final Aweme aweme6 = this.b;
                            interfaceC21598119Xs6.setAnchorIconInjector(new InterfaceC1030230co6() { // from class: X.16JM
                                @Override // X.InterfaceC1030230co6
                                public final UrlModel LIZ(UrlModel urlModel) {
                                    Integer numValueOf;
                                    C21596719Xe c21596719Xe = this.LIZ;
                                    Aweme aweme7 = aweme6;
                                    AbstractC21596919Xg abstractC21596919Xg3 = c21596719Xe.d.k;
                                    if (abstractC21596919Xg3 != null) {
                                        numValueOf = Integer.valueOf(abstractC21596919Xg3.a);
                                    } else {
                                        numValueOf = null;
                                    }
                                    return PhotosService.LIZIZ.LJJLIIIJL(numValueOf, urlModel, aweme7);
                                }
                            });
                        }
                        C1318760kJT c1318760kJT3 = this.d.f8669t;
                        if (c1318760kJT3 != null && ((Boolean) c1318760kJT3.get("dpp_show", Boolean.FALSE)).booleanValue()) {
                            this.d.r.setAnchorIconInjector(new InterfaceC1030230co6() { // from class: X.19Xi
                                @Override // X.InterfaceC1030230co6
                                public final UrlModel LIZ(UrlModel urlModel) {
                                    Integer numValueOf;
                                    String str;
                                    List<String> urlList;
                                    AbstractC21596919Xg abstractC21596919Xg3 = this.LIZ.d.k;
                                    if (abstractC21596919Xg3 != null) {
                                        numValueOf = Integer.valueOf(abstractC21596919Xg3.a);
                                    } else {
                                        numValueOf = null;
                                    }
                                    boolean zIsNightMode = TiktokSkinHelper.isNightMode();
                                    if (numValueOf != null && numValueOf.intValue() == 13031) {
                                        if (!zIsNightMode) {
                                            str = "https://p3.douyinpic.com/aweme-server-static-resource/shop_store_light_v1.png~tplv-obj.image";
                                        } else {
                                            str = "https://p3.douyinpic.com/aweme-server-static-resource/shop_store_dark_v1.png~tplv-obj.image";
                                        }
                                    } else if (numValueOf != null && numValueOf.intValue() == 15) {
                                        if (!zIsNightMode) {
                                            str = "https://p3.douyinpic.com/aweme-server-static-resource/shop_cart_light_v1.png~tplv-obj.image";
                                        } else {
                                            str = "https://p3.douyinpic.com/aweme-server-static-resource/shop_cart_dark_v1.png~tplv-obj.image";
                                        }
                                    } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                        if (!zIsNightMode) {
                                            str = "https://p3.douyinpic.com/aweme-server-static-resource/poi_under_name_light_v1.png~tplv-obj.image";
                                        } else {
                                            str = "https://p3.douyinpic.com/aweme-server-static-resource/poi_under_name_dark_v1.png~tplv-obj.image";
                                        }
                                    } else {
                                        if (numValueOf != null && numValueOf.intValue() == 6) {
                                            if (!zIsNightMode) {
                                                str = "https://p3.douyinpic.com/aweme-server-static-resource/sticker_light_v1.png~tplv-obj.image";
                                            } else {
                                                str = "https://p3.douyinpic.com/aweme-server-static-resource/sticker_dark_v1.png~tplv-obj.image";
                                            }
                                        }
                                        return urlModel;
                                    }
                                    if (urlModel == null || (urlModel = urlModel.copy()) == null || (urlList = urlModel.getUrlList()) == null || urlList.isEmpty()) {
                                        return null;
                                    }
                                    urlList.add(0, str);
                                    return urlModel;
                                }
                            });
                            C19WK c19wk = C19WK.c;
                            FeedAnchorLayout feedAnchorLayout16 = this.d;
                            if (c19wk == feedAnchorLayout16.k && (feedAnchorLayout16.r instanceof PoiFeedAnchor)) {
                                feedAnchorLayout16.g = C16ZJ.LIZ(feedAnchorLayout16.g);
                            }
                        }
                        this.d.r.LJIILJJIL(anchorMobParams);
                        FeedAnchorLayout feedAnchorLayout17 = this.d;
                        feedAnchorLayout17.r.LIZ(feedAnchorLayout17.y);
                        FeedAnchorLayout feedAnchorLayout18 = this.d;
                        feedAnchorLayout18.r.LJIILLIIL(feedAnchorLayout18.g, feedAnchorLayout18.d);
                    }
                    C19283410Pl c19283410Pl = C19283410Pl.LIZ;
                    JSONObject jSONObject = this.d.g;
                    c19283410Pl.getClass();
                    if (C19283410Pl.LIZJ(jSONObject)) {
                        if (this.d.r instanceof OtherAnchor) {
                            C1340550ksc c1340550ksc = C1340550ksc.LIZ;
                            Aweme aweme7 = this.b;
                            c1340550ksc.getClass();
                            String strLJFF = C1340550ksc.LJFF(aweme7);
                            if (this.c != null && strLJFF != null) {
                                IAnchorLightWebPageViewService iAnchorLightWebPageViewServiceLIZ = AnchorLightWebPageViewServiceImpl.LIZ();
                                Activity activity5 = this.c;
                                iAnchorLightWebPageViewServiceLIZ.LJFF(activity5, new C1556240qUV(strLJFF, (ComponentActivity) activity5, this.b));
                            }
                        }
                        this.d.LJIIIZ();
                    }
                    if ("graphic_detail".equals(this.d.v) && (linearLayout = (feedAnchorLayout = this.d).f8668m) != null && linearLayout.getParent() != null && feedAnchorLayout.f8668m.getParent().getParent() != null) {
                        View view = (View) feedAnchorLayout.f8668m.getParent().getParent();
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        marginLayoutParams.width = -1;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                        feedAnchorLayout.n = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedAnchorLayout, R.id.pzr);
                        feedAnchorLayout.o = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedAnchorLayout, R.id._3p9_res_0x7f0ac0eb);
                        feedAnchorLayout.p = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedAnchorLayout, R.id.f_9_res_0x7f0a2ce0);
                        feedAnchorLayout.q = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedAnchorLayout, R.id.j4j);
                        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedAnchorLayout, R.id.f_b_res_0x7f0a2ce6);
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(feedAnchorLayout, R.id.t_m_res_0x7f0a8525);
                        if (feedAnchorLayout.f8668m != null && imageView != null && textView != null && (dmtTextView = feedAnchorLayout.n) != null) {
                            dmtTextView.setGravity(19);
                            feedAnchorLayout.f8668m.setBackgroundResource(R.drawable.__res_0x7f081e6e);
                            if (TiktokSkinHelper.isNightMode()) {
                                imageView.setImageResource(R.color.__res_0x7f0600f2);
                                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(feedAnchorLayout.c, R.color.TextPrimary));
                                feedAnchorLayout.n.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(feedAnchorLayout.c, R.color.TextPrimary));
                            } else {
                                imageView.setImageResource(R.color.__res_0x7f060192);
                                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(feedAnchorLayout.c, R.color.TextReverse2));
                                feedAnchorLayout.n.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(feedAnchorLayout.c, R.color.TextReverse2));
                            }
                            DmtTextView dmtTextView2 = feedAnchorLayout.o;
                            if (dmtTextView2 != null && feedAnchorLayout.p != null && feedAnchorLayout.q != null && (feedAnchorLayout.r instanceof C16CL)) {
                                dmtTextView2.setVisibility(8);
                                feedAnchorLayout.p.setVisibility(8);
                                feedAnchorLayout.q.setVisibility(8);
                            }
                        }
                    }
                    this.d.getClass();
                    IShoppingAnchorService iShoppingAnchorServiceLJIIL = ShoppingAnchorServiceDowngradeImpl.LJIIL();
                    if (iShoppingAnchorServiceLJIIL != null) {
                        iShoppingAnchorServiceLJIIL.LJI();
                    }
                    Boolean bool = false;
                    Boolean boolValueOf = Boolean.valueOf(this.d.d.getAnchorType() == 13046);
                    if ((!C1027220cjF.LIZIZ().isShopFeedsAnchor(this.d.r) || (this.d.d.getAnchorStyleType() != 9 && this.d.d.getAnchorStyleType() != 10 && this.d.d.getAnchorStyleType() != 11 && this.d.d.getAnchorStyleType() != 12 && this.d.d.getAnchorStyleType() != 13)) && !bool.booleanValue() && this.d.d.getAnchorType() != 40 && ((AnonymousClass0129.LIZ != 4 || !boolValueOf.booleanValue()) && !C1027220cjF.LIZIZ().isECInstantAnchor(this.d.r) && !C1027220cjF.LIZIZ().isECFoodTakeoutAnchor(this.d.r) && (!C1027220cjF.LIZIZ().isShopFeedsAnchor(this.d.r) || !C1027220cjF.LIZ().LJFF()))) {
                        Boolean boolLJIIIIZZ = this.d.LJIIIIZZ(abstractC21596919Xg.a, this.b);
                        if (ToolsDetailServiceImpl.LJJIJIIJI().LJIIJ(this.d.r)) {
                            ToolsDetailServiceImpl.LJJIJIIJI().LJIL(this.d.r, boolLJIIIIZZ.booleanValue() ? 1 : 0);
                        }
                    }
                    this.d.LJFF();
                    this.d.LJI();
                    if ("graphic_minidetail".equals(this.d.v)) {
                        this.d.LJIIJ();
                    }
                    C1318760kJT c1318760kJT4 = this.d.f8669t;
                    if (c1318760kJT4 != null && ((Boolean) c1318760kJT4.get("dpp_show", Boolean.FALSE)).booleanValue()) {
                        FeedAnchorLayout feedAnchorLayout19 = this.d;
                        AnchorStyleBusinessSenseAdaptation.LIZLLL(feedAnchorLayout19, feedAnchorLayout19.k, this.b);
                    }
                    this.d.LJII();
                    FeedAnchorLayout feedAnchorLayout20 = this.d;
                    QUIModuleBusinessScene qUIModuleBusinessScene = feedAnchorLayout20.y;
                    if (qUIModuleBusinessScene == QUIModuleBusinessScene.COMMENT || qUIModuleBusinessScene == QUIModuleBusinessScene.FEED_LAYER_MASK || qUIModuleBusinessScene == QUIModuleBusinessScene.RELATED_VIDEO) {
                        feedAnchorLayout20.LJIILIIL();
                    }
                    RenamedLruCache<String, Long> renamedLruCache2 = C2131108Gk.LIZ;
                    C2131108Gk.LIZIZ(this.b.getAid(), FeedAnchorState.ONNEXTEND, abstractC21596919Xg.a);
                    return;
                }
                CrashlyticsWrapper.log("FeedAnchorLayout", "anchorType is null");
                if (this.d.getVisibility() != 8) {
                    this.d.setVisibility(8);
                }
                this.d.setPoiTagVisible(false);
                this.d.r = null;
                PoiMobServiceImpl.LJJIJIL().LJJIJIIJI(this.a, 1070, aweme2, "FeedTagLayout2.bindView.onNext");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[");
                sb3.append(aweme2.getAid());
                sb3.append("]:anchor is null");
                C18C4.LIZ(StringBuilderCache.release(sb3));
                return;
            }
            EnsureManager.ensureNotReachHere("binded aweme changed");
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("binded aweme changed, now:");
            sb4.append(aid);
            sb4.append(", last:");
            sb4.append(aweme2.getAid());
            ALog.d("FeedAnchorLayout", StringBuilderCache.release(sb4));
            PoiMobServiceImpl.LJJIJIL().LJJIJIIJI(this.a, 1060, aweme2, "FeedTagLayout2.bindView.onNext");
        }
    }

    public C21596719Xe(FeedAnchorLayout feedAnchorLayout, String str, Aweme aweme, Activity activity) {
        this.d = feedAnchorLayout;
        this.a = str;
        this.b = aweme;
        this.c = activity;
    }
}
