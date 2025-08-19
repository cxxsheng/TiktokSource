package Y;

import X.AbstractC19783912Ly;
import X.C0BZ8;
import X.C0BZG;
import X.C0BZM;
import X.C0C07;
import X.C0C57;
import X.C0C5A;
import X.C0C5B;
import X.C0C5J;
import X.C0C5M;
import X.C0C62;
import X.C0CB7;
import X.C0CB9;
import X.C0CCE;
import X.C0Q6W;
import X.C12M5;
import X.C21248617yr;
import X.C289910BHu;
import X.C310650Bzo;
import X.C311320C2d;
import X.C311330C2e;
import X.C312360C6d;
import X.C312800C7v;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC309940Byf;
import android.content.res.Resources;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse;
import com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.live.liveinteract.voicechat.dialog.LinkInRoomGuestManageDialog;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult;
import com.bytedance.android.livesdk.config.VideoTalkRoomLinkTypeUtils;
import com.bytedance.android.livesdk.config.link.VideoTalkIntegrationUtils;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class AConsumerS3S0100100_6 implements Consumer {
    public final int $t;
    public long j1;
    public Object l0;

    public static final void accept$3(AConsumerS3S0100100_6 aConsumerS3S0100100_6, Object obj) throws JSONException {
        ((LinkInRoomGuestManageDialog) aConsumerS3S0100100_6.l0).lambda$deletePositionName$0(aConsumerS3S0100100_6.j1, (AbstractC19783912Ly) obj);
    }

    public static final void accept$4(AConsumerS3S0100100_6 aConsumerS3S0100100_6, Object obj) throws JSONException {
        ((LinkInRoomGuestManageDialog) aConsumerS3S0100100_6.l0).lambda$deletePositionName$1(aConsumerS3S0100100_6.j1, (Throwable) obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws JSONException, Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
            case 10:
                accept$10(this, obj);
                break;
            case 11:
                accept$11(this, obj);
                break;
            case 12:
                accept$12(this, obj);
                break;
            case 13:
                accept$13(this, obj);
                break;
        }
    }

    public static final void accept$12(AConsumerS3S0100100_6 aConsumerS3S0100100_6, Object obj) throws JSONException {
        C0C5J c0c5j = (C0C5J) aConsumerS3S0100100_6.l0;
        long j = aConsumerS3S0100100_6.j1;
        Throwable th = (Throwable) obj;
        c0c5j.getClass();
        InteractLinkFullLinkMonitor.LJIJJLI(System.currentTimeMillis() - j, "exit_room_when_in_waiting_list", th);
        ALogger.stacktrace(6, c0c5j.getLogTag(), th.getStackTrace());
    }

    public static final void accept$13(AConsumerS3S0100100_6 aConsumerS3S0100100_6, Object obj) throws JSONException {
        C0CB9 c0cb9 = (C0CB9) aConsumerS3S0100100_6.l0;
        long j = aConsumerS3S0100100_6.j1;
        Throwable th = (Throwable) obj;
        c0cb9.getClass();
        InteractLinkFullLinkMonitor.LJIJJLI(System.currentTimeMillis() - j, "live_end", th);
        c0cb9.logThrowable(th);
    }

    public static final void accept$2(AConsumerS3S0100100_6 aConsumerS3S0100100_6, Object obj) {
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aConsumerS3S0100100_6.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJIIJI(j, (Throwable) obj);
        ((C0BZM) ((C0BZG) aConsumerS3S0100100_6.l0).LIZIZ).CV();
    }

    public static final void accept$0(AConsumerS3S0100100_6 aConsumerS3S0100100_6, Object obj) throws Resources.NotFoundException {
        C0BZ8 c0bz8 = (C0BZ8) aConsumerS3S0100100_6.l0;
        long j = aConsumerS3S0100100_6.j1;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        c0bz8.getClass();
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = extraResponse.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIZ(j, str);
        DATA data = extraResponse.LIZJ;
        if (data != 0 && CollectionUtils.isEmpty(((IWaitingListResponse) data).getMWaitingUserInfo())) {
            c0bz8.h.getClass();
            c0bz8.f.setCurrentItem(1);
        }
    }

    public static final void accept$1(AConsumerS3S0100100_6 aConsumerS3S0100100_6, Object obj) {
        ExtraResponse extraResponse = (ExtraResponse) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aConsumerS3S0100100_6.j1;
        String str = extraResponse.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJIIJIL(j, str);
        DATA data = extraResponse.LIZJ;
        if (data != 0 && ((PlayerInfoListData) data).getPlayerInfo() != null) {
            ((C0BZM) ((C0BZG) aConsumerS3S0100100_6.l0).LIZIZ).EV(ModelXCastToKt.castToRealModelList(((PlayerInfoListData) extraResponse.LIZJ).getPlayerInfo()));
        }
    }

    public static final void accept$11(AConsumerS3S0100100_6 aConsumerS3S0100100_6, Object obj) {
        C0C57 c0c57 = (C0C57) aConsumerS3S0100100_6.l0;
        long j = aConsumerS3S0100100_6.j1;
        Throwable th = (Throwable) obj;
        c0c57.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchAudienceLinkSetting failed ");
        sb.append(th);
        ALogger.e("ttlive_link", StringBuilderCache.release(sb));
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJL(j, th);
        C0CB7.LJJIJIL(th, c0c57.g);
    }

    public static final void accept$5(AConsumerS3S0100100_6 aConsumerS3S0100100_6, Object obj) {
        C0C57 c0c57 = (C0C57) aConsumerS3S0100100_6.l0;
        long j = aConsumerS3S0100100_6.j1;
        Throwable th = (Throwable) obj;
        c0c57.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchor fetchAudienceLinkSetting failed ");
        sb.append(th);
        ALogger.e("ttlive_link", StringBuilderCache.release(sb));
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJL(j, th);
        C0CB7.LJJIJIL(th, c0c57.g);
    }

    public static final void accept$6(AConsumerS3S0100100_6 aConsumerS3S0100100_6, Object obj) {
        C0C57 c0c57 = (C0C57) aConsumerS3S0100100_6.l0;
        long j = aConsumerS3S0100100_6.j1;
        Throwable th = (Throwable) obj;
        c0c57.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchor audio fetchAudienceLinkSetting failed ");
        sb.append(th);
        ALogger.e("ttlive_link", StringBuilderCache.release(sb));
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJL(j, th);
        C0CB7.LJJIJIL(th, c0c57.g);
    }

    public static final void accept$9(AConsumerS3S0100100_6 aConsumerS3S0100100_6, Object obj) {
        C0C57 c0c57 = (C0C57) aConsumerS3S0100100_6.l0;
        long j = aConsumerS3S0100100_6.j1;
        Throwable th = (Throwable) obj;
        c0c57.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchAudienceLinkSetting failed ");
        sb.append(th);
        ALogger.e("ttlive_link", StringBuilderCache.release(sb));
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJL(j, th);
        C0CB7.LJJIJIL(th, c0c57.g);
    }

    public static final void accept$8(AConsumerS3S0100100_6 aConsumerS3S0100100_6, Object obj) {
        int errorCode;
        C0C57 c0c57 = (C0C57) aConsumerS3S0100100_6.l0;
        long j = aConsumerS3S0100100_6.j1;
        Throwable th = (Throwable) obj;
        c0c57.h = false;
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJLI(LinkMonitorData.GetLinkMicInfoWithRtcInfoApiMonitorData, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j), th, new JSONObject());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C0CB7.LJJLI(th, linkedHashMap);
        C0CB7.LJLJJL("anchor_continue_room_linkmic_failed", linkedHashMap);
        if ((th instanceof ApiException) && ((errorCode = ((ApiException) th).getErrorCode()) == 10001 || errorCode == 31001)) {
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f119cbb);
    }

    public static final void accept$7(AConsumerS3S0100100_6 aConsumerS3S0100100_6, Object obj) {
        DATA data;
        InterfaceC1162204Zt<IRoom> room;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0C57 c0c57 = (C0C57) aConsumerS3S0100100_6.l0;
        long j = aConsumerS3S0100100_6.j1;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        c0c57.h = false;
        if (extraResponse != null && (data = extraResponse.LIZJ) != 0) {
            ILinkmicInfoWithRtcInfoData rtcResponse = (ILinkmicInfoWithRtcInfoData) ModelXCastToKt.getFlexOriginInstance((FlexModel) data);
            if (c0c57.g) {
                ((IInteractService) ServiceManager.getService(IInteractService.class)).updateVideoTalkRoomOpenSource(rtcResponse.getFunctionType());
            }
            if (C0Q6W.LJLJLLL()) {
                String logId = extraResponse.logId;
                Intrinsics.checkNotNullParameter(rtcResponse, "rtcResponse");
                Intrinsics.checkNotNullParameter(logId, "logId");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put(MiPushCommandMessage.KEY_REASON, "get_linkmic_info_with_rtc_info_api");
                linkedHashMap.put("log_id", logId);
                if (C0Q6W.LJLJLLL()) {
                    C312360C6d.LJII(rtcResponse.getFunctionType(), linkedHashMap);
                }
            }
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            TalkRoomBusinessFullLinkMonitor.LJJLIIIIJ(LinkMonitorData.GetLinkMicInfoWithRtcInfoApiMonitorData, TalkRoomBusinessFullLinkMonitor.LJIIIZ(j), extraResponse.logId, new JSONObject());
            InteractLinkFullLinkMonitor.LJJLJ("resume_live_success", ((ILinkmicInfoWithRtcInfoData) extraResponse.LIZJ).getLiveCoreExtInfo(), ((ILinkmicInfoWithRtcInfoData) extraResponse.LIZJ).getMainAnchorLinkmicInfo().getRtcExtInfo(), null, null);
            String continueInfo = extraResponse.LIZJ.toString();
            Intrinsics.checkNotNullParameter(continueInfo, "continueInfo");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("continue_info", continueInfo);
            C0CB7.LJLJJL("anchor_continue_room_linkmic_success", linkedHashMap2);
            C0C62 c0c62 = c0c57.k;
            if (c0c62 != null && (interfaceC1702406epLLIIZ = c0c62.LLIIZ()) != null && interfaceC1702406epLLIIZ.getValue() != null) {
                c0c57.k.LLIIZ().getValue().gj(new C0C5M(rtcResponse.getScene(), rtcResponse.getPlayModes(), rtcResponse.getUiLayout(), false, rtcResponse.getClientUIInfo()));
            }
            if (rtcResponse.getScene() != 5 && rtcResponse.getScene() != 8 && rtcResponse.getScene() != 9 && rtcResponse.getScene() != 12) {
                return;
            }
            if (!rtcResponse.checkIsLegal()) {
                HashMap map = new HashMap();
                map.put("error", "rtcResponse.data checkIsLegal is false");
                if (rtcResponse.getMainAnchorLinkmicInfo() == null) {
                    map.put("errorMsg", "mainAnchorLinkmicInfo is null");
                } else {
                    map.put("rtcExtInfo", rtcResponse.getMainAnchorLinkmicInfo().getRtcExtInfo());
                    map.put("linkmicIdStr", rtcResponse.getMainAnchorLinkmicInfo().getLinkmicIdStr());
                }
                C0CB7.LJLJJL("anchor_continue_room_linkmic", map);
                return;
            }
            ILinkInitResult iLinkInitResult = (ILinkInitResult) C21248617yr.LIZLLL(ILinkInitResult.class);
            iLinkInitResult.setLinkMicIdStr(rtcResponse.getMainAnchorLinkmicInfo().getLinkmicIdStr());
            iLinkInitResult.setVendor(rtcResponse.getVendor());
            iLinkInitResult.setRtcExtInfo(rtcResponse.getMainAnchorLinkmicInfo().getRtcExtInfo());
            iLinkInitResult.setSubRtcExtInfo(rtcResponse.getSubRtcExtInfo());
            iLinkInitResult.setChorusCDNInfo(rtcResponse.getChorusCDNInfo());
            iLinkInitResult.setLiveCoreExtInfo(rtcResponse.getLiveCoreExtInfo());
            iLinkInitResult.setSupportVideo(rtcResponse.isSupportUpdateLinkType());
            iLinkInitResult.setPlayModes(rtcResponse.getPlayModes());
            iLinkInitResult.setUiLayout(rtcResponse.getUiLayout());
            iLinkInitResult.setMultiRtcInfo(rtcResponse.getMultiRtcInfo());
            iLinkInitResult.setMultiLiveCoreInfo(rtcResponse.getMultiLiveCoreInfo());
            InterfaceC1591810rPs interfaceC1591810rPs = c0c57.v;
            if (interfaceC1591810rPs != null && (room = interfaceC1591810rPs.getRoom()) != null && room.getValue() != null) {
                c0c57.v.getRoom().getValue().setLinkInitResult(iLinkInitResult);
            }
            c0c57.LJLLL(iLinkInitResult, true, rtcResponse.getScene(), true, true, "");
            ((C0C5B) c0c57.getViewInterface()).Q50(rtcResponse);
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f119cbb);
        HashMap map2 = new HashMap();
        map2.put("error", "rtcResponse.data is Empty");
        C0CB7.LJLJJL("anchor_continue_room_linkmic", map2);
    }

    public static final void accept$10(AConsumerS3S0100100_6 aConsumerS3S0100100_6, Object obj) {
        IKtvService iKtvService;
        IKtvService iKtvService2;
        C0C57 c0c57 = (C0C57) aConsumerS3S0100100_6.l0;
        long j = aConsumerS3S0100100_6.j1;
        C12M5 c12m5 = (C12M5) obj;
        c0c57.getClass();
        C0C5A.LIZ(c12m5, "fetchAudienceSetting");
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJLIJ(j, str);
        DATA data = c12m5.LIZJ;
        if (data != 0) {
            IAudienceSetting iAudienceSetting = (IAudienceSetting) data;
            C0CB7.LJJIJIIJIL(iAudienceSetting.toString(), c0c57.g);
            PluginProperty<Boolean> pluginProperty = C0C07.LLFII;
            Boolean boolValueOf = Boolean.valueOf(iAudienceSetting.isAudioChatOnlyAcceptFollowerApply());
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, boolValueOf);
            PluginProperty<Boolean> pluginProperty2 = C0C07.LLFFF;
            Boolean boolValueOf2 = Boolean.valueOf(iAudienceSetting.isAudioChatAcceptNeedVerified());
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, boolValueOf2);
            ((C0C5B) c0c57.getViewInterface()).Ps0("data_voice_talk_apply_need_verify", iAudienceSetting.isAudioChatAcceptNeedVerified());
            PluginProperty<Boolean> pluginProperty3 = C0C07.LLJJ;
            Boolean boolValueOf3 = Boolean.valueOf(iAudienceSetting.isVideoTalkOnlyAcceptFollower());
            pluginProperty3.getClass();
            C289910BHu.LJ(pluginProperty3, boolValueOf3);
            PluginProperty<Boolean> pluginProperty4 = C0C07.LLJJIJIL;
            Boolean boolValueOf4 = Boolean.valueOf(iAudienceSetting.isAcceptNeedVerified());
            pluginProperty4.getClass();
            C289910BHu.LJ(pluginProperty4, boolValueOf4);
            ((C0C5B) c0c57.getViewInterface()).Ps0("data_video_talk_apply_need_verify", iAudienceSetting.isAcceptNeedVerified());
            c0c57.LJJJZ("fetchSetting", iAudienceSetting.getSettings());
            if (iAudienceSetting.getSettings() != null) {
                ServiceManager.getService(IInteractService.class);
                IInteractService.linkMicSettings.postValue(KotlinTypeUtilsKt.LIZ(iAudienceSetting.getSettings()));
                ((IKtvService) ServiceManager.getService(IKtvService.class)).handleSettingUpdate(KotlinTypeUtilsKt.LIZ(iAudienceSetting.getSettings()));
            }
            c0c57.mDataCenter.lambda$put$1("cmd_open_paid_link_setting_panel_after_fetch_audience_setting", Boolean.TRUE);
            for (ILinkmicSetting iLinkmicSetting : iAudienceSetting.getSettings()) {
                int key = iLinkmicSetting.getKey();
                if (key != 28) {
                    if (key != 29) {
                        if (key != 33) {
                            if (key != 34) {
                                if (key != 61) {
                                    if (key != 62) {
                                        if (key != 72) {
                                            if (key != 73) {
                                                if (key != 76) {
                                                    if (key != 77) {
                                                        switch (key) {
                                                            case 10:
                                                                PluginProperty<Boolean> pluginProperty5 = C0C07.LLJJ;
                                                                Boolean boolValueOf5 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                pluginProperty5.getClass();
                                                                C289910BHu.LJ(pluginProperty5, boolValueOf5);
                                                                break;
                                                            case 11:
                                                                PluginProperty<Boolean> pluginProperty6 = C0C07.LLJJJ;
                                                                Boolean boolValueOf6 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                pluginProperty6.getClass();
                                                                C289910BHu.LJ(pluginProperty6, boolValueOf6);
                                                                ((C0C5B) c0c57.getViewInterface()).Ps0("data_big_party_support_send_gift_to_linker", iLinkmicSetting.isOpen());
                                                                break;
                                                            case 12:
                                                                PluginProperty<Boolean> pluginProperty7 = C0C07.LLJILJIL;
                                                                Boolean boolValueOf7 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                pluginProperty7.getClass();
                                                                C289910BHu.LJ(pluginProperty7, boolValueOf7);
                                                                break;
                                                            case 13:
                                                                ((C0C5B) c0c57.getViewInterface()).Ps0("data_intimate_chat_support_send_gift_to_linker", iLinkmicSetting.isOpen());
                                                                break;
                                                            case 14:
                                                                PluginProperty<Boolean> pluginProperty8 = C0C07.LJLJJLL;
                                                                Boolean boolValueOf8 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                pluginProperty8.getClass();
                                                                C289910BHu.LJ(pluginProperty8, boolValueOf8);
                                                                break;
                                                            default:
                                                                switch (key) {
                                                                    case 18:
                                                                        ((C0C5B) c0c57.getViewInterface()).Ps0("data_audio_chat_support_send_gift_to_linker", iLinkmicSetting.isOpen());
                                                                        break;
                                                                    case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                                                                        PluginProperty<Integer> pluginProperty9 = C0C07.LJLJJL;
                                                                        Integer numValueOf = Integer.valueOf(iLinkmicSetting.getValue());
                                                                        pluginProperty9.getClass();
                                                                        C289910BHu.LJ(pluginProperty9, numValueOf);
                                                                        break;
                                                                    case 40:
                                                                        PluginProperty<Boolean> pluginProperty10 = C0C07.LLJJIJIIJIL;
                                                                        Boolean boolValueOf9 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                        pluginProperty10.getClass();
                                                                        C289910BHu.LJ(pluginProperty10, boolValueOf9);
                                                                        break;
                                                                    case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                                                                        PluginProperty<Boolean> pluginProperty11 = C0C07.LJLLILLLL;
                                                                        Boolean boolValueOf10 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                        pluginProperty11.getClass();
                                                                        C289910BHu.LJ(pluginProperty11, boolValueOf10);
                                                                        ((C0C5B) c0c57.getViewInterface()).Ps0("data_voice_chat_pre_online_on", iLinkmicSetting.isOpen());
                                                                        break;
                                                                    case 69:
                                                                        C0C57.LJLIIIL(iLinkmicSetting);
                                                                        break;
                                                                    case 82:
                                                                        PluginProperty<Boolean> pluginProperty12 = C0C07.LLJJI;
                                                                        Boolean boolValueOf11 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                        pluginProperty12.getClass();
                                                                        C289910BHu.LJ(pluginProperty12, boolValueOf11);
                                                                        break;
                                                                    case 90:
                                                                        c0c57.LJJLJ(iLinkmicSetting);
                                                                        break;
                                                                    case 94:
                                                                        c0c57.LJJLIIIJILLIZJL(iLinkmicSetting);
                                                                        break;
                                                                    case 105:
                                                                        PluginProperty<Boolean> pluginProperty13 = C0C07.LJFF;
                                                                        Boolean boolValueOf12 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                        pluginProperty13.getClass();
                                                                        C289910BHu.LJ(pluginProperty13, boolValueOf12);
                                                                        break;
                                                                    case 107:
                                                                        C0C57.LJJLIIJ(iLinkmicSetting);
                                                                        break;
                                                                    case 109:
                                                                        PluginProperty<Boolean> pluginProperty14 = C0C07.LJLLJ;
                                                                        Boolean boolValueOf13 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                        pluginProperty14.getClass();
                                                                        C289910BHu.LJ(pluginProperty14, boolValueOf13);
                                                                        break;
                                                                    case 113:
                                                                        PluginProperty<Boolean> pluginProperty15 = C0C07.LLJLIL;
                                                                        Boolean boolValueOf14 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                        pluginProperty15.getClass();
                                                                        C289910BHu.LJ(pluginProperty15, boolValueOf14);
                                                                        break;
                                                                    default:
                                                                        switch (key) {
                                                                            case MotionEventCompat.AXIS_GAS /* 22 */:
                                                                                PluginProperty<Boolean> pluginProperty16 = C0C07.LJIJI;
                                                                                Boolean boolValueOf15 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                                pluginProperty16.getClass();
                                                                                C289910BHu.LJ(pluginProperty16, boolValueOf15);
                                                                                break;
                                                                            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                                                                PluginProperty<Boolean> pluginProperty17 = C0C07.LJIJJ;
                                                                                Boolean boolValueOf16 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                                pluginProperty17.getClass();
                                                                                C289910BHu.LJ(pluginProperty17, boolValueOf16);
                                                                                break;
                                                                            case 24:
                                                                                PluginProperty<Boolean> pluginProperty18 = C0C07.LLJJJIL;
                                                                                Boolean boolValueOf17 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                                pluginProperty18.getClass();
                                                                                C289910BHu.LJ(pluginProperty18, boolValueOf17);
                                                                                c0c57.LLFII(iLinkmicSetting.isOpen());
                                                                                break;
                                                                            case MotionEventCompat.AXIS_TILT /* 25 */:
                                                                                ((C0C5B) c0c57.getViewInterface()).Ps0("data_support_send_gift_to_official_channel_host", iLinkmicSetting.isOpen());
                                                                                break;
                                                                            default:
                                                                                switch (key) {
                                                                                    case 52:
                                                                                        PluginProperty<Boolean> pluginProperty19 = LiveInfraPluginProperties.LIVE_BIG_PARTY_AUDIENCE_DEFAULT_OPEN_VIDEO;
                                                                                        Boolean boolValueOf18 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                                        pluginProperty19.getClass();
                                                                                        C289910BHu.LJ(pluginProperty19, boolValueOf18);
                                                                                        InterfaceC309940Byf.o2.getClass();
                                                                                        if (C312800C7v.LIZ() == null || !VideoTalkRoomLinkTypeUtils.checkSetting()) {
                                                                                            break;
                                                                                        } else {
                                                                                            C312800C7v.LIZ().pd();
                                                                                            break;
                                                                                        }
                                                                                        break;
                                                                                    case 53:
                                                                                        if (C0Q6W.LJJLIIIJJI()) {
                                                                                            break;
                                                                                        } else {
                                                                                            PluginProperty<Boolean> pluginProperty20 = C0C07.LJZL;
                                                                                            Boolean boolValueOf19 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                                            pluginProperty20.getClass();
                                                                                            C289910BHu.LJ(pluginProperty20, boolValueOf19);
                                                                                            if (!c0c57.LJLJJLL() || (iKtvService2 = (IKtvService) ServiceManager.getService(IKtvService.class)) == null) {
                                                                                                break;
                                                                                            } else {
                                                                                                iKtvService2.enableAtmosphere(iLinkmicSetting.isOpen());
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                    case 54:
                                                                                        if (C0Q6W.LJJLIIIJJI()) {
                                                                                            break;
                                                                                        } else {
                                                                                            PluginProperty<Boolean> pluginProperty21 = C0C07.LLD;
                                                                                            Boolean boolValueOf20 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                                            pluginProperty21.getClass();
                                                                                            C289910BHu.LJ(pluginProperty21, boolValueOf20);
                                                                                            if (!c0c57.LJLJJLL() || (iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class)) == null) {
                                                                                                break;
                                                                                            } else {
                                                                                                iKtvService.enablePreviewSong(iLinkmicSetting.isOpen());
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 55:
                                                                                        if (C0Q6W.LJJLIIIJJI()) {
                                                                                            break;
                                                                                        } else {
                                                                                            PluginProperty<Boolean> pluginProperty22 = C0C07.LLIIII;
                                                                                            Boolean boolValueOf21 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                                            pluginProperty22.getClass();
                                                                                            C289910BHu.LJ(pluginProperty22, boolValueOf21);
                                                                                            if (c0c57.LJLJJLL()) {
                                                                                                C311320C2d.q.getClass();
                                                                                                if (C310650Bzo.LIZ() != null) {
                                                                                                    C310650Bzo.LIZ().Zk1();
                                                                                                    break;
                                                                                                } else {
                                                                                                    break;
                                                                                                }
                                                                                            } else {
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                }
                                                                        }
                                                                }
                                                        }
                                                    } else {
                                                        PluginProperty<Boolean> pluginProperty23 = C0C07.LLF;
                                                        Boolean boolValueOf22 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                        pluginProperty23.getClass();
                                                        C289910BHu.LJ(pluginProperty23, boolValueOf22);
                                                    }
                                                } else {
                                                    SelfDisciplineContext.i.getClass();
                                                    C311330C2e.LJIIIZ(iLinkmicSetting);
                                                }
                                            } else {
                                                C0C57.LJLIIL(iLinkmicSetting);
                                            }
                                        } else {
                                            C0C57.LJJLIIIJLLLLLLLZ(iLinkmicSetting, "AudApi");
                                        }
                                    } else {
                                        c0c57.LLFZ(iLinkmicSetting.isOpen());
                                    }
                                } else {
                                    VideoTalkIntegrationUtils.INSTANCE.updateAnchorEnableIntegrationLink(c0c57.f, c0c57.mDataCenter, iLinkmicSetting.getValue());
                                }
                            } else {
                                PluginProperty<Boolean> pluginProperty24 = C0C07.LLIIIILZ;
                                Boolean boolValueOf23 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                pluginProperty24.getClass();
                                C289910BHu.LJ(pluginProperty24, boolValueOf23);
                                C311320C2d.q.getClass();
                                if (C310650Bzo.LIZ() != null) {
                                    C310650Bzo.LIZ().Zk1();
                                }
                            }
                        } else {
                            PluginProperty<Boolean> pluginProperty25 = LiveInfraPluginProperties.LINK_MIC_SUPPORT_CAMERA;
                            Boolean boolValueOf24 = Boolean.valueOf(iLinkmicSetting.isOpen());
                            pluginProperty25.getClass();
                            C289910BHu.LJ(pluginProperty25, boolValueOf24);
                            C311320C2d.q.getClass();
                            if (C310650Bzo.LIZ() != null) {
                                C310650Bzo.LIZ().al1();
                            }
                        }
                    } else {
                        PluginProperty<Boolean> pluginProperty26 = C0C07.LLILIL;
                        Boolean boolValueOf25 = Boolean.valueOf(iLinkmicSetting.isOpen());
                        pluginProperty26.getClass();
                        C289910BHu.LJ(pluginProperty26, boolValueOf25);
                    }
                } else {
                    PluginProperty<Boolean> pluginProperty27 = C0C07.LLILL;
                    Boolean boolValueOf26 = Boolean.valueOf(iLinkmicSetting.isOpen());
                    pluginProperty27.getClass();
                    C289910BHu.LJ(pluginProperty27, boolValueOf26);
                }
            }
        }
    }

    public AConsumerS3S0100100_6(Object obj, long j, int i) {
        this.$t = i;
        this.l0 = obj;
        this.j1 = j;
    }
}
