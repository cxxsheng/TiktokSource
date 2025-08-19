package Y;

import X.C17O8;
import X.C21182217o9;
import io.reactivex.functions.Function;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AFunctionS241S0000000_43 implements Function {
    public final int $t;

    public static final Object apply$1(AFunctionS241S0000000_43 aFunctionS241S0000000_43, Object obj) {
        return ((C17O8) obj).LIZ();
    }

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

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AFunctionS241S0000000_43(int r2) {
        /*
            r1 = this;
            r1.$t = r2
            if (r2 == 0) goto L9
            r0 = r1
        L5:
            r0.<init>()
            return
        L9:
            r0 = r1
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AFunctionS241S0000000_43.<init>(int):void");
    }

    public static final Object apply$0(AFunctionS241S0000000_43 aFunctionS241S0000000_43, Object p0) {
        C21182217o9 c21182217o9 = C21182217o9.a;
        Intrinsics.checkNotNullParameter(p0, "p0");
        c21182217o9.invoke(p0);
        return p0;
    }
}
