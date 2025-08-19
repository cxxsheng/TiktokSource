package com.bytedance.android.live.liveinteract.voicechat.dialog;

import X.AbstractC19783912Ly;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C274780Aj3;
import X.C309360Bxj;
import X.C310560Bzf;
import X.C310720Bzv;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.model.DelegateSetting;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS17S0010000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class ChatRoomDistributeTipsDialog extends LiveDialogFragment {
    public static final C310560Bzf Companion = new Object() { // from class: X.0Bzf
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public DelegateSetting mDelegateSetting;

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        logDismiss();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final void initSwitchLisenter() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) _$_findCachedViewById(R.id.zoo), new CompoundButton.OnCheckedChangeListener() { // from class: com.bytedance.android.live.liveinteract.voicechat.dialog.ChatRoomDistributeTipsDialog.initSwitchLisenter.1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws JSONException {
                IRoom value;
                int iOrdinal;
                Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    if (z) {
                        iOrdinal = ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.ordinal();
                    } else {
                        iOrdinal = ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.ordinal();
                    }
                    jSONObject2.put("status", iOrdinal);
                    jSONObject.put("key", ILinkmicAudienceSetting.LinkmicAudienceSettingKey.ENABLE_DELEGATED_TO_FRIENDS.getValue());
                    jSONObject.put("value", jSONObject2);
                    jSONArray.put(jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.di.ChatRoomDistributeTipsDialog$initSwitchLisenter$1", "onCheckedChanged", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null && (value = room.getValue()) != null) {
                    Single<AbstractC19783912Ly> singleUpdateAudienceSettings = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).updateAudienceSettings(value.getId(), jSONArray.toString());
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    singleUpdateAudienceSettings.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS17S0010000_6(z, 7), 203), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(144), 203));
                }
            }
        });
    }

    private final void showLinkmicDistributionDialog() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.plb), new ACListenerS43S0100000_6(this, 179));
    }

    private final void initLisenter() {
        int iLIZ = C310720Bzv.LIZ();
        if (iLIZ != 1) {
            if (iLIZ == 2) {
                showLinkmicDistributionDialog();
            }
        } else {
            initSwitchLisenter();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._2f2_res_0x7f0ab8fb), new ACListenerS40S0100000_2(this, 418));
    }

    private final void logShow() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(currentScene), null, linkedHashMap);
        TalkRoomLogUtils.LJLJLLL(currentScene, linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_link_distribute_panel_show", linkedHashMap, IRoom.class, C274780Aj3.class);
    }

    private final void initCustomView() {
        Integer status;
        int iLIZ = C310720Bzv.LIZ();
        if (iLIZ != 1) {
            if (iLIZ == 2) {
                _$_findCachedViewById(R.id.zoo).setVisibility(8);
                _$_findCachedViewById(R.id.plb).setVisibility(0);
                ((TextView) _$_findCachedViewById(R.id.zot)).setText(getString(R.string.__res_0x7f11936a));
                DelegateSetting delegateSetting = this.mDelegateSetting;
                if (delegateSetting != null && (status = delegateSetting.getStatus()) != null) {
                    updateLinkDistributionStatus(status.intValue());
                    return;
                }
                return;
            }
            return;
        }
        _$_findCachedViewById(R.id.zoo).setVisibility(0);
        _$_findCachedViewById(R.id.plb).setVisibility(8);
        ((TextView) _$_findCachedViewById(R.id.zot)).setText(getString(R.string.__res_0x7f119368));
        DelegateSetting delegateSetting2 = this.mDelegateSetting;
        if (delegateSetting2 == null) {
            return;
        }
        ((Switch) _$_findCachedViewById(R.id.zoo)).setChecked(delegateSetting2.getEnableDelegate());
    }

    private final void initView() {
        String prompt;
        IImageModel tagImageUrl;
        IImageModel avatarMedium = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser().getAvatarMedium();
        if (avatarMedium != null) {
            LiveImageUtils.LJIJJLI((ImageView) _$_findCachedViewById(R.id.avatar_iv), avatarMedium, R.drawable.__res_0x7f086d28);
        }
        DelegateSetting delegateSetting = this.mDelegateSetting;
        if (delegateSetting != null && (tagImageUrl = delegateSetting.getTagImageUrl()) != null) {
            ImageLoader.LJFF((HSImageView) _$_findCachedViewById(R.id.m7g), tagImageUrl);
        }
        DelegateSetting delegateSetting2 = this.mDelegateSetting;
        if (delegateSetting2 != null && (prompt = delegateSetting2.getPrompt()) != null && prompt.length() > 0) {
            ((TextView) _$_findCachedViewById(R.id.tv_tips)).setText(prompt);
        }
        initCustomView();
    }

    private final void logDismiss() {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        String str2 = "radio";
        if (currentScene != 5) {
            if (currentScene != 9) {
                if (currentScene == 10) {
                    str2 = "watch";
                }
            } else {
                str2 = "ktv";
            }
        }
        linkedHashMap.put("function_type", str2);
        if (LiveInfraPluginProperties.ENABLE_CHATROOM_DISTRIBUTE_TO_FRIEND.LIZ().booleanValue()) {
            str = "on";
        } else {
            str = "off";
        }
        linkedHashMap.put("switch_status", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_link_distribute_panel_close", linkedHashMap, IRoom.class, C274780Aj3.class);
    }

    public final void logConfirm() {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(currentScene), null, linkedHashMap);
        TalkRoomLogUtils.LJLJLLL(currentScene, linkedHashMap);
        int value = LiveInfraPluginProperties.CHATROOM_DISTRIBUTE_RANGE.LIZ().getValue();
        if (value == ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.getValue()) {
            str = "mutual";
        } else if (value == ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_DELEGATED_TO_EVERYONE.getValue()) {
            str = "all";
        } else {
            ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue();
            str = "none";
        }
        linkedHashMap.put("selection", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_distribution_popup_click", linkedHashMap, IRoom.class, C274780Aj3.class);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c0d);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if (dialogOnCreateDialog != null) {
            dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        }
        return dialogOnCreateDialog;
    }

    @JvmStatic
    public static final ChatRoomDistributeTipsDialog newInstance(DelegateSetting delegateSetting) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(delegateSetting, "delegateSetting");
        ChatRoomDistributeTipsDialog chatRoomDistributeTipsDialog = new ChatRoomDistributeTipsDialog();
        chatRoomDistributeTipsDialog.mDelegateSetting = delegateSetting;
        return chatRoomDistributeTipsDialog;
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
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
        }
    }

    public final void updateLinkDistributionStatus(int i) {
        TextView textView;
        if (i == ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.getValue()) {
            TextView textView2 = (TextView) _$_findCachedViewById(R.id._2kz_res_0x7f0ab9c6);
            if (textView2 != null) {
                textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a2d4));
                return;
            }
            return;
        }
        if (i == ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_DELEGATED_TO_EVERYONE.getValue()) {
            TextView textView3 = (TextView) _$_findCachedViewById(R.id._2kz_res_0x7f0ab9c6);
            if (textView3 == null) {
                return;
            }
            textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a2d3));
            return;
        }
        if (i != ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue() || (textView = (TextView) _$_findCachedViewById(R.id._2kz_res_0x7f0ab9c6)) == null) {
            return;
        }
        textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a2d6));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        initLisenter();
        logShow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3951, viewGroup, false);
    }
}
