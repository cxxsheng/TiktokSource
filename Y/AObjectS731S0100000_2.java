package Y;

import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes23.dex */
public class AObjectS731S0100000_2 implements Function2 {
    public final int $t;
    public Object l0;

    public static final Object invoke$0(AObjectS731S0100000_2 aObjectS731S0100000_2, Object obj, Object obj2) {
        return ((LivePlayFragment) aObjectS731S0100000_2.l0).lambda$prepareForCall$42((Function0) obj, (Function0) obj2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS731S0100000_2(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$1(AObjectS731S0100000_2 aObjectS731S0100000_2, Object obj, Object obj2) {
        ((HashMap) aObjectS731S0100000_2.l0).put(obj, obj2);
        return null;
    }
}
