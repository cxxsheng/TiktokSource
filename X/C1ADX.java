package X;

import O.O;
import com.bytedance.ies.fluent2.net.RequestType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ADX, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1ADX {
    public abstract RequestType LIZ();

    public String toString() {
        String str;
        String localizedMessage;
        String strStringPlus = "";
        if (this instanceof C1ADF) {
            str = "request: loading";
        } else if (this instanceof C1ADH) {
            str = "request: success";
        } else if (this instanceof C1ADG) {
            str = "request: empty";
        } else if (this instanceof C1ADJ) {
            Throwable th = ((C1ADJ) this).LIZIZ;
            if (th != null && (localizedMessage = th.getLocalizedMessage()) != null) {
                strStringPlus = localizedMessage;
            }
            strStringPlus = Intrinsics.stringPlus(", msg: ", strStringPlus);
            str = "request: error";
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return O.C("(", str, ", requestType: ", LIZ().name(), strStringPlus, ')');
    }
}
