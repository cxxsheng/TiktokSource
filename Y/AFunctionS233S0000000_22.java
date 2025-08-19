package Y;

import X.C1430760nE7;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import io.reactivex.functions.Function;

/* loaded from: classes16.dex */
public class AFunctionS233S0000000_22 implements Function {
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

    public AFunctionS233S0000000_22(int i) {
        this.$t = i;
    }

    public static final Object apply$1(AFunctionS233S0000000_22 aFunctionS233S0000000_22, Object obj) {
        return Long.valueOf(((Long) obj).longValue() * 3);
    }

    public static final Object apply$0(AFunctionS233S0000000_22 aFunctionS233S0000000_22, Object obj) {
        FollowInfo followInfo = (FollowInfo) ((IBaseUser) ((C1430760nE7) obj).data).getFollowInfo();
        if (followInfo != null) {
            return Long.valueOf(followInfo.getPushStatus());
        }
        return 0L;
    }
}
