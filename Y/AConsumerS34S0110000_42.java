package Y;

import X.C2244551CmQ;
import com.ss.android.ugc.aweme.setting.ui.SettingChatProtocolActivity;
import io.reactivex.functions.Consumer;

/* loaded from: classes38.dex */
public class AConsumerS34S0110000_42 implements Consumer {
    public final int $t;
    public Object l0;
    public boolean z1;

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
        }
    }

    public static final void accept$0(AConsumerS34S0110000_42 aConsumerS34S0110000_42, Object obj) {
        ((C2244551CmQ) ((SettingChatProtocolActivity) aConsumerS34S0110000_42.l0).k.getValue()).sendRequest("im_push", Integer.valueOf(aConsumerS34S0110000_42.z1 ? 1 : 0));
    }

    public static final void accept$1(AConsumerS34S0110000_42 aConsumerS34S0110000_42, Object obj) {
        ((C2244551CmQ) ((SettingChatProtocolActivity) aConsumerS34S0110000_42.l0).k.getValue()).sendRequest("im_voip_push", Integer.valueOf(aConsumerS34S0110000_42.z1 ? 1 : 0));
    }

    public static final void accept$2(AConsumerS34S0110000_42 aConsumerS34S0110000_42, Object obj) {
        ((C2244551CmQ) ((SettingChatProtocolActivity) aConsumerS34S0110000_42.l0).k.getValue()).sendRequest("friend_online_push", Integer.valueOf(aConsumerS34S0110000_42.z1 ? 1 : 0));
    }

    public AConsumerS34S0110000_42(SettingChatProtocolActivity settingChatProtocolActivity, boolean z, int i) {
        this.$t = i;
        this.l0 = settingChatProtocolActivity;
        this.z1 = z;
    }
}
