package Y;

import X.C0XNL;
import X.C16EO;
import X.C861760XkZ;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ICreativeUIKitService;
import com.ss.android.ugc.aweme.services.external.IInfoService;
import com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel;
import com.ss.android.ugc.aweme.topic.search.inflow.SearchTagButtonClickEvent;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes48.dex */
public class ACListenerS62S0200000_51 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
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
        }
    }

    public static final void onClick$0(ACListenerS62S0200000_51 aCListenerS62S0200000_51, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS62S0200000_51, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0200000_51.class.getName());
            LIZ$0(aCListenerS62S0200000_51, view);
        }
    }

    public static final void onClick$1(ACListenerS62S0200000_51 aCListenerS62S0200000_51, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS62S0200000_51, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0200000_51.class.getName());
            LIZ$1(aCListenerS62S0200000_51, view);
        }
    }

    public static final void onClick$2(ACListenerS62S0200000_51 aCListenerS62S0200000_51, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS62S0200000_51, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0200000_51.class.getName());
            LIZ$2(aCListenerS62S0200000_51, view);
        }
    }

    public static final void onClick$3(ACListenerS62S0200000_51 aCListenerS62S0200000_51, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS62S0200000_51, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS62S0200000_51.class.getName());
            LIZ$3(aCListenerS62S0200000_51, view);
        }
    }

    public static void LIZ$0(ACListenerS62S0200000_51 aCListenerS62S0200000_51, View view) {
        String strLIZJ;
        String strLIZIZ;
        String challengeId;
        String title;
        String str;
        int i;
        IInfoService iInfoServiceInfoService;
        ICreativeUIKitService iCreativeUIKitServiceUiKitService;
        String simpleName = null;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS62S0200000_51.l0, 900L)) {
            SearchTagButtonClickEvent searchTagButtonClickEvent = new SearchTagButtonClickEvent();
            searchTagButtonClickEvent.enterFrom(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getEventType());
            if (StringExtKt.isNotNullOrEmpty(C16EO.LIZJ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getCurrentAweme()))) {
                strLIZJ = C16EO.LIZJ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getCurrentAweme());
            } else {
                strLIZJ = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).V3;
            }
            searchTagButtonClickEvent.appendCustomParams("author_id", strLIZJ);
            searchTagButtonClickEvent.appendCustomParams("btm", "a1128.b7947.c411480");
            if (StringExtKt.isNotNullOrEmpty(C16EO.LIZIZ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getCurrentAweme()))) {
                strLIZIZ = C16EO.LIZIZ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getCurrentAweme());
            } else {
                strLIZIZ = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).b4;
            }
            searchTagButtonClickEvent.groupId(strLIZIZ);
            searchTagButtonClickEvent.appendCustomParams("search_keyword", ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).C3);
            BottomBarConfig bottomBarConfig = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).V2;
            if (bottomBarConfig != null) {
                challengeId = bottomBarConfig.getChallengeId();
            } else {
                challengeId = null;
            }
            searchTagButtonClickEvent.appendCustomParams("hashtag_id", challengeId);
            BottomBarConfig bottomBarConfig2 = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).V2;
            if (bottomBarConfig2 != null) {
                title = bottomBarConfig2.getTitle();
            } else {
                title = null;
            }
            searchTagButtonClickEvent.appendCustomParams("hashtag_name", title);
            SearchTagButtonClickEvent searchTagButtonClickEvent2 = searchTagButtonClickEvent;
            searchTagButtonClickEvent2.LJIL(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).H3);
            searchTagButtonClickEvent2.LJJ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).o3);
            String strLIZ = C861760XkZ.LIZ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getCurrentAweme());
            if (strLIZ == null) {
                strLIZ = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).G3;
            }
            searchTagButtonClickEvent2.appendCustomParams("token_type", strLIZ);
            searchTagButtonClickEvent2.rank(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).P3);
            searchTagButtonClickEvent2.LJIJJLI(true);
            int i2 = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).q4;
            if (i2 != 0 && i2 == 1) {
                str = "cancel_collect";
            } else {
                str = "collect";
            }
            searchTagButtonClickEvent2.appendCustomParams("button_type", str);
            searchTagButtonClickEvent2.post();
            GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel = (GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1;
            generalSearchTopicFragmentPanel.z(generalSearchTopicFragmentPanel.q4);
            if (!NetworkUtils.isNetworkAvailable(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getContext())) {
                if (((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).q4 == 0) {
                    i = R.string.__res_0x7f118d50;
                } else {
                    i = R.string.__res_0x7f118d5d;
                }
                ServiceManager serviceManager = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
                if (iExternalService != null && (iInfoServiceInfoService = iExternalService.infoService()) != null && (iCreativeUIKitServiceUiKitService = iInfoServiceInfoService.uiKitService()) != null) {
                    Context context = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    String string = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getContext().getString(i);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    iCreativeUIKitServiceUiKitService.showToast(context, string);
                }
            } else if (!AccountProxyService.userService().isLogin()) {
                Activity activity = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getActivity();
                final GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel2 = (GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1;
                AccountProxyService.showLogin(activity, "normal_search", "normal_search", null, new AccountProxyService.OnLoginCallback() { // from class: X.1HIU
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        generalSearchTopicFragmentPanel2.x();
                    }
                });
            } else {
                ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).x();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0200000_51.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.sea.inf6.GeneralSearchTopicFragmentPanel$ButtonViewStyleAHolder$initCollectionBtnClick$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_topic_search_inflow_GeneralSearchTopicFragmentPanel$ButtonViewStyleAHolder$initCollectionBtnClick$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS62S0200000_51 aCListenerS62S0200000_51, View view) {
        String strLIZJ;
        String strLIZIZ;
        String challengeId;
        String title;
        String simpleName = null;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS62S0200000_51.l0, 900L)) {
            if (!AccountProxyService.userService().isLogin()) {
                Activity activity = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getActivity();
                final GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel = (GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1;
                AccountProxyService.showLogin(activity, "normal_search", "normal_search", null, new AccountProxyService.OnLoginCallback() { // from class: X.1HIW
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        generalSearchTopicFragmentPanel.B();
                    }
                });
            } else {
                ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).B();
            }
            SearchTagButtonClickEvent searchTagButtonClickEvent = new SearchTagButtonClickEvent();
            searchTagButtonClickEvent.enterFrom(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getEventType());
            if (StringExtKt.isNotNullOrEmpty(C16EO.LIZJ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getCurrentAweme()))) {
                strLIZJ = C16EO.LIZJ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getCurrentAweme());
            } else {
                strLIZJ = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).V3;
            }
            searchTagButtonClickEvent.appendCustomParams("author_id", strLIZJ);
            searchTagButtonClickEvent.appendCustomParams("btm", "a1128.b7947.c658260");
            if (StringExtKt.isNotNullOrEmpty(C16EO.LIZIZ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getCurrentAweme()))) {
                strLIZIZ = C16EO.LIZIZ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getCurrentAweme());
            } else {
                strLIZIZ = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).b4;
            }
            searchTagButtonClickEvent.groupId(strLIZIZ);
            searchTagButtonClickEvent.appendCustomParams("search_keyword", ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).C3);
            BottomBarConfig bottomBarConfig = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).V2;
            if (bottomBarConfig != null) {
                challengeId = bottomBarConfig.getChallengeId();
            } else {
                challengeId = null;
            }
            searchTagButtonClickEvent.appendCustomParams("hashtag_id", challengeId);
            BottomBarConfig bottomBarConfig2 = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).V2;
            if (bottomBarConfig2 != null) {
                title = bottomBarConfig2.getTitle();
            } else {
                title = null;
            }
            searchTagButtonClickEvent.appendCustomParams("hashtag_name", title);
            SearchTagButtonClickEvent searchTagButtonClickEvent2 = searchTagButtonClickEvent;
            searchTagButtonClickEvent2.LJIL(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).H3);
            searchTagButtonClickEvent2.LJJ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).o3);
            String strLIZ = C861760XkZ.LIZ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getCurrentAweme());
            if (strLIZ == null) {
                strLIZ = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).G3;
            }
            searchTagButtonClickEvent2.appendCustomParams("token_type", strLIZ);
            searchTagButtonClickEvent2.rank(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).P3);
            searchTagButtonClickEvent2.LJIJJLI(true);
            searchTagButtonClickEvent2.appendCustomParams("button_type", "join");
            searchTagButtonClickEvent2.post();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0200000_51.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.sea.inf6.GeneralSearchTopicFragmentPanel$ButtonViewStyleAHolder$initRecordClick$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_topic_search_inflow_GeneralSearchTopicFragmentPanel$ButtonViewStyleAHolder$initRecordClick$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS62S0200000_51 aCListenerS62S0200000_51, View view) {
        String strLIZJ;
        String strLIZIZ;
        String str;
        int i;
        IInfoService iInfoServiceInfoService;
        ICreativeUIKitService iCreativeUIKitServiceUiKitService;
        String simpleName = null;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS62S0200000_51.l0, 900L)) {
            SearchTagButtonClickEvent searchTagButtonClickEvent = new SearchTagButtonClickEvent();
            searchTagButtonClickEvent.enterFrom(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getEventType());
            if (StringExtKt.isNotNullOrEmpty(C16EO.LIZJ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getCurrentAweme()))) {
                strLIZJ = C16EO.LIZJ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getCurrentAweme());
            } else {
                strLIZJ = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).V3;
            }
            searchTagButtonClickEvent.appendCustomParams("author_id", strLIZJ);
            searchTagButtonClickEvent.appendCustomParams("btm", "a1128.b7947.c411480");
            if (StringExtKt.isNotNullOrEmpty(C16EO.LIZIZ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getCurrentAweme()))) {
                strLIZIZ = C16EO.LIZIZ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getCurrentAweme());
            } else {
                strLIZIZ = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).b4;
            }
            searchTagButtonClickEvent.groupId(strLIZIZ);
            searchTagButtonClickEvent.appendCustomParams("search_keyword", ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).C3);
            SearchTagButtonClickEvent searchTagButtonClickEvent2 = searchTagButtonClickEvent;
            searchTagButtonClickEvent2.LJIL(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).H3);
            searchTagButtonClickEvent2.LJJ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).o3);
            String strLIZ = C861760XkZ.LIZ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getCurrentAweme());
            if (strLIZ == null) {
                strLIZ = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).G3;
            }
            searchTagButtonClickEvent2.appendCustomParams("token_type", strLIZ);
            searchTagButtonClickEvent2.rank(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).P3);
            searchTagButtonClickEvent2.LJIJJLI(true);
            int i2 = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).q4;
            if (i2 != 0 && i2 == 1) {
                str = "cancel_collect";
            } else {
                str = "collect";
            }
            searchTagButtonClickEvent2.appendCustomParams("button_type", str);
            searchTagButtonClickEvent2.post();
            GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel = (GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1;
            generalSearchTopicFragmentPanel.z(generalSearchTopicFragmentPanel.q4);
            if (!NetworkUtils.isNetworkAvailable(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getContext())) {
                if (((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).q4 == 0) {
                    i = R.string.__res_0x7f118d50;
                } else {
                    i = R.string.__res_0x7f118d5d;
                }
                ServiceManager serviceManager = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
                if (iExternalService != null && (iInfoServiceInfoService = iExternalService.infoService()) != null && (iCreativeUIKitServiceUiKitService = iInfoServiceInfoService.uiKitService()) != null) {
                    Context context = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    String string = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getContext().getString(i);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    iCreativeUIKitServiceUiKitService.showToast(context, string);
                }
            } else if (!AccountProxyService.userService().isLogin()) {
                Activity activity = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getActivity();
                final GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel2 = (GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1;
                AccountProxyService.showLogin(activity, "normal_search", "normal_search", null, new AccountProxyService.OnLoginCallback() { // from class: X.1HIV
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        generalSearchTopicFragmentPanel2.x();
                    }
                });
            } else {
                ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).x();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0200000_51.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.sea.inf6.GeneralSearchTopicFragmentPanel$ButtonViewStyleBHolder$initCollectClick$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_topic_search_inflow_GeneralSearchTopicFragmentPanel$ButtonViewStyleBHolder$initCollectClick$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS62S0200000_51 aCListenerS62S0200000_51, View view) {
        String strLIZJ;
        String strLIZIZ;
        String challengeId;
        String title;
        String simpleName = null;
        if (!NoDoubleClickUtils.LIZ((View) aCListenerS62S0200000_51.l0, 900L)) {
            if (!AccountProxyService.userService().isLogin()) {
                Activity activity = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getActivity();
                final GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel = (GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1;
                AccountProxyService.showLogin(activity, "normal_search", "normal_search", null, new AccountProxyService.OnLoginCallback() { // from class: X.1HIX
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        generalSearchTopicFragmentPanel.B();
                    }
                });
            } else {
                ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).B();
            }
            SearchTagButtonClickEvent searchTagButtonClickEvent = new SearchTagButtonClickEvent();
            searchTagButtonClickEvent.enterFrom(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getEventType());
            if (StringExtKt.isNotNullOrEmpty(C16EO.LIZJ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getCurrentAweme()))) {
                strLIZJ = C16EO.LIZJ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getCurrentAweme());
            } else {
                strLIZJ = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).V3;
            }
            searchTagButtonClickEvent.appendCustomParams("author_id", strLIZJ);
            searchTagButtonClickEvent.appendCustomParams("btm", "a1128.b7947.c658260");
            if (StringExtKt.isNotNullOrEmpty(C16EO.LIZIZ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getCurrentAweme()))) {
                strLIZIZ = C16EO.LIZIZ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getCurrentAweme());
            } else {
                strLIZIZ = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).b4;
            }
            searchTagButtonClickEvent.groupId(strLIZIZ);
            searchTagButtonClickEvent.appendCustomParams("search_keyword", ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).C3);
            BottomBarConfig bottomBarConfig = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).V2;
            if (bottomBarConfig != null) {
                challengeId = bottomBarConfig.getChallengeId();
            } else {
                challengeId = null;
            }
            searchTagButtonClickEvent.appendCustomParams("hashtag_id", challengeId);
            BottomBarConfig bottomBarConfig2 = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).V2;
            if (bottomBarConfig2 != null) {
                title = bottomBarConfig2.getTitle();
            } else {
                title = null;
            }
            searchTagButtonClickEvent.appendCustomParams("hashtag_name", title);
            SearchTagButtonClickEvent searchTagButtonClickEvent2 = searchTagButtonClickEvent;
            searchTagButtonClickEvent2.LJIL(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).H3);
            searchTagButtonClickEvent2.LJJ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).o3);
            String strLIZ = C861760XkZ.LIZ(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).getCurrentAweme());
            if (strLIZ == null) {
                strLIZ = ((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).G3;
            }
            searchTagButtonClickEvent2.appendCustomParams("token_type", strLIZ);
            searchTagButtonClickEvent2.rank(((GeneralSearchTopicFragmentPanel) aCListenerS62S0200000_51.l1).P3);
            searchTagButtonClickEvent2.LJIJJLI(true);
            searchTagButtonClickEvent2.appendCustomParams("button_type", "join");
            searchTagButtonClickEvent2.post();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS62S0200000_51.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.sea.inf6.GeneralSearchTopicFragmentPanel$ButtonViewStyleBHolder$initRecordClick$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_topic_search_inflow_GeneralSearchTopicFragmentPanel$ButtonViewStyleBHolder$initRecordClick$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS62S0200000_51(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
