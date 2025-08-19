package Y;

import X.C1430760nE7;
import X.C1450080njH;
import X.C1450730nkK;
import X.C1905807Rt;
import X.C2397161Ilz;
import X.C2397981InJ;
import X.C289910BHu;
import com.bytedance.android.livesdk.chatroom.model.AnchorAudioChatResp;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

/* loaded from: classes50.dex */
public class AConsumerS140S0100000_53 implements Consumer {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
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
        }
    }

    public AConsumerS140S0100000_53(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void accept$0(AConsumerS140S0100000_53 aConsumerS140S0100000_53, Object obj) {
        ((C2397161Ilz) aConsumerS140S0100000_53.l0).a.onSubscribe((Disposable) obj);
    }

    public static final void accept$2(AConsumerS140S0100000_53 aConsumerS140S0100000_53, Object obj) {
        ((C2397161Ilz) aConsumerS140S0100000_53.l0).a.onError((Throwable) obj);
    }

    public static final void accept$3(AConsumerS140S0100000_53 aConsumerS140S0100000_53, Object obj) {
        ((C2397161Ilz) aConsumerS140S0100000_53.l0).a.onSubscribe((Disposable) obj);
    }

    public static final void accept$4(AConsumerS140S0100000_53 aConsumerS140S0100000_53, Object obj) {
        ((C2397161Ilz) aConsumerS140S0100000_53.l0).a.onError((Throwable) obj);
    }

    public static final void accept$5(AConsumerS140S0100000_53 aConsumerS140S0100000_53, Object obj) {
        ((C2397161Ilz) aConsumerS140S0100000_53.l0).a.onSubscribe((Disposable) obj);
    }

    public static final void accept$6(AConsumerS140S0100000_53 aConsumerS140S0100000_53, Object obj) {
        ((C2397161Ilz) aConsumerS140S0100000_53.l0).a.onNext(obj);
    }

    public static final void accept$7(AConsumerS140S0100000_53 aConsumerS140S0100000_53, Object obj) {
        ((C2397161Ilz) aConsumerS140S0100000_53.l0).a.onError((Throwable) obj);
    }

    public static final void accept$8(AConsumerS140S0100000_53 aConsumerS140S0100000_53, Object obj) {
        ((C2397161Ilz) aConsumerS140S0100000_53.l0).a.onError((Throwable) obj);
    }

    public static final void accept$9(AConsumerS140S0100000_53 aConsumerS140S0100000_53, Object obj) {
        ((C2397161Ilz) aConsumerS140S0100000_53.l0).a.onSubscribe((Disposable) obj);
    }

    public static final void accept$1(AConsumerS140S0100000_53 aConsumerS140S0100000_53, Object obj) {
        ((C2397161Ilz) aConsumerS140S0100000_53.l0).a.onNext(obj);
        ((C2397161Ilz) aConsumerS140S0100000_53.l0).a.onComplete();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$10(AConsumerS140S0100000_53 aConsumerS140S0100000_53, Object obj) {
        boolean z;
        C1450730nkK c1450730nkK = (C1450730nkK) aConsumerS140S0100000_53.l0;
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        int i = C1450730nkK.x1;
        c1450730nkK.getClass();
        PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_SETTING_COMMENT_ROOM_CHANNEL_SWITCH;
        Integer numValueOf = Integer.valueOf(((C2397981InJ) c1430760nE7.data).LJFF());
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, numValueOf);
        PluginProperty<Integer> pluginProperty2 = LivePluginProperties.LIVE_SETTING_COMMENT_V2_CHAT_SWITCH;
        Integer numValueOf2 = Integer.valueOf(((C2397981InJ) c1430760nE7.data).LJ());
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, numValueOf2);
        PluginProperty<Boolean> pluginProperty3 = LivePluginProperties.LIVE_SETTING_COMMENT_V2_AUDIO_CHAT_OPEN;
        Boolean boolValueOf = Boolean.valueOf(((C2397981InJ) c1430760nE7.data).LIZJ());
        pluginProperty3.getClass();
        C289910BHu.LJ(pluginProperty3, boolValueOf);
        PluginProperty<Boolean> pluginProperty4 = LivePluginProperties.LIVE_SETTING_COMMENT_V2_AUDIO_AUTO_PLAY;
        boolean z2 = true;
        if (!c1450730nkK.N.isThirdParty && ((C2397981InJ) c1430760nE7.data).LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf2 = Boolean.valueOf(z);
        pluginProperty4.getClass();
        C289910BHu.LJ(pluginProperty4, boolValueOf2);
        PluginProperty<Boolean> pluginProperty5 = LivePluginProperties.LIVE_SETTING_COMMENT_V2_VIDEO_SHARE_OPEN;
        Boolean boolValueOf3 = Boolean.valueOf(((C2397981InJ) c1430760nE7.data).LJII());
        pluginProperty5.getClass();
        C289910BHu.LJ(pluginProperty5, boolValueOf3);
        c1450730nkK.f3348O.lambda$put$1("data_room_audio_comment_anchor_show", Boolean.valueOf(((C2397981InJ) c1430760nE7.data).LIZLLL()));
        c1450730nkK.f3348O.lambda$put$1("data_room_audio_comment_enable", Boolean.valueOf(((C2397981InJ) c1430760nE7.data).LIZJ()));
        DataCenter dataCenter = c1450730nkK.f3348O;
        if (c1450730nkK.N.isThirdParty || !((C2397981InJ) c1430760nE7.data).LIZIZ()) {
            z2 = false;
        }
        dataCenter.lambda$put$1("data_room_audio_comment_auto_play", Boolean.valueOf(z2));
        c1450730nkK.f3348O.lambda$put$1("data_room_video_comment_share_enable", Boolean.valueOf(((C2397981InJ) c1430760nE7.data).LJII()));
        AnchorAudioChatResp anchorAudioChatRespLIZ = ((C2397981InJ) c1430760nE7.data).LIZ();
        if (anchorAudioChatRespLIZ != null) {
            C1905807Rt.LJ(anchorAudioChatRespLIZ.a);
            C1905807Rt.LJFF(anchorAudioChatRespLIZ.b);
        } else {
            C1905807Rt.LJ(0);
            C1905807Rt.LJFF(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$11(AConsumerS140S0100000_53 aConsumerS140S0100000_53, Object obj) {
        boolean z;
        C1450080njH c1450080njH = (C1450080njH) aConsumerS140S0100000_53.l0;
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        c1450080njH.getClass();
        PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_SETTING_COMMENT_ROOM_CHANNEL_SWITCH;
        Integer numValueOf = Integer.valueOf(((C2397981InJ) c1430760nE7.data).LJFF());
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, numValueOf);
        PluginProperty<Integer> pluginProperty2 = LivePluginProperties.LIVE_SETTING_COMMENT_V2_CHAT_SWITCH;
        Integer numValueOf2 = Integer.valueOf(((C2397981InJ) c1430760nE7.data).LJ());
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, numValueOf2);
        PluginProperty<Boolean> pluginProperty3 = LivePluginProperties.LIVE_SETTING_COMMENT_V2_AUDIO_CHAT_OPEN;
        Boolean boolValueOf = Boolean.valueOf(((C2397981InJ) c1430760nE7.data).LIZJ());
        pluginProperty3.getClass();
        C289910BHu.LJ(pluginProperty3, boolValueOf);
        PluginProperty<Boolean> pluginProperty4 = LivePluginProperties.LIVE_SETTING_COMMENT_V2_AUDIO_AUTO_PLAY;
        boolean z2 = true;
        if (!c1450080njH.e.isThirdParty && ((C2397981InJ) c1430760nE7.data).LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf2 = Boolean.valueOf(z);
        pluginProperty4.getClass();
        C289910BHu.LJ(pluginProperty4, boolValueOf2);
        PluginProperty<Boolean> pluginProperty5 = LivePluginProperties.LIVE_SETTING_COMMENT_V2_VIDEO_SHARE_OPEN;
        Boolean boolValueOf3 = Boolean.valueOf(((C2397981InJ) c1430760nE7.data).LJII());
        pluginProperty5.getClass();
        C289910BHu.LJ(pluginProperty5, boolValueOf3);
        c1450080njH.dataCenter.lambda$put$1("data_room_audio_comment_anchor_show", Boolean.valueOf(((C2397981InJ) c1430760nE7.data).LIZLLL()));
        c1450080njH.dataCenter.lambda$put$1("data_room_audio_comment_enable", Boolean.valueOf(((C2397981InJ) c1430760nE7.data).LIZJ()));
        DataCenter dataCenter = c1450080njH.dataCenter;
        if (c1450080njH.e.isThirdParty || !((C2397981InJ) c1430760nE7.data).LIZIZ()) {
            z2 = false;
        }
        dataCenter.lambda$put$1("data_room_audio_comment_auto_play", Boolean.valueOf(z2));
        c1450080njH.dataCenter.lambda$put$1("data_room_video_comment_share_enable", Boolean.valueOf(((C2397981InJ) c1430760nE7.data).LJII()));
        AnchorAudioChatResp anchorAudioChatRespLIZ = ((C2397981InJ) c1430760nE7.data).LIZ();
        if (anchorAudioChatRespLIZ != null) {
            C1905807Rt.LJ(anchorAudioChatRespLIZ.a);
            C1905807Rt.LJFF(anchorAudioChatRespLIZ.b);
        } else {
            C1905807Rt.LJ(0);
            C1905807Rt.LJFF(null);
        }
    }
}
