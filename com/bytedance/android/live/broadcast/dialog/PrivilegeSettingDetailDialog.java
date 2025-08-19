package com.bytedance.android.live.broadcast.dialog;

import X.C1441205dn;
import X.C1637570sbg;
import X.C2359291HGy;
import X.C260130A1g;
import X.C289910BHu;
import X.C941030aUE;
import X.C945080aal;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS90S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.LivePrivilegeSettingApi;
import com.bytedance.android.live.broadcast.api.model.ScreenChatSettingGetResponse;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PrivilegeSettingDetailDialog extends LiveDialogFragment {
    public static final C1441205dn Companion = new Object() { // from class: X.05dn
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Map<Integer, Integer> fans2idMap;
    public final Map<Integer, Integer> follow2idMap;
    public final Map<Integer, Integer> id2fansMap;
    public final Map<Integer, Integer> id2followMap;
    public final Map<Integer, Integer> id2liveMap;
    public final Map<Integer, Integer> live2idMap;
    public View mView;

    public final Map<Integer, Integer> getFans2idMap() {
        return this.fans2idMap;
    }

    public final Map<Integer, Integer> getFollow2idMap() {
        return this.follow2idMap;
    }

    public final Map<Integer, Integer> getId2fansMap() {
        return this.id2fansMap;
    }

    public final Map<Integer, Integer> getId2followMap() {
        return this.id2followMap;
    }

    public final Map<Integer, Integer> getId2liveMap() {
        return this.id2liveMap;
    }

    public final Map<Integer, Integer> getLive2idMap() {
        return this.live2idMap;
    }

    public final View getMView() {
        return this.mView;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final void getPrivilegeBarrageSetting() {
        Observable<C941030aUE<ScreenChatSettingGetResponse>> privilegeBarrageSetting = ((LivePrivilegeSettingApi) LiveClient.get().getService(LivePrivilegeSettingApi.class)).getPrivilegeBarrageSetting();
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        privilegeBarrageSetting.compose(new C945080aal()).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 24), 4), new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(8), 4));
    }

    private final void initViews() {
        getPrivilegeBarrageSetting();
        ((RadioGroup) _$_findCachedViewById(R.id.j_0_res_0x7f0a459d)).setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: X.05dh
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_PRIVILEGE_SETTING_FOLLOW;
                Integer num = this.LIZ.getId2followMap().get(Integer.valueOf(i));
                Intrinsics.checkNotNull(num);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, num);
                this.LIZ.sendPrivilegeBarrageSetting();
            }
        });
        ((RadioGroup) _$_findCachedViewById(R.id.j_j)).setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: X.05di
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_PRIVILEGE_SETTING_LIVE;
                Integer num = this.LIZ.getId2liveMap().get(Integer.valueOf(i));
                Intrinsics.checkNotNull(num);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, num);
                this.LIZ.sendPrivilegeBarrageSetting();
            }
        });
        ((RadioGroup) _$_findCachedViewById(R.id.j_z_res_0x7f0a459c)).setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: X.05dj
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_PRIVILEGE_SETTING_FANS;
                Integer num = this.LIZ.getId2fansMap().get(Integer.valueOf(i));
                Intrinsics.checkNotNull(num);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, num);
                this.LIZ.sendPrivilegeBarrageSetting();
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.miu), new View.OnClickListener() { // from class: X.04dy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1187504dy.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1187504dy viewOnClickListenerC1187504dy, View view) {
                String simpleName;
                viewOnClickListenerC1187504dy.getClass();
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11abc4));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1187504dy.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.di.PrivilegeSettingDetailDialog$initViews$4", "com_bytedance_android_live_broadcast_dialog_PrivilegeSettingDetailDialog$initViews$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.uqi), new ACListenerS40S0100000_2(this, 210));
    }

    public final void sendPrivilegeBarrageSetting() {
        Integer numLIZ = LivePluginProperties.LIVE_PRIVILEGE_SETTING_FOLLOW.LIZ();
        Integer numLIZ2 = LivePluginProperties.LIVE_PRIVILEGE_SETTING_FANS.LIZ();
        Integer numLIZ3 = LivePluginProperties.LIVE_PRIVILEGE_SETTING_LIVE.LIZ();
        LivePrivilegeSettingApi livePrivilegeSettingApi = (LivePrivilegeSettingApi) LiveClient.get().getService(LivePrivilegeSettingApi.class);
        Intrinsics.checkNotNull(numLIZ);
        int iIntValue = numLIZ.intValue();
        Intrinsics.checkNotNull(numLIZ2);
        int iIntValue2 = numLIZ2.intValue();
        Intrinsics.checkNotNull(numLIZ3);
        Observable<C941030aUE<Unit>> privilegeBarrageSetting = livePrivilegeSettingApi.setPrivilegeBarrageSetting(true, iIntValue, iIntValue2, numLIZ3.intValue());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        privilegeBarrageSetting.compose(new C945080aal()).subscribe(new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(9), 4), new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(10), 4));
    }

    public PrivilegeSettingDetailDialog() {
        Integer numValueOf = Integer.valueOf(R.id.jc3);
        Integer numValueOf2 = Integer.valueOf(R.id.jc8);
        Integer numValueOf3 = Integer.valueOf(R.id.je0);
        Integer numValueOf4 = Integer.valueOf(R.id.jen);
        Integer numValueOf5 = Integer.valueOf(R.id.jea);
        Integer numValueOf6 = Integer.valueOf(R.id.jem);
        this.id2followMap = MapsKt__MapsKt.mapOf(TuplesKt.to(numValueOf, 0), TuplesKt.to(numValueOf2, 1), TuplesKt.to(numValueOf3, 2), TuplesKt.to(numValueOf4, 3), TuplesKt.to(numValueOf5, 7), TuplesKt.to(numValueOf6, 30));
        Integer numValueOf7 = Integer.valueOf(R.id.o87);
        Integer numValueOf8 = Integer.valueOf(R.id.o7y);
        this.id2liveMap = MapsKt__MapsKt.mapOf(TuplesKt.to(numValueOf7, 0), TuplesKt.to(numValueOf8, 1));
        Integer numValueOf9 = Integer.valueOf(R.id.h_y_res_0x7f0a3986);
        this.id2fansMap = MapsKt__MapsKt.mapOf(TuplesKt.to(numValueOf9, 0), TuplesKt.to(Integer.valueOf(R.id.h_m_res_0x7f0a3952), 1), TuplesKt.to(Integer.valueOf(R.id.h_r_res_0x7f0a3957), 3), TuplesKt.to(Integer.valueOf(R.id.h_s_res_0x7f0a3958), 5), TuplesKt.to(Integer.valueOf(R.id.h_t_res_0x7f0a3959), 9), TuplesKt.to(Integer.valueOf(R.id.h_n_res_0x7f0a3953), 12), TuplesKt.to(Integer.valueOf(R.id.h_o_res_0x7f0a3954), 15), TuplesKt.to(Integer.valueOf(R.id.h_p_res_0x7f0a3955), 17), TuplesKt.to(Integer.valueOf(R.id.h_q_res_0x7f0a3956), 20));
        this.follow2idMap = MapsKt__MapsKt.mapOf(TuplesKt.to(0, numValueOf), TuplesKt.to(1, numValueOf2), TuplesKt.to(2, numValueOf3), TuplesKt.to(3, numValueOf4), TuplesKt.to(7, numValueOf5), TuplesKt.to(30, numValueOf6));
        this.live2idMap = MapsKt__MapsKt.mapOf(TuplesKt.to(0, numValueOf7), TuplesKt.to(1, numValueOf8));
        this.fans2idMap = MapsKt__MapsKt.mapOf(TuplesKt.to(0, numValueOf9), TuplesKt.to(1, Integer.valueOf(R.id.h_m_res_0x7f0a3952)), TuplesKt.to(3, Integer.valueOf(R.id.h_r_res_0x7f0a3957)), TuplesKt.to(5, Integer.valueOf(R.id.h_s_res_0x7f0a3958)), TuplesKt.to(9, Integer.valueOf(R.id.h_t_res_0x7f0a3959)), TuplesKt.to(12, Integer.valueOf(R.id.h_n_res_0x7f0a3953)), TuplesKt.to(15, Integer.valueOf(R.id.h_o_res_0x7f0a3954)), TuplesKt.to(17, Integer.valueOf(R.id.h_p_res_0x7f0a3955)), TuplesKt.to(20, Integer.valueOf(R.id.h_q_res_0x7f0a3956)));
        setNoTitleAndCancelOutside(true);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    public final void setMView(View view) {
        this.mView = view;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return super.onCreateDialog(bundle);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b7e);
        setAnimationType("right");
        setShouldUseNewPanel(true);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void setCheckedStatus(C260130A1g c260130A1g) {
        if (c260130A1g != null) {
            RadioGroup radioGroup = (RadioGroup) _$_findCachedViewById(R.id.j_0_res_0x7f0a459d);
            Integer num = this.follow2idMap.get(c260130A1g.c);
            Intrinsics.checkNotNull(num);
            radioGroup.check(num.intValue());
            RadioGroup radioGroup2 = (RadioGroup) _$_findCachedViewById(R.id.j_z_res_0x7f0a459c);
            Integer num2 = this.fans2idMap.get(c260130A1g.d);
            Intrinsics.checkNotNull(num2);
            radioGroup2.check(num2.intValue());
            RadioGroup radioGroup3 = (RadioGroup) _$_findCachedViewById(R.id.j_j);
            Integer num3 = this.live2idMap.get(c260130A1g.e);
            Intrinsics.checkNotNull(num3);
            radioGroup3.check(num3.intValue());
            PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_PRIVILEGE_SETTING_FOLLOW;
            Integer num4 = c260130A1g.c;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, num4);
            PluginProperty<Integer> pluginProperty2 = LivePluginProperties.LIVE_PRIVILEGE_SETTING_FANS;
            Integer num5 = c260130A1g.d;
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, num5);
            PluginProperty<Integer> pluginProperty3 = LivePluginProperties.LIVE_PRIVILEGE_SETTING_LIVE;
            Integer num6 = c260130A1g.e;
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, num6);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews();
    }

    @JvmStatic
    public static final void open(Context context, String from) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(from, "from");
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (supportFragmentManager.findFragmentByTag("PrivilegeSettingDetailDialog") instanceof PrivilegeSettingDetailDialog) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("PrivilegeSettingDetailDialog");
                Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.dialog.PrivilegeSettingDetailDialog");
                LiveBottomSheetDialogFragment liveBottomSheetDialogFragment = (LiveBottomSheetDialogFragment) fragmentFindFragmentByTag;
                liveBottomSheetDialogFragment.setAnimationType("right");
                liveBottomSheetDialogFragment.setShouldUseNewPanel(true);
                if (!liveBottomSheetDialogFragment.isAdded()) {
                    liveBottomSheetDialogFragment.showNow(supportFragmentManager, "PrivilegeSettingDetailDialog");
                } else {
                    return;
                }
            } else {
                new PrivilegeSettingDetailDialog().showNow(supportFragmentManager, "PrivilegeSettingDetailDialog");
            }
            HashMap map = new HashMap();
            map.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
            map.put("enter_from", from);
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_danmu_restriction_settings_show", map, new Object[0]);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a6f, viewGroup, false);
        this.mView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
