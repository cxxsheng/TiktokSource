package Y;

import X.C0XNL;
import X.C1084570eDk;
import X.C1621630sBy;
import X.C19292310Sw;
import X.C19Q8;
import X.C19QA;
import X.C2239941Cez;
import X.C2262381Da5;
import X.InterfaceC2263461Dbp;
import X.InterfaceC290680BKt;
import X.InterfaceC290700BKv;
import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.ActionConfig;
import com.bytedance.android.live.profile.ui.component.ProfileDynamicOperateComponent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.uicomponent.actionsheet.ActionItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.EnterpriseCommonToast;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabTopGuideMyComponent;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes44.dex */
public class ACListenerS43S0300000_48 implements View.OnClickListener {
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
        }
    }

    public static final void onClick$0(ACListenerS43S0300000_48 aCListenerS43S0300000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS43S0300000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS43S0300000_48.class.getName());
            LIZ$0(aCListenerS43S0300000_48, view);
        }
    }

    public static final void onClick$1(ACListenerS43S0300000_48 aCListenerS43S0300000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS43S0300000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS43S0300000_48.class.getName());
            LIZ$1(aCListenerS43S0300000_48, view);
        }
    }

    public static final void onClick$2(ACListenerS43S0300000_48 aCListenerS43S0300000_48, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS43S0300000_48, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS43S0300000_48.class.getName());
            LIZ$2(aCListenerS43S0300000_48, view);
        }
    }

    public static void LIZ$0(ACListenerS43S0300000_48 aCListenerS43S0300000_48, View view) {
        String simpleName;
        Context context = ((ProfileDynamicOperateComponent) aCListenerS43S0300000_48.l0).LIZIZ.getContext();
        if (context != null) {
            ArrayList items = (ArrayList) aCListenerS43S0300000_48.l1;
            final List list = (List) aCListenerS43S0300000_48.l2;
            final ProfileDynamicOperateComponent profileDynamicOperateComponent = (ProfileDynamicOperateComponent) aCListenerS43S0300000_48.l0;
            C2239941Cez c2239941Cez = new C2239941Cez();
            c2239941Cez.LIZ = context;
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a79c);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            c2239941Cez.LIZLLL = strLJJIII;
            Intrinsics.checkNotNullParameter(items, "items");
            c2239941Cez.LJ = items;
            c2239941Cez.LIZJ = new InterfaceC290680BKt() { // from class: X.1Cf0
                @Override // X.InterfaceC290680BKt
                public final void onCancel() {
                }
            };
            c2239941Cez.LIZIZ = new InterfaceC290700BKv() { // from class: X.0avW
                @Override // X.InterfaceC290700BKv
                public final void LIZ(ActionItem item) {
                    String name;
                    LinearLayout linearLayoutLJIIJJI;
                    Intrinsics.checkNotNullParameter(item, "item");
                    List<ActionConfig> list2 = list;
                    ProfileDynamicOperateComponent profileDynamicOperateComponent2 = profileDynamicOperateComponent;
                    for (ActionConfig actionConfig : list2) {
                        String str = item.LIZIZ;
                        IImageModel.IContent imageContent = actionConfig.action.getImageContent();
                        if (imageContent != null) {
                            name = imageContent.getName();
                        } else {
                            name = null;
                        }
                        if (Intrinsics.areEqual(str, name)) {
                            if (actionConfig.actionType == ActionConfig.TYPE_DIGG) {
                                if (profileDynamicOperateComponent2.LIZ.LIZ().kl1() && (linearLayoutLJIIJJI = profileDynamicOperateComponent2.LJIIJJI()) != null) {
                                    linearLayoutLJIIJJI.performHapticFeedback(1, 2);
                                }
                                profileDynamicOperateComponent2.LIZ.LIZ().al1(profileDynamicOperateComponent2.LIZ.LIZLLL().getContext(), actionConfig.extraInfo);
                            } else {
                                IImageModel action = actionConfig.action;
                                Intrinsics.checkNotNullExpressionValue(action, "action");
                                profileDynamicOperateComponent2.LJIILL(actionConfig.actionType, action, actionConfig.tips, actionConfig.enable);
                            }
                        }
                    }
                }
            };
            c2239941Cez.LIZ().LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS43S0300000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.ProfileDynamicOperateComponent$checkWidthLimit$1$2", "com_bytedance_android_live_profile_ui_component_ProfileDynamicOperateComponent$checkWidthLimit$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS43S0300000_48 aCListenerS43S0300000_48, View view) {
        String simpleName = null;
        ((ProfileDynamicOperateComponent) aCListenerS43S0300000_48.l0).LIZ.LIZIZ().jb1("more", null);
        Context context = ((ProfileDynamicOperateComponent) aCListenerS43S0300000_48.l0).LIZIZ.getContext();
        if (context != null) {
            ArrayList items = (ArrayList) aCListenerS43S0300000_48.l1;
            final List list = (List) aCListenerS43S0300000_48.l2;
            final ProfileDynamicOperateComponent profileDynamicOperateComponent = (ProfileDynamicOperateComponent) aCListenerS43S0300000_48.l0;
            C2239941Cez c2239941Cez = new C2239941Cez();
            c2239941Cez.LIZ = context;
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a79c);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            c2239941Cez.LIZLLL = strLJJIII;
            Intrinsics.checkNotNullParameter(items, "items");
            c2239941Cez.LJ = items;
            c2239941Cez.LIZJ = new InterfaceC290680BKt() { // from class: X.1Cf1
                @Override // X.InterfaceC290680BKt
                public final void onCancel() {
                }
            };
            c2239941Cez.LIZIZ = new InterfaceC290700BKv() { // from class: X.0avV
                @Override // X.InterfaceC290700BKv
                public final void LIZ(ActionItem item) {
                    String name;
                    LinearLayout linearLayoutLJIIJJI;
                    Intrinsics.checkNotNullParameter(item, "item");
                    List<ActionConfig> list2 = list;
                    ProfileDynamicOperateComponent profileDynamicOperateComponent2 = profileDynamicOperateComponent;
                    for (ActionConfig actionConfig : list2) {
                        String str = item.LIZIZ;
                        IImageModel.IContent imageContent = actionConfig.action.getImageContent();
                        if (imageContent != null) {
                            name = imageContent.getName();
                        } else {
                            name = null;
                        }
                        if (Intrinsics.areEqual(str, name)) {
                            long j = actionConfig.actionType;
                            if (j == ActionConfig.TYPE_DIGG) {
                                if (profileDynamicOperateComponent2.LIZ.LIZ().kl1() && (linearLayoutLJIIJJI = profileDynamicOperateComponent2.LJIIJJI()) != null) {
                                    linearLayoutLJIIJJI.performHapticFeedback(1, 2);
                                }
                                profileDynamicOperateComponent2.LIZ.LIZ().al1(profileDynamicOperateComponent2.LIZ.LIZLLL().getContext(), actionConfig.extraInfo);
                            } else if (j == ActionConfig.TYPE_SECRET_CHAT) {
                                profileDynamicOperateComponent2.LJIILLIIL();
                            } else {
                                IImageModel action = actionConfig.action;
                                Intrinsics.checkNotNullExpressionValue(action, "action");
                                profileDynamicOperateComponent2.LJIILL(actionConfig.actionType, action, actionConfig.tips, actionConfig.enable);
                            }
                        }
                    }
                }
            };
            c2239941Cez.LIZ().LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS43S0300000_48.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.ProfileDynamicOperateComponent$initDynamicTopIcon$3", "com_bytedance_android_live_profile_ui_component_ProfileDynamicOperateComponent$initDynamicTopIcon$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS43S0300000_48 aCListenerS43S0300000_48, View view) {
        String str;
        InterfaceC2263461Dbp interfaceC2263461Dbp = (InterfaceC2263461Dbp) ((Ref.ObjectRef) aCListenerS43S0300000_48.l0).element;
        if (interfaceC2263461Dbp != null) {
            interfaceC2263461Dbp.qz0(8, ((PostTabTopGuideMyComponent) aCListenerS43S0300000_48.l1).e);
        }
        PostTabTopGuideMyComponent postTabTopGuideMyComponent = (PostTabTopGuideMyComponent) aCListenerS43S0300000_48.l1;
        view.getContext();
        postTabTopGuideMyComponent.getClass();
        ((C19QA) C19Q8.LIZ(AppContextManager.INSTANCE.getApplicationContext(), C19QA.class)).LIZ();
        EnterpriseServiceImpl.LJJJJLL().LJJIIJ(2, 3);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        EnterpriseCommonToast enterpriseCommonToast = (EnterpriseCommonToast) aCListenerS43S0300000_48.l2;
        Intrinsics.checkNotNull(enterpriseCommonToast);
        eventMapBuilderNewBuilder.appendParam("toast_id", enterpriseCommonToast.getId());
        eventMapBuilderNewBuilder.appendParam("page_name", "enter_enterprise_homepage_page");
        eventMapBuilderNewBuilder.appendParam("tab_name", C19292310Sw.LIZIZ(0));
        eventMapBuilderNewBuilder.appendParam("state", "0");
        C2262381Da5 c2262381Da5LJIIJ = ((PostTabTopGuideMyComponent) aCListenerS43S0300000_48.l1).LJIIJ();
        Aweme aweme = null;
        if (c2262381Da5LJIIJ != null) {
            str = c2262381Da5LJIIJ.LJIIZILJ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        C2262381Da5 c2262381Da5LJIIJ2 = ((PostTabTopGuideMyComponent) aCListenerS43S0300000_48.l1).LJIIJ();
        if (c2262381Da5LJIIJ2 != null) {
            aweme = c2262381Da5LJIIJ2.LJII;
        }
        eventMapBuilderNewBuilder.appendParam("extra_ad_type", C1084570eDk.LIZ(aweme));
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) EnterpriseServiceImpl.LJJJJLL().LJJIJ(((PostTabTopGuideMyComponent) aCListenerS43S0300000_48.l1).LJJII()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_tab_toast_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabTopGuideMyComponent", "com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabTopGuideMyComponent$showGuideViews$3", "com_ss_android_ugc_aweme_profile_tab2_post_tab_component_my_PostTabTopGuideMyComponent$showGuideViews$3__onClick$___twin___", "(Landroid/view/View;)V", "0");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS43S0300000_48.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.pos.com3.my.PostTabTopGuideMyComponent$showGuideViews$3", "com_ss_android_ugc_aweme_profile_tab2_post_tab_component_my_PostTabTopGuideMyComponent$showGuideViews$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS43S0300000_48(Object obj, ProfileDynamicOperateComponent profileDynamicOperateComponent, ArrayList<ActionItem> arrayList, List<ActionConfig> list) {
        this.$t = list;
        this.l0 = obj;
        this.l1 = profileDynamicOperateComponent;
        this.l2 = arrayList;
    }
}
