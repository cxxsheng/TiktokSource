package X;

import X.C0XNL;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS61S0100000_24;
import Y.AObjectS162S0100000_24;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.visualsearch.VisualSearchBehavior;
import com.ss.android.ugc.aweme.search.visualsearch.ui.SearchHistoryStatus;
import com.ss.android.ugc.aweme.search.visualsearch.vm.HistoryState;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchHistoryViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0dZv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059880dZv extends AmeBaseFragment {
    public static final /* synthetic */ int l = 0;
    public ImageView c;
    public DmtTextView d;
    public DuxButton e;
    public RecyclerView f;
    public DmtStatusView g;
    public View h;
    public VisualSearchHistoryViewModel j;
    public VisualSearchBehavior<?> k;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/visualsearch/fragment/VisualSearchHistoryFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VisualSearchHistoryFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public final void uV(Object obj) {
        String enterSearchFrom;
        String enterSearchFrom2;
        SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(getActivity());
        String enterFromSecond = null;
        if (obj instanceof String) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("icon_name", (String) obj);
            if (searchEnterParamLJIJJLI != null) {
                enterSearchFrom2 = searchEnterParamLJIJJLI.getEnterSearchFrom();
            } else {
                enterSearchFrom2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", enterSearchFrom2);
            if (searchEnterParamLJIJJLI != null) {
                enterFromSecond = searchEnterParamLJIJJLI.getEnterFromSecond();
            }
            eventMapBuilderNewBuilder.appendParam("enter_from_second", enterFromSecond);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("icon_delete_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchHistoryFragment", "com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchHistoryFragment", "sendMobEvent", "(Ljava/lang/Object;)V", "0");
            return;
        }
        if (!(obj instanceof Integer)) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("result_num", ((Number) obj).intValue());
        if (searchEnterParamLJIJJLI != null) {
            enterSearchFrom = searchEnterParamLJIJJLI.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        eventMapBuilderNewBuilder2.appendParam("enter_from", enterSearchFrom);
        if (searchEnterParamLJIJJLI != null) {
            enterFromSecond = searchEnterParamLJIJJLI.getEnterFromSecond();
        }
        eventMapBuilderNewBuilder2.appendParam("enter_from_second", enterFromSecond);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("scan_history_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchHistoryFragment", "com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchHistoryFragment", "sendMobEvent", "(Ljava/lang/Object;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ImageView imageView;
        DmtTextView dmtTextView;
        DuxButton duxButton;
        RecyclerView recyclerView;
        DmtStatusView dmtStatusView;
        NextLiveData<HistoryState> nextLiveDataZk1;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = getView();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (view2 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._4w6_res_0x7f0ac84d);
        } else {
            imageView = null;
        }
        this.c = imageView;
        View view3 = getView();
        if (view3 != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._4w4_res_0x7f0ac84b);
        } else {
            dmtTextView = null;
        }
        this.d = dmtTextView;
        View view4 = getView();
        if (view4 != null) {
            duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._4w3_res_0x7f0ac84a);
        } else {
            duxButton = null;
        }
        this.e = duxButton;
        View view5 = getView();
        if (view5 != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._4w8_res_0x7f0ac84f);
        } else {
            recyclerView = null;
        }
        this.f = recyclerView;
        View view6 = getView();
        if (view6 != null) {
            dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._4w__res_0x7f0ac853);
        } else {
            dmtStatusView = null;
        }
        this.g = dmtStatusView;
        View view7 = getView();
        if (view7 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id._4w7_res_0x7f0ac84e);
        }
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view8 = getView();
        if (view8 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._4w5_res_0x7f0ac84c)) != null) {
            this.k = C1072270dtu.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        ImageView imageView2 = this.c;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS61S0100000_24(this, 132));
        }
        DmtTextView dmtTextView2 = this.d;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchHistoryFragment$initView$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view9) throws Resources.NotFoundException {
                    ViewEventTracker.onViewClick(view9);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view9);
                    } else {
                        OperateMonitor.onClick(view9, VisualSearchHistoryFragment$initView$3.class.getName());
                        LIZ(this, view9);
                    }
                }

                public static void LIZ(VisualSearchHistoryFragment$initView$3 visualSearchHistoryFragment$initView$3, View view9) throws Resources.NotFoundException {
                    visualSearchHistoryFragment$initView$3.a.uV("clear");
                    DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
                    String string = visualSearchHistoryFragment$initView$3.a.getResources().getString(R.string.__res_0x7f1179fa);
                    String simpleName = null;
                    duxActionSheetBuilder.LIZ = null;
                    duxActionSheetBuilder.LIZIZ = string;
                    duxActionSheetBuilder.addAction(visualSearchHistoryFragment$initView$3.a.getResources().getString(R.string.__res_0x7f1179f9), null, new ALambdaS961S0100000_24(visualSearchHistoryFragment$initView$3.a, 69));
                    ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(visualSearchHistoryFragment$initView$3.a, 3723);
                    duxActionSheetBuilder.getClass();
                    duxActionSheetBuilder.LJ = aCListenerS40S0100000_2;
                    DuxActionSheet duxActionSheetBuild = duxActionSheetBuilder.build();
                    FragmentManager fragmentManager = visualSearchHistoryFragment$initView$3.a.getFragmentManager();
                    if (fragmentManager != null) {
                        duxActionSheetBuild.show(fragmentManager, "VisualSearchHistoryFragment");
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(visualSearchHistoryFragment$initView$3.toString());
                            sb.append(',');
                            if (view9 != null) {
                                simpleName = view9.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.fra.VisualSearchHistoryFragment$initView$3", "com_ss_android_ugc_aweme_search_visualsearch_fragment_VisualSearchHistoryFragment$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        DuxButton duxButton2 = this.e;
        if (duxButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS61S0100000_24(this, 133));
        }
        View view9 = this.h;
        if (view9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view9, new ACListenerS40S0100000_2(this, 3724));
        }
        VisualSearchHistoryViewModel visualSearchHistoryViewModelLIZ = C1035560cwh.LIZ(getActivity());
        this.j = visualSearchHistoryViewModelLIZ;
        if (visualSearchHistoryViewModelLIZ != null && (nextLiveDataZk1 = visualSearchHistoryViewModelLIZ.Zk1()) != null) {
            nextLiveDataZk1.observe(this, new AObjectS162S0100000_24(this, 131));
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        final SearchHistoryStatus searchHistoryStatus = SearchHistoryStatus.EMPTY;
        final Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        LinearLayout linearLayout = new LinearLayout(searchHistoryStatus, contextRequireContext) { // from class: X.04D1
            public ImageView a;
            public DmtTextView b;
            public DmtTextView c;
            public final View d;

            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.ui.SearchHistoryStatusView", "com_ss_android_ugc_aweme_search_visualsearch_ui_SearchHistoryStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                ImageView imageView3;
                DmtTextView dmtTextView3;
                super(contextRequireContext, null, 0);
                Intrinsics.checkNotNullParameter(searchHistoryStatus, "status");
                Intrinsics.checkNotNullParameter(contextRequireContext, "context");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(contextRequireContext), R.layout.__res_0x7f0d313a, this, true);
                this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                    imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4w__res_0x7f0ac851);
                } else {
                    imageView3 = null;
                }
                this.a = imageView3;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                    dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4w__res_0x7f0ac852);
                } else {
                    dmtTextView3 = null;
                }
                this.b = dmtTextView3;
                this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null ? (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4w9_res_0x7f0ac850) : null;
                int i = C04D2.LIZ[searchHistoryStatus.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        ImageView imageView4 = this.a;
                        if (imageView4 != null) {
                            imageView4.setImageResource(R.drawable.__res_0x7f0855fe);
                        }
                        DmtTextView dmtTextView4 = this.b;
                        if (dmtTextView4 != null) {
                            dmtTextView4.setText(R.string.__res_0x7f1179f8);
                        }
                        DmtTextView dmtTextView5 = this.c;
                        if (dmtTextView5 != null) {
                            dmtTextView5.setText(R.string.__res_0x7f1179f7);
                            return;
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                ImageView imageView5 = this.a;
                if (imageView5 != null) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    imageView5.setImageDrawable(ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f0840c0));
                }
                DmtTextView dmtTextView6 = this.b;
                if (dmtTextView6 != null) {
                    dmtTextView6.setText(R.string.__res_0x7f1179f6);
                }
                DmtTextView dmtTextView7 = this.c;
                if (dmtTextView7 == null) {
                    return;
                }
                dmtTextView7.setText(R.string.__res_0x7f1179f5);
            }
        };
        final SearchHistoryStatus searchHistoryStatus2 = SearchHistoryStatus.ERROR;
        final Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        LinearLayout linearLayout2 = new LinearLayout(searchHistoryStatus2, contextRequireContext2) { // from class: X.04D1
            public ImageView a;
            public DmtTextView b;
            public DmtTextView c;
            public final View d;

            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.ui.SearchHistoryStatusView", "com_ss_android_ugc_aweme_search_visualsearch_ui_SearchHistoryStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                ImageView imageView3;
                DmtTextView dmtTextView3;
                super(contextRequireContext2, null, 0);
                Intrinsics.checkNotNullParameter(searchHistoryStatus2, "status");
                Intrinsics.checkNotNullParameter(contextRequireContext2, "context");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(contextRequireContext2), R.layout.__res_0x7f0d313a, this, true);
                this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                    imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4w__res_0x7f0ac851);
                } else {
                    imageView3 = null;
                }
                this.a = imageView3;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                    dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4w__res_0x7f0ac852);
                } else {
                    dmtTextView3 = null;
                }
                this.b = dmtTextView3;
                this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null ? (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4w9_res_0x7f0ac850) : null;
                int i = C04D2.LIZ[searchHistoryStatus2.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        ImageView imageView4 = this.a;
                        if (imageView4 != null) {
                            imageView4.setImageResource(R.drawable.__res_0x7f0855fe);
                        }
                        DmtTextView dmtTextView4 = this.b;
                        if (dmtTextView4 != null) {
                            dmtTextView4.setText(R.string.__res_0x7f1179f8);
                        }
                        DmtTextView dmtTextView5 = this.c;
                        if (dmtTextView5 != null) {
                            dmtTextView5.setText(R.string.__res_0x7f1179f7);
                            return;
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                ImageView imageView5 = this.a;
                if (imageView5 != null) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    imageView5.setImageDrawable(ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f0840c0));
                }
                DmtTextView dmtTextView6 = this.b;
                if (dmtTextView6 != null) {
                    dmtTextView6.setText(R.string.__res_0x7f1179f6);
                }
                DmtTextView dmtTextView7 = this.c;
                if (dmtTextView7 == null) {
                    return;
                }
                dmtTextView7.setText(R.string.__res_0x7f1179f5);
            }
        };
        builderCreateDefaultBuilder.setEmptyView(linearLayout);
        builderCreateDefaultBuilder.setErrorView(linearLayout2);
        DmtStatusView dmtStatusView2 = this.g;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
        }
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = -1.0f;
        VisualSearchBehavior<?> visualSearchBehavior = this.k;
        if (visualSearchBehavior != null) {
            visualSearchBehavior.h = false;
            visualSearchBehavior.z = false;
            visualSearchBehavior.setState(5);
        }
        VisualSearchBehavior<?> visualSearchBehavior2 = this.k;
        if (visualSearchBehavior2 != null) {
            visualSearchBehavior2.LJFF(new AbstractC1199580hDF() { // from class: X.0dZw
                @Override // X.AbstractC1199580hDF
                public final void LIZIZ(View bottomSheet, int i) {
                    FragmentActivity activity;
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i == 4 && (activity = this.LIZ.getActivity()) != null) {
                        activity.finish();
                    }
                }

                @Override // X.AbstractC1199580hDF
                public final void LIZ(View bottomSheet, float f) {
                    FragmentActivity activity;
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    Ref.FloatRef floatRef2 = floatRef;
                    float f2 = floatRef2.element;
                    if (f2 == -1.0f) {
                        floatRef2.element = f;
                        return;
                    }
                    C1059880dZv c1059880dZv = this.LIZ;
                    VisualSearchBehavior<?> visualSearchBehavior3 = c1059880dZv.k;
                    if (visualSearchBehavior3 == null || visualSearchBehavior3.k != 2 || f >= f2 || (activity = c1059880dZv.getActivity()) == null) {
                        return;
                    }
                    activity.finish();
                }
            });
        }
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 != null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.setOrientation(1);
            recyclerView2.setLayoutManager(linearLayoutManager);
            DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
            defaultItemAnimator.setRemoveDuration(250L);
            defaultItemAnimator.setChangeDuration(0L);
            defaultItemAnimator.setMoveDuration(250L);
            defaultItemAnimator.setAddDuration(250L);
            defaultItemAnimator.setSupportsChangeAnimations(false);
            recyclerView2.setItemAnimator(defaultItemAnimator);
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05UB
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view10, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view10, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    outRect.bottom = (int) C850710XIs.LIZIZ(10);
                }
            });
            VisualSearchHistoryViewModel visualSearchHistoryViewModel = this.j;
            if (visualSearchHistoryViewModel != null) {
                visualSearchHistoryViewModel.al1(new ALambdaS489S0200000_16(recyclerView2, this, 166), new ALambdaS908S0100000_24(this, 617));
            }
        }
        View view10 = getView();
        if (view10 != null) {
            TimonTransmit.android_view_View_post(view10, new Runnable() { // from class: X.0dZx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    VisualSearchBehavior<?> visualSearchBehavior3 = this.a.k;
                    if (visualSearchBehavior3 != null) {
                        visualSearchBehavior3.z = true;
                        visualSearchBehavior3.setState(3);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3010, viewGroup, false);
    }
}
