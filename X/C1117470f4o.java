package X;

import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;

/* renamed from: X.0f4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117470f4o {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(C1117590f50 c1117590f50) {
        List<C1117500f4r> listLJII;
        if (c1117590f50 == null || (listLJII = c1117590f50.LJII()) == null || listLJII.size() != 1) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(C1117590f50 c1117590f50) {
        List<C1117500f4r> listLJII;
        if (c1117590f50 == null || (listLJII = c1117590f50.LJII()) == null || listLJII.size() != 2) {
            return false;
        }
        return true;
    }

    public static Pair LIZ(int i, int i2) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            if (i2 != 1) {
                return new Pair(String.valueOf(i), "金币");
            }
            return new Pair(String.valueOf(i / 100), "元");
        }
        callScope.getCallResult();
        throw new KotlinNothingValueException();
    }
}
