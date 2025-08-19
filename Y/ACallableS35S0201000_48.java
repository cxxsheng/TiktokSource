package Y;

import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.shoottogether.STFinishNoticeHelper;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes44.dex */
public class ACallableS35S0201000_48 implements Callable {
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
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS35S0201000_48 aCallableS35S0201000_48) {
        STFinishNoticeHelper sTFinishNoticeHelper = STFinishNoticeHelper.a;
        List list = (List) aCallableS35S0201000_48.l0;
        int i = aCallableS35S0201000_48.i2;
        ReceiveMsgExtra receiveMsgExtra = (ReceiveMsgExtra) aCallableS35S0201000_48.l1;
        sTFinishNoticeHelper.getClass();
        STFinishNoticeHelper.LJIIJ(list, i, receiveMsgExtra);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS35S0201000_48 aCallableS35S0201000_48) {
        STFinishNoticeHelper sTFinishNoticeHelper = STFinishNoticeHelper.a;
        List list = (List) aCallableS35S0201000_48.l0;
        int i = aCallableS35S0201000_48.i2;
        ReceiveMsgExtra receiveMsgExtra = (ReceiveMsgExtra) aCallableS35S0201000_48.l1;
        sTFinishNoticeHelper.getClass();
        STFinishNoticeHelper.LJIIJJI(list, i, receiveMsgExtra);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS35S0201000_48(List list, List<Message> list2, int i, ReceiveMsgExtra receiveMsgExtra) {
        this.$t = receiveMsgExtra;
        this.l0 = list;
        this.i2 = list2;
        this.l1 = i;
    }
}
