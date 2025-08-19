package Y;

import X.AbstractC1549270qJG;
import X.C0XNL;
import X.C1006140cBF;
import X.C1504080p8N;
import X.C1553490qQ4;
import X.C160M;
import X.C167H;
import X.C16Z3;
import X.C16Z7;
import X.C1IUN;
import X.C20717715vQ;
import X.C20718815vb;
import X.C20741115zC;
import X.C207613165w;
import X.C20842016aN;
import X.InterfaceC20711315uO;
import X.InterfaceC20741015zB;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import bolts.Task;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.panel.PoiRankFeedPanel;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp.anchor.GameAnchorUtils;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiMobService;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.poi.ui.PoiPageService;
import com.ss.android.ugc.aweme.poi.ui.feed.PoiRoomBookBottomWidget;
import com.ss.android.ugc.aweme.poi.utils.PoiMobConstants;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.model.Answer;
import com.ss.android.ugc.aweme.search.model.FeedbackItem;
import com.ss.android.ugc.aweme.search.model.FeedbackModel;
import com.ss.android.ugc.aweme.search.model.SearchWebFeedbackModel;
import com.ss.android.ugc.aweme.search.model.WebFeedbackResponse;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes38.dex */
public class ACListenerS24S0400000_42 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS24S0400000_42 aCListenerS24S0400000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS24S0400000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0400000_42.class.getName());
            LIZ$0(aCListenerS24S0400000_42, view);
        }
    }

    public static final void onClick$1(ACListenerS24S0400000_42 aCListenerS24S0400000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS24S0400000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0400000_42.class.getName());
            LIZ$1(aCListenerS24S0400000_42, view);
        }
    }

    public static final void onClick$2(ACListenerS24S0400000_42 aCListenerS24S0400000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS24S0400000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0400000_42.class.getName());
            LIZ$2(aCListenerS24S0400000_42, view);
        }
    }

    public static final void onClick$3(ACListenerS24S0400000_42 aCListenerS24S0400000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS24S0400000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0400000_42.class.getName());
            LIZ$3(aCListenerS24S0400000_42, view);
        }
    }

    public static final void onClick$4(ACListenerS24S0400000_42 aCListenerS24S0400000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS24S0400000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0400000_42.class.getName());
            LIZ$4(aCListenerS24S0400000_42, view);
        }
    }

    public static final void onClick$5(ACListenerS24S0400000_42 aCListenerS24S0400000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS24S0400000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS24S0400000_42.class.getName());
            LIZ$5(aCListenerS24S0400000_42, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$0(ACListenerS24S0400000_42 aCListenerS24S0400000_42, View view) {
        String simpleName;
        Task<WebFeedbackResponse> taskRequestFeedback;
        if (((Ref.IntRef) aCListenerS24S0400000_42.l0).element < ((ArrayList) aCListenerS24S0400000_42.l1).size()) {
            ((AbstractC1549270qJG) aCListenerS24S0400000_42.l2).P = ((FeedbackItem) ((ArrayList) aCListenerS24S0400000_42.l1).get(((Ref.IntRef) aCListenerS24S0400000_42.l0).element)).getText();
            AbstractC1549270qJG abstractC1549270qJG = (AbstractC1549270qJG) aCListenerS24S0400000_42.l2;
            ArrayList arrayList = (ArrayList) aCListenerS24S0400000_42.l1;
            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(((Ref.IntRef) aCListenerS24S0400000_42.l0).element));
            String[] strArr = new String[1];
            String str = ((AbstractC1549270qJG) aCListenerS24S0400000_42.l2).P;
            if (str == null) {
                str = "none";
            }
            strArr[0] = str;
            ArrayList arrayListArrayListOf2 = CollectionsKt__CollectionsKt.arrayListOf(strArr);
            abstractC1549270qJG.getClass();
            String string = new SearchWebFeedbackModel(new FeedbackModel(new Answer(arrayListArrayListOf, arrayListArrayListOf2, ""), arrayList, "checkbox", "", "", "", "投诉举报")).toString();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestFeedback: ");
            sb.append(string);
            ALog.d("CommonBizRootContainer", StringBuilderCache.release(sb));
            InterfaceC20711315uO interfaceC20711315uOLLIIIZ = C1IUN.LIZJ.LLIIIZ();
            if (interfaceC20711315uOLLIIIZ != null && (taskRequestFeedback = interfaceC20711315uOLLIIIZ.requestFeedback(20005, string)) != null) {
                taskRequestFeedback.continueWith(new AContinuationS687S0100000_42(abstractC1549270qJG, 1));
            }
        }
        C1553490qQ4.LIZLLL(((AbstractC1549270qJG) aCListenerS24S0400000_42.l2).f3421m, "feedback");
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS24S0400000_42.l3).element;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS24S0400000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.mod.ba.BaseCommonBizRootContainer$createReportShareAction$1$execute$singleSelectionPanelView$1$1$2", "com_ss_android_ugc_aweme_bullet_module_base_BaseCommonBizRootContainer$createReportShareAction$1$execute$singleSelectionPanelView$1$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS24S0400000_42 aCListenerS24S0400000_42, View view) {
        SimplePoiInfoStruct simplePoiInfoStruct;
        String poiId;
        boolean zEquals;
        String str;
        String code;
        String str2;
        String logExtra;
        PoiBackendType poiBackendType;
        String cityCode;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS24S0400000_42.l0)) {
            String sessionId = ((PoiRankFeedPanel) aCListenerS24S0400000_42.l1).param.getPoiFeedParam().getSessionId();
            if (sessionId != null) {
                PoiStruct poiStruct = ((Aweme) aCListenerS24S0400000_42.l3).getPoiStruct();
                if (poiStruct != null && (cityCode = poiStruct.getCityCode()) != null) {
                    zEquals = StringsKt__StringsJVMKt.equals(cityCode, C1006140cBF.LIZJ(), true);
                } else {
                    zEquals = false;
                }
                String strV = ((PoiRankFeedPanel) aCListenerS24S0400000_42.l1).v();
                IPoiService iPoiServiceW = ((PoiRankFeedPanel) aCListenerS24S0400000_42.l1).w();
                Pair[] pairArr = new Pair[9];
                PoiStruct poiStruct2 = ((Aweme) aCListenerS24S0400000_42.l3).getPoiStruct();
                String str3 = "";
                if (poiStruct2 == null || (str = poiStruct2.poiId) == null) {
                    str = "";
                }
                pairArr[0] = TuplesKt.to("poi_id", str);
                PoiStruct poiStruct3 = ((Aweme) aCListenerS24S0400000_42.l3).getPoiStruct();
                if (poiStruct3 == null || (poiBackendType = poiStruct3.poiBackendType) == null || (code = poiBackendType.getCode()) == null) {
                    code = "";
                }
                pairArr[1] = TuplesKt.to("poi_backend_type", code);
                if (zEquals) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                pairArr[2] = TuplesKt.to("poi_device_samecity", str2);
                String aid = ((Aweme) aCListenerS24S0400000_42.l3).getAid();
                if (aid == null) {
                    aid = "";
                }
                pairArr[3] = TuplesKt.to("group_id", aid);
                pairArr[4] = TuplesKt.to("author_id", ((Aweme) aCListenerS24S0400000_42.l3).getAuthorUid());
                pairArr[5] = TuplesKt.to("detail_enter_page", ((PoiRankFeedPanel) aCListenerS24S0400000_42.l1).param.getEventType());
                pairArr[6] = TuplesKt.to("detail_enter_method", "leaderboard_click_service_btn");
                pairArr[7] = TuplesKt.to("search_params", strV);
                AnchorInfo anchorInfo = ((Aweme) aCListenerS24S0400000_42.l3).getAnchorInfo();
                if (anchorInfo != null && (logExtra = anchorInfo.getLogExtra()) != null) {
                    str3 = logExtra;
                }
                pairArr[8] = TuplesKt.to("life_extra_info", str3);
                iPoiServiceW.LJJIIZI(sessionId, MapsKt__MapsKt.hashMapOf(pairArr));
            }
            ((InterfaceC20741015zB) aCListenerS24S0400000_42.l2).LIZ();
            PoiRankFeedPanel poiRankFeedPanel = (PoiRankFeedPanel) aCListenerS24S0400000_42.l1;
            Aweme currentAweme = poiRankFeedPanel.getCurrentAweme();
            if (currentAweme != null) {
                simplePoiInfoStruct = currentAweme.getSimplePoiInfoStruct();
            } else {
                simplePoiInfoStruct = null;
            }
            IPoiMobService iPoiMobServiceLJJIJIL = PoiMobServiceImpl.LJJIJIL();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", poiRankFeedPanel.param.getEventType());
            eventMapBuilderNewBuilder.appendParam("search_params", poiRankFeedPanel.v());
            if (simplePoiInfoStruct != null) {
                poiId = simplePoiInfoStruct.getPoiId();
            } else {
                poiId = null;
            }
            eventMapBuilderNewBuilder.appendParam("poi_id", poiId);
            eventMapBuilderNewBuilder.appendParamIfNotNull(Scene.SCENE_SERVICE, poiRankFeedPanel.param.getScene());
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_downright_video_button");
            iPoiMobServiceLJJIJIL.LJJIFFI(simplePoiInfoStruct, "click_service_btn", eventMapBuilderNewBuilder);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS24S0400000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.pa.PoiRankFeedPanel$updatePoiServiceBtn$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_detail_panel_PoiRankFeedPanel$updatePoiServiceBtn$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS24S0400000_42 aCListenerS24S0400000_42, View view) {
        String str;
        PoiStruct poiStruct;
        String str2;
        String code;
        String str3;
        String aid;
        String authorUid;
        PoiStruct poiStruct2;
        PoiBackendType poiBackendType;
        PoiStruct poiStruct3;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS24S0400000_42.l0)) {
            C20717715vQ c20717715vQ = (C20717715vQ) aCListenerS24S0400000_42.l1;
            if (c20717715vQ != null && (str = c20717715vQ.a) != null) {
                Aweme aweme = ((PoiRoomBookBottomWidget) aCListenerS24S0400000_42.l2).e;
                if (aweme != null) {
                    poiStruct = aweme.getPoiStruct();
                } else {
                    poiStruct = null;
                }
                boolean zLIZIZ = C160M.LIZIZ(poiStruct);
                Pair[] pairArr = new Pair[6];
                Aweme aweme2 = ((PoiRoomBookBottomWidget) aCListenerS24S0400000_42.l2).e;
                String str4 = "";
                if (aweme2 == null || (poiStruct3 = aweme2.getPoiStruct()) == null || (str2 = poiStruct3.poiId) == null) {
                    str2 = "";
                }
                pairArr[0] = TuplesKt.to("poi_id", str2);
                Aweme aweme3 = ((PoiRoomBookBottomWidget) aCListenerS24S0400000_42.l2).e;
                if (aweme3 == null || (poiStruct2 = aweme3.getPoiStruct()) == null || (poiBackendType = poiStruct2.poiBackendType) == null || (code = poiBackendType.getCode()) == null) {
                    code = "";
                }
                pairArr[1] = TuplesKt.to("poi_backend_type", code);
                if (zLIZIZ) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                pairArr[2] = TuplesKt.to("poi_device_samecity", str3);
                Aweme aweme4 = ((PoiRoomBookBottomWidget) aCListenerS24S0400000_42.l2).e;
                if (aweme4 == null || (aid = aweme4.getAid()) == null) {
                    aid = "";
                }
                pairArr[3] = TuplesKt.to("group_id", aid);
                Aweme aweme5 = ((PoiRoomBookBottomWidget) aCListenerS24S0400000_42.l2).e;
                if (aweme5 != null && (authorUid = aweme5.getAuthorUid()) != null) {
                    str4 = authorUid;
                }
                pairArr[4] = TuplesKt.to("author_id", str4);
                pairArr[5] = TuplesKt.to("detail_enter_method", "search_hotel_click_service_btn");
                C167H.LJII(str, MapsKt__MapsKt.hashMapOf(pairArr));
                ((PoiRoomBookBottomWidget) aCListenerS24S0400000_42.l2).c.sessionId = str;
            }
            PoiRoomBookBottomWidget poiRoomBookBottomWidget = (PoiRoomBookBottomWidget) aCListenerS24S0400000_42.l2;
            Aweme aweme6 = poiRoomBookBottomWidget.e;
            PoiBundle poiBundle = poiRoomBookBottomWidget.c;
            if (poiBundle == null) {
                poiBundle = new PoiBundle();
            }
            PoiPageService.LJI((Context) aCListenerS24S0400000_42.l3, new C20718815vb(aweme6, poiBundle, null));
            ((PoiRoomBookBottomWidget) aCListenerS24S0400000_42.l2).LIZIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS24S0400000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.f.PoiRoomBookBottomWidget$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_poi_ui_feed_PoiRoomBookBottomWidget$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS24S0400000_42 aCListenerS24S0400000_42, View view) {
        SimplePoiInfoStruct simplePoiInfoStruct;
        String cityCode;
        String poiId;
        String groupIdForMob;
        String poiBackendType;
        SimplePoiInfoStruct simplePoiInfoStruct2;
        SimplePoiInfoStruct simplePoiInfoStruct3;
        SimplePoiInfoStruct simplePoiInfoStruct4;
        String str;
        PoiStruct poiStruct;
        String str2;
        String code;
        String str3;
        String aid;
        String authorUid;
        PoiStruct poiStruct2;
        PoiBackendType poiBackendType2;
        PoiStruct poiStruct3;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS24S0400000_42.l0)) {
            C20717715vQ c20717715vQ = (C20717715vQ) aCListenerS24S0400000_42.l1;
            if (c20717715vQ != null && (str = c20717715vQ.a) != null) {
                Aweme aweme = ((C20741115zC) aCListenerS24S0400000_42.l3).q;
                if (aweme != null) {
                    poiStruct = aweme.getPoiStruct();
                } else {
                    poiStruct = null;
                }
                boolean zLIZIZ = C160M.LIZIZ(poiStruct);
                Pair[] pairArr = new Pair[8];
                Aweme aweme2 = ((C20741115zC) aCListenerS24S0400000_42.l3).q;
                String str4 = "";
                if (aweme2 == null || (poiStruct3 = aweme2.getPoiStruct()) == null || (str2 = poiStruct3.poiId) == null) {
                    str2 = "";
                }
                pairArr[0] = TuplesKt.to("poi_id", str2);
                Aweme aweme3 = ((C20741115zC) aCListenerS24S0400000_42.l3).q;
                if (aweme3 == null || (poiStruct2 = aweme3.getPoiStruct()) == null || (poiBackendType2 = poiStruct2.poiBackendType) == null || (code = poiBackendType2.getCode()) == null) {
                    code = "";
                }
                pairArr[1] = TuplesKt.to("poi_backend_type", code);
                if (zLIZIZ) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                pairArr[2] = TuplesKt.to("poi_device_samecity", str3);
                Aweme aweme4 = ((C20741115zC) aCListenerS24S0400000_42.l3).q;
                if (aweme4 == null || (aid = aweme4.getAid()) == null) {
                    aid = "";
                }
                pairArr[3] = TuplesKt.to("group_id", aid);
                pairArr[4] = TuplesKt.to("search_params", ((C20741115zC) aCListenerS24S0400000_42.l3).b.getSearchParams());
                Aweme aweme5 = ((C20741115zC) aCListenerS24S0400000_42.l3).q;
                if (aweme5 != null && (authorUid = aweme5.getAuthorUid()) != null) {
                    str4 = authorUid;
                }
                pairArr[5] = TuplesKt.to("author_id", str4);
                pairArr[6] = TuplesKt.to("detail_enter_page", ((C20741115zC) aCListenerS24S0400000_42.l3).b.getEventType());
                pairArr[7] = TuplesKt.to("detail_enter_method", "leaderboard_click_service_btn");
                C167H.LJII(str, MapsKt__MapsKt.hashMapOf(pairArr));
            }
            ((InterfaceC20741015zB) aCListenerS24S0400000_42.l2).LIZ();
            C20741115zC c20741115zC = (C20741115zC) aCListenerS24S0400000_42.l3;
            Aweme aweme6 = c20741115zC.q;
            if (aweme6 != null) {
                simplePoiInfoStruct = aweme6.getSimplePoiInfoStruct();
            } else {
                simplePoiInfoStruct = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", c20741115zC.b.getEventType());
            Aweme aweme7 = c20741115zC.q;
            if (aweme7 != null && (simplePoiInfoStruct4 = aweme7.getSimplePoiInfoStruct()) != null) {
                cityCode = simplePoiInfoStruct4.getCityCode();
            } else {
                cityCode = null;
            }
            eventMapBuilderNewBuilder.appendParam("poi_device_samecity", Boolean.valueOf(C160M.LIZJ(cityCode)));
            eventMapBuilderNewBuilder.appendParam("search_params", c20741115zC.b.getSearchParams());
            Aweme aweme8 = c20741115zC.q;
            if (aweme8 != null && (simplePoiInfoStruct3 = aweme8.getSimplePoiInfoStruct()) != null) {
                poiId = simplePoiInfoStruct3.getPoiId();
            } else {
                poiId = null;
            }
            eventMapBuilderNewBuilder.appendParam("poi_id", poiId);
            Aweme aweme9 = c20741115zC.q;
            if (aweme9 != null) {
                groupIdForMob = aweme9.getGroupIdForMob();
            } else {
                groupIdForMob = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", groupIdForMob);
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_downright_video_button");
            C1504080p8N.LIZJ(simplePoiInfoStruct, "click_service_btn", eventMapBuilderNewBuilder);
            C20741115zC c20741115zC2 = (C20741115zC) aCListenerS24S0400000_42.l3;
            Aweme aweme10 = c20741115zC2.q;
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", "poi_video_leaderboard");
            Aweme aweme11 = c20741115zC2.q;
            if (aweme11 != null && (simplePoiInfoStruct2 = aweme11.getSimplePoiInfoStruct()) != null) {
                poiBackendType = simplePoiInfoStruct2.getPoiBackendType();
            } else {
                poiBackendType = null;
            }
            eventMapBuilderNewBuilder2.appendParam("is_important_poi", PoiMobConstants.LIZIZ(poiBackendType));
            C207613165w.LIZIZ(aweme10, "click_leaderboard_booking", eventMapBuilderNewBuilder2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS24S0400000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.f.PoiRankVideoWidget$updatePoiSpuService$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_poi_ui_feed_PoiRankVideoWidget$updatePoiSpuService$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS24S0400000_42 r10, android.view.View r11) {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS24S0400000_42.LIZ$1(Y.ACListenerS24S0400000_42, android.view.View):void");
    }

    public static void LIZ$5(ACListenerS24S0400000_42 aCListenerS24S0400000_42, View view) {
        Integer numValueOf;
        aCListenerS24S0400000_42.getClass();
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "video_post_page");
        eventMapBuilder.appendParam("business_type", ((AnchorPublishStruct) aCListenerS24S0400000_42.l0).getType());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_label", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.shortvideo.ui.PostPublishExtension", "com.ss.android.ugc.aweme.shortvideo.ui.PostPublishExtension$onCreate$3$1", "com_ss_android_ugc_aweme_shortvideo_ui_PostPublishExtension$onCreate$3$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        C16Z3 c16z3 = (C16Z3) aCListenerS24S0400000_42.l1;
        AnchorPublishStruct anchorPublishStruct = c16z3.b;
        String simpleName = null;
        if (anchorPublishStruct != null) {
            numValueOf = Integer.valueOf(anchorPublishStruct.getType());
        } else {
            numValueOf = null;
        }
        AbsAVPublishAnchorMobCommonExtension.mobClick$default(c16z3, numValueOf, false, null, 6, null);
        C16Z7 c16z7 = ((C16Z3) aCListenerS24S0400000_42.l1).a;
        if (c16z7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z7 = null;
        }
        if (c16z7.q) {
            AnchorTransData value = ((ExtensionMisc) aCListenerS24S0400000_42.l2).getExtensionDataRepo().getUpdateAnchor().getValue();
            if (value != null) {
                C16Z3 c16z32 = (C16Z3) aCListenerS24S0400000_42.l1;
                AVPublishExtensionComponent aVPublishExtensionComponent = (AVPublishExtensionComponent) aCListenerS24S0400000_42.l3;
                Integer source = value.getSource();
                if (source != null && source.intValue() == 999) {
                    C16Z7 c16z72 = c16z32.a;
                    if (c16z72 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("delegate");
                        c16z72 = null;
                    }
                    Context context = c16z72.getContext();
                    C16Z7 c16z73 = c16z32.a;
                    if (c16z73 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("delegate");
                        c16z73 = null;
                    }
                    DmtToast.makeNegativeToast(context, c16z73.getContext().getString(R.string.__res_0x7f1185b0)).show();
                } else {
                    GameAnchorUtils gameAnchorUtils = GameAnchorUtils.LIZ;
                    Integer source2 = value.getSource();
                    gameAnchorUtils.getClass();
                    if (GameAnchorUtils.LJ(source2)) {
                        int businessType = value.getBusinessType();
                        AnchorBusinessType anchorBusinessType = AnchorBusinessType.ARTICLE;
                        if (businessType == anchorBusinessType.getTYPE() && value.getBusinessType() == anchorBusinessType.getTYPE()) {
                            C20842016aN.LIZIZ(aVPublishExtensionComponent.getComponentContext(), C20842016aN.LIZ(value.getAnchorContent()));
                        }
                    }
                }
            } else {
                C20842016aN.LIZJ(((AVPublishExtensionComponent) aCListenerS24S0400000_42.l3).getComponentContext(), ((AnchorPublishStruct) aCListenerS24S0400000_42.l0).LJIIIIZZ());
            }
        } else {
            Boolean value2 = ((ExtensionMisc) aCListenerS24S0400000_42.l2).getExtensionDataRepo().getWithStarAtlasAnchor().getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value2, bool) && !Intrinsics.areEqual(((ExtensionMisc) aCListenerS24S0400000_42.l2).getExtensionDataRepo().getWithStarAtlasOrderGoods().getValue(), bool) && !Intrinsics.areEqual(((ExtensionMisc) aCListenerS24S0400000_42.l2).getExtensionDataRepo().getWithStarAtlasOrderLink().getValue(), bool) && !Intrinsics.areEqual(((ExtensionMisc) aCListenerS24S0400000_42.l2).getExtensionDataRepo().getWithStarAtlasOrderPoi().getValue(), bool)) {
                if (Intrinsics.areEqual(((ExtensionMisc) aCListenerS24S0400000_42.l2).getExtensionDataRepo().getEnterpriseMarketingToolState().getValue(), bool) && Intrinsics.areEqual(((ExtensionMisc) aCListenerS24S0400000_42.l2).getExtensionDataRepo().getEnterpriseMarketingToolSelected().getValue(), bool)) {
                    C16Z7 c16z74 = ((C16Z3) aCListenerS24S0400000_42.l1).a;
                    if (c16z74 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("delegate");
                        c16z74 = null;
                    }
                    Context context2 = c16z74.getContext();
                    C16Z7 c16z75 = ((C16Z3) aCListenerS24S0400000_42.l1).a;
                    if (c16z75 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("delegate");
                        c16z75 = null;
                    }
                    Context context3 = c16z75.getContext();
                    Object[] objArr = new Object[1];
                    C16Z7 c16z76 = ((C16Z3) aCListenerS24S0400000_42.l1).a;
                    if (c16z76 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("delegate");
                        c16z76 = null;
                    }
                    objArr[0] = c16z76.getContext().getString(R.string.__res_0x7f11216b);
                    DmtToast.makeNegativeToast(context2, context3.getString(R.string.__res_0x7f110fbb, objArr)).show();
                } else {
                    C16Z7 c16z77 = ((C16Z3) aCListenerS24S0400000_42.l1).a;
                    if (c16z77 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("delegate");
                        c16z77 = null;
                    }
                    Context context4 = c16z77.getContext();
                    C16Z7 c16z78 = ((C16Z3) aCListenerS24S0400000_42.l1).a;
                    if (c16z78 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("delegate");
                        c16z78 = null;
                    }
                    Context context5 = c16z78.getContext();
                    Object[] objArr2 = new Object[1];
                    C16Z7 c16z79 = ((C16Z3) aCListenerS24S0400000_42.l1).a;
                    if (c16z79 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("delegate");
                        c16z79 = null;
                    }
                    objArr2[0] = c16z79.getContext().getString(R.string.__res_0x7f11216b);
                    DmtToast.makeNegativeToast(context4, context5.getString(R.string.__res_0x7f111fd7, objArr2)).show();
                }
            } else {
                C16Z7 c16z710 = ((C16Z3) aCListenerS24S0400000_42.l1).a;
                if (c16z710 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                    c16z710 = null;
                }
                Context context6 = c16z710.getContext();
                C16Z7 c16z711 = ((C16Z3) aCListenerS24S0400000_42.l1).a;
                if (c16z711 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                    c16z711 = null;
                }
                DmtToast.makeNegativeToast(context6, c16z711.getContext().getString(R.string.__res_0x7f1185b0)).show();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS24S0400000_42.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.PostPublishExtension$onCreate$3$1", "com_ss_android_ugc_aweme_shortvideo_ui_PostPublishExtension$onCreate$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS24S0400000_42(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
