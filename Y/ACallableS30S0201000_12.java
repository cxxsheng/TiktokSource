package Y;

import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.GroupSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SingleSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.ImInnerPushManager;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes5.dex */
public class ACallableS30S0201000_12 implements Callable {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static final Object call$0(ACallableS30S0201000_12 aCallableS30S0201000_12) {
        GroupSessionInteract groupSessionInteract = (GroupSessionInteract) aCallableS30S0201000_12.l0;
        GroupSessionInteract.LJJIIZI(groupSessionInteract, aCallableS30S0201000_12.i2, groupSessionInteract.LJIJI(), (Map) aCallableS30S0201000_12.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS30S0201000_12 aCallableS30S0201000_12) {
        SingleSessionInteract singleSessionInteract = (SingleSessionInteract) aCallableS30S0201000_12.l0;
        SingleSessionInteract.LJJIJIIJI(singleSessionInteract, aCallableS30S0201000_12.i2, singleSessionInteract.LJIJI(), (Map) aCallableS30S0201000_12.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS30S0201000_12 aCallableS30S0201000_12) {
        ImInnerPushManager.INSTANCE.onGetNewMsg((List) aCallableS30S0201000_12.l0, aCallableS30S0201000_12.i2, (ReceiveMsgExtra) aCallableS30S0201000_12.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS30S0201000_12(Object obj, GroupSessionInteract groupSessionInteract, int i, Map<String, String> map) {
        this.$t = map;
        this.l0 = obj;
        this.i2 = groupSessionInteract;
        this.l1 = i;
    }
}
