package Y;

import X.C0XNL;
import X.C0YJ4;
import X.C0YNF;
import X.C1176270gbe;
import X.C1178580gfN;
import X.C1178790gfi;
import X.C1184410gom;
import X.C1550910qLu;
import X.C1554270qRK;
import X.C1554520qRj;
import X.C193I;
import X.C19818112Zc;
import X.C1B0H;
import X.C21400218iD;
import X.C21403418ij;
import X.C21403518ik;
import X.C2249061Cth;
import X.C861140XjZ;
import X.C861410Xk0;
import X.C875460YFx;
import X.C877210YMq;
import X.C877530YNw;
import X.C878480YRn;
import X.C879230YUk;
import X.C879260YUn;
import X.InterfaceC877540YNx;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.ad.feed.aigc.AdFeedAigcComponent;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.module.desc.DescPresenter;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.AdHintData;
import com.ss.android.ugc.aweme.commercialize.search.ISearchAdGraphicsCommodityDelegate;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchProductOnlyViewHolder;
import com.ss.android.ugc.aweme.discover.mob.helpers.MusicAladdinMobHelper;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp_api.model.Scene;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.mob.EnterMusicDetailMobEvent;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class ACListenerS22S0300000_21 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS22S0300000_21 aCListenerS22S0300000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS22S0300000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0300000_21.class.getName());
            LIZ$0(aCListenerS22S0300000_21, view);
        }
    }

    public static final void onClick$1(ACListenerS22S0300000_21 aCListenerS22S0300000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS22S0300000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0300000_21.class.getName());
            LIZ$1(aCListenerS22S0300000_21, view);
        }
    }

    public static final void onClick$2(ACListenerS22S0300000_21 aCListenerS22S0300000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS22S0300000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0300000_21.class.getName());
            LIZ$2(aCListenerS22S0300000_21, view);
        }
    }

    public static final void onClick$3(ACListenerS22S0300000_21 aCListenerS22S0300000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS22S0300000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0300000_21.class.getName());
            LIZ$3(aCListenerS22S0300000_21, view);
        }
    }

    public static final void onClick$4(ACListenerS22S0300000_21 aCListenerS22S0300000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS22S0300000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0300000_21.class.getName());
            LIZ$4(aCListenerS22S0300000_21, view);
        }
    }

    public static final void onClick$5(ACListenerS22S0300000_21 aCListenerS22S0300000_21, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS22S0300000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0300000_21.class.getName());
            LIZ$5(aCListenerS22S0300000_21, view);
        }
    }

    public static final void onClick$6(ACListenerS22S0300000_21 aCListenerS22S0300000_21, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS22S0300000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0300000_21.class.getName());
            LIZ$6(aCListenerS22S0300000_21, view);
        }
    }

    public static final void onClick$7(ACListenerS22S0300000_21 aCListenerS22S0300000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS22S0300000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0300000_21.class.getName());
            LIZ$7(aCListenerS22S0300000_21, view);
        }
    }

    public static final void onClick$8(ACListenerS22S0300000_21 aCListenerS22S0300000_21, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS22S0300000_21, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS22S0300000_21.class.getName());
            LIZ$8(aCListenerS22S0300000_21, view);
        }
    }

    public static void LIZ$2(ACListenerS22S0300000_21 aCListenerS22S0300000_21, View view) {
        String simpleName;
        aCListenerS22S0300000_21.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            ((DescPresenter) aCListenerS22S0300000_21.l0).onDescClickEvent(((MaxLinesEllipsizeEndTextView) aCListenerS22S0300000_21.l1).getMisLongDesc());
            boolean z = C861410Xk0.LIZ;
            if (C861410Xk0.LIZ((Aweme) aCListenerS22S0300000_21.l2)) {
                C861140XjZ c861140XjZ = (C861140XjZ) ((DescPresenter) aCListenerS22S0300000_21.l0).getQContext().vmOfManager(C861140XjZ.class);
                if (c861140XjZ != null) {
                    c861140XjZ.al1("click_text", ((DescPresenter) aCListenerS22S0300000_21.l0).h);
                }
            } else {
                DescPresenter descPresenter = (DescPresenter) aCListenerS22S0300000_21.l0;
                MaxLinesEllipsizeEndTextView textView = (MaxLinesEllipsizeEndTextView) aCListenerS22S0300000_21.l1;
                descPresenter.getClass();
                Intrinsics.checkNotNullParameter(textView, "textView");
                descPresenter.d0("click_text", textView.getMisLongDesc());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0300000_21.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.des2.DescPresenter$setDescClickEvent$5", "com_ss_android_ugc_aweme_base_module_desc_DescPresenter$setDescClickEvent$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS22S0300000_21 aCListenerS22S0300000_21, View view) {
        boolean z;
        String hintPageUrl;
        Long creativeId;
        int rit;
        long jLongValue;
        String strOptString;
        JSONObject logExtraJSONObject;
        Long adId;
        String hintPageUrl2 = ((AdHintData) aCListenerS22S0300000_21.l0).getHintPageUrl();
        boolean z2 = true;
        if (hintPageUrl2 != null && hintPageUrl2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        AwemeRawAd awemeRawAdLIZIZ = null;
        if (!z) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ((Aweme) aCListenerS22S0300000_21.l1);
            if (awemeRawAdLIZIZ2 != null) {
                creativeId = awemeRawAdLIZIZ2.getCreativeId();
            } else {
                creativeId = null;
            }
            linkedHashMap.put("creative_id", String.valueOf(creativeId));
            if (awemeRawAdLIZIZ2 != null) {
                rit = awemeRawAdLIZIZ2.getRit();
            } else {
                rit = -1;
            }
            linkedHashMap.put("rit", String.valueOf(rit));
            if (awemeRawAdLIZIZ2 != null && (adId = awemeRawAdLIZIZ2.getAdId()) != null) {
                jLongValue = adId.longValue();
            } else {
                jLongValue = -1;
            }
            linkedHashMap.put("ad_id", String.valueOf(jLongValue));
            if (awemeRawAdLIZIZ2 == null || (logExtraJSONObject = awemeRawAdLIZIZ2.getLogExtraJSONObject()) == null || (strOptString = logExtraJSONObject.optString("req_id")) == null) {
                strOptString = "";
            }
            linkedHashMap.put("req_id", strOptString);
            hintPageUrl = CommonAdUtilsKt.LIZ(((AdHintData) aCListenerS22S0300000_21.l0).getHintPageUrl(), linkedHashMap);
        } else {
            hintPageUrl = ((AdHintData) aCListenerS22S0300000_21.l0).getHintPageUrl();
        }
        C1554270qRK c1554270qRK = new C1554270qRK();
        c1554270qRK.LJIJ(hintPageUrl);
        C1554520qRj c1554520qRj = c1554270qRK.LIZ;
        IAdRouterTaskFactoryService iAdRouterTaskFactoryServiceLJIILIIL = AdRouterTaskFactoryServiceImpl.LJIILIIL();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        iAdRouterTaskFactoryServiceLJIILIIL.LIZIZ(c1554520qRj, context).execute();
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Aweme aweme = ((AdFeedAigcComponent) aCListenerS22S0300000_21.l2).a.getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        }
        C19818112Zc c19818112ZcOnAdEventWithRefer = iAdLogServiceLJI.onAdEventWithRefer("draw_ad", "otherclick", awemeRawAdLIZIZ, "compliance");
        c19818112ZcOnAdEventWithRefer.LIZLLL("compliance", "refer");
        c19818112ZcOnAdEventWithRefer.LIZJ(((AdHintData) aCListenerS22S0300000_21.l0).getHintText(), "ad_warning_text");
        String hintIconUrl = ((AdHintData) aCListenerS22S0300000_21.l0).getHintIconUrl();
        if (hintIconUrl != null && hintIconUrl.length() != 0) {
            z2 = false;
        }
        if (!z2) {
            c19818112ZcOnAdEventWithRefer.LIZJ("4", "data_type");
        } else {
            c19818112ZcOnAdEventWithRefer.LIZJ("2", "data_type");
        }
        c19818112ZcOnAdEventWithRefer.LJIIIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS22S0300000_21.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.aig.AdFeedAigcComponent$bindFeeDeductionLayout$5", "com_ss_android_ugc_aweme_ad_feed_aigc_AdFeedAigcComponent$bindFeeDeductionLayout$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS22S0300000_21 r5, android.view.View r6) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS22S0300000_21.LIZ$1(Y.ACListenerS22S0300000_21, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$3(ACListenerS22S0300000_21 aCListenerS22S0300000_21, View view) {
        String uid;
        T tReplace$default;
        Uri.Builder builderLJ;
        Uri uriBuild;
        long jLongValue;
        String logExtra;
        Long creativeId;
        aCListenerS22S0300000_21.getClass();
        Aweme aweme = ((C877530YNw) aCListenerS22S0300000_21.l0).LIZLLL;
        String simpleName = null;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        if (C193I.LJFF(aweme)) {
            InterfaceC877540YNx interfaceC877540YNx = ((C877530YNw) aCListenerS22S0300000_21.l0).LIZJ;
            if (interfaceC877540YNx != null) {
                interfaceC877540YNx.LIZ("search_feedback_click");
            }
            if (StringExtKt.isNotNullOrEmpty((String) ((Ref.ObjectRef) aCListenerS22S0300000_21.l1).element)) {
                String str = (String) ((Ref.ObjectRef) aCListenerS22S0300000_21.l1).element;
                if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "aweme://lynxview_popup", false, 2, null)) {
                    SmartRouter.buildRoute(((C877530YNw) aCListenerS22S0300000_21.l0).LIZ, Uri.parse((String) ((Ref.ObjectRef) aCListenerS22S0300000_21.l1).element).buildUpon().build().toString()).open();
                } else {
                    Ref.ObjectRef objectRef = (Ref.ObjectRef) aCListenerS22S0300000_21.l1;
                    String str2 = (String) objectRef.element;
                    if (str2 != null) {
                        tReplace$default = StringsKt__StringsJVMKt.replace$default(str2, "aweme://webview/?url=", "", false, 4, (Object) null);
                    } else {
                        tReplace$default = 0;
                    }
                    objectRef.element = tReplace$default;
                    String str3 = (String) ((Ref.ObjectRef) aCListenerS22S0300000_21.l1).element;
                    if (str3 != null) {
                        Aweme aweme2 = ((C877530YNw) aCListenerS22S0300000_21.l0).LIZLLL;
                        if (aweme2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                            aweme2 = null;
                        }
                        builderLJ = C879230YUk.LJ(aweme2, str3);
                    } else {
                        builderLJ = null;
                    }
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((C877530YNw) aCListenerS22S0300000_21.l0).LIZ, "//webview");
                    if (builderLJ != null) {
                        uriBuild = builderLJ.build();
                    } else {
                        uriBuild = null;
                    }
                    smartRouteBuildRoute.withParam(uriBuild);
                    Aweme aweme3 = ((C877530YNw) aCListenerS22S0300000_21.l0).LIZLLL;
                    if (aweme3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                        aweme3 = null;
                    }
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3);
                    if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
                        jLongValue = creativeId.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    smartRouteBuildRoute.withParam("ad_id", jLongValue);
                    Aweme aweme4 = ((C877530YNw) aCListenerS22S0300000_21.l0).LIZLLL;
                    if (aweme4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                        aweme4 = null;
                    }
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme4);
                    if (awemeRawAdLIZIZ2 == null || (logExtra = awemeRawAdLIZIZ2.getLogExtra()) == null) {
                        logExtra = "";
                    }
                    smartRouteBuildRoute.withParam("bundle_download_app_log_extra", logExtra);
                    smartRouteBuildRoute.open();
                }
            }
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("result_ad", AwemeRawAdExtensions.LIZIZ((Aweme) aCListenerS22S0300000_21.l2), "search_feedback_click", null);
            User author = ((Aweme) aCListenerS22S0300000_21.l2).getAuthor();
            if (author != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            c19818112ZcLJ.LIZJ(uid, "author_id");
            c19818112ZcLJ.LJIIIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0300000_21.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.v.SearchAdFeedbackManager$bindAdFeedback$1", "com_ss_android_ugc_aweme_commercialize_search_view_SearchAdFeedbackManager$bindAdFeedback$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS22S0300000_21 aCListenerS22S0300000_21, View view) {
        String creativeIdStr;
        final C879260YUn c879260YUn = (C879260YUn) aCListenerS22S0300000_21.l0;
        Aweme aweme = (Aweme) aCListenerS22S0300000_21.l1;
        View view2 = (View) aCListenerS22S0300000_21.l2;
        String simpleName = null;
        if (!c879260YUn.LIZ()) {
            if (C879230YUk.LJFF(aweme)) {
                IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
                Aweme aweme2 = c879260YUn.y;
                if (aweme2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                    aweme2 = null;
                }
                C19818112Zc c19818112ZcLJ = iAdLogServiceLIZIZ.LJ("result_ad", AwemeRawAdExtensions.LIZIZ(aweme2), "follow", null);
                c19818112ZcLJ.LIZLLL("bg_button", "refer");
                c19818112ZcLJ.LJIIIZ();
                IAdLogService iAdLogServiceLIZIZ2 = C21400218iD.LIZIZ();
                Aweme aweme3 = c879260YUn.y;
                if (aweme3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                    aweme3 = null;
                }
                C19818112Zc c19818112ZcLJ2 = iAdLogServiceLIZIZ2.LJ("result_ad", AwemeRawAdExtensions.LIZIZ(aweme3), "click", null);
                c19818112ZcLJ2.LIZLLL("bg_button", "refer");
                Aweme aweme4 = c879260YUn.y;
                if (aweme4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                    aweme4 = null;
                }
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4);
                if (awemeRawAdLIZIZ == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
                    creativeIdStr = "";
                }
                c19818112ZcLJ2.LIZ(C21403418ij.LIZ(creativeIdStr));
                c19818112ZcLJ2.LJIIIZ();
                Aweme aweme5 = c879260YUn.y;
                if (aweme5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                    aweme5 = null;
                }
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme5);
                if (awemeRawAdLIZIZ2 != null) {
                    C875460YFx.LIZ(awemeRawAdLIZIZ2);
                }
                if (!AccountProxyService.userService().isLogin()) {
                    Context context = c879260YUn.a;
                    if ((context instanceof Activity) && context != null) {
                        AccountProxyService.showLogin(context, "general_search", "", null, new AccountProxyService.OnLoginCallback() { // from class: X.0YUl
                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultOK() {
                                c879260YUn.LIZIZ();
                            }
                        });
                    }
                } else {
                    c879260YUn.LIZIZ();
                }
                c879260YUn.LIZJ(true, true);
            } else if (c879260YUn.LJ()) {
                if (!AccountProxyService.userService().isLogin()) {
                    ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
                    IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
                    Context context2 = view2.getContext();
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                    loginParamBuilder.setActivity((Activity) context2);
                    loginParamBuilder.setEnterFrom("general_search");
                    loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.0YUm
                        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                        public final void onResult(int i, int i2, Object obj) {
                            if (i == 1 && i2 == 1) {
                                c879260YUn.LJIIIIZZ();
                            }
                        }
                    });
                    iLoginServiceLoginService.showLoginAndRegisterView(loginParamBuilder.build());
                } else {
                    c879260YUn.LJIIIIZZ();
                }
            } else {
                Aweme aweme6 = c879260YUn.y;
                if (aweme6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                    aweme6 = null;
                }
                if (AwemeRawAdExtensions.LJII(aweme6)) {
                    Aweme aweme7 = c879260YUn.y;
                    if (aweme7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                        aweme7 = null;
                    }
                    if (c879260YUn.a != null) {
                        ((AdRouterTaskFactoryServiceImpl) C21400218iD.LIZLLL()).LJIILL(c879260YUn.a, C1550910qLu.LIZ(aweme7, null), AFLambdaS319S0000000_21.get$arr$(47), new ALambdaS852S0100000_21(aweme7, 158)).execute();
                    }
                    c879260YUn.LIZJ(true, true);
                } else {
                    Aweme aweme8 = c879260YUn.y;
                    if (aweme8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                        aweme8 = null;
                    }
                    c879260YUn.LJII(AwemeRawAdExtensions.LIZIZ(aweme8), "bg_more_button", "click_ad_bg_more_button", false);
                    C21403518ik c21403518ik = C21403518ik.LIZ;
                    Aweme aweme9 = c879260YUn.y;
                    if (aweme9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                        aweme9 = null;
                    }
                    AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme9);
                    c21403518ik.getClass();
                    if (C21403518ik.LIZLLL(awemeRawAdLIZIZ3)) {
                        c879260YUn.LIZJ(true, false);
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0300000_21.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.v.SearchAdMaskManager$initOnClickListener$7", "com_ss_android_ugc_aweme_commercialize_search_view_SearchAdMaskManager$initOnClickListener$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS22S0300000_21 aCListenerS22S0300000_21, View view) {
        String searchFrom;
        String simpleName;
        aCListenerS22S0300000_21.getClass();
        C2249061Cth.LIZLLL();
        C2249061Cth c2249061Cth = C2249061Cth.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://music/detail/");
        sb.append(((Music) aCListenerS22S0300000_21.l0).getMid());
        C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
        SearchResultParam searchResultParam = (SearchResultParam) ((C878480YRn) aCListenerS22S0300000_21.l1).c.getValue();
        if (searchResultParam == null || (searchFrom = searchResultParam.getSearchFrom()) == null) {
            searchFrom = "";
        }
        c1b0h.LIZIZ("extra_music_from", searchFrom);
        c1b0h.LIZIZ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aCListenerS22S0300000_21.l2));
        c2249061Cth.LJIIIZ(c1b0h.LIZJ());
        MusicAladdinMobHelper musicAladdinMobHelperH2 = ((C878480YRn) aCListenerS22S0300000_21.l1).h2();
        Music music = (Music) aCListenerS22S0300000_21.l0;
        View itemView = ((C878480YRn) aCListenerS22S0300000_21.l1).itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        musicAladdinMobHelperH2.Yk1(music, C1184410gom.LIZ(itemView), "click_info");
        MusicAladdinMobHelper musicAladdinMobHelperH22 = ((C878480YRn) aCListenerS22S0300000_21.l1).h2();
        Music music2 = (Music) aCListenerS22S0300000_21.l0;
        View itemView2 = ((C878480YRn) aCListenerS22S0300000_21.l1).itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        ItemMobParam itemMobParam = C1184410gom.LIZ(itemView2);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aCListenerS22S0300000_21.l2);
        musicAladdinMobHelperH22.getClass();
        Intrinsics.checkNotNullParameter(music2, "music");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        EnterMusicDetailMobEvent enterMusicDetailMobEvent = new EnterMusicDetailMobEvent(itemMobParam);
        enterMusicDetailMobEvent.LJJIJIIJI(itemMobParam.LJII);
        enterMusicDetailMobEvent.LJJLIIIJL(itemMobParam.LJIILLIIL);
        enterMusicDetailMobEvent.LJJIL(music2.getMid());
        enterMusicDetailMobEvent.LJLI(musicAladdinMobHelperH22.a);
        enterMusicDetailMobEvent.LJZ("music_top_list");
        enterMusicDetailMobEvent.LJLLILLLL(music2.getMid());
        enterMusicDetailMobEvent.LJJJLZIJ("click_search_result");
        enterMusicDetailMobEvent.LJJZZIII(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        enterMusicDetailMobEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS22S0300000_21.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.SearchMusicListViewHolder$bind$2", "com_ss_android_ugc_aweme_discover_mixfeed_viewholder_SearchMusicListViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS22S0300000_21 aCListenerS22S0300000_21, View view) throws JSONException {
        JSONObject jSONObject;
        String imprId;
        ISearchAdGraphicsCommodityDelegate iSearchAdGraphicsCommodityDelegate;
        String strO2 = BaseSearchProductOnlyViewHolder.O2((BaseSearchProductOnlyViewHolder) aCListenerS22S0300000_21.l0);
        String simpleName = null;
        ((BaseSearchProductOnlyViewHolder) aCListenerS22S0300000_21.l0).mobClick("click_info", null, ((BaseSearchProductOnlyViewHolder) aCListenerS22S0300000_21.l0).N2());
        if (C0YJ4.LIZJ((SearchAggregateCommodity) aCListenerS22S0300000_21.l1) && (iSearchAdGraphicsCommodityDelegate = ((BaseSearchProductOnlyViewHolder) aCListenerS22S0300000_21.l0).F) != null) {
            ((SearchAggregateCommodity) aCListenerS22S0300000_21.l1).getAwemeRawAd();
            iSearchAdGraphicsCommodityDelegate.LIZJ();
        }
        if (((Commodity) aCListenerS22S0300000_21.l2).isMiniApp()) {
            IMiniAppService service = MiniAppServiceProxy.inst().getService();
            service.preloadMiniApp(((Commodity) aCListenerS22S0300000_21.l2).getSchema());
            Context context = ((BaseSearchProductOnlyViewHolder) aCListenerS22S0300000_21.l0).itemView.getContext();
            String schema = ((Commodity) aCListenerS22S0300000_21.l2).getSchema();
            ExtraParams.Builder builder = new ExtraParams.Builder();
            builder.scene(Scene.GLOBAL_SEARCH);
            builder.enterFrom("search_result");
            builder.position("ecommerce");
            service.openMiniApp(context, schema, builder.build());
        } else if (((Commodity) aCListenerS22S0300000_21.l2).isPreview()) {
            Uri uri = Uri.parse(((Commodity) aCListenerS22S0300000_21.l2).getSchema());
            Intrinsics.checkNotNull(uri);
            String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "meta_params");
            boolean z = true;
            if (queryParameterSafely == null || !(!StringsKt__StringsKt.isBlank(queryParameterSafely))) {
                queryParameterSafely = "{}";
            }
            try {
                jSONObject = new JSONObject(queryParameterSafely);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.BaseSearchProductOnlyViewHolder$bindClick$1$1", "com_ss_android_ugc_aweme_discover_commodity_holder_optimize_BaseSearchProductOnlyViewHolder$bindClick$1$1__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            Intrinsics.checkNotNull(uri);
            Uri.Builder builderBuildUpon = SchemaUtilsKt.removeQueryParameterSafely(uri, "meta_params").buildUpon();
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("enter_method", ((BaseSearchProductOnlyViewHolder) aCListenerS22S0300000_21.l0).s).appendQueryParameter("carrier_type", ((BaseSearchProductOnlyViewHolder) aCListenerS22S0300000_21.l0).s);
            LogPbBean logPb = ((Commodity) aCListenerS22S0300000_21.l2).getLogPb();
            if (logPb != null) {
                imprId = logPb.getImprId();
            } else {
                imprId = null;
            }
            builderAppendQueryParameter.appendQueryParameter("log_pb", imprId).appendQueryParameter("ecom_entrance_form", "product_card").appendQueryParameter("source_page", C1178790gfi.LJFF(((BaseSearchProductOnlyViewHolder) aCListenerS22S0300000_21.l0).getContext())).appendQueryParameter("source_btm_token", strO2);
            JSONObject jSONObjectM2 = ((BaseSearchProductOnlyViewHolder) aCListenerS22S0300000_21.l0).M2();
            if (((BaseSearchProductOnlyViewHolder) aCListenerS22S0300000_21.l0).v2().length() != 0) {
                z = false;
            }
            if (!z) {
                builderBuildUpon.appendQueryParameter("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectM2)).appendQueryParameter("carrier_source", C0YNF.LIZLLL(((BaseSearchProductOnlyViewHolder) aCListenerS22S0300000_21.l0).getContext())).appendQueryParameter("history_path", C0YNF.LIZLLL(((BaseSearchProductOnlyViewHolder) aCListenerS22S0300000_21.l0).getContext()));
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("carrier_source", C1178790gfi.LJFF(((BaseSearchProductOnlyViewHolder) aCListenerS22S0300000_21.l0).getContext()));
            if (Intrinsics.areEqual(((BaseSearchProductOnlyViewHolder) aCListenerS22S0300000_21.l0).v2(), "good_supermarket_retail")) {
                jSONObject2.put("previous_page", C1178790gfi.LJFF(((BaseSearchProductOnlyViewHolder) aCListenerS22S0300000_21.l0).getContext()));
            }
            jSONObject2.put("source_method", "product_card");
            jSONObject2.put("search_id", C1176270gbe.LIZLLL());
            jSONObject2.put("product_activity_type", "nonactivity");
            jSONObject2.put("EVENT_ORIGIN_FEATURE", "TEMAI");
            jSONObject2.put("search_params", jSONObjectM2);
            jSONObject2.put("bst_group_type", "product");
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null) {
                iSearchBusinessServiceLIZIZ.LJJI();
                ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
                if (iSearchCommonMobParamProviderLIZ != null) {
                    builderBuildUpon.appendQueryParameter("search_keyword", iSearchCommonMobParamProviderLIZ.LIZ().LIZIZ);
                    jSONObject2.put("search_keyword", iSearchCommonMobParamProviderLIZ.LIZ().LIZIZ);
                }
            }
            if (C0YJ4.LIZJ((SearchAggregateCommodity) aCListenerS22S0300000_21.l1)) {
                C0YJ4.LIZLLL((SearchAggregateCommodity) aCListenerS22S0300000_21.l1, jSONObject2);
                C0YJ4.LJFF(((BaseSearchProductOnlyViewHolder) aCListenerS22S0300000_21.l0).getContext(), (SearchAggregateCommodity) aCListenerS22S0300000_21.l1, jSONObjectM2);
            }
            JSONObject jSONObject3 = new JSONObject(jSONObject.optString("entrance_info", "{}"));
            Iterator<String> itKeys = jSONObject3.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject3.opt(next));
            }
            jSONObject.put("entrance_info", jSONObject2);
            builderBuildUpon.appendQueryParameter("meta_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("search_params", jSONObjectM2);
            builderBuildUpon.appendQueryParameter("v3_events_additions", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
            SmartRouter.buildRoute(((BaseSearchProductOnlyViewHolder) aCListenerS22S0300000_21.l0).itemView.getContext(), builderBuildUpon.toString()).open();
        } else {
            SmartRouter.buildRoute(((BaseSearchProductOnlyViewHolder) aCListenerS22S0300000_21.l0).itemView.getContext(), Uri.parse(((Commodity) aCListenerS22S0300000_21.l2).getSchema()).buildUpon().appendQueryParameter("source_btm_token", strO2).toString()).open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS22S0300000_21.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.com5.hol.opt.BaseSearchProductOnlyViewHolder$bindClick$1$1", "com_ss_android_ugc_aweme_discover_commodity_holder_optimize_BaseSearchProductOnlyViewHolder$bindClick$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0179  */
    /* JADX WARN: Type inference failed for: r0v123, types: [T, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r1v14, types: [T, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r1v15, types: [T, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r2v57, types: [T, org.json.JSONObject] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$6(Y.ACListenerS22S0300000_21 r24, android.view.View r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1005
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS22S0300000_21.LIZ$6(Y.ACListenerS22S0300000_21, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0251  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$7(Y.ACListenerS22S0300000_21 r20, android.view.View r21) {
        /*
            Method dump skipped, instructions count: 721
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS22S0300000_21.LIZ$7(Y.ACListenerS22S0300000_21, android.view.View):void");
    }

    public ACListenerS22S0300000_21(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
