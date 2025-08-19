package Y;

import X.C0R84;
import X.C0R8G;
import X.C1339120kqJ;
import X.C1G59;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import io.reactivex.Observable;
import io.reactivex.functions.Function;

/* loaded from: classes9.dex */
public class AFunctionS468S0200000_16 implements Function {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public static final Object apply$0(AFunctionS468S0200000_16 aFunctionS468S0200000_16, Object obj) {
        C0R84 c0r84 = (C0R84) aFunctionS468S0200000_16.l0;
        C0R8G c0r8g = (C0R8G) aFunctionS468S0200000_16.l1;
        c0r84.getClass();
        return ((Observable) obj).flatMap(new AFunctionS468S0200000_16(c0r84, c0r8g, 1));
    }

    public static final Object apply$1(AFunctionS468S0200000_16 aFunctionS468S0200000_16, Object obj) {
        C0R84 c0r84 = (C0R84) aFunctionS468S0200000_16.l0;
        C0R8G c0r8g = (C0R8G) aFunctionS468S0200000_16.l1;
        Throwable th = (Throwable) obj;
        c0r84.getClass();
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "PhotoShoot", "shotScreenForExtractFrame total timeout");
        ShortVideoContext shortVideoContext = c0r84.j;
        if (shortVideoContext != null && shortVideoContext.LJIIJJI() != null && Boolean.TRUE.equals(Boolean.valueOf(c0r84.j.LJIIJJI().isOpen()))) {
            c0r8g.getClass();
            return Observable.just("");
        }
        return Observable.error(th);
    }

    public AFunctionS468S0200000_16(C0R84 c0r84, C0R8G c0r8g, int i) {
        this.$t = i;
        this.l0 = c0r84;
        this.l1 = c0r8g;
    }
}
