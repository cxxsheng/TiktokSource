package Y;

import X.C1903130zW0;
import X.C1914690zoe;
import X.C1916570zrg;
import X.C1916750zry;
import X.C1917460zt7;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.retrofit2.SsResponse;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class AFunctionS469S0100000_37 implements Function {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object apply$0(AFunctionS469S0100000_37 aFunctionS469S0100000_37, Object obj) {
        return ((Function1) aFunctionS469S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$1(AFunctionS469S0100000_37 aFunctionS469S0100000_37, Object obj) {
        return ((Function1) aFunctionS469S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$10(AFunctionS469S0100000_37 aFunctionS469S0100000_37, Object obj) {
        return ((Function1) aFunctionS469S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$11(AFunctionS469S0100000_37 aFunctionS469S0100000_37, Object obj) {
        return ((Function1) aFunctionS469S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$12(AFunctionS469S0100000_37 aFunctionS469S0100000_37, Object obj) {
        return ((Function1) aFunctionS469S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$13(AFunctionS469S0100000_37 aFunctionS469S0100000_37, Object obj) {
        return ((Function1) aFunctionS469S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$14(AFunctionS469S0100000_37 aFunctionS469S0100000_37, Object obj) {
        return ((Function1) aFunctionS469S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$15(AFunctionS469S0100000_37 aFunctionS469S0100000_37, Object obj) {
        return ((Function1) aFunctionS469S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$16(AFunctionS469S0100000_37 aFunctionS469S0100000_37, Object obj) {
        return ((Function1) aFunctionS469S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$2(AFunctionS469S0100000_37 aFunctionS469S0100000_37, Object obj) {
        return ((Function1) aFunctionS469S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$3(AFunctionS469S0100000_37 aFunctionS469S0100000_37, Object obj) {
        return ((Function1) aFunctionS469S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$6(AFunctionS469S0100000_37 aFunctionS469S0100000_37, Object obj) {
        return ((Function1) aFunctionS469S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$7(AFunctionS469S0100000_37 aFunctionS469S0100000_37, Object obj) {
        return ((Function1) aFunctionS469S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$8(AFunctionS469S0100000_37 aFunctionS469S0100000_37, Object obj) {
        return ((Function1) aFunctionS469S0100000_37.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$9(AFunctionS469S0100000_37 aFunctionS469S0100000_37, Object obj) {
        return ((Function1) aFunctionS469S0100000_37.l0).invoke(obj);
    }

    @Override // io.reactivex.functions.Function
    public final /* synthetic */ Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            case 2:
                return apply$2(this, obj);
            case 3:
                return apply$3(this, obj);
            case 4:
                return apply$4(this, obj);
            case 5:
                return apply$5(this, obj);
            case 6:
                return apply$6(this, obj);
            case 7:
                return apply$7(this, obj);
            case 8:
                return apply$8(this, obj);
            case 9:
                return apply$9(this, obj);
            case 10:
                return apply$10(this, obj);
            case 11:
                return apply$11(this, obj);
            case 12:
                return apply$12(this, obj);
            case 13:
                return apply$13(this, obj);
            case 14:
                return apply$14(this, obj);
            case 15:
                return apply$15(this, obj);
            case 16:
                return apply$16(this, obj);
            default:
                return null;
        }
    }

    public AFunctionS469S0100000_37(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public AFunctionS469S0100000_37(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object apply$4(AFunctionS469S0100000_37 aFunctionS469S0100000_37, Object obj) {
        Integer numValueOf;
        String strLIZIZ;
        boolean z;
        DitoPage ditoPageLIZLLL;
        SsResponse originResponse = (SsResponse) obj;
        Intrinsics.checkNotNullParameter(originResponse, "originResponse");
        C1903130zW0 c1903130zW0 = (C1903130zW0) originResponse.body();
        String strLIZJ = null;
        if (c1903130zW0 != null) {
            numValueOf = Integer.valueOf(c1903130zW0.LIZ());
        } else {
            numValueOf = null;
        }
        String strValueOf = String.valueOf(numValueOf);
        if (c1903130zW0 != null) {
            strLIZIZ = c1903130zW0.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (((C1916750zry) aFunctionS469S0100000_37.l0) != null) {
            z = true;
        } else {
            z = false;
        }
        if (c1903130zW0 != null) {
            ditoPageLIZLLL = c1903130zW0.LIZLLL();
        } else {
            ditoPageLIZLLL = null;
        }
        C1914690zoe c1914690zoeLIZ = C1917460zt7.LIZ(originResponse, ditoPageLIZLLL);
        if (c1903130zW0 != null) {
            strLIZJ = c1903130zW0.LIZJ();
        }
        return new C1916570zrg(strValueOf, strLIZIZ, z, strLIZJ, c1914690zoeLIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object apply$5(Y.AFunctionS469S0100000_37 r34, java.lang.Object r35) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AFunctionS469S0100000_37.apply$5(Y.AFunctionS469S0100000_37, java.lang.Object):java.lang.Object");
    }
}
