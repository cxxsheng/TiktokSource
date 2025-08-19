package Y;

import X.C0XNL;
import X.C925540a5F;
import X.C925570a5I;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.profile.ui.component.ProfileCommonComponent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.livesdk.profile.viewmodel.VSProgramViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;

/* loaded from: classes16.dex */
public class ACListenerS14S0101000_22 implements View.OnClickListener {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS14S0101000_22 aCListenerS14S0101000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS14S0101000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0101000_22.class.getName());
            LIZ$0(aCListenerS14S0101000_22, view);
        }
    }

    public static final void onClick$1(ACListenerS14S0101000_22 aCListenerS14S0101000_22, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS14S0101000_22, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0101000_22.class.getName());
            LIZ$1(aCListenerS14S0101000_22, view);
        }
    }

    public static void LIZ$0(ACListenerS14S0101000_22 aCListenerS14S0101000_22, View view) {
        String simpleName = null;
        ((ProfileCommonComponent) aCListenerS14S0101000_22.l0).LIZ.LIZIZ().jb1("small_shop_entrance", null);
        ProfileCommonComponent profileCommonComponent = (ProfileCommonComponent) aCListenerS14S0101000_22.l0;
        int i = aCListenerS14S0101000_22.i1;
        FragmentActivity activity = profileCommonComponent.LIZIZ.getActivity();
        if (activity != null) {
            profileCommonComponent.LIZ.LIZ().uH0(activity, i, ProfileCommonComponent.class, "live_personal_card");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0101000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.ProfileCommonComponent$initShopEntrance$1$1", "com_bytedance_android_live_profile_ui_component_ProfileCommonComponent$initShopEntrance$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS14S0101000_22 aCListenerS14S0101000_22, View view) {
        String simpleName;
        aCListenerS14S0101000_22.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C925540a5F c925540a5F = (C925540a5F) aCListenerS14S0101000_22.l0;
        if (jCurrentTimeMillis - c925540a5F.f >= 1000) {
            c925540a5F.f = jCurrentTimeMillis;
            c925540a5F.d.LIZ(c925540a5F.c.get(aCListenerS14S0101000_22.i1));
            int size = ((C925540a5F) aCListenerS14S0101000_22.l0).c.size() - aCListenerS14S0101000_22.i1;
            VSProgramViewModel vSProgramViewModel = ((C925540a5F) aCListenerS14S0101000_22.l0).b;
            String str = vSProgramViewModel.n;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = vSProgramViewModel.p;
            if (str3 != null) {
                str2 = str3;
            }
            HashMap map = new HashMap();
            map.put("enter_from", "others_homepage");
            map.put("enter_method", "click");
            map.put("previous_page", str2);
            map.put("to_user_id", str);
            map.put("is_vs", ProfileManager.VERSION);
            map.put("tag_ordinal_position", String.valueOf(size));
            map.put("tab_name", "vs_show");
            C925570a5I.LIZJ("change_profile_secondary_tag", map);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0101000_22.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.li.pr.v.VSProgramSeasonAdapter$onBindViewHolder$1", "com_bytedance_livesdk_profile_view_VSProgramSeasonAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS14S0101000_22(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
