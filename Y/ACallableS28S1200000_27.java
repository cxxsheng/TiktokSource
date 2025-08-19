package Y;

import X.C1295790jiQ;
import X.C1295830jiU;
import X.C1295840jiV;
import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.shortvideo.cut.VEMediaParserFrameProviderImpl;
import java.io.IOException;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;

/* loaded from: classes21.dex */
public class ACallableS28S1200000_27 implements Callable {
    public final int $t;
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

    public static final Object call$0(ACallableS28S1200000_27 aCallableS28S1200000_27) throws IOException {
        ((C1295790jiQ) ((VEMediaParserFrameProviderImpl) aCallableS28S1200000_27.l1).f.getValue()).LIZLLL(aCallableS28S1200000_27.s0, new C1295830jiU(((Bitmap) aCallableS28S1200000_27.l2).getWidth(), ((Bitmap) aCallableS28S1200000_27.l2).getHeight(), (Bitmap) aCallableS28S1200000_27.l2), AFLambdaS385S0000000_27.get$arr$(97));
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS28S1200000_27 aCallableS28S1200000_27) throws IOException {
        ((C1295790jiQ) ((C1295840jiV) aCallableS28S1200000_27.l1).g.getValue()).LIZLLL(aCallableS28S1200000_27.s0, new C1295830jiU(((Bitmap) aCallableS28S1200000_27.l2).getWidth(), ((Bitmap) aCallableS28S1200000_27.l2).getHeight(), (Bitmap) aCallableS28S1200000_27.l2), AFLambdaS385S0000000_27.get$arr$(98));
        return Unit.INSTANCE;
    }

    public ACallableS28S1200000_27(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }
}
