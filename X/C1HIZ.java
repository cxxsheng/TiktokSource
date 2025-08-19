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
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.discover.model.global.InflowTopicBottomBarSchemaConfig;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.topic.search.inflow.GeneralSearchTopicFragmentPanel;
import com.ss.android.ugc.aweme.topic.search.inflow.SearchTagButtonShowEvent;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.MvInfo;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1HIZ, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HIZ implements C1HJ7 {
    public RelativeLayout LIZ;
    public ViewGroup LIZIZ;
    public LinearLayout LIZJ;
    public CheckableImageView LIZLLL;
    public DmtTextView LJ;
    public DuxButton LJFF;
    public final /* synthetic */ GeneralSearchTopicFragmentPanel LJI;

    @Override // X.C1HJ7
    public final void LIZ() {
        CheckableImageView checkableImageView = this.LIZLLL;
        if (checkableImageView != null) {
            checkableImageView.LJI();
            checkableImageView.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.1HId
                @Override // X.InterfaceC1334110kiE
                public final void onAnimationEnd() {
                }

                @Override // X.InterfaceC1334110kiE
                public final void onStateChange(int i) {
                    this.LIZ.LJFF();
                }
            });
        }
    }

    @Override // X.C1HJ7
    public final void LIZLLL() {
        CheckableImageView checkableImageView = this.LIZLLL;
        if (checkableImageView != null) {
            checkableImageView.LJI();
            checkableImageView.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.1HIe
                @Override // X.InterfaceC1334110kiE
                public final void onAnimationEnd() {
                }

                @Override // X.InterfaceC1334110kiE
                public final void onStateChange(int i) {
                    this.LIZ.LJI();
                }
            });
        }
    }

    @Override // X.C1HJ7
    public final void LIZJ() {
        RelativeLayout relativeLayout;
        if (this.LJI.getActivity() == null || this.LJI.getActivity().isFinishing() || this.LJI.getFragment() == null || (relativeLayout = this.LIZ) == null) {
            return;
        }
        relativeLayout.setVisibility(8);
    }

    public final void LJFF() {
        GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel = this.LJI;
        generalSearchTopicFragmentPanel.q4 = 1;
        Context context = generalSearchTopicFragmentPanel.getContext();
        if (context == null) {
            return;
        }
        String string = context.getString(R.string.__res_0x7f1123bf);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        DmtTextView dmtTextView = this.LJ;
        if (dmtTextView != null) {
            dmtTextView.setText(string);
            dmtTextView.setContentDescription(string);
        }
        CheckableImageView checkableImageView = this.LIZLLL;
        if (checkableImageView != null) {
            checkableImageView.setImageResource(R.drawable.__res_0x7f081773);
        }
    }

    public final void LJI() {
        GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel = this.LJI;
        generalSearchTopicFragmentPanel.q4 = 0;
        Context context = generalSearchTopicFragmentPanel.getContext();
        if (context == null) {
            return;
        }
        String string = context.getString(R.string.__res_0x7f1123d6);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        DmtTextView dmtTextView = this.LJ;
        if (dmtTextView != null) {
            dmtTextView.setText(string);
            dmtTextView.setContentDescription(string);
        }
        CheckableImageView checkableImageView = this.LIZLLL;
        if (checkableImageView != null) {
            checkableImageView.setImageResource(R.drawable.__res_0x7f081772);
        }
    }

    @Override // X.C1HJ7
    public final void initContainer() {
        if (this.LJI.getContext() != null && this.LIZ == null) {
            try {
                ViewGroup viewGroup = (ViewGroup) this.LJI.getFragment().getView();
                RelativeLayout relativeLayout = new RelativeLayout(this.LJI.getContext());
                this.LIZ = relativeLayout;
                if (viewGroup != null) {
                    viewGroup.addView(relativeLayout, new ViewGroup.LayoutParams(-1, -1));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.sea.inf6.gen17", "incon4", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.C1HJ7
    public final void LIZIZ() throws Resources.NotFoundException {
        int i;
        Integer hashtagShootIconStyle;
        String string;
        String str;
        MvInfo mvInfo;
        BottomBarConfig bottomBarConfigLIZ;
        if (this.LJI.getContext() != null && this.LJI.getContext().getResources() != null) {
            DuxButton duxButton = this.LJFF;
            if (duxButton != null) {
                Aweme currentAweme = this.LJI.getCurrentAweme();
                InflowTopicBottomBarSchemaConfig inflowTopicBottomBarSchemaConfig = this.LJI.T2;
                String string2 = null;
                if (inflowTopicBottomBarSchemaConfig == null || (bottomBarConfigLIZ = inflowTopicBottomBarSchemaConfig.LIZ()) == null || (string = bottomBarConfigLIZ.getRecordTitle()) == null || string.length() == 0) {
                    if (currentAweme == null) {
                        string = this.LJI.getContext().getResources().getString(R.string.__res_0x7f112435);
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
                                string = this.LJI.getContext().getResources().getString(R.string.__res_0x7f112435);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            } else {
                                string = this.LJI.getContext().getResources().getString(R.string.__res_0x7f112434);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.top6.sea.inf6.gen17", "grecdis1na", "java/lang/Throwable", ProfileManager.VERSION);
                            string = this.LJI.getContext().getResources().getString(R.string.__res_0x7f112435);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        }
                    }
                }
                duxButton.setText(string);
            }
            BottomBarConfig bottomBarConfig = this.LJI.V2;
            if (bottomBarConfig != null && (hashtagShootIconStyle = bottomBarConfig.getHashtagShootIconStyle()) != null && hashtagShootIconStyle.intValue() == 1) {
                i = R.drawable.__res_0x7f085573;
            } else {
                i = R.drawable.__res_0x7f081775;
            }
            DuxButton duxButton2 = this.LJFF;
            if (duxButton2 != null) {
                duxButton2.setIconResource(i);
            }
            ViewGroup viewGroup = this.LIZIZ;
            if (viewGroup != null) {
                viewGroup.requestLayout();
            }
        }
    }

    @Override // X.C1HJ7
    public final void LJ() throws Throwable {
        LinearLayout linearLayout;
        CheckableImageView checkableImageView;
        DmtTextView dmtTextView;
        String strLIZJ;
        String strLIZIZ;
        String strLIZJ2;
        String strLIZIZ2;
        if (this.LJI.getContext() == null || this.LJI.getActivity() == null || this.LJI.getActivity().isFinishing() || this.LJI.getFragment() == null) {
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
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LJI.getContext()), R.layout.__res_0x7f0d31ee, this.LIZ, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            this.LIZIZ = viewGroup;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new View.OnClickListener() { // from class: X.04ig
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1216704ig.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1216704ig viewOnClickListenerC1216704ig, View view) {
                        String simpleName;
                        viewOnClickListenerC1216704ig.getClass();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1216704ig.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.sea.inf6.GeneralSearchTopicFragmentPanel$ButtonViewStyleBHolder$showBottomButton$1", "com_ss_android_ugc_aweme_topic_search_inflow_GeneralSearchTopicFragmentPanel$ButtonViewStyleBHolder$showBottomButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            ViewGroup viewGroup2 = this.LIZIZ;
            DuxButton duxButton = null;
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
                dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.d7x);
            } else {
                dmtTextView = null;
            }
            this.LJ = dmtTextView;
            ViewGroup viewGroup5 = this.LIZIZ;
            if (viewGroup5 != null) {
                duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.yy4);
            }
            this.LJFF = duxButton;
            LinearLayout linearLayout2 = this.LIZJ;
            if (linearLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS62S0200000_51(linearLayout2, this.LJI, 2));
            }
            if (!AvOutsideServiceImpl.LIZ().publishService().appSupportPublish()) {
                LIZJ();
            }
            DuxButton duxButton2 = this.LJFF;
            if (duxButton2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS62S0200000_51(duxButton2, this.LJI, 3));
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(12);
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            Activity activity = this.LJI.getActivity();
            c14he.getClass();
            if (C14HE.LJIIIZ(activity) >= 58) {
                UIUtils uIUtils = UIUtils.INSTANCE;
                Context context = this.LJI.getContext();
                if (context == null) {
                    context = AppContextManager.INSTANCE.getApplicationContext();
                }
                layoutParams.bottomMargin = (int) uIUtils.dip2Px(context, 6.0f);
            } else {
                UIUtils uIUtils2 = UIUtils.INSTANCE;
                Context context2 = this.LJI.getContext();
                if (context2 == null) {
                    context2 = AppContextManager.INSTANCE.getApplicationContext();
                }
                layoutParams.bottomMargin = (int) uIUtils2.dip2Px(context2, 2.0f);
                ViewGroup viewGroup6 = this.LIZIZ;
                if (viewGroup6 != null) {
                    viewGroup6.setPadding(viewGroup6.getPaddingLeft(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewGroup6.getPaddingRight(), viewGroup6.getPaddingBottom());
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
            searchTagButtonShowEvent.enterFrom(this.LJI.getEventType());
            SearchTagButtonShowEvent searchTagButtonShowEvent2 = searchTagButtonShowEvent;
            if (StringExtKt.isNotNullOrEmpty(C16EO.LIZJ(this.LJI.getCurrentAweme()))) {
                strLIZJ = C16EO.LIZJ(this.LJI.getCurrentAweme());
            } else {
                strLIZJ = this.LJI.V3;
            }
            searchTagButtonShowEvent2.appendCustomParams("author_id", strLIZJ);
            SearchTagButtonShowEvent searchTagButtonShowEvent3 = searchTagButtonShowEvent2;
            searchTagButtonShowEvent3.appendCustomParams("btm", "a1128.b7947.c411480");
            SearchTagButtonShowEvent searchTagButtonShowEvent4 = searchTagButtonShowEvent3;
            if (StringExtKt.isNotNullOrEmpty(C16EO.LIZIZ(this.LJI.getCurrentAweme()))) {
                strLIZIZ = C16EO.LIZIZ(this.LJI.getCurrentAweme());
            } else {
                strLIZIZ = this.LJI.b4;
            }
            searchTagButtonShowEvent4.groupId(strLIZIZ);
            SearchTagButtonShowEvent searchTagButtonShowEvent5 = searchTagButtonShowEvent4;
            searchTagButtonShowEvent5.appendCustomParams("search_keyword", this.LJI.C3);
            SearchTagButtonShowEvent searchTagButtonShowEvent6 = searchTagButtonShowEvent5;
            searchTagButtonShowEvent6.LJIL(this.LJI.H3);
            searchTagButtonShowEvent6.LJJ(this.LJI.o3);
            String strLIZ = C861760XkZ.LIZ(this.LJI.getCurrentAweme());
            if (strLIZ == null) {
                strLIZ = this.LJI.G3;
            }
            searchTagButtonShowEvent6.appendCustomParams("token_type", strLIZ);
            searchTagButtonShowEvent6.rank(this.LJI.P3);
            SearchTagButtonShowEvent searchTagButtonShowEvent7 = searchTagButtonShowEvent6;
            searchTagButtonShowEvent7.LJIJJLI(true);
            searchTagButtonShowEvent7.appendCustomParams("button_type", "collect");
            searchTagButtonShowEvent7.post();
            SearchTagButtonShowEvent searchTagButtonShowEvent8 = new SearchTagButtonShowEvent();
            searchTagButtonShowEvent8.enterFrom(this.LJI.getEventType());
            SearchTagButtonShowEvent searchTagButtonShowEvent9 = searchTagButtonShowEvent8;
            if (StringExtKt.isNotNullOrEmpty(C16EO.LIZJ(this.LJI.getCurrentAweme()))) {
                strLIZJ2 = C16EO.LIZJ(this.LJI.getCurrentAweme());
            } else {
                strLIZJ2 = this.LJI.V3;
            }
            searchTagButtonShowEvent9.appendCustomParams("author_id", strLIZJ2);
            SearchTagButtonShowEvent searchTagButtonShowEvent10 = searchTagButtonShowEvent9;
            searchTagButtonShowEvent10.appendCustomParams("btm", "a1128.b7947.c658260");
            SearchTagButtonShowEvent searchTagButtonShowEvent11 = searchTagButtonShowEvent10;
            if (StringExtKt.isNotNullOrEmpty(C16EO.LIZIZ(this.LJI.getCurrentAweme()))) {
                strLIZIZ2 = C16EO.LIZIZ(this.LJI.getCurrentAweme());
            } else {
                strLIZIZ2 = this.LJI.b4;
            }
            searchTagButtonShowEvent11.groupId(strLIZIZ2);
            SearchTagButtonShowEvent searchTagButtonShowEvent12 = searchTagButtonShowEvent11;
            searchTagButtonShowEvent12.appendCustomParams("search_keyword", this.LJI.C3);
            SearchTagButtonShowEvent searchTagButtonShowEvent13 = searchTagButtonShowEvent12;
            searchTagButtonShowEvent13.LJIL(this.LJI.H3);
            searchTagButtonShowEvent13.LJJ(this.LJI.o3);
            String strLIZ2 = C861760XkZ.LIZ(this.LJI.getCurrentAweme());
            if (strLIZ2 == null) {
                strLIZ2 = this.LJI.G3;
            }
            searchTagButtonShowEvent13.appendCustomParams("token_type", strLIZ2);
            searchTagButtonShowEvent13.rank(this.LJI.P3);
            SearchTagButtonShowEvent searchTagButtonShowEvent14 = searchTagButtonShowEvent13;
            searchTagButtonShowEvent14.LJIJJLI(true);
            searchTagButtonShowEvent14.appendCustomParams("button_type", "join");
            searchTagButtonShowEvent14.post();
            if (this.LJI.q4 != 0) {
                LJFF();
            } else {
                LJI();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.sea.inf6.gen17", "sbotbut", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public C1HIZ(GeneralSearchTopicFragmentPanel generalSearchTopicFragmentPanel) {
        this.LJI = generalSearchTopicFragmentPanel;
    }
}
