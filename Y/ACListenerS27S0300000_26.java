package Y;

import X.AbstractC20195513tO;
import X.C0B8A;
import X.C0KIM;
import X.C0UTQ;
import X.C0UTS;
import X.C0XNL;
import X.C0YXW;
import X.C1178580gfN;
import X.C1183620gnV;
import X.C1184480got;
import X.C1184490gou;
import X.C1200500hEj;
import X.C1200530hEm;
import X.C1201570hGS;
import X.C1202560hI3;
import X.C1203410hJQ;
import X.C1203740hJx;
import X.C1203820hK5;
import X.C1204620hLN;
import X.C1207490hQ0;
import X.C1207650hQG;
import X.C1207810hQW;
import X.C1207870hQc;
import X.C1208520hRf;
import X.C1208690hRw;
import X.C1208870hSE;
import X.C1225260hsf;
import X.C1226170hu8;
import X.C1280340jJV;
import X.C1972707hK;
import X.C371701Ps;
import X.C440190H7u;
import X.C882420Ycn;
import X.C893550Yuk;
import X.C895680YyB;
import X.C896600Yzf;
import X.C897730Z3o;
import X.C989803nB;
import X.InterfaceC1184520gox;
import X.InterfaceC1184530goy;
import X.InterfaceC1199770hDY;
import X.InterfaceC1208200hR9;
import X.InterfaceC1659530tB6;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiClassFilterOptionStruct;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiOptionStruct;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeFragment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.canvas.presenter.AiCanvasSwitchPresenter;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.VoiceOperationType;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.presenter.AiOperationHandlePresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.SwitchButtonConfig;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.SwitchButtonTabConfig;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.history.AiLastHistoryAreaPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.presenter.AiPageStateV2;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.PageSwitchAction;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.SearchAiVideoCoverCard;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiTop1FoldViewClickEvent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchResultClickEvent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageClickEvent;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageShowEvent;
import com.ss.android.ugc.aweme.search.mob.ChooseSearchFilterMobEvent;
import com.ss.android.ugc.aweme.search.mob.ClickSearchFilterMobEvent;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.mob.ShotPanelMobEvent;
import com.ss.android.ugc.aweme.search.model.FusionCardData;
import com.ss.android.ugc.aweme.search.model.SearchAIData;
import com.ss.android.ugc.aweme.search.module.OperationType;
import com.ss.android.ugc.aweme.search.utils.SearchRouter;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.share.holder.ShareViewHolder;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ThirdApkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class ACListenerS27S0300000_26 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS27S0300000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0300000_26.class.getName());
            LIZ$0(aCListenerS27S0300000_26, view);
        }
    }

    public static final void onClick$1(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS27S0300000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0300000_26.class.getName());
            LIZ$1(aCListenerS27S0300000_26, view);
        }
    }

    public static final void onClick$10(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS27S0300000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0300000_26.class.getName());
            LIZ$10(aCListenerS27S0300000_26, view);
        }
    }

    public static final void onClick$11(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS27S0300000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0300000_26.class.getName());
            LIZ$11(aCListenerS27S0300000_26, view);
        }
    }

    public static final void onClick$12(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS27S0300000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0300000_26.class.getName());
            LIZ$12(aCListenerS27S0300000_26, view);
        }
    }

    public static final void onClick$13(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS27S0300000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0300000_26.class.getName());
            LIZ$13(aCListenerS27S0300000_26, view);
        }
    }

    public static final void onClick$14(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS27S0300000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0300000_26.class.getName());
            LIZ$14(aCListenerS27S0300000_26, view);
        }
    }

    public static final void onClick$15(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS27S0300000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0300000_26.class.getName());
            LIZ$15(aCListenerS27S0300000_26, view);
        }
    }

    public static final void onClick$16(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS27S0300000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0300000_26.class.getName());
            LIZ$16(aCListenerS27S0300000_26, view);
        }
    }

    public static final void onClick$2(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS27S0300000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0300000_26.class.getName());
            LIZ$2(aCListenerS27S0300000_26, view);
        }
    }

    public static final void onClick$3(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS27S0300000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0300000_26.class.getName());
            LIZ$3(aCListenerS27S0300000_26, view);
        }
    }

    public static final void onClick$4(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS27S0300000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0300000_26.class.getName());
            LIZ$4(aCListenerS27S0300000_26, view);
        }
    }

    public static final void onClick$5(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS27S0300000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0300000_26.class.getName());
            LIZ$5(aCListenerS27S0300000_26, view);
        }
    }

    public static final void onClick$6(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS27S0300000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0300000_26.class.getName());
            LIZ$6(aCListenerS27S0300000_26, view);
        }
    }

    public static final void onClick$7(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS27S0300000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0300000_26.class.getName());
            LIZ$7(aCListenerS27S0300000_26, view);
        }
    }

    public static final void onClick$8(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS27S0300000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0300000_26.class.getName());
            LIZ$8(aCListenerS27S0300000_26, view);
        }
    }

    public static final void onClick$9(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS27S0300000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS27S0300000_26.class.getName());
            LIZ$9(aCListenerS27S0300000_26, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$10(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        Map<String, Object> map;
        Map<String, Object> map2;
        aCListenerS27S0300000_26.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Handler: onPublishClick, identity=");
        sb.append(((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).V());
        C1200500hEj.LJII("AiComponentOperation", StringBuilderCache.release(sb));
        SearchResultClickEvent searchResultClickEvent = new SearchResultClickEvent();
        searchResultClickEvent.LJLJL("click_publish");
        C1208870hSE c1208870hSE = (C1208870hSE) ((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).b;
        String simpleName = null;
        if (c1208870hSE != null) {
            map = c1208870hSE.i;
        } else {
            map = null;
        }
        searchResultClickEvent.LJJIIZ(map);
        C1208870hSE c1208870hSE2 = (C1208870hSE) ((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).b;
        if (c1208870hSE2 != null) {
            map2 = c1208870hSE2.h;
        } else {
            map2 = null;
        }
        searchResultClickEvent.LJJ(map2, false);
        searchResultClickEvent.post();
        InterfaceC1208200hR9 interfaceC1208200hR9 = ((C1208870hSE) aCListenerS27S0300000_26.l1).c;
        if (interfaceC1208200hR9 != null) {
            interfaceC1208200hR9.LJIIJ((String) ((Ref.ObjectRef) aCListenerS27S0300000_26.l2).element, OperationType.PUBLISH, new C1207810hQW("click_bottom_publish"));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS27S0300000_26.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.ope3.pre.AiOperationHandlePresenter$setViewClickListeners$6", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_operation_presenter_AiOperationHandlePresenter$setViewClickListeners$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$11(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        Map<String, Object> map;
        Map<String, Object> map2;
        aCListenerS27S0300000_26.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Handler: onDeepReAnswerClick, identity=");
        sb.append(((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).V());
        C1200500hEj.LJII("AiComponentOperation", StringBuilderCache.release(sb));
        C1208870hSE c1208870hSE = (C1208870hSE) aCListenerS27S0300000_26.l1;
        InterfaceC1208200hR9 interfaceC1208200hR9 = c1208870hSE.c;
        String simpleName = null;
        if (interfaceC1208200hR9 != null) {
            interfaceC1208200hR9.LJIIJ((String) ((Ref.ObjectRef) aCListenerS27S0300000_26.l2).element, OperationType.DEEP_RE_ANSWER, new C1207870hQc(Boolean.TRUE, null, c1208870hSE.g, 4));
        }
        SearchResultClickEvent searchResultClickEvent = new SearchResultClickEvent();
        searchResultClickEvent.LJLJL("click_deepthink");
        C1208870hSE c1208870hSE2 = (C1208870hSE) ((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).b;
        if (c1208870hSE2 != null) {
            map = c1208870hSE2.i;
        } else {
            map = null;
        }
        searchResultClickEvent.LJJIIZ(map);
        C1208870hSE c1208870hSE3 = (C1208870hSE) ((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).b;
        if (c1208870hSE3 != null) {
            map2 = c1208870hSE3.h;
        } else {
            map2 = null;
        }
        searchResultClickEvent.LJJ(map2, false);
        searchResultClickEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS27S0300000_26.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.ope3.pre.AiOperationHandlePresenter$setViewClickListeners$7", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_operation_presenter_AiOperationHandlePresenter$setViewClickListeners$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$12(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        Map mapMapOf;
        Map<String, Object> map;
        Map<String, Object> map2;
        aCListenerS27S0300000_26.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Handler: onDownloadClicked, identity=");
        sb.append(((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).V());
        C1200500hEj.LJII("AiComponentOperation", StringBuilderCache.release(sb));
        String simpleName = null;
        if (((C1208690hRw) ((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).e).d) {
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, "canvas"));
        } else {
            mapMapOf = null;
        }
        InterfaceC1208200hR9 interfaceC1208200hR9 = ((C1208870hSE) aCListenerS27S0300000_26.l1).c;
        if (interfaceC1208200hR9 != null) {
            interfaceC1208200hR9.LJIIJ((String) ((Ref.ObjectRef) aCListenerS27S0300000_26.l2).element, OperationType.DOWNLOAD, new C371701Ps(mapMapOf));
        }
        SearchResultClickEvent searchResultClickEvent = new SearchResultClickEvent();
        searchResultClickEvent.LJLJL("click_download");
        C1208870hSE c1208870hSE = (C1208870hSE) ((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).b;
        if (c1208870hSE != null) {
            map = c1208870hSE.j;
        } else {
            map = null;
        }
        searchResultClickEvent.LJJIIZ(map);
        C1208870hSE c1208870hSE2 = (C1208870hSE) ((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).b;
        if (c1208870hSE2 != null) {
            map2 = c1208870hSE2.h;
        } else {
            map2 = null;
        }
        searchResultClickEvent.LJJ(map2, false);
        searchResultClickEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS27S0300000_26.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.ope3.pre.AiOperationHandlePresenter$setViewClickListeners$8", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_operation_presenter_AiOperationHandlePresenter$setViewClickListeners$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        Object data;
        FusionCardData fusionCardData;
        Object data2;
        SearchAIData searchAIData;
        String jumpSchema;
        Object objCreateFailure;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS27S0300000_26.l0)) {
            C1207650hQG c1207650hQG = (C1207650hQG) aCListenerS27S0300000_26.l1;
            FeedStructModel feedStructModel = (FeedStructModel) aCListenerS27S0300000_26.l2;
            c1207650hQG.getClass();
            BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
            if (businessDataItem != null) {
                data = businessDataItem.getData();
            } else {
                data = null;
            }
            if (data instanceof FusionCardData) {
                fusionCardData = (FusionCardData) data;
            } else {
                fusionCardData = null;
            }
            if (fusionCardData != null && (searchAIData = fusionCardData.getSearchAIData()) != null && (jumpSchema = searchAIData.getJumpSchema()) != null) {
                if (StringsKt__StringsKt.isBlank(jumpSchema)) {
                    C1200500hEj.LJIIIIZZ("SearchAiFoldViewModule", "jumpAiBot, schema is Blank!");
                } else {
                    try {
                        objCreateFailure = Uri.parse(jumpSchema);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.con.mod.foldview.SearchAiFoldViewModule$AiFoldViewListener", "jumpAiBot", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    SmartRouter.buildRoute(c1207650hQG.LIZ.LIZJ, String.valueOf(objCreateFailure)).open();
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("jumpAiBot, can't get jumpSchema, data: ");
                BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
                if (businessDataItem2 != null) {
                    data2 = businessDataItem2.getData();
                } else {
                    data2 = null;
                }
                sb.append(data2);
                C1200500hEj.LJIIIIZZ("SearchAiFoldViewModule", StringBuilderCache.release(sb));
            }
            new AiTop1FoldViewClickEvent((FeedStructModel) aCListenerS27S0300000_26.l2, "click_view_more").post();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS27S0300000_26.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.mod.foldview.SearchAiFoldViewModule$AiFoldViewListener$onAddFoldView$lambda$1$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_container_module_foldview_SearchAiFoldViewModule$AiFoldViewListener$onAddFoldView$lambda$1$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        String simpleName;
        AbstractC20195513tO abstractC20195513tO = (AbstractC20195513tO) aCListenerS27S0300000_26.l0;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("enter_from", "listen_video");
        pairArr[1] = TuplesKt.to("listen_biz_type", "listen_list");
        String str = ((ListenAwemeFragment) aCListenerS27S0300000_26.l1).zV().a.s;
        if (str == null) {
            str = "";
        }
        pairArr[2] = TuplesKt.to("previous_page", str);
        abstractC20195513tO.qU(MapsKt__MapsKt.hashMapOf(pairArr));
        ((DmtStatusView) aCListenerS27S0300000_26.l2).showLoading();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0300000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.v.ListenAwemeFragment$onViewCreated$3$1$1", "com_ss_android_ugc_aweme_listen_v2_view_ListenAwemeFragment$onViewCreated$3$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$4(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        SwitchButtonTabConfig switchButtonTabConfigW;
        List<SwitchButtonConfig> switcherButtons;
        Object next;
        String foldId;
        String strV;
        InterfaceC1208200hR9 interfaceC1208200hR9;
        String str;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS27S0300000_26.l0) && (switchButtonTabConfigW = ((AiCanvasSwitchPresenter) aCListenerS27S0300000_26.l1).W()) != null && (switcherButtons = switchButtonTabConfigW.getSwitcherButtons()) != null) {
            Iterator<T> it = switcherButtons.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((SwitchButtonConfig) next).getName(), ((TextView) aCListenerS27S0300000_26.l2).getText())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            SwitchButtonConfig switchButtonConfig = (SwitchButtonConfig) next;
            if (switchButtonConfig != null && (foldId = switchButtonConfig.getFoldId()) != null && (strV = ((AiCanvasSwitchPresenter) aCListenerS27S0300000_26.l1).V()) != null && !Intrinsics.areEqual(strV, foldId)) {
                C1208520hRf c1208520hRf = (C1208520hRf) ((AiCanvasSwitchPresenter) aCListenerS27S0300000_26.l1).b;
                if (c1208520hRf != null && (interfaceC1208200hR9 = c1208520hRf.LIZIZ) != null) {
                    AiCardClientDataHolder aiCardClientDataHolder = c1208520hRf.LIZ;
                    if (aiCardClientDataHolder == null || (str = aiCardClientDataHolder.c) == null) {
                        str = "";
                    }
                    interfaceC1208200hR9.LJIIJ(str, OperationType.SWITCH_CANVAS, new C897730Z3o(strV, foldId));
                }
                ((AiCanvasSwitchPresenter) aCListenerS27S0300000_26.l1).Y(false);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0300000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.can1.pre.AiCanvasSwitchPresenter$innerBind$lambda$7$lambda$3$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_canvas_presenter_AiCanvasSwitchPresenter$innerBind$lambda$7$lambda$3$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$5(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        SwitchButtonTabConfig switchButtonTabConfigW;
        List<SwitchButtonConfig> switcherButtons;
        Object next;
        String foldId;
        String strV;
        InterfaceC1208200hR9 interfaceC1208200hR9;
        String str;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS27S0300000_26.l0) && (switchButtonTabConfigW = ((AiCanvasSwitchPresenter) aCListenerS27S0300000_26.l1).W()) != null && (switcherButtons = switchButtonTabConfigW.getSwitcherButtons()) != null) {
            Iterator<T> it = switcherButtons.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((SwitchButtonConfig) next).getName(), ((TextView) aCListenerS27S0300000_26.l2).getText())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            SwitchButtonConfig switchButtonConfig = (SwitchButtonConfig) next;
            if (switchButtonConfig != null && (foldId = switchButtonConfig.getFoldId()) != null && (strV = ((AiCanvasSwitchPresenter) aCListenerS27S0300000_26.l1).V()) != null && !Intrinsics.areEqual(strV, foldId)) {
                C1208520hRf c1208520hRf = (C1208520hRf) ((AiCanvasSwitchPresenter) aCListenerS27S0300000_26.l1).b;
                if (c1208520hRf != null && (interfaceC1208200hR9 = c1208520hRf.LIZIZ) != null) {
                    AiCardClientDataHolder aiCardClientDataHolder = c1208520hRf.LIZ;
                    if (aiCardClientDataHolder == null || (str = aiCardClientDataHolder.c) == null) {
                        str = "";
                    }
                    interfaceC1208200hR9.LJIIJ(str, OperationType.SWITCH_CANVAS, new C897730Z3o(strV, foldId));
                }
                ((AiCanvasSwitchPresenter) aCListenerS27S0300000_26.l1).Y(false);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0300000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.can1.pre.AiCanvasSwitchPresenter$innerBind$lambda$7$lambda$6$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_canvas_presenter_AiCanvasSwitchPresenter$innerBind$lambda$7$lambda$6$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$6(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        Map<String, Object> map;
        Map<String, Object> map2;
        aCListenerS27S0300000_26.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Handler: onCopyClick, identity=");
        sb.append(((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).V());
        C1200500hEj.LJII("AiComponentOperation", StringBuilderCache.release(sb));
        InterfaceC1208200hR9 interfaceC1208200hR9 = ((C1208870hSE) aCListenerS27S0300000_26.l1).c;
        String simpleName = null;
        if (interfaceC1208200hR9 != null) {
            interfaceC1208200hR9.LJIIJ((String) ((Ref.ObjectRef) aCListenerS27S0300000_26.l2).element, OperationType.COPY, null);
        }
        SearchResultClickEvent searchResultClickEvent = new SearchResultClickEvent();
        searchResultClickEvent.LJLJL("click_copy");
        C1208870hSE c1208870hSE = (C1208870hSE) ((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).b;
        if (c1208870hSE != null) {
            map = c1208870hSE.i;
        } else {
            map = null;
        }
        searchResultClickEvent.LJJIIZ(map);
        C1208870hSE c1208870hSE2 = (C1208870hSE) ((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).b;
        if (c1208870hSE2 != null) {
            map2 = c1208870hSE2.h;
        } else {
            map2 = null;
        }
        searchResultClickEvent.LJJ(map2, false);
        searchResultClickEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS27S0300000_26.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.ope3.pre.AiOperationHandlePresenter$setViewClickListeners$2", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_operation_presenter_AiOperationHandlePresenter$setViewClickListeners$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$8(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        Map mapMapOf;
        Map<String, Object> map;
        Map<String, Object> map2;
        aCListenerS27S0300000_26.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Handler: onShareClick, identity=");
        sb.append(((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).V());
        C1200500hEj.LJII("AiComponentOperation", StringBuilderCache.release(sb));
        String simpleName = null;
        if (((C1208690hRw) ((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).e).d) {
            mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, "canvas"));
        } else {
            mapMapOf = null;
        }
        InterfaceC1208200hR9 interfaceC1208200hR9 = ((C1208870hSE) aCListenerS27S0300000_26.l1).c;
        if (interfaceC1208200hR9 != null) {
            interfaceC1208200hR9.LJIIJ((String) ((Ref.ObjectRef) aCListenerS27S0300000_26.l2).element, OperationType.SHARE, new C0UTS(((C1208690hRw) ((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).e).c, (Map<String, String>) mapMapOf));
        }
        SearchResultClickEvent searchResultClickEvent = new SearchResultClickEvent();
        searchResultClickEvent.LJLJL("click_share");
        C1208870hSE c1208870hSE = (C1208870hSE) ((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).b;
        if (c1208870hSE != null) {
            map = c1208870hSE.j;
        } else {
            map = null;
        }
        searchResultClickEvent.LJJIIZ(map);
        C1208870hSE c1208870hSE2 = (C1208870hSE) ((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).b;
        if (c1208870hSE2 != null) {
            map2 = c1208870hSE2.h;
        } else {
            map2 = null;
        }
        searchResultClickEvent.LJJ(map2, false);
        searchResultClickEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS27S0300000_26.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.ope3.pre.AiOperationHandlePresenter$setViewClickListeners$4", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_operation_presenter_AiOperationHandlePresenter$setViewClickListeners$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$9(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        Map<String, Object> map;
        Map<String, Object> map2;
        aCListenerS27S0300000_26.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Handler: onReAnswerClick, identity=");
        sb.append(((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).V());
        C1200500hEj.LJII("AiComponentOperation", StringBuilderCache.release(sb));
        C1208870hSE c1208870hSE = (C1208870hSE) aCListenerS27S0300000_26.l1;
        InterfaceC1208200hR9 interfaceC1208200hR9 = c1208870hSE.c;
        String simpleName = null;
        if (interfaceC1208200hR9 != null) {
            interfaceC1208200hR9.LJIIJ((String) ((Ref.ObjectRef) aCListenerS27S0300000_26.l2).element, OperationType.RE_ANSWER, new C1207870hQc(null, c1208870hSE.f, null, 10));
        }
        SearchResultClickEvent searchResultClickEvent = new SearchResultClickEvent();
        searchResultClickEvent.LJLJL("click_repeat_answer");
        C1208870hSE c1208870hSE2 = (C1208870hSE) ((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).b;
        if (c1208870hSE2 != null) {
            map = c1208870hSE2.i;
        } else {
            map = null;
        }
        searchResultClickEvent.LJJIIZ(map);
        C1208870hSE c1208870hSE3 = (C1208870hSE) ((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).b;
        if (c1208870hSE3 != null) {
            map2 = c1208870hSE3.h;
        } else {
            map2 = null;
        }
        searchResultClickEvent.LJJ(map2, false);
        searchResultClickEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS27S0300000_26.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.ope3.pre.AiOperationHandlePresenter$setViewClickListeners$5", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_operation_presenter_AiOperationHandlePresenter$setViewClickListeners$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        SearchCommonMobParam searchCommonMobParamLIZ;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        C1184490gou c1184490gou = (C1184490gou) aCListenerS27S0300000_26.l0;
        PoiOptionStruct poiOptionStruct = c1184490gou.f3013m;
        String simpleName = null;
        if (poiOptionStruct != null) {
            InterfaceC1184520gox interfaceC1184520gox = (InterfaceC1184520gox) aCListenerS27S0300000_26.l1;
            InterfaceC1184530goy interfaceC1184530goy = (InterfaceC1184530goy) aCListenerS27S0300000_26.l2;
            if (C0B8A.LIZ()) {
                TextView textView = c1184490gou.n;
                Intrinsics.checkNotNullExpressionValue(textView, "access$getTitle$p(...)");
                SmartImageView smartImageView = c1184490gou.o;
                Intrinsics.checkNotNullExpressionValue(smartImageView, "access$getIcon$p(...)");
                interfaceC1184520gox.LIZ(textView, smartImageView, poiOptionStruct, c1184490gou.j);
                TextView textView2 = c1184490gou.n;
                Intrinsics.checkNotNullExpressionValue(textView2, "access$getTitle$p(...)");
                c1184490gou.u2(textView2, !poiOptionStruct.isSelected);
                SmartImageView smartImageView2 = c1184490gou.o;
                Intrinsics.checkNotNullExpressionValue(smartImageView2, "access$getIcon$p(...)");
                C1184480got.t2(smartImageView2, poiOptionStruct, !poiOptionStruct.isSelected);
                PoiClassFilterOptionStruct poiClassFilterOptionStruct = c1184490gou.h;
                if (poiClassFilterOptionStruct != null && (str8 = poiClassFilterOptionStruct.name) != null) {
                    interfaceC1184530goy.LJJIIZI(str8, poiOptionStruct);
                }
                ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
                if (iSearchCommonMobParamProviderLIZ != null) {
                    searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ();
                } else {
                    searchCommonMobParamLIZ = null;
                }
                ClickSearchFilterMobEvent clickSearchFilterMobEvent = new ClickSearchFilterMobEvent();
                clickSearchFilterMobEvent.LJLIIIL("experience");
                if (searchCommonMobParamLIZ != null) {
                    str = searchCommonMobParamLIZ.LIZIZ;
                } else {
                    str = null;
                }
                clickSearchFilterMobEvent.LJJZ(str);
                C882420Ycn c882420Ycn = C1972707hK.LIZ;
                if (searchCommonMobParamLIZ != null) {
                    str2 = searchCommonMobParamLIZ.LIZ;
                } else {
                    str2 = null;
                }
                clickSearchFilterMobEvent.LJJLIIIJL(c882420Ycn.LJFF(str2));
                if (searchCommonMobParamLIZ != null) {
                    str3 = searchCommonMobParamLIZ.LIZ;
                } else {
                    str3 = null;
                }
                clickSearchFilterMobEvent.LJJLL(str3);
                clickSearchFilterMobEvent.LJJLIIIJ(c1184490gou.LJJJIL().LJIILJJIL);
                clickSearchFilterMobEvent.post();
                ChooseSearchFilterMobEvent chooseSearchFilterMobEvent = new ChooseSearchFilterMobEvent();
                chooseSearchFilterMobEvent.LJLIIIL("experience");
                if (searchCommonMobParamLIZ != null) {
                    str4 = searchCommonMobParamLIZ.LIZIZ;
                } else {
                    str4 = null;
                }
                chooseSearchFilterMobEvent.LJJZ(str4);
                if (searchCommonMobParamLIZ != null) {
                    str5 = searchCommonMobParamLIZ.LIZ;
                } else {
                    str5 = null;
                }
                chooseSearchFilterMobEvent.LJJLIIIJL(c882420Ycn.LJFF(str5));
                if (searchCommonMobParamLIZ != null) {
                    str6 = searchCommonMobParamLIZ.LIZ;
                } else {
                    str6 = null;
                }
                chooseSearchFilterMobEvent.LJJLL(str6);
                chooseSearchFilterMobEvent.LJJI("filter_type", c1184490gou.k);
                if (C1183620gnV.LJFF) {
                    str7 = c1184490gou.l;
                } else {
                    str7 = "type_all";
                }
                chooseSearchFilterMobEvent.LJJI("filter_option", str7);
                chooseSearchFilterMobEvent.LJJLIIIJ(c1184490gou.LJJJIL().LJIILJJIL);
                chooseSearchFilterMobEvent.post();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0300000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.exp2.ExperienceFilterAdapter$ExperienceFilterReverseViewHolder$1", "com_ss_android_ugc_aweme_discover_ui_feedcontainer_experience_ExperienceFilterAdapter$ExperienceFilterReverseViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        String enterFrom;
        String str;
        String enterMethod;
        AiContainerScene aiContainerScene;
        C1202560hI3 c1202560hI3Yk1;
        EnterMobParams enterMobParams;
        C1202560hI3 c1202560hI3Yk12;
        EnterMobParams enterMobParams2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS27S0300000_26.l0)) {
            SearchAiVideoCoverCard searchAiVideoCoverCard = (SearchAiVideoCoverCard) aCListenerS27S0300000_26.l1;
            String str2 = ((C1203410hJQ) aCListenerS27S0300000_26.l2).a;
            searchAiVideoCoverCard.getClass();
            if (str2 != null && str2.length() != 0) {
                Bundle bundle = new Bundle();
                bundle.putString("id", str2);
                bundle.putString("enter_from", "search_result");
                bundle.putString("is_fullscreen", ProfileManager.VERSION);
                HashMap map = new HashMap();
                map.put("enter_from", "search_result");
                map.put("token_type", "ai_video_bring");
                bundle.putString("search_params", GsonUtil.toJson(map));
                C0YXW c0yxwLIZIZ = SearchRouter.LIZIZ(SearchRouter.LIZ, searchAiVideoCoverCard.getContext().LIZJ);
                c0yxwLIZIZ.LIZIZ(bundle);
                c0yxwLIZIZ.LIZ();
                Context context = searchAiVideoCoverCard.getContext().LIZJ;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                C1200530hEm c1200530hEmLIZ = C895680YyB.LIZ((FragmentActivity) context);
                Context context2 = searchAiVideoCoverCard.getContext().LIZJ;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                C1201570hGS c1201570hGSLIZ = C0KIM.LIZ((FragmentActivity) context2);
                SearchAiPageClickEvent searchAiPageClickEvent = new SearchAiPageClickEvent();
                searchAiPageClickEvent.LJLJL("click_video_bring");
                if (c1200530hEmLIZ != null && (c1202560hI3Yk12 = c1200530hEmLIZ.Yk1()) != null && (enterMobParams2 = c1202560hI3Yk12.LIZ) != null) {
                    enterFrom = enterMobParams2.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                searchAiPageClickEvent.LJJIJIIJI(enterFrom);
                if (c1201570hGSLIZ != null) {
                    str = c1201570hGSLIZ.c;
                } else {
                    str = null;
                }
                searchAiPageClickEvent.LJJZ(str);
                if (c1200530hEmLIZ != null && (c1202560hI3Yk1 = c1200530hEmLIZ.Yk1()) != null && (enterMobParams = c1202560hI3Yk1.LIZ) != null) {
                    enterMethod = enterMobParams.getEnterMethod();
                } else {
                    enterMethod = null;
                }
                searchAiPageClickEvent.LJJJLZIJ(enterMethod);
                C896600Yzf c896600Yzf = (C896600Yzf) searchAiVideoCoverCard.getContext().LIZLLL(C896600Yzf.class);
                if (c896600Yzf != null) {
                    aiContainerScene = c896600Yzf.LIZIZ;
                } else {
                    aiContainerScene = null;
                }
                C1207490hQ0.LIZIZ(searchAiPageClickEvent, aiContainerScene);
                searchAiPageClickEvent.post();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0300000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.car.SearchAiVideoCoverCard$onBindData$1$3$onComplete$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_container_card_SearchAiVideoCoverCard$onBindData$1$3$onComplete$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        Context context;
        PhotoEnterModel photoEnterModel;
        String productId;
        String productId2;
        String searchEntrance;
        String searchEnterFrom;
        ShareViewHolder shareViewHolder = (ShareViewHolder) aCListenerS27S0300000_26.l0;
        InterfaceC1199770hDY interfaceC1199770hDY = (InterfaceC1199770hDY) aCListenerS27S0300000_26.l1;
        shareViewHolder.getClass();
        int iId = interfaceC1199770hDY.id();
        String simpleName = null;
        if (iId != 1) {
            if (iId != 2) {
                if (iId == 3) {
                    shareViewHolder.h2(new ALambdaS551S0200000_26(shareViewHolder, interfaceC1199770hDY, 65));
                }
            } else {
                shareViewHolder.h2(new ALambdaS551S0200000_26(shareViewHolder, interfaceC1199770hDY, 64));
            }
        } else {
            String strSchema = interfaceC1199770hDY.schema();
            if (strSchema != null) {
                if (interfaceC1199770hDY.id() == 1 && (photoEnterModel = shareViewHolder.d) != null && (productId = photoEnterModel.getProductId()) != null && StringExtKt.isNotNullOrEmpty(productId)) {
                    PhotoEnterModel photoEnterModel2 = shareViewHolder.d;
                    if (photoEnterModel2 == null || (productId2 = photoEnterModel2.getProductId()) == null) {
                        productId2 = "";
                    }
                    StringsKt__StringsJVMKt.replace$default(strSchema, "cpromotion_id", productId2, false, 4, (Object) null);
                }
                View view2 = shareViewHolder.itemView;
                if (view2 != null) {
                    context = view2.getContext();
                } else {
                    context = null;
                }
                SmartRouter.buildRoute(context, strSchema).open();
            }
        }
        ShotPanelMobEvent shotPanelMobEvent = new ShotPanelMobEvent("ecom_screen_shot_panel_button_click");
        PhotoEnterModel photoEnterModel3 = (PhotoEnterModel) aCListenerS27S0300000_26.l2;
        if (photoEnterModel3 != null) {
            searchEntrance = photoEnterModel3.getSearchEntrance();
        } else {
            searchEntrance = null;
        }
        shotPanelMobEvent.LJJI("search_entrance", searchEntrance);
        PhotoEnterModel photoEnterModel4 = (PhotoEnterModel) aCListenerS27S0300000_26.l2;
        if (photoEnterModel4 != null) {
            searchEnterFrom = photoEnterModel4.getSearchEnterFrom();
        } else {
            searchEnterFrom = null;
        }
        shotPanelMobEvent.LJJIJIIJI(searchEnterFrom);
        shotPanelMobEvent.LJJI("button_type", ((InterfaceC1199770hDY) aCListenerS27S0300000_26.l1).LIZ());
        shotPanelMobEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0300000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.sha.hol.ShareViewHolder$bind$1", "com_ss_android_ugc_aweme_search_vision_share_holder_ShareViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        String aid;
        String str;
        DetailPagePanelParams detailPagePanelParams;
        String simpleName = null;
        if (!com.im.infra.utils.NoDoubleClickUtils.isDoubleClick((View) aCListenerS27S0300000_26.l0)) {
            C1225260hsf c1225260hsf = (C1225260hsf) aCListenerS27S0300000_26.l1;
            QModel qModel = (QModel) aCListenerS27S0300000_26.l2;
            c1225260hsf.getClass();
            Uri.Builder builderBuildUpon = Uri.parse("snssdk568863://update_ug_info").buildUpon();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("ug_source_type", "related_jingxuan_anchor");
            Aweme awemeLJJIJLIJ = c1225260hsf.LJJIJLIJ();
            if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
                aid = "";
            }
            jsonObject.addProperty("gid", aid);
            jsonObject.addProperty("aweme_uid", AccountService.LIZLLL().userService().getCurUserId());
            if (AccountService.LIZLLL().userService().isLogin()) {
                str = "12";
            } else {
                str = "14";
            }
            jsonObject.addProperty("aweme_ut", str);
            jsonObject.addProperty("timestamp", Long.valueOf(System.currentTimeMillis()));
            String string = jsonObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String string2 = builderBuildUpon.appendQueryParameter("ug_recommed_info", string).build().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            if (ThirdApkUtils.isAppInstall(C440190H7u.LIZ, "com.ss.android.yumme.video")) {
                C1280340jJV.LIZ("bpea-related_video_jump_jingxuan", string2, "50594923a");
            } else {
                C1280340jJV.LIZIZ("bpea-related_video_jump_jingxuan", string2, "50594923a");
            }
            if ((qModel instanceof DetailPagePanelParams) && (detailPagePanelParams = (DetailPagePanelParams) qModel) != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                c1225260hsf.LJJJLL(eventMapBuilderNewBuilder, detailPagePanelParams);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("recommend_featured_entrance_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPJXAnchorPresenter", "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPJXAnchorPresenter", "mobAnchorClick", "(Lcom/ss/android/ugc/aweme/feed/detail_page_panel/model/DetailPagePanelParams;)V", "0");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0300000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.q.pre.DPPJXAnchorPresenter$onSyncBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_detail_page_panel_quick_presenter_DPPJXAnchorPresenter$onSyncBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$7(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        VoiceOperationType voiceOperationType;
        Map<String, Object> map;
        Map<String, Object> map2;
        Map<String, Object> map3;
        Map<String, Object> map4;
        Map<String, Object> map5;
        InterfaceC1208200hR9 interfaceC1208200hR9;
        aCListenerS27S0300000_26.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Handler: onVoiceClick, identity=");
        sb.append(((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).V());
        C1200500hEj.LJII("AiComponentOperation", StringBuilderCache.release(sb));
        AiOperationHandlePresenter aiOperationHandlePresenter = (AiOperationHandlePresenter) aCListenerS27S0300000_26.l0;
        String str = (String) ((Ref.ObjectRef) aCListenerS27S0300000_26.l1).element;
        C1208870hSE c1208870hSE = (C1208870hSE) aiOperationHandlePresenter.b;
        if (c1208870hSE != null && (interfaceC1208200hR9 = c1208870hSE.c) != null && interfaceC1208200hR9.LJIIIIZZ(str)) {
            voiceOperationType = VoiceOperationType.STOP;
        } else {
            voiceOperationType = VoiceOperationType.PLAY;
        }
        InterfaceC1208200hR9 interfaceC1208200hR92 = ((C1208870hSE) aCListenerS27S0300000_26.l2).c;
        String simpleName = null;
        if (interfaceC1208200hR92 != null) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aCListenerS27S0300000_26.l1;
            AiOperationHandlePresenter aiOperationHandlePresenter2 = (AiOperationHandlePresenter) aCListenerS27S0300000_26.l0;
            String str2 = (String) objectRef.element;
            OperationType operationType = OperationType.VOICE;
            C1208870hSE c1208870hSE2 = (C1208870hSE) aiOperationHandlePresenter2.b;
            if (c1208870hSE2 != null) {
                map5 = c1208870hSE2.h;
            } else {
                map5 = null;
            }
            interfaceC1208200hR92.LJIIJ(str2, operationType, new C0UTQ(voiceOperationType, map5));
        }
        if (voiceOperationType == VoiceOperationType.PLAY) {
            SearchResultClickEvent searchResultClickEvent = new SearchResultClickEvent();
            searchResultClickEvent.LJLJL("click_read");
            C1208870hSE c1208870hSE3 = (C1208870hSE) ((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).b;
            if (c1208870hSE3 != null) {
                map3 = c1208870hSE3.i;
            } else {
                map3 = null;
            }
            searchResultClickEvent.LJJIIZ(map3);
            C1208870hSE c1208870hSE4 = (C1208870hSE) ((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).b;
            if (c1208870hSE4 != null) {
                map4 = c1208870hSE4.h;
            } else {
                map4 = null;
            }
            searchResultClickEvent.LJJ(map4, false);
            searchResultClickEvent.post();
        } else {
            SearchResultClickEvent searchResultClickEvent2 = new SearchResultClickEvent();
            searchResultClickEvent2.LJLJL("click_read_cancel");
            C1208870hSE c1208870hSE5 = (C1208870hSE) ((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).b;
            if (c1208870hSE5 != null) {
                map = c1208870hSE5.i;
            } else {
                map = null;
            }
            searchResultClickEvent2.LJJIIZ(map);
            C1208870hSE c1208870hSE6 = (C1208870hSE) ((AiOperationHandlePresenter) aCListenerS27S0300000_26.l0).b;
            if (c1208870hSE6 != null) {
                map2 = c1208870hSE6.h;
            } else {
                map2 = null;
            }
            searchResultClickEvent2.LJJ(map2, false);
            searchResultClickEvent2.post();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS27S0300000_26.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.ope3.pre.AiOperationHandlePresenter$setViewClickListeners$3", "com_ss_android_ugc_aweme_search_ai_commonbiz_component_operation_presenter_AiOperationHandlePresenter$setViewClickListeners$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        String aid;
        String simpleName;
        PopupWindow popupWindow = ((C1226170hu8) aCListenerS27S0300000_26.l0).LIZIZ;
        if (popupWindow != null && popupWindow.isShowing() && 1 != 0) {
            PopupWindow popupWindow2 = ((C1226170hu8) aCListenerS27S0300000_26.l0).LIZIZ;
            if (popupWindow2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow2);
            }
            C1226170hu8 c1226170hu8 = (C1226170hu8) aCListenerS27S0300000_26.l0;
            c1226170hu8.LIZIZ = null;
            c1226170hu8.LIZJ = null;
            c1226170hu8.LIZLLL = null;
            c1226170hu8.LJ = null;
        } else {
            final C1226170hu8 c1226170hu82 = (C1226170hu8) aCListenerS27S0300000_26.l0;
            final Activity activity = (Activity) aCListenerS27S0300000_26.l1;
            InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) aCListenerS27S0300000_26.l2;
            c1226170hu82.getClass();
            LinearLayout linearLayout = new LinearLayout(activity);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-1, -1));
            linearLayout.setOrientation(1);
            RelativeLayout relativeLayout = new RelativeLayout(activity);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new ViewGroup.MarginLayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            relativeLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCFFFFFF"));
            Spinner spinner = new Spinner(activity);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(9);
            layoutParams.addRule(15);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(spinner, layoutParams);
            spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(activity, R.layout.simple_spinner_dropdown_item, new String[]{"ALL", "PRE_CREATE", "PITAYA"}));
            spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: X.0hu7
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public final void onNothingSelected(AdapterView<?> adapterView) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public final void onItemSelected(AdapterView<?> adapterView, View view2, int i, long j) {
                    C1226170hu8 c1226170hu83 = c1226170hu82;
                    c1226170hu83.LJII = i;
                    c1226170hu83.LJ(null, null);
                }
            });
            c1226170hu82.LJ = spinner;
            ImageView imageView = new ImageView(activity);
            float f = 30;
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            layoutParams2.addRule(11);
            layoutParams2.addRule(15);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
            imageView.setImageResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f082f62);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: X.0598
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, AnonymousClass0598.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(AnonymousClass0598 anonymousClass0598, View view2) {
                    C1226170hu8 c1226170hu83 = c1226170hu82;
                    int i = c1226170hu83.LJII;
                    if (i == 0) {
                        Iterator it = ((LinkedHashMap) c1226170hu83.LJI).entrySet().iterator();
                        while (it.hasNext()) {
                            ((List) ((Map.Entry) it.next()).getValue()).clear();
                        }
                        ((ArrayList) c1226170hu83.LJFF).clear();
                    } else {
                        c1226170hu83.LIZIZ(i).clear();
                        ((ArrayList) c1226170hu83.LJFF).clear();
                    }
                    String simpleName2 = null;
                    c1226170hu83.LJ(null, null);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass0598.toString());
                            sb.append(',');
                            if (view2 != null) {
                                simpleName2 = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName2);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.tem.tes.AlienCardTemplateLocalTestTool$createPopupWindow$delete$1$2", "com_ss_android_ugc_aweme_feed_alien_card_template_test_AlienCardTemplateLocalTestTool$createPopupWindow$delete$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            TextView textView = new TextView(activity);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-1, -2));
            textView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCFFFFFF"));
            textView.setGravity(17);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aid: ");
            Aweme currentItem = interfaceC1659530tB6.feedDataContext().getCurrentItem();
            if (currentItem != null) {
                aid = currentItem.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            textView.setText(StringBuilderCache.release(sb));
            textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            c1226170hu82.LIZLLL = textView;
            RecyclerView recyclerView = new RecyclerView(activity);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, new ViewGroup.MarginLayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 300, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            recyclerView.setLayoutManager(new LinearLayoutManager(activity, 1, false));
            final List<String> list = c1226170hu82.LJFF;
            recyclerView.setAdapter(new RecyclerView.Adapter<C989803nB>(activity, list) { // from class: X.03nA
                public final Context a;
                public final List<String> b;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.b.size();
                }

                {
                    Intrinsics.checkNotNullParameter(activity, "context");
                    Intrinsics.checkNotNullParameter(list, "list");
                    this.a = activity;
                    this.b = list;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                    C989803nB holder = (C989803nB) viewHolder;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    holder.a.setText(this.b.get(i));
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    LinearLayout linearLayout2 = new LinearLayout(this.a);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new ViewGroup.LayoutParams(-1, -2));
                    linearLayout2.setOrientation(1);
                    TextView textView2 = new TextView(this.a);
                    textView2.setTextColor(-1);
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    textView2.setPadding(iRoundToInt, iRoundToInt, iRoundToInt, iRoundToInt);
                    View view2 = new View(this.a);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new ViewGroup.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                    view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#85FFFFFF"));
                    linearLayout2.addView(textView2);
                    linearLayout2.addView(view2);
                    return new C989803nB(linearLayout2, textView2);
                }
            });
            recyclerView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#85000000"));
            DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(activity, 1);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(2);
            gradientDrawable.setStroke(5, -1);
            dividerItemDecoration.setDrawable(gradientDrawable);
            recyclerView.addItemDecoration(dividerItemDecoration);
            c1226170hu82.LIZJ = recyclerView;
            relativeLayout.addView(c1226170hu82.LJ);
            relativeLayout.addView(imageView);
            linearLayout.addView(relativeLayout);
            linearLayout.addView(c1226170hu82.LIZLLL);
            linearLayout.addView(c1226170hu82.LIZJ);
            ((C1226170hu8) aCListenerS27S0300000_26.l0).LIZIZ = new PopupWindow(linearLayout, -1, -2);
            PopupWindow popupWindow3 = ((C1226170hu8) aCListenerS27S0300000_26.l0).LIZIZ;
            if (popupWindow3 != null) {
                popupWindow3.setOutsideTouchable(false);
            }
            PopupWindow popupWindow4 = ((C1226170hu8) aCListenerS27S0300000_26.l0).LIZIZ;
            if (popupWindow4 != null) {
                popupWindow4.setClippingEnabled(false);
            }
            PopupWindow popupWindow5 = ((C1226170hu8) aCListenerS27S0300000_26.l0).LIZIZ;
            if (popupWindow5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) aCListenerS27S0300000_26.l1).getWindow()), 0, 0, 100);
            }
            final C1226170hu8 c1226170hu83 = (C1226170hu8) aCListenerS27S0300000_26.l0;
            RecyclerView recyclerView2 = c1226170hu83.LIZJ;
            if (recyclerView2 != null) {
                TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.05Eq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int size = ((ArrayList) c1226170hu83.LJFF).size() - 1;
                        if (size < 0) {
                            size = 0;
                        }
                        try {
                            RecyclerView recyclerView3 = c1226170hu83.LIZJ;
                            if (recyclerView3 != null) {
                                recyclerView3.scrollToPosition(size);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.tem.tes.AlienCardTemplateLocalTestTool$initLogView$1$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            final C1226170hu8 c1226170hu84 = (C1226170hu8) aCListenerS27S0300000_26.l0;
            Spinner spinner2 = c1226170hu84.LJ;
            if (spinner2 != null) {
                TimonTransmit.android_view_View_post(spinner2, new Runnable() { // from class: X.0hu6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TextView textView2;
                        Spinner spinner3 = c1226170hu84.LJ;
                        if (spinner3 != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(spinner3, R.id.text1)) != null) {
                            textView2.setPadding(0, 0, 0, 0);
                        }
                    }
                });
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS27S0300000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.tem.tes.AlienCardTemplateLocalTestTool$initLogView$1$1", "com_ss_android_ugc_aweme_feed_alien_card_template_test_AlienCardTemplateLocalTestTool$initLogView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS27S0300000_26 aCListenerS27S0300000_26, View view) {
        C1202560hI3 c1202560hI3Yk1;
        String enterFrom;
        String enterFromSecond;
        String enterMethod;
        String enterType;
        String groupId;
        String enterFrom2;
        String enterFromSecond2;
        String enterMethod2;
        String enterType2;
        String groupId2;
        C1202560hI3 c1202560hI3Yk12;
        EnterMobParams enterMobParams;
        C1202560hI3 c1202560hI3Yk13;
        EnterMobParams enterMobParams2;
        C1202560hI3 c1202560hI3Yk14;
        EnterMobParams enterMobParams3;
        C1202560hI3 c1202560hI3Yk15;
        EnterMobParams enterMobParams4;
        C1202560hI3 c1202560hI3Yk16;
        EnterMobParams enterMobParams5;
        C1202560hI3 c1202560hI3Yk17;
        EnterMobParams enterMobParams6;
        C1202560hI3 c1202560hI3Yk18;
        EnterMobParams enterMobParams7;
        C1202560hI3 c1202560hI3Yk19;
        EnterMobParams enterMobParams8;
        C1202560hI3 c1202560hI3Yk110;
        EnterMobParams enterMobParams9;
        EnterMobParams enterMobParams10;
        AiLastHistoryAreaPresenter aiLastHistoryAreaPresenter = (AiLastHistoryAreaPresenter) aCListenerS27S0300000_26.l0;
        C1204620hLN c1204620hLN = (C1204620hLN) aCListenerS27S0300000_26.l1;
        LogPbBean logPbBean = (LogPbBean) aCListenerS27S0300000_26.l2;
        aiLastHistoryAreaPresenter.getClass();
        C1203820hK5 c1203820hK5 = new C1203820hK5(c1204620hLN.LIZIZ(), c1204620hLN.LIZJ(), null, false, false, 16);
        String strLIZJ = c1204620hLN.LIZJ();
        String str = "";
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        String strLIZ = c1204620hLN.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        C1200530hEm c1200530hEmB0 = aiLastHistoryAreaPresenter.b0();
        String simpleName = null;
        if (c1200530hEmB0 != null) {
            c1202560hI3Yk1 = c1200530hEmB0.Yk1();
        } else {
            c1202560hI3Yk1 = null;
        }
        SearchResultClickEvent searchResultClickEvent = new SearchResultClickEvent();
        if (c1202560hI3Yk1 != null && (enterMobParams10 = c1202560hI3Yk1.LIZ) != null) {
            enterFrom = enterMobParams10.getEnterFrom();
        } else {
            enterFrom = null;
        }
        searchResultClickEvent.LJJIJIIJI(enterFrom);
        searchResultClickEvent.LJLJL("click_ai_chat_history_button");
        searchResultClickEvent.LJJLIIIJL(GsonUtil.toJson(logPbBean));
        searchResultClickEvent.LJJLL(strLIZJ);
        searchResultClickEvent.LJJZ(strLIZ);
        searchResultClickEvent.LJLI("");
        searchResultClickEvent.LJJI("list_result_type", "ai_chat_history_button");
        searchResultClickEvent.LJJI("token_type", "ai_chat_integration");
        C1200530hEm c1200530hEmB02 = aiLastHistoryAreaPresenter.b0();
        if (c1200530hEmB02 != null && (c1202560hI3Yk110 = c1200530hEmB02.Yk1()) != null && (enterMobParams9 = c1202560hI3Yk110.LIZ) != null) {
            enterFromSecond = enterMobParams9.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        searchResultClickEvent.LJJJLL(enterFromSecond);
        C1200530hEm c1200530hEmB03 = aiLastHistoryAreaPresenter.b0();
        if (c1200530hEmB03 != null && (c1202560hI3Yk19 = c1200530hEmB03.Yk1()) != null && (enterMobParams8 = c1202560hI3Yk19.LIZ) != null) {
            enterMethod = enterMobParams8.getEnterMethod();
        } else {
            enterMethod = null;
        }
        searchResultClickEvent.LJJJLZIJ(enterMethod);
        C1200530hEm c1200530hEmB04 = aiLastHistoryAreaPresenter.b0();
        if (c1200530hEmB04 != null && (c1202560hI3Yk18 = c1200530hEmB04.Yk1()) != null && (enterMobParams7 = c1202560hI3Yk18.LIZ) != null) {
            enterType = enterMobParams7.getEnterType();
        } else {
            enterType = null;
        }
        searchResultClickEvent.LJJJZ(enterType);
        C1200530hEm c1200530hEmB05 = aiLastHistoryAreaPresenter.b0();
        if (c1200530hEmB05 != null && (c1202560hI3Yk17 = c1200530hEmB05.Yk1()) != null && (enterMobParams6 = c1202560hI3Yk17.LIZ) != null) {
            groupId = enterMobParams6.getGroupId();
        } else {
            groupId = null;
        }
        searchResultClickEvent.LJJIJIL(groupId);
        searchResultClickEvent.LJJIIJ("a1128.b91781.c520977.0");
        searchResultClickEvent.post();
        String strLIZ2 = c1204620hLN.LIZ();
        if (strLIZ2 == null) {
            strLIZ2 = "";
        }
        String strLIZJ2 = c1204620hLN.LIZJ();
        if (strLIZJ2 != null) {
            str = strLIZJ2;
        }
        SearchAiPageShowEvent searchAiPageShowEvent = new SearchAiPageShowEvent();
        C1200530hEm c1200530hEmB06 = aiLastHistoryAreaPresenter.b0();
        if (c1200530hEmB06 != null && (c1202560hI3Yk16 = c1200530hEmB06.Yk1()) != null && (enterMobParams5 = c1202560hI3Yk16.LIZ) != null) {
            enterFrom2 = enterMobParams5.getEnterFrom();
        } else {
            enterFrom2 = null;
        }
        searchAiPageShowEvent.LJJIJIIJI(enterFrom2);
        C1200530hEm c1200530hEmB07 = aiLastHistoryAreaPresenter.b0();
        if (c1200530hEmB07 != null && (c1202560hI3Yk15 = c1200530hEmB07.Yk1()) != null && (enterMobParams4 = c1202560hI3Yk15.LIZ) != null) {
            enterFromSecond2 = enterMobParams4.getEnterFromSecond();
        } else {
            enterFromSecond2 = null;
        }
        searchAiPageShowEvent.LJJJLL(enterFromSecond2);
        searchAiPageShowEvent.LJLJLLL("ai_chat");
        searchAiPageShowEvent.LJLL(str);
        searchAiPageShowEvent.LJLJL("click_ai_chat_history_button");
        C1200530hEm c1200530hEmB08 = aiLastHistoryAreaPresenter.b0();
        if (c1200530hEmB08 != null && (c1202560hI3Yk14 = c1200530hEmB08.Yk1()) != null && (enterMobParams3 = c1202560hI3Yk14.LIZ) != null) {
            enterMethod2 = enterMobParams3.getEnterMethod();
        } else {
            enterMethod2 = null;
        }
        searchAiPageShowEvent.LJJJLZIJ(enterMethod2);
        C1200530hEm c1200530hEmB09 = aiLastHistoryAreaPresenter.b0();
        if (c1200530hEmB09 != null && (c1202560hI3Yk13 = c1200530hEmB09.Yk1()) != null && (enterMobParams2 = c1202560hI3Yk13.LIZ) != null) {
            enterType2 = enterMobParams2.getEnterType();
        } else {
            enterType2 = null;
        }
        searchAiPageShowEvent.LJJJZ(enterType2);
        C1200530hEm c1200530hEmB010 = aiLastHistoryAreaPresenter.b0();
        if (c1200530hEmB010 != null && (c1202560hI3Yk12 = c1200530hEmB010.Yk1()) != null && (enterMobParams = c1202560hI3Yk12.LIZ) != null) {
            groupId2 = enterMobParams.getGroupId();
        } else {
            groupId2 = null;
        }
        searchAiPageShowEvent.LJJIJIL(groupId2);
        searchAiPageShowEvent.LJJIIJ("a1128.b91781.c520977.0");
        searchAiPageShowEvent.LJJZ(strLIZ2);
        searchAiPageShowEvent.post();
        View view2 = aiLastHistoryAreaPresenter.n;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        C1203740hJx c1203740hJxLIZ = C893550Yuk.LIZ(aiLastHistoryAreaPresenter.getQContext().activity());
        if (c1203740hJxLIZ != null) {
            c1203740hJxLIZ.al1(PageSwitchAction.OPEN, AiPageStateV2.CONVERSATION, c1203820hK5);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ3 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS27S0300000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ3);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.ui.pag.v2.hi.AiLastHistoryAreaPresenter$refreshUI$1$1", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_ui_page_v2_history_AiLastHistoryAreaPresenter$refreshUI$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS27S0300000_26(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS27S0300000_26(X.C1208870hSE r2, com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.presenter.AiOperationHandlePresenter r3, kotlin.jvm.internal.Ref.ObjectRef r4, int r5) {
        /*
            r1 = this;
            r1.$t = r5
            switch(r5) {
                case 6: goto L10;
                case 7: goto L5;
                case 8: goto L10;
                case 9: goto L10;
                case 10: goto L10;
                case 11: goto L10;
                case 12: goto L10;
                default: goto L5;
            }
        L5:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r4
            r0.l2 = r2
        Lc:
            r0.<init>()
            return
        L10:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            r0.l2 = r4
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS27S0300000_26.<init>(X.0hSE, com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.presenter.AiOperationHandlePresenter, kotlin.jvm.internal.Ref$ObjectRef, int):void");
    }
}
