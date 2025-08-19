package X;

import O.O;
import com.bytedance.ies.fluent.net.RequestType;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: X.10FP, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10FP {
    public abstract RequestType LIZ();

    public String toString() {
        String str;
        String localizedMessage;
        String str2 = "";
        if (this instanceof C10FM) {
            str = "request: loading";
        } else if (this instanceof C10FN) {
            str = "request: success";
        } else if (this instanceof C10FL) {
            str = "request: empty";
        } else if (this instanceof C10FO) {
            Throwable th = ((C10FO) this).LIZIZ;
            if (th != null && (localizedMessage = th.getLocalizedMessage()) != null) {
                str2 = localizedMessage;
            }
            str = "request: error";
        } else {
            throw new NoWhenBranchMatchedException();
        }
        String strName = LIZ().name();
        new StringBuilder();
        return O.C(str, strName, str2);
    }
}
