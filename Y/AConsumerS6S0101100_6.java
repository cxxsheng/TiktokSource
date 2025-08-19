package Y;

import X.AbstractC19783912Ly;
import X.C0C07;
import X.C0C57;
import X.C0C5A;
import X.C0C5B;
import X.C0CB7;
import X.C0Q6W;
import X.C12M5;
import X.C1621630sBy;
import X.C270180Abd;
import X.C289910BHu;
import X.C310650Bzo;
import X.C311320C2d;
import X.C311330C2e;
import X.InterfaceC314210CDg;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting;
import com.bytedance.android.livesdk.config.link.VideoTalkIntegrationUtils;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class AConsumerS6S0101100_6 implements Consumer {
    public final int $t;
    public int i1;
    public long j2;
    public Object l0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws JSONException {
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
        }
    }

    public static final void accept$0(AConsumerS6S0101100_6 aConsumerS6S0101100_6, Object obj) throws JSONException {
        AbstractC19783912Ly abstractC19783912Ly = (AbstractC19783912Ly) obj;
        ((InterfaceC314210CDg) aConsumerS6S0101100_6.l0).onSuccess();
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aConsumerS6S0101100_6.i1;
        long j = aConsumerS6S0101100_6.j2;
        Intrinsics.checkNotNull(abstractC19783912Ly);
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LIZJ(i, j, abstractC19783912Ly);
    }

    public static final void accept$1(AConsumerS6S0101100_6 aConsumerS6S0101100_6, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ((InterfaceC314210CDg) aConsumerS6S0101100_6.l0).onFailure();
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i = aConsumerS6S0101100_6.i1;
        long j = aConsumerS6S0101100_6.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LIZIZ(i, j, th);
        if (th instanceof CustomApiServerException) {
            String prompt = ((ApiServerException) th).getPrompt();
            if (prompt != null && !Intrinsics.areEqual("", prompt)) {
                ToastUtil.centerToast(prompt);
                return;
            }
            return;
        }
        if (aConsumerS6S0101100_6.i1 != 0) {
            return;
        }
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119bb1));
    }

    public static final void accept$2(AConsumerS6S0101100_6 aConsumerS6S0101100_6, Object obj) {
        IKtvService iKtvService;
        IKtvService iKtvService2;
        C0C57 c0c57 = (C0C57) aConsumerS6S0101100_6.l0;
        long j = aConsumerS6S0101100_6.j2;
        int i = aConsumerS6S0101100_6.i1;
        C12M5 c12m5 = (C12M5) obj;
        c0c57.getClass();
        C0C5A.LIZ(c12m5, "attachView");
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJLIJ(j, str);
        DATA data = c12m5.LIZJ;
        if (data != 0) {
            IAudienceSetting iAudienceSetting = (IAudienceSetting) data;
            if (iAudienceSetting.getSettings() != null) {
                ServiceManager.getService(IInteractService.class);
                IInteractService.linkMicSettings.postValue(KotlinTypeUtilsKt.LIZ(iAudienceSetting.getSettings()));
                ((IKtvService) ServiceManager.getService(IKtvService.class)).handleSettingUpdate(KotlinTypeUtilsKt.LIZ(iAudienceSetting.getSettings()));
            }
            for (ILinkmicSetting iLinkmicSetting : iAudienceSetting.getSettings()) {
                int key = iLinkmicSetting.getKey();
                if (key != 37) {
                    if (key != 38) {
                        if (key != 61) {
                            if (key != 62) {
                                if (key != 72) {
                                    if (key != 73) {
                                        if (key != 76) {
                                            if (key != 77) {
                                                if (key != 93) {
                                                    if (key != 94) {
                                                        switch (key) {
                                                            case 10:
                                                                PluginProperty<Boolean> pluginProperty = C0C07.LLJJ;
                                                                Boolean boolValueOf = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                pluginProperty.getClass();
                                                                C289910BHu.LJ(pluginProperty, boolValueOf);
                                                                break;
                                                            case 11:
                                                                PluginProperty<Boolean> pluginProperty2 = C0C07.LLJJJ;
                                                                Boolean boolValueOf2 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                pluginProperty2.getClass();
                                                                C289910BHu.LJ(pluginProperty2, boolValueOf2);
                                                                if (C270180Abd.LIZ(i, 32)) {
                                                                    ((C0C5B) c0c57.getViewInterface()).Ps0("data_big_party_support_send_gift_to_linker", iLinkmicSetting.isOpen());
                                                                    break;
                                                                } else {
                                                                    break;
                                                                }
                                                            case 12:
                                                                PluginProperty<Boolean> pluginProperty3 = C0C07.LLJILJIL;
                                                                Boolean boolValueOf3 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                pluginProperty3.getClass();
                                                                C289910BHu.LJ(pluginProperty3, boolValueOf3);
                                                                break;
                                                            case 13:
                                                                PluginProperty<Boolean> pluginProperty4 = C0C07.LJLJJI;
                                                                Boolean boolValueOf4 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                pluginProperty4.getClass();
                                                                C289910BHu.LJ(pluginProperty4, boolValueOf4);
                                                                if (C270180Abd.LIZ(i, 2)) {
                                                                    ((C0C5B) c0c57.getViewInterface()).Ps0("data_intimate_chat_support_send_gift_to_linker", iLinkmicSetting.isOpen());
                                                                    break;
                                                                } else {
                                                                    break;
                                                                }
                                                            case 14:
                                                                PluginProperty<Boolean> pluginProperty5 = C0C07.LJLJJLL;
                                                                Boolean boolValueOf5 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                pluginProperty5.getClass();
                                                                C289910BHu.LJ(pluginProperty5, boolValueOf5);
                                                                break;
                                                            default:
                                                                switch (key) {
                                                                    case 18:
                                                                        PluginProperty<Boolean> pluginProperty6 = C0C07.LL;
                                                                        Boolean boolValueOf6 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                        pluginProperty6.getClass();
                                                                        C289910BHu.LJ(pluginProperty6, boolValueOf6);
                                                                        if (C270180Abd.LIZ(i, 8)) {
                                                                            ((C0C5B) c0c57.getViewInterface()).Ps0("data_audio_chat_support_send_gift_to_linker", iLinkmicSetting.isOpen());
                                                                            break;
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                                                                        PluginProperty<Boolean> pluginProperty7 = C0C07.LLIIIILZ;
                                                                        Boolean boolValueOf7 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                        pluginProperty7.getClass();
                                                                        C289910BHu.LJ(pluginProperty7, boolValueOf7);
                                                                        break;
                                                                    case 40:
                                                                        PluginProperty<Boolean> pluginProperty8 = C0C07.LLJJIJIIJIL;
                                                                        Boolean boolValueOf8 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                        pluginProperty8.getClass();
                                                                        C289910BHu.LJ(pluginProperty8, boolValueOf8);
                                                                        break;
                                                                    case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                                                                        PluginProperty<Boolean> pluginProperty9 = C0C07.LJLLILLLL;
                                                                        Boolean boolValueOf9 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                        pluginProperty9.getClass();
                                                                        C289910BHu.LJ(pluginProperty9, boolValueOf9);
                                                                        ((C0C5B) c0c57.getViewInterface()).Ps0("data_voice_chat_pre_online_on", iLinkmicSetting.isOpen());
                                                                        break;
                                                                    case 69:
                                                                        C0C57.LJLIIIL(iLinkmicSetting);
                                                                        break;
                                                                    case 82:
                                                                        PluginProperty<Boolean> pluginProperty10 = C0C07.LLJJI;
                                                                        Boolean boolValueOf10 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                        pluginProperty10.getClass();
                                                                        C289910BHu.LJ(pluginProperty10, boolValueOf10);
                                                                        break;
                                                                    case 90:
                                                                        c0c57.LJJLJ(iLinkmicSetting);
                                                                        break;
                                                                    case 105:
                                                                        PluginProperty<Boolean> pluginProperty11 = C0C07.LJFF;
                                                                        Boolean boolValueOf11 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                        pluginProperty11.getClass();
                                                                        C289910BHu.LJ(pluginProperty11, boolValueOf11);
                                                                        break;
                                                                    case 107:
                                                                        C0C57.LJJLIIJ(iLinkmicSetting);
                                                                        break;
                                                                    case 109:
                                                                        PluginProperty<Boolean> pluginProperty12 = C0C07.LJLLJ;
                                                                        Boolean boolValueOf12 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                        pluginProperty12.getClass();
                                                                        C289910BHu.LJ(pluginProperty12, boolValueOf12);
                                                                        break;
                                                                    case 113:
                                                                        PluginProperty<Boolean> pluginProperty13 = C0C07.LLJLIL;
                                                                        Boolean boolValueOf13 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                        pluginProperty13.getClass();
                                                                        C289910BHu.LJ(pluginProperty13, boolValueOf13);
                                                                        break;
                                                                    default:
                                                                        switch (key) {
                                                                            case MotionEventCompat.AXIS_GAS /* 22 */:
                                                                                PluginProperty<Boolean> pluginProperty14 = C0C07.LJIJI;
                                                                                Boolean boolValueOf14 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                                pluginProperty14.getClass();
                                                                                C289910BHu.LJ(pluginProperty14, boolValueOf14);
                                                                                break;
                                                                            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                                                                PluginProperty<Boolean> pluginProperty15 = C0C07.LJIJJ;
                                                                                Boolean boolValueOf15 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                                pluginProperty15.getClass();
                                                                                C289910BHu.LJ(pluginProperty15, boolValueOf15);
                                                                                break;
                                                                            case 24:
                                                                                PluginProperty<Boolean> pluginProperty16 = C0C07.LLJJJIL;
                                                                                Boolean boolValueOf16 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                                pluginProperty16.getClass();
                                                                                C289910BHu.LJ(pluginProperty16, boolValueOf16);
                                                                                c0c57.LLFII(iLinkmicSetting.isOpen());
                                                                                break;
                                                                            case MotionEventCompat.AXIS_TILT /* 25 */:
                                                                                ((C0C5B) c0c57.getViewInterface()).Ps0("data_support_send_gift_to_official_channel_host", iLinkmicSetting.isOpen());
                                                                                break;
                                                                            default:
                                                                                switch (key) {
                                                                                    case 52:
                                                                                        PluginProperty<Boolean> pluginProperty17 = LiveInfraPluginProperties.LIVE_BIG_PARTY_AUDIENCE_DEFAULT_OPEN_VIDEO;
                                                                                        Boolean boolValueOf17 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                                        pluginProperty17.getClass();
                                                                                        C289910BHu.LJ(pluginProperty17, boolValueOf17);
                                                                                        break;
                                                                                    case 53:
                                                                                        if (C0Q6W.LJJLIIIJJI()) {
                                                                                            break;
                                                                                        } else {
                                                                                            PluginProperty<Boolean> pluginProperty18 = C0C07.LJZL;
                                                                                            Boolean boolValueOf18 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                                            pluginProperty18.getClass();
                                                                                            C289910BHu.LJ(pluginProperty18, boolValueOf18);
                                                                                            if (!c0c57.LJLJJLL() || (iKtvService2 = (IKtvService) ServiceManager.getService(IKtvService.class)) == null) {
                                                                                                break;
                                                                                            } else {
                                                                                                iKtvService2.enableAtmosphere(iLinkmicSetting.isOpen());
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    case 54:
                                                                                        if (C0Q6W.LJJLIIIJJI()) {
                                                                                            break;
                                                                                        } else {
                                                                                            PluginProperty<Boolean> pluginProperty19 = C0C07.LLD;
                                                                                            Boolean boolValueOf19 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                                            pluginProperty19.getClass();
                                                                                            C289910BHu.LJ(pluginProperty19, boolValueOf19);
                                                                                            if (!c0c57.LJLJJLL() || (iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class)) == null) {
                                                                                                break;
                                                                                            } else {
                                                                                                iKtvService.enablePreviewSong(iLinkmicSetting.isOpen());
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                    case 55:
                                                                                        if (C0Q6W.LJJLIIIJJI()) {
                                                                                            break;
                                                                                        } else {
                                                                                            PluginProperty<Boolean> pluginProperty20 = C0C07.LLIIII;
                                                                                            Boolean boolValueOf20 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                                                            pluginProperty20.getClass();
                                                                                            C289910BHu.LJ(pluginProperty20, boolValueOf20);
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
                                                        c0c57.LJJLIIIJILLIZJL(iLinkmicSetting);
                                                    }
                                                } else {
                                                    PluginProperty<Boolean> pluginProperty21 = C0C07.LLJJIJI;
                                                    Boolean boolValueOf21 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                    pluginProperty21.getClass();
                                                    C289910BHu.LJ(pluginProperty21, boolValueOf21);
                                                }
                                            } else {
                                                PluginProperty<Boolean> pluginProperty22 = C0C07.LLF;
                                                Boolean boolValueOf22 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                                pluginProperty22.getClass();
                                                C289910BHu.LJ(pluginProperty22, boolValueOf22);
                                            }
                                        } else {
                                            SelfDisciplineContext.i.getClass();
                                            C311330C2e.LJIIIZ(iLinkmicSetting);
                                        }
                                    } else {
                                        C0C57.LJLIIL(iLinkmicSetting);
                                    }
                                } else {
                                    C0C57.LJJLIIIJLLLLLLLZ(iLinkmicSetting, "AnchorAPI");
                                }
                            } else {
                                c0c57.LLFZ(iLinkmicSetting.isOpen());
                                PluginProperty<Boolean> pluginProperty23 = LiveInfraPluginProperties.VIDEO_TALK_ROOM_PRE_LINKMIC;
                                Boolean boolValueOf23 = Boolean.valueOf(iLinkmicSetting.isOpen());
                                pluginProperty23.getClass();
                                C289910BHu.LJ(pluginProperty23, boolValueOf23);
                            }
                        } else {
                            VideoTalkIntegrationUtils.INSTANCE.updateAnchorEnableIntegrationLink(c0c57.f, c0c57.mDataCenter, iLinkmicSetting.getValue());
                        }
                    } else {
                        iLinkmicSetting.getValue();
                    }
                } else {
                    PluginProperty<Integer> pluginProperty24 = C0C07.LJLJJL;
                    Integer numValueOf = Integer.valueOf(iLinkmicSetting.getValue());
                    pluginProperty24.getClass();
                    C289910BHu.LJ(pluginProperty24, numValueOf);
                }
            }
            c0c57.LJJJZ("anchor attach", iAudienceSetting.getSettings());
            C0CB7.LJJIJIIJIL(iAudienceSetting.toString(), c0c57.g);
            PluginProperty<Boolean> pluginProperty25 = C0C07.LLJJIJIL;
            Boolean boolValueOf24 = Boolean.valueOf(iAudienceSetting.isAcceptNeedVerified());
            pluginProperty25.getClass();
            C289910BHu.LJ(pluginProperty25, boolValueOf24);
            PluginProperty<Boolean> pluginProperty26 = C0C07.LLJJ;
            Boolean boolValueOf25 = Boolean.valueOf(iAudienceSetting.isVideoTalkOnlyAcceptFollower());
            pluginProperty26.getClass();
            C289910BHu.LJ(pluginProperty26, boolValueOf25);
            PluginProperty<Boolean> pluginProperty27 = C0C07.LLFF;
            Boolean boolValueOf26 = Boolean.valueOf(iAudienceSetting.isIntimateChatAcceptNeedVerified());
            pluginProperty27.getClass();
            C289910BHu.LJ(pluginProperty27, boolValueOf26);
            PluginProperty<Boolean> pluginProperty28 = C0C07.LJLJJLL;
            Boolean boolValueOf27 = Boolean.valueOf(iAudienceSetting.isIntimateChatOnlyJoinThroughInvitation());
            pluginProperty28.getClass();
            C289910BHu.LJ(pluginProperty28, boolValueOf27);
            PluginProperty<Boolean> pluginProperty29 = C0C07.LLJILJIL;
            Boolean boolValueOf28 = Boolean.valueOf(iAudienceSetting.isIntimateOnlyAcceptFollowerApply());
            pluginProperty29.getClass();
            C289910BHu.LJ(pluginProperty29, boolValueOf28);
        }
    }

    public AConsumerS6S0101100_6(InterfaceC314210CDg interfaceC314210CDg, long j, int i) {
        this.$t = i;
        this.l0 = interfaceC314210CDg;
        this.i1 = 0;
        this.j2 = j;
    }

    public AConsumerS6S0101100_6(C0C57 c0c57, long j, int i, int i2) {
        this.$t = i2;
        this.l0 = c0c57;
        this.j2 = j;
        this.i1 = i;
    }
}
