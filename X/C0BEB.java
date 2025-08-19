package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BEB, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BEB extends C0BED implements View.OnClickListener {
    public Map<Integer, View> c = new LinkedHashMap();

    @Override // X.C0BED, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/vcd/migration/RelationAuthFragment";
    }

    @Override // X.C0BED, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RelationAuthFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            uV(this, view);
        } else {
            OperateMonitor.onClick(view, C0BEB.class.getName());
            uV(this, view);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void vV(boolean z) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putBoolean("auth_relation", z);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((C0BEA) ViewModelProviders.of(activity).get(C0BEA.class)).b.postValue(arguments);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.a_r_res_0x7f0a0c5b), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.a_u_res_0x7f0a0c5e), this);
        C1362860lSb.LIZJ(_$_findCachedViewById(R.id.a_r_res_0x7f0a0c5b));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        eventMapBuilderNewBuilder.appendParam("enter_from", (String) C0BE8.LIZ(activity).getValue());
        TrackerAttributionWrapper.LIZJ("vcd_relation_page_enter", "com.ss.android.ugc.vcd.migration.RelationAuthFragment", "com.ss.android.ugc.vcd.migration.RelationAuthFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0", eventMapBuilderNewBuilder.builder());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void uV(C0BEB c0beb, View view) {
        Integer numValueOf;
        c0beb.getClass();
        String simpleName = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.a_r_res_0x7f0a0c5b) {
                if (!NoDoubleClickUtils.isDoubleClick(view)) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    FragmentActivity activity = c0beb.getActivity();
                    Intrinsics.checkNotNull(activity);
                    eventMapBuilderNewBuilder.appendParam("enter_from", (String) C0BE8.LIZ(activity).getValue());
                    TrackerAttributionWrapper.LIZJ("vcd_relation_page_confirm", "com.ss.android.ugc.vcd.migration.RelationAuthFragment", "com.ss.android.ugc.vcd.migration.RelationAuthFragment", "com_ss_android_ugc_vcd_migration_RelationAuthFragment__onClick$___twin___", "(Landroid/view/View;)V", "0", eventMapBuilderNewBuilder.builder());
                    c0beb.vV(true);
                }
            } else if (numValueOf.intValue() == R.id.a_u_res_0x7f0a0c5e && !NoDoubleClickUtils.isDoubleClick(view)) {
                c0beb.vV(false);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0beb.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.vc.mig.RelationAuthFragment", "com_ss_android_ugc_vcd_migration_RelationAuthFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d442a, viewGroup, false);
    }
}
