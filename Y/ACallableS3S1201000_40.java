package Y;

import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomMaskPresenter;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;

/* loaded from: classes36.dex */
public class ACallableS3S1201000_40 implements Callable {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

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

    public static final Object call$1(ACallableS3S1201000_40 aCallableS3S1201000_40) {
        FeedBottomMaskPresenter feedBottomMaskPresenter = (FeedBottomMaskPresenter) aCallableS3S1201000_40.l1;
        ConcurrentHashMap<String, String> concurrentHashMap = feedBottomMaskPresenter.G;
        if (feedBottomMaskPresenter.f10021J && (!concurrentHashMap.isEmpty())) {
            ((FeedBottomMaskPresenter) aCallableS3S1201000_40.l1).LJJLIIIJJIZ(aCallableS3S1201000_40.i3, (Integer) aCallableS3S1201000_40.l2, "unbind", aCallableS3S1201000_40.s0, concurrentHashMap);
        }
        ((FeedBottomMaskPresenter) aCallableS3S1201000_40.l1).G.clear();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$0(Y.ACallableS3S1201000_40 r18) {
        /*
            Method dump skipped, instructions count: 1309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS3S1201000_40.call$0(Y.ACallableS3S1201000_40):java.lang.Object");
    }

    public ACallableS3S1201000_40(int i, Object obj, Object obj2, String str, int i2) {
        this.$t = i2;
        this.i3 = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
