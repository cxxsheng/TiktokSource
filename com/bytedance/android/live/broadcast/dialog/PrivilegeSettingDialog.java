package com.bytedance.android.live.broadcast.dialog;

import X.AbstractC19783912Ly;
import X.C05X1;
import X.C1439905da;
import X.C1444670naY;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C2359291HGy;
import X.C2585009xt;
import X.C274780Aj3;
import X.C289910BHu;
import X.C303170Bnk;
import X.C303200Bnn;
import X.C303220Bnp;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1485280oe3;
import X.InterfaceC1621510sBm;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.LivePrivilegeSettingApi;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.model.SwitchStatus;
import com.bytedance.android.live.broadcast.model.SwitchType;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS17S0010000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PrivilegeSettingDialog extends LiveDialogFragment {
    public static final C1439905da Companion = new C1439905da();
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public C2585009xt fansClubConfig;
    public boolean isMediaLiveMode;
    public final PreviewWidgetContext previewWidgetContext;
    public final Lazy revenueSwitchConfig$delegate;

    @JvmStatic
    public static final void open(Context context, boolean z, C2585009xt c2585009xt) {
        Companion.getClass();
        C1439905da.LIZ(context, z, c2585009xt);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public final C303220Bnp getRevenueSwitchConfig() {
        return (C303220Bnp) this.revenueSwitchConfig$delegate.getValue();
    }

    public PrivilegeSettingDialog() {
        PreviewWidgetContext.H.getClass();
        this.previewWidgetContext = C303170Bnk.LIZ();
        this.revenueSwitchConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(6));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        LiveMode value;
        Object obj;
        Object obj2;
        String str;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        super.onDestroyView();
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        PreviewWidgetContext previewWidgetContext = this.previewWidgetContext;
        if (previewWidgetContext != null && (interfaceC1162204ZtGl1 = previewWidgetContext.gl1()) != null) {
            value = interfaceC1162204ZtGl1.getValue();
        } else {
            value = null;
        }
        map.put("live_type", C1444670naY.LIZJ(value));
        boolean zBooleanValue = LivePluginProperties.LIVE_SETTING_GIFT_OPEN_USE_DEFAULT.LIZ().booleanValue();
        String str2 = ProfileManager.VERSION;
        if (!zBooleanValue) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_gift_on", obj);
        if (!LivePluginProperties.LIVE_SETTING_FANS_CLUB_OPEN.LIZ().booleanValue()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("is_fans_on", obj2);
        C2585009xt c2585009xt = this.fansClubConfig;
        if (c2585009xt != null && c2585009xt.a == 2) {
            str = "commerce";
        } else {
            str = "live";
        }
        map.put("fans_mode", str);
        if (!LivePluginProperties.LIVE_SETTING_REDPACKET_OPEN.LIZ().booleanValue()) {
            str2 = "0";
        }
        map.put("is_redpackage_on", str2);
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        if (currentUserIdStr == null) {
            currentUserIdStr = "";
        }
        map.put("anchor_id", currentUserIdStr);
        iLiveLoggerLIZLLL.sendLog("livesdk_takepage_paid_live_setting_page_leave", map, new Object[0]);
        _$_clearFindViewByIdCache();
    }

    private final void initViews() {
        InterfaceC1162704Zy<RoomCreateInfo> interfaceC1162704ZyKl1;
        RoomCreateInfo value;
        TextView textView = (TextView) _$_findCachedViewById(R.id.uqp);
        C303200Bnn c303200Bnn = C303200Bnn.LIZ;
        String strLJIIIZ = c303200Bnn.getValue().LJIIIZ();
        if (strLJIIIZ == null) {
            strLJIIIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11a393);
        }
        textView.setText(strLJIIIZ);
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.j16);
        String strLJ = c303200Bnn.getValue().LJ();
        if (strLJ == null) {
            strLJ = C1621630sBy.LJJIII(R.string.__res_0x7f11a180);
        }
        textView2.setText(strLJ);
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.h_6_res_0x7f0a3966);
        String strLIZJ = c303200Bnn.getValue().LIZJ();
        if (strLIZJ == null) {
            strLIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11abf1);
        }
        textView3.setText(strLIZJ);
        TextView textView4 = (TextView) _$_findCachedViewById(R.id.vte);
        String strLJIIIIZZ = c303200Bnn.getValue().LJIIIIZZ();
        if (strLJIIIIZZ == null) {
            strLJIIIIZZ = C1621630sBy.LJJIII(R.string.__res_0x7f11a45b);
        }
        textView4.setText(strLJIIIIZZ);
        TextView textView5 = (TextView) _$_findCachedViewById(R.id._4uz_res_0x7f0ac7f6);
        String strLJIIJ = c303200Bnn.getValue().LJIIJ();
        if (strLJIIJ == null) {
            strLJIIJ = C1621630sBy.LJJIII(R.string.__res_0x7f11abf3);
        }
        textView5.setText(strLJIIJ);
        Integer numLIZ = LivePluginProperties.LIVE_SETTING_GIFT_OPEN.LIZ();
        boolean z = true;
        if (numLIZ != null && numLIZ.intValue() == 1) {
            _$_findCachedViewById(R.id.uqn).setVisibility(0);
        } else {
            _$_findCachedViewById(R.id.uqn).setVisibility(8);
            _$_findCachedViewById(R.id.ue8).setVisibility(8);
            _$_findCachedViewById(R.id.uqo).setVisibility(8);
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_SETTING_REDPACKET_OPEN;
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        }
        LiveSwitchButton liveSwitchButton = (LiveSwitchButton) _$_findCachedViewById(R.id.j15);
        Boolean boolLIZ = LivePluginProperties.LIVE_SETTING_GIFT_OPEN_USE_DEFAULT.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        liveSwitchButton.setChecked(boolLIZ.booleanValue());
        LiveSwitchButton liveSwitchButton2 = (LiveSwitchButton) _$_findCachedViewById(R.id.vtd);
        PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_SETTING_REDPACKET_OPEN;
        Boolean boolLIZ2 = pluginProperty2.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ2, "getValue(...)");
        liveSwitchButton2.setChecked(boolLIZ2.booleanValue());
        PreviewWidgetContext previewWidgetContext = this.previewWidgetContext;
        if (previewWidgetContext == null || (interfaceC1162704ZyKl1 = previewWidgetContext.kl1()) == null || (value = interfaceC1162704ZyKl1.getValue()) == null || !value.b1) {
            z = false;
        }
        if (z) {
            _$_findCachedViewById(R.id.ue__res_0x7f0a8631).setVisibility(0);
            _$_findCachedViewById(R.id.uqr).setVisibility(0);
            LiveSwitchButton liveSwitchButton3 = (LiveSwitchButton) _$_findCachedViewById(R.id._4uy_res_0x7f0ac7f5);
            Boolean boolLIZ3 = LivePluginProperties.LIVE_SETTING_VIP_OPEN.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ3, "getValue(...)");
            liveSwitchButton3.setChecked(boolLIZ3.booleanValue());
            logSettingPageVIPButtonShow(((LiveSwitchButton) _$_findCachedViewById(R.id._4uy_res_0x7f0ac7f5)).isChecked());
        }
        LiveSwitchButton liveSwitchButton4 = (LiveSwitchButton) _$_findCachedViewById(R.id.h_5_res_0x7f0a3965);
        PluginProperty<Boolean> pluginProperty3 = LivePluginProperties.LIVE_SETTING_FANS_CLUB_OPEN;
        Boolean boolLIZ4 = pluginProperty3.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ4, "getValue(...)");
        liveSwitchButton4.setChecked(boolLIZ4.booleanValue());
        logSettingPageFansClubButtonShow(((LiveSwitchButton) _$_findCachedViewById(R.id.h_5_res_0x7f0a3965)).isChecked());
        ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().isEnableShowCommerceSale();
        _$_findCachedViewById(R.id.j16).setVisibility(0);
        if (this.isMediaLiveMode) {
            _$_findCachedViewById(R.id.ue1).setVisibility(8);
            _$_findCachedViewById(R.id.uql).setVisibility(8);
            Boolean bool2 = Boolean.FALSE;
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, bool2);
            _$_findCachedViewById(R.id.ue8).setVisibility(8);
            _$_findCachedViewById(R.id.uqo).setVisibility(8);
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, bool2);
        } else {
            C2585009xt c2585009xt = this.fansClubConfig;
            if (c2585009xt != null) {
                View view_$_findCachedViewById = _$_findCachedViewById(R.id.uqm);
                Boolean boolLIZ5 = pluginProperty3.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ5, "getValue(...)");
                updateFansClubViewVisibility(boolLIZ5.booleanValue());
                initFansClubView(view_$_findCachedViewById, c2585009xt);
            }
        }
        ((LiveSwitchButton) _$_findCachedViewById(R.id.j15)).setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.0Bnr
            @Override // X.InterfaceC1621510sBm
            public final void onCheckedChanged(LiveSwitchButton liveSwitchButton5, boolean z2) {
                PluginProperty<Boolean> pluginProperty4 = LivePluginProperties.LIVE_SETTING_GIFT_OPEN_USE_DEFAULT;
                Boolean boolValueOf = Boolean.valueOf(z2);
                pluginProperty4.getClass();
                C289910BHu.LJ(pluginProperty4, boolValueOf);
                this.a.sendLogGiftSwitchChanged(z2);
            }
        });
        ((LiveSwitchButton) _$_findCachedViewById(R.id.vtd)).setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.0Bno
            @Override // X.InterfaceC1621510sBm
            public final void onCheckedChanged(LiveSwitchButton liveSwitchButton5, boolean z2) {
                PluginProperty<Boolean> pluginProperty4 = LivePluginProperties.LIVE_SETTING_REDPACKET_OPEN;
                Boolean boolValueOf = Boolean.valueOf(z2);
                pluginProperty4.getClass();
                C289910BHu.LJ(pluginProperty4, boolValueOf);
            }
        });
        ((LiveSwitchButton) _$_findCachedViewById(R.id._4uy_res_0x7f0ac7f5)).setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: com.bytedance.android.live.broadcast.dialog.PrivilegeSettingDialog.initViews.4
            @Override // X.InterfaceC1621510sBm
            public final void onCheckedChanged(LiveSwitchButton liveSwitchButton5, boolean z2) {
                PrivilegeSettingDialog.this.logSettingPageVIPButtonClick(z2);
                Observable<AbstractC19783912Ly> buyVIPSetting = ((LivePrivilegeSettingApi) LiveClient.get().getService(LivePrivilegeSettingApi.class)).setBuyVIPSetting(z2 ? 1 : 0);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                buyVIPSetting.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS17S0010000_6(z2, 0), 9), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(liveSwitchButton5, 22), 9));
            }
        });
        ((LiveSwitchButton) _$_findCachedViewById(R.id.h_5_res_0x7f0a3965)).setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.0Bnq
            @Override // X.InterfaceC1621510sBm
            public final void onCheckedChanged(LiveSwitchButton liveSwitchButton5, boolean z2) {
                this.a.logSettingPageFansClubButtonClick(z2);
                PluginProperty<Boolean> pluginProperty4 = LivePluginProperties.LIVE_SETTING_FANS_CLUB_OPEN;
                Boolean boolValueOf = Boolean.valueOf(z2);
                pluginProperty4.getClass();
                C289910BHu.LJ(pluginProperty4, boolValueOf);
                this.a.updateFansClubViewVisibility(z2);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.uqj), new ACListenerS40S0100000_2(this, 211));
        LiveSwitchButton liveSwitchButton5 = (LiveSwitchButton) _$_findCachedViewById(R.id.j15);
        LiveSwitchButton liveSwitchButton6 = (LiveSwitchButton) _$_findCachedViewById(R.id._4uy_res_0x7f0ac7f5);
        LiveSwitchButton liveSwitchButton7 = (LiveSwitchButton) _$_findCachedViewById(R.id.vtd);
        LiveSwitchButton liveSwitchButton8 = (LiveSwitchButton) _$_findCachedViewById(R.id.h_5_res_0x7f0a3965);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveSwitchButton5, new ACListenerS16S0200000_2(this, liveSwitchButton5, 56));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveSwitchButton6, new ACListenerS16S0200000_2(this, liveSwitchButton6, 57));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveSwitchButton7, new ACListenerS16S0200000_2(this, liveSwitchButton7, 58));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveSwitchButton8, new ACListenerS16S0200000_2(this, liveSwitchButton8, 55));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b7e);
        setAnimationType("right");
        setShouldUseNewPanel(true);
    }

    private final void logSettingPageFansClubButtonShow(boolean z) {
        String currentUserIdStr;
        String str;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        map.put("anchor_id", currentUserIdStr);
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        map.put("button_type", str);
        iLiveLoggerLIZLLL.sendLog("livesdk_anchor_setting_revenue_function_fansclub_show", map, new Object[0]);
    }

    private final void logSettingPageVIPButtonShow(boolean z) {
        String currentUserIdStr;
        String str;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        map.put("anchor_id", currentUserIdStr);
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        map.put("button_type", str);
        iLiveLoggerLIZLLL.sendLog("livesdk_anchor_setting_revenue_function_livevip_show", map, new Object[0]);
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

    public final void logSettingPageFansClubButtonClick(boolean z) {
        String currentUserIdStr;
        String str;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        map.put("anchor_id", currentUserIdStr);
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        map.put("click_type", str);
        iLiveLoggerLIZLLL.sendLog("livesdk_anchor_setting_revenue_function_fansclub_click", map, new Object[0]);
    }

    public final void logSettingPageVIPButtonClick(boolean z) {
        String currentUserIdStr;
        String str;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        map.put("anchor_id", currentUserIdStr);
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        map.put("click_type", str);
        iLiveLoggerLIZLLL.sendLog("livesdk_anchor_setting_revenue_function_livevip_click", map, new Object[0]);
    }

    public final void updateFansClubViewVisibility(boolean z) {
        if (z && this.fansClubConfig != null) {
            _$_findCachedViewById(R.id.uqm).setVisibility(0);
            _$_findCachedViewById(R.id.bottom_space).setVisibility(8);
        } else {
            _$_findCachedViewById(R.id.uqm).setVisibility(8);
            _$_findCachedViewById(R.id.bottom_space).setVisibility(0);
        }
    }

    private final void sendPrivilegeBarrageSetting(boolean z) {
        Integer numLIZ = LivePluginProperties.LIVE_PRIVILEGE_SETTING_FOLLOW.LIZ();
        Integer numLIZ2 = LivePluginProperties.LIVE_PRIVILEGE_SETTING_FANS.LIZ();
        Integer numLIZ3 = LivePluginProperties.LIVE_PRIVILEGE_SETTING_LIVE.LIZ();
        LivePrivilegeSettingApi livePrivilegeSettingApi = (LivePrivilegeSettingApi) LiveClient.get().getService(LivePrivilegeSettingApi.class);
        Intrinsics.checkNotNull(numLIZ);
        int iIntValue = numLIZ.intValue();
        Intrinsics.checkNotNull(numLIZ2);
        int iIntValue2 = numLIZ2.intValue();
        Intrinsics.checkNotNull(numLIZ3);
        Observable<C941030aUE<Unit>> privilegeBarrageSetting = livePrivilegeSettingApi.setPrivilegeBarrageSetting(z, iIntValue, iIntValue2, numLIZ3.intValue());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        privilegeBarrageSetting.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(17), 9), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(18), 9));
    }

    public final void sendLogGiftSwitchChanged(boolean z) {
        String currentUserIdStr;
        String str;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        LiveMode value;
        String str2;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        map.put("anchor_id", currentUserIdStr);
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        map.put("send_gift_type", str);
        map.put("request_page", "live_start");
        PreviewWidgetContext previewWidgetContext = this.previewWidgetContext;
        if (previewWidgetContext != null && (interfaceC1162204ZtGl1 = previewWidgetContext.gl1()) != null && (value = interfaceC1162204ZtGl1.getValue()) != null) {
            int i = C05X1.LIZ[value.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            str2 = "";
                        } else {
                            str2 = "game";
                        }
                    } else {
                        str2 = "third_party";
                    }
                } else {
                    str2 = "voice_live";
                }
            } else {
                str2 = "video_live";
            }
            map.put("live_type", str2);
        }
        iLiveLoggerLIZLLL.sendLog("livesdk_anchor_click_gift_icon", map, new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews();
    }

    public final void clickEvent(LiveSwitchButton liveSwitchButton, SwitchType switchType) {
        SwitchStatus switchStatus;
        boolean z = !liveSwitchButton.isChecked();
        if (z) {
            switchStatus = SwitchStatus.Open;
        } else {
            switchStatus = SwitchStatus.Close;
        }
        if (censorBuildNoticeDialog(SwitchType.Gift, switchStatus)) {
            return;
        }
        logRevenueSettingModuleEventClick("set_panel", switchType, switchStatus, null);
        liveSwitchButton.setChecked(z);
    }

    private final void initFansClubView(View view, C2585009xt c2585009xt) {
        int i;
        Context context = getContext();
        if (context == null) {
            return;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3cy_res_0x7f0abece);
        if (textView != null) {
            textView.setText(context.getString(R.string.__res_0x7f11abf0));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot);
        if (!LivePluginProperties.LIVE_SETTING_FANS_CLUB_MODE_DOT_SHOWN.LIZ().booleanValue()) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
        } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        if (c2585009xt.a == 2) {
            i = R.string.__res_0x7f11abd9;
        } else {
            i = R.string.__res_0x7f11abe5;
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3cu_res_0x7f0abeca);
        if (textView2 != null) {
            textView2.setVisibility(0);
            textView2.setText(context.getString(i));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS4S0300000_2(context, c2585009xt, this, 12));
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x008c, code lost:
    
        if (r10 < r5) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean censorBuildNoticeDialog(com.bytedance.android.live.broadcast.model.SwitchType r13, com.bytedance.android.live.broadcast.model.SwitchStatus r14) {
        /*
            r12 = this;
            android.content.Context r0 = r12.getContext()
            r4 = 0
            if (r0 != 0) goto L8
            return r4
        L8:
            com.bytedance.android.live.broadcast.preview.PreviewWidgetContext r0 = r12.previewWidgetContext
            r3 = 1
            if (r0 == 0) goto Lfd
            X.04Zy r0 = r0.kl1()
            if (r0 == 0) goto Lfd
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.live.broadcast.api.model.RoomCreateInfo r0 = (com.bytedance.android.live.broadcast.api.model.RoomCreateInfo) r0
            if (r0 == 0) goto Lfd
            int r0 = r0.g
            if (r0 != r3) goto Lfd
            X.0Bnp r0 = r12.getRevenueSwitchConfig()
            int r1 = r0.LIZLLL()
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Long> r0 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.LJIILL
            java.lang.Object r6 = r0.LIZ()
            java.lang.Long r6 = (java.lang.Long) r6
            if (r1 == 0) goto Lfc
            java.util.Date r5 = new java.util.Date
            r5.<init>()
            java.util.Date r2 = new java.util.Date
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            long r0 = r6.longValue()
            r2.<init>(r0)
            boolean r0 = r5.before(r2)
            r1 = 13
            if (r0 == 0) goto L8e
            long r10 = r6.longValue()
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r9 = 11
            r0.set(r9, r4)
            r6 = 12
            r0.set(r6, r4)
            r0.set(r1, r4)
            r5 = 14
            r0.set(r5, r4)
            long r7 = r0.getTimeInMillis()
            java.util.Calendar r2 = java.util.Calendar.getInstance()
            r0 = 5
            r2.add(r0, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r2.set(r9, r4)
            r2.set(r6, r4)
            r2.set(r1, r4)
            r2.set(r5, r4)
            long r5 = r2.getTimeInMillis()
            int r0 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r0 > 0) goto Lfc
            int r0 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r0 >= 0) goto Lfc
        L8e:
            java.lang.String r0 = "confirm_popup"
            r12.logRevenueSettingModuleEventShow(r0, r13, r14)
            android.content.Context r7 = r12.getContext()
            if (r7 == 0) goto Lfb
            X.03wT r6 = new X.03wT
            X.0Bnp r0 = r12.getRevenueSwitchConfig()
            java.lang.String r8 = r0.LJI()
            java.lang.String r9 = ""
            if (r8 != 0) goto La8
            r8 = r9
        La8:
            X.0Bnp r0 = r12.getRevenueSwitchConfig()
            java.lang.String r0 = r0.LJII()
            if (r0 == 0) goto Lb3
            r9 = r0
        Lb3:
            X.0Bnp r0 = r12.getRevenueSwitchConfig()
            java.util.List r10 = r0.LIZIZ()
            X.0Bnp r0 = r12.getRevenueSwitchConfig()
            java.util.List r11 = r0.LIZ()
            r6.<init>(r7, r8, r9, r10, r11)
            X.0BVD r0 = X.C0BVD.LIZ()
            r0.getClass()
            com.bytedance.android.livesdk.widget.LiveDialog$Builder r5 = new com.bytedance.android.livesdk.widget.LiveDialog$Builder
            r5.<init>(r7, r1)
            X.0BfA r0 = r5.LIZ
            r0.LJIIJJI = r4
            X.0Bnp r0 = r12.getRevenueSwitchConfig()
            java.lang.String r1 = r0.LJI()
            X.0BfA r0 = r5.LIZ
            r0.LIZJ = r1
            r0.LJFF = r6
            X.0Bnp r0 = r12.getRevenueSwitchConfig()
            java.lang.String r2 = r0.LJFF()
            Y.ACListenerS100S0300000_6 r1 = new Y.ACListenerS100S0300000_6
            r0 = 0
            r1.<init>(r12, r13, r14, r0)
            r5.LIZJ(r4, r2, r1)
            r5.LIZLLL(r4, r3)
            r5.LJII()
        Lfb:
            return r3
        Lfc:
            return r4
        Lfd:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.dialog.PrivilegeSettingDialog.censorBuildNoticeDialog(com.bytedance.android.live.broadcast.model.SwitchType, com.bytedance.android.live.broadcast.model.SwitchStatus):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getLogDetail(com.bytedance.android.live.broadcast.model.SwitchStatus r5, com.bytedance.android.live.broadcast.model.SwitchType r6) {
        /*
            r4 = this;
            com.bytedance.android.live.broadcast.model.SwitchStatus r3 = com.bytedance.android.live.broadcast.model.SwitchStatus.Open
            java.lang.String r1 = "close"
            if (r5 != r3) goto L47
            java.lang.String r2 = "open"
        L8:
            com.bytedance.android.live.broadcast.model.SwitchType r0 = com.bytedance.android.live.broadcast.model.SwitchType.LiveFansClub
            if (r6 != r0) goto L3e
            if (r5 != r3) goto L10
            java.lang.String r1 = "open_live"
        L10:
            r2 = r1
        L11:
            int[] r1 = X.C05X1.LIZIZ
            int r0 = r6.ordinal()
            r1 = r1[r0]
            r0 = 1
            java.lang.String r3 = "\"}"
            if (r1 == r0) goto L77
            r0 = 2
            if (r1 == r0) goto L63
            r0 = 3
            if (r1 == r0) goto L63
            r0 = 4
            if (r1 == r0) goto L4f
            r0 = 5
            if (r1 != r0) goto L49
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "{\"send_redpackage\": \""
            r1.append(r0)
            r1.append(r2)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        L3e:
            com.bytedance.android.live.broadcast.model.SwitchType r0 = com.bytedance.android.live.broadcast.model.SwitchType.ShoppingFansClub
            if (r6 != r0) goto L11
            if (r5 != r3) goto L10
            java.lang.String r1 = "open_shopping"
            goto L10
        L47:
            r2 = r1
            goto L8
        L49:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L4f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "{\"buy_vip\": \""
            r1.append(r0)
            r1.append(r2)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        L63:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "{\"join_fansclub\": \""
            r1.append(r0)
            r1.append(r2)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        L77:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "{\"send_gift\": \""
            r1.append(r0)
            r1.append(r2)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.dialog.PrivilegeSettingDialog.getLogDetail(com.bytedance.android.live.broadcast.model.SwitchStatus, com.bytedance.android.live.broadcast.model.SwitchType):java.lang.String");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a72, viewGroup, false);
    }

    private final void logRevenueSettingModuleEventShow(String str, SwitchType switchType, SwitchStatus switchStatus) {
        LiveMode value;
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("module_type", str);
        linkedHashMap.put("setting_detail", getLogDetail(switchStatus, switchType));
        PreviewWidgetContext previewWidgetContext = this.previewWidgetContext;
        if (previewWidgetContext != null && (interfaceC1162204ZtGl1 = previewWidgetContext.gl1()) != null) {
            value = interfaceC1162204ZtGl1.getValue();
        } else {
            value = null;
        }
        linkedHashMap.put("live_type", C1444670naY.LIZJ(value));
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        linkedHashMap.put("anchor_id", currentUserIdStr);
        C2359291HGy.LIZLLL().sendLog("livesdk_basic_anchor_income_setting_module_show", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    public final void logRevenueSettingModuleEventClick(String str, SwitchType switchType, SwitchStatus switchStatus, String str2) {
        LiveMode value;
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("module_type", str);
        if (Intrinsics.areEqual(str, "confirm_popup")) {
            linkedHashMap.put("setting_detail", getLogDetail(switchStatus, switchType));
            if (str2 != null) {
                linkedHashMap.put("click_type", str2);
            }
        } else {
            linkedHashMap.put("click_type", getLogDetail(switchStatus, switchType));
        }
        PreviewWidgetContext previewWidgetContext = this.previewWidgetContext;
        if (previewWidgetContext != null && (interfaceC1162204ZtGl1 = previewWidgetContext.gl1()) != null) {
            value = interfaceC1162204ZtGl1.getValue();
        } else {
            value = null;
        }
        linkedHashMap.put("live_type", C1444670naY.LIZJ(value));
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        linkedHashMap.put("anchor_id", currentUserIdStr);
        C2359291HGy.LIZLLL().sendLog("livesdk_basic_anchor_income_setting_module_click", linkedHashMap, C274780Aj3.class, IRoom.class);
    }
}
