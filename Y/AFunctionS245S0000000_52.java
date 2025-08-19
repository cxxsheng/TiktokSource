package Y;

import X.C1430760nE7;
import X.C941030aUE;
import com.bytedance.android.livesdk.schema.RoomActionHandler;
import io.reactivex.functions.Function;

/* loaded from: classes49.dex */
public class AFunctionS245S0000000_52 implements Function {
    public final int $t;

    public static final Object apply$0(AFunctionS245S0000000_52 aFunctionS245S0000000_52, Object obj) {
        return RoomActionHandler.lambda$enterRoomAsyncForUser$21((C1430760nE7) obj);
    }

    public static final Object apply$1(AFunctionS245S0000000_52 aFunctionS245S0000000_52, Object obj) {
        return RoomActionHandler.lambda$enterRoomAsyncForUserNewInner$18((C941030aUE) obj);
    }

    public static final Object apply$2(AFunctionS245S0000000_52 aFunctionS245S0000000_52, Object obj) {
        return RoomActionHandler.lambda$enterRoomAsyncForUserNew$13((C941030aUE) obj);
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            case 2:
                return apply$2(this, obj);
            default:
                return null;
        }
    }

    public AFunctionS245S0000000_52(int i) {
        this.$t = i;
    }
}
