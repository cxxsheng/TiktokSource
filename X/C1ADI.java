package X;

import com.bytedance.ies.fluent2.net.RequestType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ADI, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ADI {
    public static final C1ADX LIZ(C10FP c10fp) {
        RequestType requestType;
        Intrinsics.checkNotNullParameter(c10fp, "<this>");
        com.bytedance.ies.fluent.net.RequestType requestTypeLIZ = c10fp.LIZ();
        Intrinsics.checkNotNullParameter(requestTypeLIZ, "<this>");
        int i = C1AD5.LIZ[requestTypeLIZ.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i == 4) {
                    requestType = RequestType.APPEND;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                requestType = RequestType.PREPEND;
            }
        } else {
            requestType = RequestType.REFRESH;
        }
        if (c10fp instanceof C10FM) {
            return new C1ADF(requestType);
        }
        if (c10fp instanceof C10FN) {
            return new C1ADH(requestType);
        }
        if (c10fp instanceof C10FL) {
            return new C1ADG(requestType);
        }
        if (c10fp instanceof C10FO) {
            return new C1ADJ(requestType, ((C10FO) c10fp).LIZIZ);
        }
        throw new NoWhenBranchMatchedException();
    }
}
