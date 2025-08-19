package X;

import Y.ACListenerS62S0200000_51;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.discover.model.global.ChallengeInfo;
import com.ss.android.ugc.aweme.discover.model.global.InflowTopicBottomBarSchemaConfig;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.topic.ab.UGCBetterHeaderExperiment;
import com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel;
import com.ss.android.ugc.aweme.topic.search.inflow.SearchTagButtonShowEvent;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.MvInfo;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1HIY, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HIY implements C1HJ7 {
    public RelativeLayout LIZ;
    public ViewGroup LIZIZ;
    public LinearLayout LIZJ;
    public CheckableImageView LIZLLL;
    public DuxButton LJ;
    public DmtTextView LJFF;
    public DmtTextView LJI;
    public final /* synthetic */ GeneralSearchTopicFragmentPanel LJII;

    @Override // X.C1HJ7
    public final void LIZ() {
        CheckableImageView checkableImageView = this.LIZLLL;
        if (checkableImageView != null) {
            checkableImageView.LJI();
            checkableImageView.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.1HIb
                @Override // X.InterfaceC1334110kiE
                public final void onAnimationEnd() {
                }

                @Override // X.InterfaceC1334110kiE
                public final void onStateChange(int i) {
                    CheckableImageView checkableImageView2;
                    C1HIY c1hiy = this.LIZ;
                    GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel = c1hiy.LJII;
                    generalSearchTopicFragmentPanel.q4 = 1;
                    if (generalSearchTopicFragmentPanel.getContext() != null && (checkableImageView2 = c1hiy.LIZLLL) != null) {
                        checkableImageView2.setImageResource(R.drawable.__res_0x7f081773);
                    }
                }
            });
        }
    }

    @Override // X.C1HJ7
    public final void LIZLLL() {
        CheckableImageView checkableImageView = this.LIZLLL;
        if (checkableImageView != null) {
            checkableImageView.LJI();
            checkableImageView.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.1HIc
                @Override // X.InterfaceC1334110kiE
                public final void onAnimationEnd() {
                }

                @Override // X.InterfaceC1334110kiE
                public final void onStateChange(int i) {
                    CheckableImageView checkableImageView2;
                    C1HIY c1hiy = this.LIZ;
                    GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel = c1hiy.LJII;
                    generalSearchTopicFragmentPanel.q4 = 0;
                    if (generalSearchTopicFragmentPanel.getContext() != null && (checkableImageView2 = c1hiy.LIZLLL) != null) {
                        checkableImageView2.setImageResource(R.drawable.__res_0x7f081772);
                    }
                }
            });
        }
    }

    @Override // X.C1HJ7
    public final void LIZJ() {
        RelativeLayout relativeLayout;
        if (this.LJII.getActivity() == null || this.LJII.getActivity().isFinishing() || this.LJII.getFragment() == null || (relativeLayout = this.LIZ) == null) {
            return;
        }
        relativeLayout.setVisibility(8);
    }

    @Override // X.C1HJ7
    public final void initContainer() {
        if (this.LJII.getContext() != null && this.LIZ == null) {
            try {
                ViewGroup viewGroup = (ViewGroup) this.LJII.getFragment().getView();
                RelativeLayout relativeLayout = new RelativeLayout(this.LJII.getContext());
                this.LIZ = relativeLayout;
                if (viewGroup != null) {
                    viewGroup.addView(relativeLayout, new ViewGroup.LayoutParams(-1, -1));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.sea.inf6.gen12", "incon4", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LJFF() {
        long followNumber;
        ChallengeInfo challengeInfo;
        if (this.LJII.getContext() == null) {
            return;
        }
        DmtTextView dmtTextView = this.LJFF;
        if (dmtTextView != null) {
            dmtTextView.setText(this.LJII.w());
        }
        BottomBarConfig bottomBarConfig = this.LJII.V2;
        if (bottomBarConfig != null && (challengeInfo = bottomBarConfig.getChallengeInfo()) != null) {
            followNumber = challengeInfo.getFollowNumber();
        } else {
            followNumber = 11001;
        }
        if (followNumber >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            DecimalFormat decimalFormat = new DecimalFormat("0.#");
            decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
            String str = decimalFormat.format(followNumber / 10000);
            DmtTextView dmtTextView2 = this.LJI;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(this.LJII.getContext().getString(R.string.__res_0x7f1123ce, str));
                return;
            }
            return;
        }
        DmtTextView dmtTextView3 = this.LJI;
        if (dmtTextView3 == null) {
            return;
        }
        dmtTextView3.setText(this.LJII.getContext().getString(R.string.__res_0x7f1123cd, String.valueOf(followNumber)));
    }

    @Override // X.C1HJ7
    public final void LIZIZ() throws Resources.NotFoundException {
        int i;
        Integer hashtagShootIconStyle;
        String string;
        String str;
        MvInfo mvInfo;
        BottomBarConfig bottomBarConfigLIZ;
        if (this.LJII.getContext() == null) {
            return;
        }
        DuxButton duxButton = this.LJ;
        if (duxButton != null) {
            Aweme currentAweme = this.LJII.getCurrentAweme();
            InflowTopicBottomBarSchemaConfig inflowTopicBottomBarSchemaConfig = this.LJII.T2;
            String string2 = null;
            if (inflowTopicBottomBarSchemaConfig == null || (bottomBarConfigLIZ = inflowTopicBottomBarSchemaConfig.LIZ()) == null || (string = bottomBarConfigLIZ.getRecordTitle()) == null) {
                if (currentAweme == null) {
                    string = this.LJII.getContext().getResources().getString(R.string.__res_0x7f112435);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                } else {
                    try {
                        String stickerIDs = currentAweme.getStickerIDs();
                        AnchorInfo anchorInfo = currentAweme.getAnchorInfo();
                        if (anchorInfo != null) {
                            anchorInfo.getExtra();
                        }
                        List<MvInfo> list = currentAweme.mvInfo;
                        if (list != null && (mvInfo = (MvInfo) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                            str = mvInfo.id;
                        } else {
                            str = null;
                        }
                        Music music = currentAweme.getMusic();
                        if (music != null) {
                            string2 = Long.valueOf(music.getId()).toString();
                        }
                        if (!StringExtKt.isNotNullOrEmpty(stickerIDs) && !StringExtKt.isNotNullOrEmpty(string2) && !StringExtKt.isNotNullOrEmpty(str)) {
                            string = this.LJII.getContext().getResources().getString(R.string.__res_0x7f112435);
                            Intrinsics.checkNotNull(string);
                        } else if (((Boolean) UGCBetterHeaderExperiment.LIZ.getValue()).booleanValue()) {
                            string = this.LJII.getContext().getResources().getString(R.string.__res_0x7f112435);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        } else {
                            string = this.LJII.getContext().getResources().getString(R.string.__res_0x7f112434);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.top6.sea.inf6.gen12", "grecdis1na", "java/lang/Throwable", ProfileManager.VERSION);
                        string = this.LJII.getContext().getResources().getString(R.string.__res_0x7f112435);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                }
            }
            duxButton.setText(string);
        }
        BottomBarConfig bottomBarConfig = this.LJII.V2;
        if (bottomBarConfig != null && (hashtagShootIconStyle = bottomBarConfig.getHashtagShootIconStyle()) != null && hashtagShootIconStyle.intValue() == 1) {
            i = R.drawable.__res_0x7f085573;
        } else {
            i = R.drawable.__res_0x7f081775;
        }
        DuxButton duxButton2 = this.LJ;
        if (duxButton2 != null) {
            duxButton2.setIconResource(i);
        }
        ViewGroup viewGroup = this.LIZIZ;
        if (viewGroup != null) {
            viewGroup.requestLayout();
        }
    }

    @Override // X.C1HJ7
    public final void LJ() throws Throwable {
        LinearLayout linearLayout;
        CheckableImageView checkableImageView;
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        DuxButton duxButton;
        String strLIZJ;
        String strLIZIZ;
        String challengeId;
        String title;
        String strLIZJ2;
        String strLIZIZ2;
        String challengeId2;
        String title2;
        CheckableImageView checkableImageView2;
        CheckableImageView checkableImageView3;
        LinearLayout linearLayout2;
        if (this.LJII.getContext() == null || this.LJII.getActivity() == null || this.LJII.getActivity().isFinishing() || this.LJII.getFragment() == null) {
            return;
        }
        if (this.LIZIZ != null) {
            RelativeLayout relativeLayout = this.LIZ;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
                return;
            }
            return;
        }
        try {
            if (this.LIZ == null) {
                return;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LJII.getContext()), R.layout.__res_0x7f0d31ed, this.LIZ, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            this.LIZIZ = viewGroup;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new View.OnClickListener() { // from class: X.04if
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1216604if.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1216604if viewOnClickListenerC1216604if, View view) {
                        String simpleName;
                        viewOnClickListenerC1216604if.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1216604if.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.sea.inf6.GeneralSearchTopicFragmentPanel$ButtonViewStyleAHolder$showBottomButton$1", "com_ss_android_ugc_aweme_topic_search_inflow_GeneralSearchTopicFragmentPanel$ButtonViewStyleAHolder$showBottomButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            ViewGroup viewGroup2 = this.LIZIZ;
            if (viewGroup2 != null) {
                linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.d6_);
            } else {
                linearLayout = null;
            }
            this.LIZJ = linearLayout;
            ViewGroup viewGroup3 = this.LIZIZ;
            if (viewGroup3 != null) {
                checkableImageView = (CheckableImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.d7k);
            } else {
                checkableImageView = null;
            }
            this.LIZLLL = checkableImageView;
            ViewGroup viewGroup4 = this.LIZIZ;
            if (viewGroup4 != null) {
                dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id._02u_res_0x7f0ab002);
            } else {
                dmtTextView = null;
            }
            this.LJFF = dmtTextView;
            ViewGroup viewGroup5 = this.LIZIZ;
            if (viewGroup5 != null) {
                dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id._02t_res_0x7f0ab001);
            } else {
                dmtTextView2 = null;
            }
            this.LJI = dmtTextView2;
            try {
                LJFF();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.sea.inf6.gen12", "sbotbut", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("topic_feature", "ButtonViewStyleAHolder.showBottomButton: 1010 ", e);
            }
            ViewGroup viewGroup6 = this.LIZIZ;
            if (viewGroup6 != null) {
                duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.yy4);
            } else {
                duxButton = null;
            }
            this.LJ = duxButton;
            if (LargeFontModeService.LIZ().isLargeFontMode()) {
                DuxButton duxButton2 = this.LJ;
                if (duxButton2 != null) {
                    duxButton2.setIconPadding(0);
                }
                DuxButton duxButton3 = this.LJ;
                if (duxButton3 != null) {
                    duxButton3.setPadding(0, duxButton3.getPaddingTop(), 0, duxButton3.getPaddingBottom());
                }
            }
            try {
                if (this.LJII.getContext() != null && (linearLayout2 = this.LIZJ) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS62S0200000_51(linearLayout2, this.LJII, 0));
                }
                if (!AvOutsideServiceImpl.LIZ().publishService().appSupportPublish()) {
                    LIZJ();
                }
                DuxButton duxButton4 = this.LJ;
                if (duxButton4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton4, new ACListenerS62S0200000_51(duxButton4, this.LJII, 1));
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams.addRule(12);
                int i = C14HE.LJIIL;
                C14HE c14he = C920003bv.LIZ;
                Activity activity = this.LJII.getActivity();
                c14he.getClass();
                if (C14HE.LJIIIZ(activity) >= 58) {
                    UIUtils uIUtils = UIUtils.INSTANCE;
                    Context context = this.LJII.getContext();
                    if (context == null) {
                        context = AppContextManager.INSTANCE.getApplicationContext();
                    }
                    layoutParams.bottomMargin = (int) uIUtils.dip2Px(context, 6.0f);
                } else {
                    UIUtils uIUtils2 = UIUtils.INSTANCE;
                    Context context2 = this.LJII.getContext();
                    if (context2 == null) {
                        context2 = AppContextManager.INSTANCE.getApplicationContext();
                    }
                    layoutParams.bottomMargin = (int) uIUtils2.dip2Px(context2, 2.0f);
                    ViewGroup viewGroup7 = this.LIZIZ;
                    if (viewGroup7 != null) {
                        try {
                        } catch (Exception e2) {
                            e = e2;
                        }
                        try {
                            viewGroup7.setPadding(viewGroup7.getPaddingLeft(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewGroup7.getPaddingRight(), viewGroup7.getPaddingBottom());
                        } catch (Exception e3) {
                            e = e3;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.sea.inf6.gen12", "sbotbut", "java/lang/Exception", ProfileManager.VERSION);
                            return;
                        }
                    }
                }
                RelativeLayout relativeLayout2 = this.LIZ;
                if (relativeLayout2 != null) {
                    relativeLayout2.addView(this.LIZIZ, layoutParams);
                }
                RelativeLayout relativeLayout3 = this.LIZ;
                if (relativeLayout3 != null) {
                    relativeLayout3.setVisibility(0);
                }
                SearchTagButtonShowEvent searchTagButtonShowEvent = new SearchTagButtonShowEvent();
                searchTagButtonShowEvent.enterFrom(this.LJII.getEventType());
                SearchTagButtonShowEvent searchTagButtonShowEvent2 = searchTagButtonShowEvent;
                if (StringExtKt.isNotNullOrEmpty(C16EO.LIZJ(this.LJII.getCurrentAweme()))) {
                    strLIZJ = C16EO.LIZJ(this.LJII.getCurrentAweme());
                } else {
                    strLIZJ = this.LJII.V3;
                }
                searchTagButtonShowEvent2.appendCustomParams("author_id", strLIZJ);
                SearchTagButtonShowEvent searchTagButtonShowEvent3 = searchTagButtonShowEvent2;
                searchTagButtonShowEvent3.appendCustomParams("btm", "a1128.b7947.c411480");
                SearchTagButtonShowEvent searchTagButtonShowEvent4 = searchTagButtonShowEvent3;
                if (StringExtKt.isNotNullOrEmpty(C16EO.LIZIZ(this.LJII.getCurrentAweme()))) {
                    strLIZIZ = C16EO.LIZIZ(this.LJII.getCurrentAweme());
                } else {
                    strLIZIZ = this.LJII.b4;
                }
                searchTagButtonShowEvent4.groupId(strLIZIZ);
                SearchTagButtonShowEvent searchTagButtonShowEvent5 = searchTagButtonShowEvent4;
                searchTagButtonShowEvent5.appendCustomParams("search_keyword", this.LJII.C3);
                SearchTagButtonShowEvent searchTagButtonShowEvent6 = searchTagButtonShowEvent5;
                BottomBarConfig bottomBarConfig = this.LJII.V2;
                if (bottomBarConfig != null) {
                    challengeId = bottomBarConfig.getChallengeId();
                } else {
                    challengeId = null;
                }
                searchTagButtonShowEvent6.appendCustomParams("hashtag_id", challengeId);
                SearchTagButtonShowEvent searchTagButtonShowEvent7 = searchTagButtonShowEvent6;
                BottomBarConfig bottomBarConfig2 = this.LJII.V2;
                if (bottomBarConfig2 != null) {
                    title = bottomBarConfig2.getTitle();
                } else {
                    title = null;
                }
                searchTagButtonShowEvent7.appendCustomParams("hashtag_name", title);
                SearchTagButtonShowEvent searchTagButtonShowEvent8 = searchTagButtonShowEvent7;
                searchTagButtonShowEvent8.LJIL(this.LJII.H3);
                searchTagButtonShowEvent8.LJJ(this.LJII.o3);
                String strLIZ = C861760XkZ.LIZ(this.LJII.getCurrentAweme());
                if (strLIZ == null) {
                    strLIZ = this.LJII.G3;
                }
                searchTagButtonShowEvent8.appendCustomParams("token_type", strLIZ);
                searchTagButtonShowEvent8.rank(this.LJII.P3);
                SearchTagButtonShowEvent searchTagButtonShowEvent9 = searchTagButtonShowEvent8;
                searchTagButtonShowEvent9.LJIJJLI(true);
                searchTagButtonShowEvent9.appendCustomParams("button_type", "collect");
                searchTagButtonShowEvent9.post();
                SearchTagButtonShowEvent searchTagButtonShowEvent10 = new SearchTagButtonShowEvent();
                searchTagButtonShowEvent10.enterFrom(this.LJII.getEventType());
                SearchTagButtonShowEvent searchTagButtonShowEvent11 = searchTagButtonShowEvent10;
                if (StringExtKt.isNotNullOrEmpty(C16EO.LIZJ(this.LJII.getCurrentAweme()))) {
                    strLIZJ2 = C16EO.LIZJ(this.LJII.getCurrentAweme());
                } else {
                    strLIZJ2 = this.LJII.V3;
                }
                searchTagButtonShowEvent11.appendCustomParams("author_id", strLIZJ2);
                SearchTagButtonShowEvent searchTagButtonShowEvent12 = searchTagButtonShowEvent11;
                searchTagButtonShowEvent12.appendCustomParams("btm", "a1128.b7947.c658260");
                SearchTagButtonShowEvent searchTagButtonShowEvent13 = searchTagButtonShowEvent12;
                if (StringExtKt.isNotNullOrEmpty(C16EO.LIZIZ(this.LJII.getCurrentAweme()))) {
                    strLIZIZ2 = C16EO.LIZIZ(this.LJII.getCurrentAweme());
                } else {
                    strLIZIZ2 = this.LJII.b4;
                }
                searchTagButtonShowEvent13.groupId(strLIZIZ2);
                SearchTagButtonShowEvent searchTagButtonShowEvent14 = searchTagButtonShowEvent13;
                searchTagButtonShowEvent14.appendCustomParams("search_keyword", this.LJII.C3);
                SearchTagButtonShowEvent searchTagButtonShowEvent15 = searchTagButtonShowEvent14;
                BottomBarConfig bottomBarConfig3 = this.LJII.V2;
                if (bottomBarConfig3 != null) {
                    challengeId2 = bottomBarConfig3.getChallengeId();
                } else {
                    challengeId2 = null;
                }
                searchTagButtonShowEvent15.appendCustomParams("hashtag_id", challengeId2);
                SearchTagButtonShowEvent searchTagButtonShowEvent16 = searchTagButtonShowEvent15;
                BottomBarConfig bottomBarConfig4 = this.LJII.V2;
                if (bottomBarConfig4 != null) {
                    title2 = bottomBarConfig4.getTitle();
                } else {
                    title2 = null;
                }
                searchTagButtonShowEvent16.appendCustomParams("hashtag_name", title2);
                SearchTagButtonShowEvent searchTagButtonShowEvent17 = searchTagButtonShowEvent16;
                searchTagButtonShowEvent17.LJIL(this.LJII.H3);
                searchTagButtonShowEvent17.LJJ(this.LJII.o3);
                String strLIZ2 = C861760XkZ.LIZ(this.LJII.getCurrentAweme());
                if (strLIZ2 == null) {
                    strLIZ2 = this.LJII.G3;
                }
                searchTagButtonShowEvent17.appendCustomParams("token_type", strLIZ2);
                searchTagButtonShowEvent17.rank(this.LJII.P3);
                SearchTagButtonShowEvent searchTagButtonShowEvent18 = searchTagButtonShowEvent17;
                searchTagButtonShowEvent18.LJIJJLI(true);
                searchTagButtonShowEvent18.appendCustomParams("button_type", "join");
                searchTagButtonShowEvent18.post();
                GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel = this.LJII;
                if (generalSearchTopicFragmentPanel.q4 != 0) {
                    generalSearchTopicFragmentPanel.q4 = 1;
                    if (generalSearchTopicFragmentPanel.getContext() != null && (checkableImageView3 = this.LIZLLL) != null) {
                        checkableImageView3.setImageResource(R.drawable.__res_0x7f081773);
                        return;
                    }
                    return;
                }
                generalSearchTopicFragmentPanel.q4 = 0;
                if (generalSearchTopicFragmentPanel.getContext() != null && (checkableImageView2 = this.LIZLLL) != null) {
                    checkableImageView2.setImageResource(R.drawable.__res_0x7f081772);
                }
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Exception e5) {
            e = e5;
        }
    }

    public C1HIY(GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel) {
        this.LJII = generalSearchTopicFragmentPanel;
    }
}
