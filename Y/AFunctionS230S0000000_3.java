package Y;

import X.C1430760nE7;
import X.C941030aUE;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.interact.AbsAudienceInteractionFragment;
import com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Function;

/* loaded from: classes34.dex */
public class AFunctionS230S0000000_3 implements Function {
    public final int $t;

    public static final Object apply$0(AFunctionS230S0000000_3 aFunctionS230S0000000_3, Object obj) {
        return AbsAudienceInteractionFragment.lambda$checkAnchorMemorial$3((C941030aUE) obj);
    }

    public static final Object apply$1(AFunctionS230S0000000_3 aFunctionS230S0000000_3, Object obj) {
        return AbsInteractionFragment.lambda$queryUserForAttr$78((C1430760nE7) obj);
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
            case 3:
                return apply$3(this, obj);
            case 4:
                return apply$4(this, obj);
            case 5:
                return apply$5(this, obj);
            default:
                return null;
        }
    }

    public AFunctionS230S0000000_3(int i) {
        this.$t = i;
    }

    public static final Object apply$3(AFunctionS230S0000000_3 aFunctionS230S0000000_3, Object obj) {
        return ((C1430760nE7) obj).data;
    }

    public static final Object apply$4(AFunctionS230S0000000_3 aFunctionS230S0000000_3, Object obj) {
        return ((C1430760nE7) obj).data;
    }

    public static final Object apply$5(AFunctionS230S0000000_3 aFunctionS230S0000000_3, Object obj) {
        return ((C1430760nE7) obj).data;
    }

    public static final Object apply$2(AFunctionS230S0000000_3 aFunctionS230S0000000_3, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("response error: ");
        sb.append(message);
        ALogger.e("MoreMixSharePanel", StringBuilderCache.release(sb));
        return new C941030aUE();
    }
}
