package com.bytedance.android.live.liveinteract.voicechat.subtitle;

import X.C0C6O;
import X.C0Q35;
import X.C0Q9A;
import X.C0Q9C;
import X.C0Q9D;
import X.C0Q9I;
import X.C0Q9J;
import X.C0Q9M;
import X.C0Q9N;
import X.C1621630sBy;
import X.C21248617yr;
import X.C297540Bef;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C312400C6h;
import X.C669130Q6i;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC308780Bwn;
import X.InterfaceC316000CKd;
import Y.ACListenerS43S0100000_6;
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
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleSettingDialog;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudioSubtitleContent;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatus;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleStyle;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleType;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateSubtitleType;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LinkmicSubtitleSettingDialog extends LiveDialogFragment {
    public static final C312400C6h Companion = new C312400C6h();
    public static final String SUBTITLE_ENLARGED_TYPE_ICON;
    public static final String SUBTITLE_ENLARGED_TYPE_ICON_RADIO;
    public static final String SUBTITLE_LONG_IMG;
    public static final String SUBTITLE_ROOM_TYPE_1V8_ICON;
    public static final String SUBTITLE_ROOM_TYPE_1V8_ICON_RADIO;
    public static final String SUBTITLE_ROOM_TYPE_3X3_ICON;
    public static final String SUBTITLE_SHORT_IMG;
    public IAudioSubtitleContent audioSubtitleContent;
    public boolean isUpdateSetting;
    public boolean isUpdateStyle;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public String requestPage = "";
    public String showMenuRequestPage = "";

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final boolean hitRadioOrRadioLinkSubtitleAb() {
        IRoom iRoomLIZLLL;
        if (C669130Q6i.LIZLLL(true)) {
            if (C309430Bxq.LJ() == 0 && (iRoomLIZLLL = C309430Bxq.LIZLLL()) != null && iRoomLIZLLL.isLiveTypeAudio()) {
                return true;
            }
            Integer numLJI = C309430Bxq.LJI();
            if (numLJI != null && numLJI.intValue() == 29) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final void initListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.zgp), new ACListenerS43S0100000_6(this, 188));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.zgs), new ACListenerS43S0100000_6(this, 189));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.zg5), new ACListenerS43S0100000_6(this, BuildConfig.VERSION_CODE));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.zg0), new ACListenerS43S0100000_6(this, 191));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.zgj), new ACListenerS43S0100000_6(this, 192));
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_audio_subtitle_long.png");
        SUBTITLE_LONG_IMG = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb2.append("/obj/live-android/ttlive_audio_subtitle_short.png");
        SUBTITLE_SHORT_IMG = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("https://");
        sb3.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb3.append("/obj/live-android/ttlive_audio_subtitle_room_type_1v8_icon.png");
        SUBTITLE_ROOM_TYPE_1V8_ICON = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("https://");
        sb4.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb4.append("/obj/live-android/ttlive_audio_subtitle_room_type_3x3_icon.png");
        SUBTITLE_ROOM_TYPE_3X3_ICON = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("https://");
        sb5.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb5.append("/obj/live-android/ttlive_audio_subtitle_enlarged_type_icon.png");
        SUBTITLE_ENLARGED_TYPE_ICON = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("https://");
        sb6.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb6.append("/obj/live-android/ttlive_audio_subtitle_room_type_1v8_icon_radio.png");
        SUBTITLE_ROOM_TYPE_1V8_ICON_RADIO = StringBuilderCache.release(sb6);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("https://");
        sb7.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb7.append("/obj/live-android/ttlive_audio_subtitle_enlarged_type_icon_radio.png");
        SUBTITLE_ENLARGED_TYPE_ICON_RADIO = StringBuilderCache.release(sb7);
    }

    private final void initView() {
        IRoom value;
        LinkmicSubtitleSettingStatus subtitleStatus;
        boolean z;
        LinkmicSubtitleSettingStatus subtitleStatus2;
        LinkmicSubtitleSettingStatus subtitleStatus3;
        LinkmicSubtitleSettingStatus subtitleStatus4;
        Integer numLJI;
        Integer numLJI2;
        InterfaceC308780Bwn interfaceC308780BwnTeamFightService;
        InterfaceC1162204Zt<IRoom> room;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        if (C0Q35.LIZLLL(value)) {
            Integer numLJI3 = C309430Bxq.LJI();
            if ((((numLJI3 != null && numLJI3.intValue() == 27) || (((numLJI = C309430Bxq.LJI()) != null && numLJI.intValue() == 26) || ((numLJI2 = C309430Bxq.LJI()) != null && numLJI2.intValue() == 30))) && (interfaceC308780BwnTeamFightService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).teamFightService()) != null && !interfaceC308780BwnTeamFightService.P()) || hitRadioOrRadioLinkSubtitleAb()) {
                _$_findCachedViewById(R.id.zgy).setVisibility(0);
            } else {
                _$_findCachedViewById(R.id.y_5).setVisibility(0);
                _$_findCachedViewById(R.id.zgy).setVisibility(8);
            }
            _$_findCachedViewById(R.id.zgi).setVisibility(8);
        } else {
            _$_findCachedViewById(R.id.zgi).setVisibility(0);
            _$_findCachedViewById(R.id.zgy).setVisibility(8);
        }
        ((CompoundButton) _$_findCachedViewById(R.id.zgq)).setChecked(true);
        ((CompoundButton) _$_findCachedViewById(R.id.zgt)).setChecked(false);
        IAudioSubtitleContent iAudioSubtitleContent = this.audioSubtitleContent;
        if (iAudioSubtitleContent != null && (subtitleStatus4 = iAudioSubtitleContent.getSubtitleStatus()) != null && subtitleStatus4.getSubtitleStyle() == LinkmicSubtitleStyle.LONG.ordinal()) {
            ((CompoundButton) _$_findCachedViewById(R.id.zgq)).setChecked(true);
            ((CompoundButton) _$_findCachedViewById(R.id.zgt)).setChecked(false);
        } else {
            IAudioSubtitleContent iAudioSubtitleContent2 = this.audioSubtitleContent;
            if (iAudioSubtitleContent2 != null && (subtitleStatus = iAudioSubtitleContent2.getSubtitleStatus()) != null && subtitleStatus.getSubtitleStyle() == LinkmicSubtitleStyle.SHORT.ordinal()) {
                ((CompoundButton) _$_findCachedViewById(R.id.zgq)).setChecked(false);
                ((CompoundButton) _$_findCachedViewById(R.id.zgt)).setChecked(true);
            }
        }
        LiveSwitchButton liveSwitchButton = (LiveSwitchButton) _$_findCachedViewById(R.id.zgj);
        IAudioSubtitleContent iAudioSubtitleContent3 = this.audioSubtitleContent;
        if (iAudioSubtitleContent3 != null && iAudioSubtitleContent3.getStatus() == IAudioSubtitleContent.SwitchStatus.SWITCH_ON.getValue()) {
            z = true;
        } else {
            z = false;
        }
        liveSwitchButton.setChecked(z);
        ImageLoader.LJIIJ((HSImageView) _$_findCachedViewById(R.id.zgp), SUBTITLE_LONG_IMG);
        ImageLoader.LJIIJ((HSImageView) _$_findCachedViewById(R.id.zgs), SUBTITLE_SHORT_IMG);
        ((CompoundButton) _$_findCachedViewById(R.id.zg7)).setChecked(true);
        ((CompoundButton) _$_findCachedViewById(R.id.zg2)).setChecked(false);
        IAudioSubtitleContent iAudioSubtitleContent4 = this.audioSubtitleContent;
        if (iAudioSubtitleContent4 != null && (subtitleStatus3 = iAudioSubtitleContent4.getSubtitleStatus()) != null && subtitleStatus3.getSubtitleType() == LinkmicSubtitleType.Room.ordinal()) {
            ((CompoundButton) _$_findCachedViewById(R.id.zg7)).setChecked(true);
            ((CompoundButton) _$_findCachedViewById(R.id.zg2)).setChecked(false);
        } else {
            IAudioSubtitleContent iAudioSubtitleContent5 = this.audioSubtitleContent;
            if (iAudioSubtitleContent5 != null && (subtitleStatus2 = iAudioSubtitleContent5.getSubtitleStatus()) != null && subtitleStatus2.getSubtitleType() == LinkmicSubtitleType.Enlarged.ordinal()) {
                ((CompoundButton) _$_findCachedViewById(R.id.zg7)).setChecked(false);
                ((CompoundButton) _$_findCachedViewById(R.id.zg2)).setChecked(true);
            }
        }
        boolean zHitRadioOrRadioLinkSubtitleAb = hitRadioOrRadioLinkSubtitleAb();
        if (zHitRadioOrRadioLinkSubtitleAb) {
            ImageUtil.LJIIIIZZ((ImageView) _$_findCachedViewById(R.id.zg1), SUBTITLE_ENLARGED_TYPE_ICON_RADIO, ImageView.ScaleType.FIT_CENTER);
        } else {
            ImageUtil.LJIIIIZZ((ImageView) _$_findCachedViewById(R.id.zg1), SUBTITLE_ENLARGED_TYPE_ICON, ImageView.ScaleType.FIT_CENTER);
        }
        Integer numLJI4 = C309430Bxq.LJI();
        if (numLJI4 != null && numLJI4.intValue() == 22) {
            ImageUtil.LJIIIIZZ((ImageView) _$_findCachedViewById(R.id.zg6), SUBTITLE_ROOM_TYPE_3X3_ICON, ImageView.ScaleType.FIT_CENTER);
        } else if (zHitRadioOrRadioLinkSubtitleAb) {
            ImageUtil.LJIIIIZZ((ImageView) _$_findCachedViewById(R.id.zg6), SUBTITLE_ROOM_TYPE_1V8_ICON_RADIO, ImageView.ScaleType.FIT_CENTER);
        } else {
            ImageUtil.LJIIIIZZ((ImageView) _$_findCachedViewById(R.id.zg6), SUBTITLE_ROOM_TYPE_1V8_ICON, ImageView.ScaleType.FIT_CENTER);
        }
        if (hitRadioOrRadioLinkSubtitleAb()) {
            ((TextView) _$_findCachedViewById(R.id.zg9)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119fdc));
            ((TextView) _$_findCachedViewById(R.id.zg4)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119fd9));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c0d);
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

    public final void updateSubtitleType(LinkmicSubtitleType linkmicSubtitleType) {
        final IAudioSubtitleContent iAudioSubtitleContent = this.audioSubtitleContent;
        if (iAudioSubtitleContent == null) {
            iAudioSubtitleContent = (IAudioSubtitleContent) C21248617yr.LIZLLL(IAudioSubtitleContent.class);
        }
        LinkmicSubtitleSettingStatus subtitleStatus = iAudioSubtitleContent.getSubtitleStatus();
        if (subtitleStatus != null) {
            subtitleStatus.setSubtitleType(linkmicSubtitleType.ordinal());
        }
        C0Q9C.e.getClass();
        C0C6O c0c6oLIZJ = C0Q9D.LIZJ();
        if (c0c6oLIZJ != null) {
            c0c6oLIZJ.Ye(iAudioSubtitleContent, UpdateSubtitleType.TYPE, new InterfaceC316000CKd() { // from class: X.0C3t
                @Override // X.InterfaceC316000CKd
                public final void LIZ(boolean z, CustomApiServerException customApiServerException) {
                    String strLJJIII;
                    if (z) {
                        PluginProperty<IAudioSubtitleContent> pluginProperty = LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW;
                        IAudioSubtitleContent iAudioSubtitleContent2 = iAudioSubtitleContent;
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, iAudioSubtitleContent2);
                        this.dismiss();
                        return;
                    }
                    if (customApiServerException == null || (strLJJIII = customApiServerException.getPrompt()) == null) {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a2e2);
                    }
                    ToastUtil.centerToast(strLJJIII);
                }
            });
        }
    }

    public final void updateSubtitleSetting(final boolean z) {
        int value;
        if (this.isUpdateSetting) {
            ToastUtil.centerToast(R.string.__res_0x7f11a2e3);
            return;
        }
        this.isUpdateSetting = true;
        final IAudioSubtitleContent iAudioSubtitleContent = this.audioSubtitleContent;
        if (iAudioSubtitleContent == null) {
            iAudioSubtitleContent = (IAudioSubtitleContent) C21248617yr.LIZLLL(IAudioSubtitleContent.class);
        }
        if (z) {
            value = IAudioSubtitleContent.SwitchStatus.SWITCH_ON.getValue();
        } else {
            value = IAudioSubtitleContent.SwitchStatus.SWITCH_OFF.getValue();
        }
        iAudioSubtitleContent.setStatus(value);
        C0Q9C.e.getClass();
        C0C6O c0c6oLIZJ = C0Q9D.LIZJ();
        if (c0c6oLIZJ != null) {
            c0c6oLIZJ.Ye(iAudioSubtitleContent, UpdateSubtitleType.UNKNOWN, new InterfaceC316000CKd() { // from class: X.0C6g
                @Override // X.InterfaceC316000CKd
                public final void LIZ(boolean z2, CustomApiServerException customApiServerException) {
                    String strLJJIII;
                    LinkmicSubtitleSettingDialog linkmicSubtitleSettingDialog = this.LIZ;
                    linkmicSubtitleSettingDialog.isUpdateSetting = false;
                    if (z2) {
                        ((LiveSwitchButton) linkmicSubtitleSettingDialog._$_findCachedViewById(R.id.zgj)).setChecked(z);
                        PluginProperty<IAudioSubtitleContent> pluginProperty = LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW;
                        IAudioSubtitleContent iAudioSubtitleContent2 = iAudioSubtitleContent;
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, iAudioSubtitleContent2);
                        if (!z) {
                            C0Q9I c0q9i = C0Q9A.LIZ;
                            String str = this.LIZ.requestPage;
                            c0q9i.getClass();
                            Intrinsics.checkNotNullParameter(str, "<set-?>");
                            c0q9i.LJFF = str;
                            return;
                        }
                        return;
                    }
                    if (customApiServerException == null || (strLJJIII = customApiServerException.getPrompt()) == null) {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a2e2);
                    }
                    ToastUtil.centerToast(strLJJIII);
                }
            });
        }
    }

    public final void updateSubtitleStyle(final LinkmicSubtitleStyle linkmicSubtitleStyle) {
        int iIntValue;
        if (this.isUpdateStyle) {
            return;
        }
        this.isUpdateStyle = true;
        final IAudioSubtitleContent iAudioSubtitleContent = this.audioSubtitleContent;
        if (iAudioSubtitleContent == null) {
            iAudioSubtitleContent = (IAudioSubtitleContent) C21248617yr.LIZLLL(IAudioSubtitleContent.class);
        }
        LinkmicSubtitleSettingStatus subtitleStatus = iAudioSubtitleContent.getSubtitleStatus();
        if (subtitleStatus != null) {
            subtitleStatus.setSubtitleStyle(linkmicSubtitleStyle.ordinal());
        }
        if (!LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_DRAG_SUBTITLE.LIZ().contains(Integer.valueOf(linkmicSubtitleStyle.ordinal()))) {
            C0Q9J.c.getClass();
            C0Q9M c0q9mLIZ = C0Q9N.LIZ();
            if (c0q9mLIZ != null) {
                Integer numLJI = C309430Bxq.LJI();
                if (numLJI != null) {
                    iIntValue = numLJI.intValue();
                } else {
                    iIntValue = 0;
                }
                if (c0q9mLIZ.j4(iIntValue, linkmicSubtitleStyle.ordinal()) != null) {
                    LinkmicSubtitleSettingStatus subtitleStatus2 = iAudioSubtitleContent.getSubtitleStatus();
                    if (subtitleStatus2 != null) {
                        subtitleStatus2.setX(r4.getFirst().floatValue());
                    }
                    LinkmicSubtitleSettingStatus subtitleStatus3 = iAudioSubtitleContent.getSubtitleStatus();
                    if (subtitleStatus3 != null) {
                        subtitleStatus3.setY(r4.getSecond().floatValue());
                    }
                }
            }
        }
        if (linkmicSubtitleStyle == LinkmicSubtitleStyle.LONG) {
            C0Q9J.c.getClass();
            C0Q9M c0q9mLIZ2 = C0Q9N.LIZ();
            if (c0q9mLIZ2 != null) {
                float fA7 = c0q9mLIZ2.a7();
                LinkmicSubtitleSettingStatus subtitleStatus4 = iAudioSubtitleContent.getSubtitleStatus();
                if (subtitleStatus4 != null) {
                    subtitleStatus4.setX(fA7);
                }
            }
        }
        C0Q9C.e.getClass();
        C0C6O c0c6oLIZJ = C0Q9D.LIZJ();
        if (c0c6oLIZJ != null) {
            c0c6oLIZJ.Ye(iAudioSubtitleContent, UpdateSubtitleType.STYLE, new InterfaceC316000CKd() { // from class: X.0C6f
                @Override // X.InterfaceC316000CKd
                public final void LIZ(boolean z, CustomApiServerException customApiServerException) {
                    String strLJJIII;
                    C0Q9M c0q9mLIZ3;
                    this.LIZ.isUpdateStyle = false;
                    if (z) {
                        PluginProperty<IAudioSubtitleContent> pluginProperty = LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW;
                        IAudioSubtitleContent iAudioSubtitleContent2 = iAudioSubtitleContent;
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, iAudioSubtitleContent2);
                        C0Q9J.c.getClass();
                        C0Q9M c0q9mLIZ4 = C0Q9N.LIZ();
                        if (c0q9mLIZ4 != null) {
                            c0q9mLIZ4.de(linkmicSubtitleStyle.ordinal());
                        }
                        LinkmicSubtitleSettingStatus subtitleStatus5 = iAudioSubtitleContent.getSubtitleStatus();
                        if (subtitleStatus5 != null && (c0q9mLIZ3 = C0Q9N.LIZ()) != null) {
                            c0q9mLIZ3.h2((float) subtitleStatus5.getX(), (float) subtitleStatus5.getY(), "update_position_from_update_style");
                        }
                        this.LIZ.dismiss();
                        return;
                    }
                    if (customApiServerException == null || (strLJJIII = customApiServerException.getPrompt()) == null) {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a2e2);
                    }
                    ToastUtil.centerToast(strLJJIII);
                }
            });
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C0Q9I c0q9i = C0Q9A.LIZ;
        String requestPage = this.showMenuRequestPage;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        C0Q9A.LJIIIIZZ(linkedHashMap);
        linkedHashMap.put("request_page", requestPage);
        linkedHashMap.put("play_mode", C297540Bef.LIZIZ());
        MiddlewareLiveLogger.inst().sendLog("livesdk_caption_setting_menu_show", linkedHashMap, IRoom.class);
        initView();
        initListener();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d39fd, viewGroup);
    }
}
