package Y;

import X.AbstractC2482609hN;
import X.C0AHP;
import X.C2483009hR;
import com.bytedance.android.livesdk.message.model.ILuckyBoxEndMessage;
import com.bytedance.android.livesdk.message.model.ILuckyBoxMessage;
import com.bytedance.android.livesdk.message.model.ILuckyBoxRewardMessage;
import com.bytedance.android.livesdk.message.model.ILuckyBoxTempStatusMessage;
import com.bytedance.android.livesdkapi.message.lazy.LazyText;
import com.bytedance.live.kmp.message.MessageDescriptorImpl;
import kotlin.jvm.functions.Function0;

/* loaded from: classes51.dex */
public class AObjectS488S0100000_5 implements Function0 {
    public final int $t;
    public Object l0;

    public static final Object invoke$0(AObjectS488S0100000_5 aObjectS488S0100000_5) {
        return LazyText._text_delegate$lambda$2((LazyText) aObjectS488S0100000_5.l0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS488S0100000_5 aObjectS488S0100000_5) {
        AbstractC2482609hN abstractC2482609hN = (AbstractC2482609hN) aObjectS488S0100000_5.l0;
        MessageDescriptorImpl messageDescriptorImpl = new MessageDescriptorImpl("WebcastLuckyBoxMessage", new C0AHP(ILuckyBoxMessage.class));
        abstractC2482609hN.LIZ.put("WebcastLuckyBoxMessage", messageDescriptorImpl);
        C2483009hR.LIZ.put("WebcastLuckyBoxMessage", messageDescriptorImpl);
        return messageDescriptorImpl;
    }

    public static final Object invoke$2(AObjectS488S0100000_5 aObjectS488S0100000_5) {
        AbstractC2482609hN abstractC2482609hN = (AbstractC2482609hN) aObjectS488S0100000_5.l0;
        MessageDescriptorImpl messageDescriptorImpl = new MessageDescriptorImpl("WebcastLuckyBoxEndMessage", new C0AHP(ILuckyBoxEndMessage.class));
        abstractC2482609hN.LIZ.put("WebcastLuckyBoxEndMessage", messageDescriptorImpl);
        C2483009hR.LIZ.put("WebcastLuckyBoxEndMessage", messageDescriptorImpl);
        return messageDescriptorImpl;
    }

    public static final Object invoke$3(AObjectS488S0100000_5 aObjectS488S0100000_5) {
        AbstractC2482609hN abstractC2482609hN = (AbstractC2482609hN) aObjectS488S0100000_5.l0;
        MessageDescriptorImpl messageDescriptorImpl = new MessageDescriptorImpl("WebcastLuckyBoxTempStatusMessage", new C0AHP(ILuckyBoxTempStatusMessage.class));
        abstractC2482609hN.LIZ.put("WebcastLuckyBoxTempStatusMessage", messageDescriptorImpl);
        C2483009hR.LIZ.put("WebcastLuckyBoxTempStatusMessage", messageDescriptorImpl);
        return messageDescriptorImpl;
    }

    public static final Object invoke$4(AObjectS488S0100000_5 aObjectS488S0100000_5) {
        AbstractC2482609hN abstractC2482609hN = (AbstractC2482609hN) aObjectS488S0100000_5.l0;
        MessageDescriptorImpl messageDescriptorImpl = new MessageDescriptorImpl("WebcastLuckyBoxRewardMessage", new C0AHP(ILuckyBoxRewardMessage.class));
        abstractC2482609hN.LIZ.put("WebcastLuckyBoxRewardMessage", messageDescriptorImpl);
        C2483009hR.LIZ.put("WebcastLuckyBoxRewardMessage", messageDescriptorImpl);
        return messageDescriptorImpl;
    }

    public AObjectS488S0100000_5(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
