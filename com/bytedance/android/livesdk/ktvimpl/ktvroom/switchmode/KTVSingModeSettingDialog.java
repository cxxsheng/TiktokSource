package com.bytedance.android.livesdk.ktvimpl.ktvroom.switchmode;

import X.C05F3;
import X.C0C07;
import X.C0C2C;
import X.C0C2E;
import X.C0CC0;
import X.C0CC1;
import X.C0CCM;
import X.C0XNL;
import X.C1621630sBy;
import X.C274780Aj3;
import X.C289910BHu;
import X.C309430Bxq;
import X.C310650Bzo;
import X.C310700Bzt;
import X.C310860C0j;
import X.C311320C2d;
import X.C311340C2f;
import X.C311350C2g;
import X.C311360C2h;
import X.C313870CBy;
import X.C314990CGg;
import X.C668970Q5s;
import X.InterfaceC1162204Zt;
import X.InterfaceC314030CCo;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.digitavatar.AvatarGender;
import com.bytedance.android.live.liveinteract.digitavatar.ktvavatar.KtvSingMode;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.BusinessDegradeStrategy;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class KTVSingModeSettingDialog extends LiveDialogFragment implements View.OnClickListener {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final BusinessDegradeStrategy cameraDegradeStrategy;
    public DataCenter dataCenter;
    public KtvSingMode selectMode;
    public static final C0C2E Companion = new Object() { // from class: X.0C2E
    };
    public static final String VIDEO_BG_URL = "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_ktv_sing_mode_item_video_bg.png";
    public static final String AUDIO_BG_URL = "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_ktv_sing_mode_item_audio_bg.png";

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_ktvimpl_ktvroom_switchmode_KTVSingModeSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public KTVSingModeSettingDialog() {
        setNoTitleAndCancelOutside(true);
        this.cameraDegradeStrategy = BusinessDegradeStrategy.Companion.getDegradeStrategy("ktv_open_camera");
    }

    private final void onVideoSettingClick() {
        BusinessDegradeStrategy businessDegradeStrategy = this.cameraDegradeStrategy;
        if (businessDegradeStrategy != null && businessDegradeStrategy.getInDegraded()) {
            ToastUtil.centerToast("房间性能异常，暂不支持开启摄像头");
            return;
        }
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            C311360C2h c311360C2h = KtvVideoModeSettingDialog.Companion;
            boolean zIsMiddlewareAnchor = DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false);
            c311360C2h.getClass();
            KtvVideoModeSettingDialog ktvVideoModeSettingDialog = new KtvVideoModeSettingDialog();
            Bundle bundle = new Bundle();
            bundle.putBoolean("key_is_anchor", zIsMiddlewareAnchor);
            ktvVideoModeSettingDialog.setArguments(bundle);
            ktvVideoModeSettingDialog.show(fragmentManager, "KtvVideoModeSettingDialog");
        }
    }

    public final void onVideoSwitchCameraClick() {
        C0CCM c0ccmCameraManager;
        boolean z;
        InterfaceC1162204Zt<KtvSingMode> interfaceC1162204ZtHl1;
        InterfaceC314030CCo.LJIIIZ.getClass();
        InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
        KtvSingMode value = null;
        if (interfaceC314030CCoLIZ != null) {
            c0ccmCameraManager = interfaceC314030CCoLIZ.cameraManager();
        } else {
            c0ccmCameraManager = null;
        }
        C311320C2d.q.getClass();
        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
        if (c311320C2dLIZ != null && (interfaceC1162204ZtHl1 = c311320C2dLIZ.hl1()) != null) {
            value = interfaceC1162204ZtHl1.getValue();
        }
        boolean z2 = true;
        if (value == KtvSingMode.VIDEO) {
            z = true;
        } else {
            z = false;
        }
        if (c0ccmCameraManager == null || !c0ccmCameraManager.LJIIIIZZ()) {
            z2 = false;
        }
        if (z && z2 && c0ccmCameraManager != null) {
            c0ccmCameraManager.switchCamera();
        }
    }

    private final void onOkBtnClick() {
        boolean z;
        String str;
        String str2;
        String str3;
        Boolean boolValueOf;
        InterfaceC1162204Zt<KtvSingMode> interfaceC1162204ZtHl1;
        AvatarGender avatarGenderLIZJ;
        InterfaceC1162204Zt<C311340C2f> interfaceC1162204ZtCl1;
        C311340C2f value;
        KtvSingMode ktvSingMode = this.selectMode;
        KtvSingMode singMode = null;
        if (ktvSingMode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectMode");
            ktvSingMode = null;
        }
        if (ktvSingMode == KtvSingMode.DIGIT_AVATAR && C309430Bxq.LJJII()) {
            C311320C2d.q.getClass();
            C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
            if (c311320C2dLIZ == null || (interfaceC1162204ZtCl1 = c311320C2dLIZ.cl1()) == null || (value = interfaceC1162204ZtCl1.getValue()) == null || (avatarGenderLIZJ = value.LIZIZ) == null) {
                avatarGenderLIZJ = C311350C2g.LIZJ();
            }
            if (((LinkedHashMap) C314990CGg.LIZ).get(avatarGenderLIZJ) == null) {
                ToastUtil.centerToast(R.string.__res_0x7f119d7d);
                return;
            }
        }
        C311320C2d.q.getClass();
        C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
        if (c311320C2dLIZ2 != null && (interfaceC1162204ZtHl1 = c311320C2dLIZ2.hl1()) != null) {
            KtvSingMode ktvSingMode2 = this.selectMode;
            if (ktvSingMode2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectMode");
                ktvSingMode2 = null;
            }
            interfaceC1162204ZtHl1.setValue(ktvSingMode2);
        }
        PluginProperty<Integer> pluginProperty = C0C07.LJJJJLI;
        Integer numLIZ = pluginProperty.LIZ();
        KtvSingMode ktvSingMode3 = this.selectMode;
        if (ktvSingMode3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectMode");
            ktvSingMode3 = null;
        }
        int type = ktvSingMode3.getType();
        if (numLIZ != null && numLIZ.intValue() == type) {
            z = false;
        } else {
            z = true;
        }
        KtvSingMode ktvSingMode4 = this.selectMode;
        if (ktvSingMode4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectMode");
            ktvSingMode4 = null;
        }
        C289910BHu.LJ(pluginProperty, Integer.valueOf(ktvSingMode4.getType()));
        KtvSingMode ktvSingMode5 = this.selectMode;
        if (ktvSingMode5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectMode");
            ktvSingMode5 = null;
        }
        int i = C0C2C.LIZ[ktvSingMode5.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    str = "虚拟形象";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str = "视频";
            }
        } else {
            str = "语音";
        }
        if (z) {
            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f119d8b, str));
        }
        C0CC1.LJIIJJI.getClass();
        C0CC1 c0cc1LIZ = C0CC0.LIZ();
        if (c0cc1LIZ != null && (boolValueOf = Boolean.valueOf(c0cc1LIZ.isInvited())) != null) {
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                str2 = "invite";
            } else {
                str2 = "apply";
            }
        } else {
            str2 = null;
        }
        boolean zIsMiddlewareAnchor = DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false);
        KtvSingMode ktvSingMode6 = this.selectMode;
        if (ktvSingMode6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectMode");
        } else {
            singMode = ktvSingMode6;
        }
        Intrinsics.checkNotNullParameter(singMode, "singMode");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C310700Bzt.LJ(linkedHashMap, zIsMiddlewareAnchor);
        linkedHashMap.put("guest_connection_type", "live_chat");
        int i2 = C310860C0j.LIZ[singMode.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    str3 = "off";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str3 = "on";
            }
        } else {
            str3 = "avatar";
        }
        linkedHashMap.put("button_type", str3);
        if (str2 != null) {
            linkedHashMap.put("connect_type", str2);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_connection_user_camera_open_click", linkedHashMap, C274780Aj3.class, IRoom.class);
        dismissAllowingStateLoss();
    }

    private final void checkSelectMode(KtvSingMode ktvSingMode) {
        KtvSingMode value;
        C311320C2d c311320C2dLIZ;
        InterfaceC1162204Zt<KtvSingMode> interfaceC1162204ZtHl1;
        InterfaceC1162204Zt<KtvSingMode> interfaceC1162204ZtHl12;
        C311320C2d.q.getClass();
        C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
        if (c311320C2dLIZ2 != null && (interfaceC1162204ZtHl12 = c311320C2dLIZ2.hl1()) != null) {
            value = interfaceC1162204ZtHl12.getValue();
        } else {
            value = null;
        }
        if (value != ktvSingMode && (c311320C2dLIZ = C310650Bzo.LIZ()) != null && (interfaceC1162204ZtHl1 = c311320C2dLIZ.hl1()) != null) {
            interfaceC1162204ZtHl1.setValue(ktvSingMode);
        }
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

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        Dialog dialog = getDialog();
        super.onActivityCreated(bundle);
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setLayout(-1, C1621630sBy.LJIL() - C1621630sBy.LJJII());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setDimAmount(0.0f);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        KtvSingMode value;
        InterfaceC1162204Zt<KtvSingMode> interfaceC1162204ZtHl1;
        super.onCreate(bundle);
        C311320C2d.q.getClass();
        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
        if (c311320C2dLIZ == null || (interfaceC1162204ZtHl1 = c311320C2dLIZ.hl1()) == null || (value = interfaceC1162204ZtHl1.getValue()) == null) {
            value = KtvSingMode.AUDIO;
        }
        this.selectMode = value;
        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).addBusinessDegradeStrategy(this.cameraDegradeStrategy);
    }

    private final void updateSelected(KtvSingMode ktvSingMode) {
        boolean z;
        C0CCM c0ccmCameraManager;
        InterfaceC1162204Zt<KtvSingMode> interfaceC1162204ZtHl1;
        KtvSingMode ktvSingMode2;
        KtvSingMode ktvSingMode3;
        KtvSingMode value = null;
        boolean z2 = true;
        if (ktvSingMode == KtvSingMode.DIGIT_AVATAR && BusinessDegradeStrategy.Companion.getDegradeStatus("ktv_open_avatar") && ktvSingMode != (ktvSingMode3 = KtvSingMode.AUDIO)) {
            ToastUtil.centerToast("房间性能异常，暂不支持开启虚拟形象");
            setItemViewSelectState(true, _$_findCachedViewById(R.id.ycz), null);
            checkSelectMode(ktvSingMode3);
            return;
        }
        KtvSingMode ktvSingMode4 = KtvSingMode.VIDEO;
        if (ktvSingMode == ktvSingMode4 && BusinessDegradeStrategy.Companion.getDegradeStatus("ktv_video_preview") && ktvSingMode != (ktvSingMode2 = KtvSingMode.AUDIO)) {
            ToastUtil.centerToast("房间性能异常，暂不支持视频及虚拟形象模式");
            setItemViewSelectState(true, _$_findCachedViewById(R.id.ycz), null);
            checkSelectMode(ktvSingMode2);
            return;
        }
        setItemViewSelectState(false, _$_findCachedViewById(R.id.ycz), null);
        setItemViewSelectState(false, _$_findCachedViewById(R.id.yc2), _$_findCachedViewById(R.id._4a__res_0x7f0ac4dc));
        int i = C0C2C.LIZ[ktvSingMode.ordinal()];
        if (i != 1) {
            if (i == 2) {
                setItemViewSelectState(true, _$_findCachedViewById(R.id.yc2), _$_findCachedViewById(R.id._4a__res_0x7f0ac4dc));
                C311320C2d.q.getClass();
                C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                if (c311320C2dLIZ != null && (interfaceC1162204ZtHl1 = c311320C2dLIZ.hl1()) != null) {
                    value = interfaceC1162204ZtHl1.getValue();
                }
                if (value == ktvSingMode4) {
                    z = true;
                } else {
                    z = false;
                }
                InterfaceC314030CCo.LJIIIZ.getClass();
                InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
                if (interfaceC314030CCoLIZ == null || (c0ccmCameraManager = interfaceC314030CCoLIZ.cameraManager()) == null || !c0ccmCameraManager.LJIIIIZZ()) {
                    z2 = false;
                }
                if (z && z2) {
                    UtilityKotlinExtentionsKt.LJIL(_$_findCachedViewById(R.id._4bd_res_0x7f0ac4e1));
                    UtilityKotlinExtentionsKt.LJIJI(_$_findCachedViewById(R.id._4a__res_0x7f0ac4dd));
                } else {
                    UtilityKotlinExtentionsKt.LJIJI(_$_findCachedViewById(R.id._4bd_res_0x7f0ac4e1));
                    UtilityKotlinExtentionsKt.LJIL(_$_findCachedViewById(R.id._4a__res_0x7f0ac4dd));
                }
            }
        } else {
            setItemViewSelectState(true, _$_findCachedViewById(R.id.ycz), null);
        }
        this.selectMode = ktvSingMode;
    }

    public void com_bytedance_android_livesdk_ktvimpl_ktvroom_switchmode_KTVSingModeSettingDialog__onClick$___twin___(View view) {
        Integer numValueOf;
        C0CCM c0ccmCameraManager;
        IRoom iRoomMiddlewareRoom = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.ycz) {
                KtvSingMode ktvSingMode = KtvSingMode.AUDIO;
                updateSelected(ktvSingMode);
                C310700Bzt.LIZJ(DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false), ktvSingMode);
                return;
            }
            if (numValueOf.intValue() == R.id.yc2) {
                InterfaceC314030CCo.LJIIIZ.getClass();
                InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
                if (interfaceC314030CCoLIZ != null && (c0ccmCameraManager = interfaceC314030CCoLIZ.cameraManager()) != null) {
                    if (c0ccmCameraManager.LIZJ()) {
                        ToastUtil.centerToast(R.string.__res_0x7f119b0c);
                        return;
                    }
                    boolean zIsMiddlewareAnchor = DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false);
                    DataCenter dataCenter = this.dataCenter;
                    if (dataCenter != null) {
                        iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter);
                    }
                    if (!C309430Bxq.LJJJLL(1, iRoomMiddlewareRoom, zIsMiddlewareAnchor)) {
                        ToastUtil.centerToast(R.string.__res_0x7f119b73);
                        return;
                    }
                    KtvSingMode ktvSingMode2 = KtvSingMode.VIDEO;
                    updateSelected(ktvSingMode2);
                    C310700Bzt.LIZJ(DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false), ktvSingMode2);
                    return;
                }
                return;
            }
            if (numValueOf.intValue() == R.id.cis) {
                onOkBtnClick();
            } else {
                if (numValueOf.intValue() != R.id._4a__res_0x7f0ac4dd) {
                    return;
                }
                onVideoSettingClick();
            }
        }
    }

    public static void com_bytedance_android_livesdk_ktvimpl_ktvroom_switchmode_KTVSingModeSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(KTVSingModeSettingDialog kTVSingModeSettingDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_ktvimpl_ktvroom_switchmode_KTVSingModeSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(kTVSingModeSettingDialog, view);
        } else {
            OperateMonitor.onClick(view, kTVSingModeSettingDialog.getClass().getName());
            com_bytedance_android_livesdk_ktvimpl_ktvroom_switchmode_KTVSingModeSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(kTVSingModeSettingDialog, view);
        }
    }

    public static void com_bytedance_android_livesdk_ktvimpl_ktvroom_switchmode_KTVSingModeSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(KTVSingModeSettingDialog kTVSingModeSettingDialog, View view) {
        String simpleName;
        kTVSingModeSettingDialog.com_bytedance_android_livesdk_ktvimpl_ktvroom_switchmode_KTVSingModeSettingDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(kTVSingModeSettingDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.switchmode.KTVSingModeSettingDialog", "com_bytedance_android_livesdk_ktvimpl_ktvroom_switchmode_KTVSingModeSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final void updateItemWidthWithScale(View view, View view2) {
        float fLJJI = C1621630sBy.LJJI() / C1621630sBy.LIZJ(375.0f);
        if (fLJJI >= 1.0f) {
            return;
        }
        float fLJIIIZ = C1621630sBy.LJIIIZ(R.dimen.__res_0x7f070c48) * fLJJI;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (layoutParams != null) {
            layoutParams.width = (int) fLJIIIZ;
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        float fLJIIIZ2 = C1621630sBy.LJIIIZ(R.dimen.__res_0x7f070c47) * fLJJI;
        ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.height = (int) fLJIIIZ2;
            layoutParams2 = layoutParams3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ycz), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.yc2), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cis), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._4a__res_0x7f0ac4dd), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._4bd_res_0x7f0ac4e1), C05F3.LIZ(2000L, new ALambdaS890S0100000_6(this, 595)));
        ((SimpleDraweeView) _$_findCachedViewById(R.id.a7b)).setImageURI(AUDIO_BG_URL, this);
        ((SimpleDraweeView) _$_findCachedViewById(R.id._4a3_res_0x7f0ac4d3)).setImageURI(VIDEO_BG_URL, this);
        KtvSingMode ktvSingMode = null;
        if (((Boolean) C668970Q5s.u1.getValue(null, C668970Q5s.LIZ[357])).booleanValue()) {
            UtilityKotlinExtentionsKt.LJIJI(_$_findCachedViewById(R.id.yc2));
        } else {
            UtilityKotlinExtentionsKt.LJIL(_$_findCachedViewById(R.id.yc2));
        }
        KtvSingMode ktvSingMode2 = this.selectMode;
        if (ktvSingMode2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectMode");
        } else {
            ktvSingMode = ktvSingMode2;
        }
        updateSelected(ktvSingMode);
        updateItemWidthWithScale(_$_findCachedViewById(R.id.ycz), _$_findCachedViewById(R.id.ycy));
        updateItemWidthWithScale(_$_findCachedViewById(R.id.yc2), _$_findCachedViewById(R.id.yc1));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39ed, viewGroup, false);
    }

    private final void setItemViewSelectState(boolean z, View view, View view2) {
        if (z) {
            view.setSelected(true);
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIL(view2);
                return;
            }
            return;
        }
        view.setSelected(false);
        if (view2 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(view2);
    }
}
