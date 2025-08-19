package X;

import com.bytedance.dux.popupNotice.DuxPopupNotice;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Fb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19511211Fb {
    public DuxPopupNotice LIZ;
    public final C1078430e3q LIZIZ;
    public final C19511411Fd LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.11Fd, java.lang.Object] */
    public C19511211Fb(Function1 callback) {
        AFLambdaS396S0000000_38 sizeSetter = AFLambdaS396S0000000_38.get$arr$(474);
        Intrinsics.checkNotNullParameter(sizeSetter, "sizeSetter");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1078430e3q c1078430e3q = new C1078430e3q();
        callback.invoke(c1078430e3q);
        this.LIZIZ = c1078430e3q;
        ?? r0 = new Object() { // from class: X.11Fd
        };
        sizeSetter.invoke(r0);
        this.LIZJ = r0;
    }
}
