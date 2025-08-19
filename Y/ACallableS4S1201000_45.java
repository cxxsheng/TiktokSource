package Y;

import X.C2176931A1o;
import X.C2176971A1s;
import android.content.Context;
import androidx.core.provider.FontRequest;
import java.util.concurrent.Callable;

/* loaded from: classes41.dex */
public class ACallableS4S1201000_45 implements Callable {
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

    public static final Object call$0(ACallableS4S1201000_45 aCallableS4S1201000_45) {
        return C2176931A1o.LIZ(aCallableS4S1201000_45.s0, (Context) aCallableS4S1201000_45.l1, (FontRequest) aCallableS4S1201000_45.l2, aCallableS4S1201000_45.i3);
    }

    public static final Object call$1(ACallableS4S1201000_45 aCallableS4S1201000_45) {
        try {
            return C2176931A1o.LIZ(aCallableS4S1201000_45.s0, (Context) aCallableS4S1201000_45.l1, (FontRequest) aCallableS4S1201000_45.l2, aCallableS4S1201000_45.i3);
        } catch (Throwable unused) {
            return new C2176971A1s(-3);
        }
    }

    public ACallableS4S1201000_45(String str, Context context, FontRequest fontRequest, int i, int i2) {
        this.$t = i2;
        this.s0 = str;
        this.l1 = context;
        this.l2 = fontRequest;
        this.i3 = i;
    }
}
