package Y;

import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import io.reactivex.functions.Function;

/* loaded from: classes46.dex */
public class AFunctionS243S0000000_49 implements Function {
    public final int $t;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            default:
                return null;
        }
    }

    public AFunctionS243S0000000_49(int i) {
        this.$t = i;
    }

    public static final Object apply$0(AFunctionS243S0000000_49 aFunctionS243S0000000_49, Object obj) {
        return Integer.valueOf(((FeedDataKey) obj).hashCode());
    }

    public static final Object apply$1(AFunctionS243S0000000_49 aFunctionS243S0000000_49, Object obj) {
        return Integer.valueOf(((FeedDataKey) obj).hashCode());
    }
}
