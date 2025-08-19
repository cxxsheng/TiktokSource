package X;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.following.reminder.panel.FollowSetUpdateReminderViewModel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lgk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C553630Lgk extends AmeBaseFragment {
    public C558670Los d;
    public FollowSetUpdateReminderViewModel e;
    public C556300Ll3 f;
    public Map<Integer, View> c = new LinkedHashMap();
    public final String g = "FollowVideoUpdateSettingPanel";

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/following/reminder/limit/FollowVideoAndLiveUpdateSettingFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FollowVideoAndLiveUpdateSettingFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel = this.e;
        if (followSetUpdateReminderViewModel != null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            followSetUpdateReminderViewModel.dl1(context);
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

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        NextLiveData<Integer> nextLiveData;
        NextLiveData<C556320Ll5> nextLiveData2;
        NextLiveData<List<C556320Ll5>> nextLiveData3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ButtonTitleBar buttonTitleBar = (ButtonTitleBar) _$_findCachedViewById(R.id._3w3_res_0x7f0ac1ff);
        if (buttonTitleBar != null) {
            buttonTitleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0Lgj
                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view2) {
                }

                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view2) {
                    FragmentActivity activity = this.a.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }
            });
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._3xj_res_0x7f0ac213);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS40S0100000_2(this, 2224));
        }
        this.f = new C556300Ll3();
        ((RecyclerView) _$_findCachedViewById(R.id._3xi_res_0x7f0ac212)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((RecyclerView) _$_findCachedViewById(R.id._3xi_res_0x7f0ac212)).setAdapter(this.f);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        C558670Los c558670Los = (C558670Los) ViewModelProviders.of(activity).get(C558670Los.class);
        this.d = c558670Los;
        if (c558670Los != null && (nextLiveData3 = c558670Los.a) != null) {
            nextLiveData3.observe(this, new AObjectS151S0100000_13(this, 37));
        }
        C558670Los c558670Los2 = this.d;
        if (c558670Los2 != null && (nextLiveData2 = c558670Los2.c) != null) {
            nextLiveData2.observe(this, new AObjectS151S0100000_13(this, 38));
        }
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id._3xg_res_0x7f0ac210);
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(null);
        }
        C558670Los c558670Los3 = this.d;
        if (c558670Los3 != null && (nextLiveData = c558670Los3.b) != null) {
            nextLiveData.observe(this, new AObjectS151S0100000_13(this, 39));
        }
        C558670Los c558670Los4 = this.d;
        if (c558670Los4 != null) {
            c558670Los4.init();
        }
        FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel = (FollowSetUpdateReminderViewModel) ViewModelProviders.of(this).get(FollowSetUpdateReminderViewModel.class);
        this.e = followSetUpdateReminderViewModel;
        if (followSetUpdateReminderViewModel != null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            followSetUpdateReminderViewModel.kl1(context, 1, 1, 1);
        }
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("enterFrom")) == null) {
            string = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_notification_setting_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.reminder.panel.FollowUpdateReminderMobHelper", "com.ss.android.ugc.aweme.following.reminder.panel.FollowUpdateReminderMobHelper", "mobEnterNotificationSettingPage", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d11f5, viewGroup, false);
    }
}
