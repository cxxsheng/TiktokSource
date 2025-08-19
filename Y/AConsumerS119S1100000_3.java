package Y;

import com.bytedance.android.live.core.utils.AnchorMainPostOptUtils;
import com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment;
import io.reactivex.functions.Consumer;

/* loaded from: classes34.dex */
public class AConsumerS119S1100000_3 implements Consumer {
    public final int $t;
    public Object l1;
    public String s0;

    public static final void accept$2(AConsumerS119S1100000_3 aConsumerS119S1100000_3, Object obj) {
        ((AbsInteractionFragment) aConsumerS119S1100000_3.l1).lambda$handleStreamControlMessage$69(aConsumerS119S1100000_3.s0, (Long) obj);
    }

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

    public static final void accept$0(AConsumerS119S1100000_3 aConsumerS119S1100000_3, Object obj) {
        AnchorMainPostOptUtils.post((Runnable) aConsumerS119S1100000_3.l1, aConsumerS119S1100000_3.s0, false);
    }

    public static final void accept$1(AConsumerS119S1100000_3 aConsumerS119S1100000_3, Object obj) {
        AnchorMainPostOptUtils.post((Runnable) aConsumerS119S1100000_3.l1, aConsumerS119S1100000_3.s0, false);
    }

    public AConsumerS119S1100000_3(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
