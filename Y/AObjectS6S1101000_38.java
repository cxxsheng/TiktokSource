package Y;

import X.C19304610Xp;
import X.C821320W3r;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import kotlin.jvm.functions.Function1;

/* loaded from: classes33.dex */
public class AObjectS6S1101000_38 implements Function1 {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

    public static final Object invoke$0(AObjectS6S1101000_38 aObjectS6S1101000_38, Object obj) {
        return ((UserPresenter) aObjectS6S1101000_38.l1).lambda$handleException$3(aObjectS6S1101000_38.i2, aObjectS6S1101000_38.s0, (C821320W3r) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS6S1101000_38 aObjectS6S1101000_38, Object obj) {
        C19304610Xp c19304610Xp = (C19304610Xp) aObjectS6S1101000_38.l1;
        int i = aObjectS6S1101000_38.i2;
        String str = aObjectS6S1101000_38.s0;
        C821320W3r c821320W3r = (C821320W3r) obj;
        c821320W3r.LIZLLL = c19304610Xp.d;
        c821320W3r.LJ = i;
        c821320W3r.LJFF = str;
        return null;
    }

    public AObjectS6S1101000_38(Object obj, int i, String str, int i2) {
        this.$t = i2;
        this.l1 = obj;
        this.i2 = i;
        this.s0 = str;
    }
}
