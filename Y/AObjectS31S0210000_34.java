package Y;

import X.AbstractC1754990vf4;
import android.content.Context;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession;
import kotlin.jvm.functions.Function0;

/* loaded from: classes29.dex */
public class AObjectS31S0210000_34 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS31S0210000_34 aObjectS31S0210000_34) {
        AbstractC1754990vf4 abstractC1754990vf4 = (AbstractC1754990vf4) aObjectS31S0210000_34.l0;
        boolean z = aObjectS31S0210000_34.z2;
        ChatSession.LJLILLLLZI(abstractC1754990vf4, Boolean.valueOf(z), (Context) aObjectS31S0210000_34.l1, "long_press");
        return null;
    }

    public static final Object invoke$1(AObjectS31S0210000_34 aObjectS31S0210000_34) {
        ChatSession.LJLL((Context) aObjectS31S0210000_34.l0, (AbstractC1754990vf4) aObjectS31S0210000_34.l1, aObjectS31S0210000_34.z2, "long_press");
        return null;
    }

    public AObjectS31S0210000_34(Context context, ConversationModelImpl conversationModelImpl, boolean z, int i) {
        this.$t = i;
        if (i != 0) {
            this.l0 = context;
            this.l1 = conversationModelImpl;
            this.z2 = z;
        } else {
            this.l0 = conversationModelImpl;
            this.z2 = z;
            this.l1 = context;
        }
    }
}
