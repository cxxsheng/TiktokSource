package Y;

import X.C1346790l2g;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.miniapp_api.api.MicroAppApi;
import com.ss.android.ugc.aweme.miniapp_api.api.MiniGameAppApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public class ACallableS0S2001100_9 implements Callable {
    public final int $t;
    public int i2;
    public long j3;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS0S2001100_9 aCallableS0S2001100_9) {
        return C1346790l2g.LIZJ.LJIIL(aCallableS0S2001100_9.s0, aCallableS0S2001100_9.s1, aCallableS0S2001100_9.i2, aCallableS0S2001100_9.j3);
    }

    public static final Object call$0(ACallableS0S2001100_9 aCallableS0S2001100_9) {
        return GsonUtil.fromJson(MiniGameAppApi.getVideoList(aCallableS0S2001100_9.s0, aCallableS0S2001100_9.s1, aCallableS0S2001100_9.i2, aCallableS0S2001100_9.j3), FeedItemList.class);
    }

    public static final Object call$2(ACallableS0S2001100_9 aCallableS0S2001100_9) {
        return GsonUtil.fromJson(MicroAppApi.getVideoList(aCallableS0S2001100_9.s0, aCallableS0S2001100_9.s1, aCallableS0S2001100_9.i2, aCallableS0S2001100_9.j3), FeedItemList.class);
    }

    public ACallableS0S2001100_9(String str, long j, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = "";
        this.j3 = j;
        this.i2 = 20;
    }

    public ACallableS0S2001100_9(String str, String str2, long j, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.i2 = 10;
        this.j3 = j;
    }
}
