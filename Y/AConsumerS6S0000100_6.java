package Y;

import X.C0C07;
import X.C0C5A;
import X.C0CB7;
import X.C12M5;
import X.C289910BHu;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import io.reactivex.functions.Consumer;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class AConsumerS6S0000100_6 implements Consumer {
    public final int $t;
    public long j0;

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
            case 3:
                accept$3(this, obj);
                break;
        }
    }

    public AConsumerS6S0000100_6(long j, int i) {
        this.$t = i;
        this.j0 = j;
    }

    public static final void accept$0(AConsumerS6S0000100_6 aConsumerS6S0000100_6, Object obj) {
        long j = aConsumerS6S0000100_6.j0;
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIL(j, th);
        ALogger.e("InteractAudienceContainerFragment LinkmicAudienceListError", th);
    }

    public static final void accept$2(AConsumerS6S0000100_6 aConsumerS6S0000100_6, Object obj) throws JSONException {
        InteractLinkFullLinkMonitor.LJIL(System.currentTimeMillis() - aConsumerS6S0000100_6.j0, "exit_room_when_in_waiting_list", ((ExtraResponse) obj).logId);
    }

    public static final void accept$3(AConsumerS6S0000100_6 aConsumerS6S0000100_6, Object obj) throws JSONException {
        InteractLinkFullLinkMonitor.LJIL(System.currentTimeMillis() - aConsumerS6S0000100_6.j0, "live_end", ((ExtraResponse) obj).logId);
    }

    public static final void accept$1(AConsumerS6S0000100_6 aConsumerS6S0000100_6, Object obj) {
        long j = aConsumerS6S0000100_6.j0;
        C12M5 c12m5 = (C12M5) obj;
        C0C5A.LIZ(c12m5, "attachView 2");
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        String str = c12m5.logId;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJLIJ(j, str);
        DATA data = c12m5.LIZJ;
        if (data != 0) {
            IAudienceSetting iAudienceSetting = (IAudienceSetting) data;
            C0CB7.LJJIJIIJIL(iAudienceSetting.toString(), true);
            PluginProperty<Boolean> pluginProperty = C0C07.LLFFF;
            Boolean boolValueOf = Boolean.valueOf(iAudienceSetting.isAudioChatAcceptNeedVerified());
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, boolValueOf);
            PluginProperty<Boolean> pluginProperty2 = C0C07.LLFII;
            Boolean boolValueOf2 = Boolean.valueOf(iAudienceSetting.isAudioChatOnlyAcceptFollowerApply());
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, boolValueOf2);
            if (iAudienceSetting.getSettings() != null) {
                ServiceManager.getService(IInteractService.class);
                IInteractService.linkMicSettings.postValue(KotlinTypeUtilsKt.LIZ(iAudienceSetting.getSettings()));
                ((IKtvService) ServiceManager.getService(IKtvService.class)).handleSettingUpdate(KotlinTypeUtilsKt.LIZ(iAudienceSetting.getSettings()));
            }
            for (ILinkmicSetting iLinkmicSetting : iAudienceSetting.getSettings()) {
                if (iLinkmicSetting.getKey() == 23) {
                    PluginProperty<Boolean> pluginProperty3 = C0C07.LJIJJ;
                    Boolean boolValueOf3 = Boolean.valueOf(iLinkmicSetting.isOpen());
                    pluginProperty3.getClass();
                    C289910BHu.LJ(pluginProperty3, boolValueOf3);
                }
            }
        }
    }
}
