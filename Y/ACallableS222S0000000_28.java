package Y;

import X.C12O2;
import android.content.Context;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.challenge.api.LiveApi;
import com.ss.android.ugc.aweme.challenge.model.LiveUserJoinedCircleListResponse;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class ACallableS222S0000000_28 implements Callable {
    public final int $t;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public ACallableS222S0000000_28(int i) {
        this.$t = i;
    }

    public static final Object call$0(ACallableS222S0000000_28 aCallableS222S0000000_28) {
        LiveUserJoinedCircleListResponse liveUserJoinedCircleListResponseLIZ = LiveApi.LIZ();
        Intrinsics.checkNotNullExpressionValue(liveUserJoinedCircleListResponseLIZ, "getUserJoinedCircleList(...)");
        return liveUserJoinedCircleListResponseLIZ;
    }

    public static final Object call$1(ACallableS222S0000000_28 aCallableS222S0000000_28) {
        Keva keva = C12O2.LIZ;
        C12O2.LIZ(C12O2.LIZJ, true);
        C12O2.LIZ(C12O2.LIZJ, false);
        return Unit.INSTANCE;
    }

    public ACallableS222S0000000_28(Context context, int i) {
        this.$t = i;
    }
}
