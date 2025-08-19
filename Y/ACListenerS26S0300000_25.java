package Y;

import X.C0XNL;
import X.C1123470fEU;
import X.C1123560fEd;
import X.C1153140g0L;
import X.C1153150g0M;
import X.C19512111Fk;
import X.C543580LDl;
import X.InterfaceC19396310nm;
import X.RunnableC1123520fEZ;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.campaign_impl.cross_diversion.CrossDiversionManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.school.campus2023.verify.SchoolVerifyDialogFragment;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes19.dex */
public class ACListenerS26S0300000_25 implements View.OnClickListener {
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

    public static final void onClick$0(ACListenerS26S0300000_25 aCListenerS26S0300000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS26S0300000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS26S0300000_25.class.getName());
            LIZ$0(aCListenerS26S0300000_25, view);
        }
    }

    public static final void onClick$1(ACListenerS26S0300000_25 aCListenerS26S0300000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS26S0300000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS26S0300000_25.class.getName());
            LIZ$1(aCListenerS26S0300000_25, view);
        }
    }

    public static final void onClick$2(ACListenerS26S0300000_25 aCListenerS26S0300000_25, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS26S0300000_25, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS26S0300000_25.class.getName());
            LIZ$2(aCListenerS26S0300000_25, view);
        }
    }

    public static void LIZ$1(ACListenerS26S0300000_25 aCListenerS26S0300000_25, View view) {
        Integer num;
        aCListenerS26S0300000_25.getClass();
        C1123560fEd c1123560fEd = ((CrossDiversionManager) aCListenerS26S0300000_25.l0).LIZ;
        String simpleName = null;
        if (c1123560fEd != null) {
            num = c1123560fEd.LJ;
        } else {
            num = null;
        }
        C543580LDl.LIZIZ(String.valueOf(num), "close", ((CrossDiversionManager) aCListenerS26S0300000_25.l0).LJ);
        ((CrossDiversionManager) aCListenerS26S0300000_25.l0).LJIIIZ((Activity) aCListenerS26S0300000_25.l1, (C1123470fEU) aCListenerS26S0300000_25.l2, "close", null);
        CrossDiversionManager crossDiversionManager = (CrossDiversionManager) aCListenerS26S0300000_25.l0;
        crossDiversionManager.getClass();
        ThreadUtils.runOnUiThread(new RunnableC1123520fEZ(crossDiversionManager));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS26S0300000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.cro4.CrossDiversionManager$setViewListener$1$2", "com_ss_android_ugc_aweme_campaign_impl_cross_diversion_CrossDiversionManager$setViewListener$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS26S0300000_25 aCListenerS26S0300000_25, View view) {
        String str;
        String str2;
        C1153150g0M c1153150g0M;
        C1153150g0M c1153150g0M2;
        aCListenerS26S0300000_25.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
            FragmentActivity activity = ((SchoolVerifyDialogFragment) aCListenerS26S0300000_25.l0).getActivity();
            final TextView textView = (TextView) aCListenerS26S0300000_25.l1;
            final TextView textView2 = (TextView) aCListenerS26S0300000_25.l2;
            final SchoolVerifyDialogFragment schoolVerifyDialogFragment = (SchoolVerifyDialogFragment) aCListenerS26S0300000_25.l0;
            InterfaceC19396310nm interfaceC19396310nm = new InterfaceC19396310nm() { // from class: X.0g0K
                @Override // X.InterfaceC19396310nm
                public final void onDialogDismiss() {
                }

                @Override // X.InterfaceC19396310nm
                public final void LIZ(String str3) {
                    String str4;
                    String str5;
                    C1153150g0M c1153150g0M3;
                    MutableLiveData<String> mutableLiveData;
                    TextView textView3 = textView;
                    String str6 = "";
                    if (str3 == null) {
                        str4 = "";
                    } else {
                        str4 = str3;
                    }
                    textView3.setText(str4);
                    textView2.setText("");
                    C1153140g0L vm = schoolVerifyDialogFragment.getVm();
                    if (vm != null && (mutableLiveData = vm.b) != null) {
                        if (str3 != null) {
                            str6 = str3;
                        }
                        mutableLiveData.postValue(str6);
                    }
                    C1153140g0L vm2 = schoolVerifyDialogFragment.getVm();
                    if (vm2 != null) {
                        vm2.d = "select";
                    }
                    textView.requestLayout();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("university_name", str3);
                    C1153140g0L vm3 = schoolVerifyDialogFragment.getVm();
                    if (vm3 != null && (c1153150g0M3 = vm3.f) != null) {
                        str5 = c1153150g0M3.LIZ;
                    } else {
                        str5 = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_from", str5);
                    eventMapBuilderNewBuilder.appendParam("school_detail_id", schoolVerifyDialogFragment.getSchoolId());
                    eventMapBuilderNewBuilder.appendParam("school_detail_name", schoolVerifyDialogFragment.getSchoolName());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("set_university", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.school.campus2023.verify.SchoolVerifyDialogFragment", "com.ss.android.ugc.aweme.school.campus2023.verify.SchoolVerifyDialogFragment$initView$3$1", "onSchoolSelected", "(Ljava/lang/String;)V", "0");
                }
            };
            C1153140g0L vm = schoolVerifyDialogFragment.getVm();
            if (vm != null && (c1153150g0M2 = vm.f) != null) {
                str = c1153150g0M2.LIZ;
            } else {
                str = null;
            }
            c19512111Fk.showSearchSchoolDialog(activity, interfaceC19396310nm, str);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            C1153140g0L vm2 = ((SchoolVerifyDialogFragment) aCListenerS26S0300000_25.l0).getVm();
            if (vm2 != null && (c1153150g0M = vm2.f) != null) {
                str2 = c1153150g0M.LIZ;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
            eventMapBuilderNewBuilder.appendParam("school_detail_id", ((SchoolVerifyDialogFragment) aCListenerS26S0300000_25.l0).getSchoolId());
            eventMapBuilderNewBuilder.appendParam("school_detail_name", ((SchoolVerifyDialogFragment) aCListenerS26S0300000_25.l0).getSchoolName());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("school_selection_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.school.campus2023.verify.SchoolVerifyDialogFragment", "com.ss.android.ugc.aweme.school.campus2023.verify.SchoolVerifyDialogFragment$initView$3", "com_ss_android_ugc_aweme_school_campus2023_verify_SchoolVerifyDialogFragment$initView$3__onClick$___twin___", "(Landroid/view/View;)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS26S0300000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sch.cam21.ver.SchoolVerifyDialogFragment$initView$3", "com_ss_android_ugc_aweme_school_campus2023_verify_SchoolVerifyDialogFragment$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS26S0300000_25 aCListenerS26S0300000_25, View view) {
        Integer num;
        String str;
        ((CrossDiversionManager) aCListenerS26S0300000_25.l0).getClass();
        C1123560fEd c1123560fEd = ((CrossDiversionManager) aCListenerS26S0300000_25.l0).LIZ;
        String simpleName = null;
        if (c1123560fEd != null) {
            num = c1123560fEd.LJ;
        } else {
            num = null;
        }
        C543580LDl.LIZIZ(String.valueOf(num), "back", ((CrossDiversionManager) aCListenerS26S0300000_25.l0).LJ);
        ((CrossDiversionManager) aCListenerS26S0300000_25.l0).LJIIIZ((Activity) aCListenerS26S0300000_25.l1, (C1123470fEU) aCListenerS26S0300000_25.l2, "back", null);
        CrossDiversionManager crossDiversionManager = (CrossDiversionManager) aCListenerS26S0300000_25.l0;
        crossDiversionManager.getClass();
        ThreadUtils.runOnUiThread(new RunnableC1123520fEZ(crossDiversionManager));
        try {
            C1123560fEd c1123560fEd2 = ((CrossDiversionManager) aCListenerS26S0300000_25.l0).LIZ;
            if (c1123560fEd2 != null && (str = c1123560fEd2.LIZLLL) != null) {
                Activity activity = (Activity) aCListenerS26S0300000_25.l1;
                Intent intent = new Intent();
                intent.setData(Uri.parse(str));
                intent.setFlags(268435456);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cam2.cro4.CrossDiversionManager$setViewListener$1$1", "com_ss_android_ugc_aweme_campaign_impl_cross_diversion_CrossDiversionManager$setViewListener$1$1__onClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            ((CrossDiversionManager) aCListenerS26S0300000_25.l0).LJIIIZ((Activity) aCListenerS26S0300000_25.l1, (C1123470fEU) aCListenerS26S0300000_25.l2, "error", null);
            CrossDiversionManager crossDiversionManager2 = (CrossDiversionManager) aCListenerS26S0300000_25.l0;
            crossDiversionManager2.getClass();
            ThreadUtils.runOnUiThread(new RunnableC1123520fEZ(crossDiversionManager2));
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startActivity err: ");
            sb.append(th.getMessage());
            campaignLogger.e("CrossDiversionManager", StringBuilderCache.release(sb));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS26S0300000_25.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.cro4.CrossDiversionManager$setViewListener$1$1", "com_ss_android_ugc_aweme_campaign_impl_cross_diversion_CrossDiversionManager$setViewListener$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS26S0300000_25(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj3;
        this.l1 = obj;
        this.l2 = obj2;
    }
}
