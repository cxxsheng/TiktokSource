package Y;

import X.C1ADL;
import io.reactivex.functions.Function;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class AFunctionS238S0000000_38 implements Function {
    public final int $t;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            case 2:
                return apply$2(this, obj);
            default:
                return null;
        }
    }

    public AFunctionS238S0000000_38(int i) {
        this.$t = i;
    }

    public static final Object apply$0(AFunctionS238S0000000_38 aFunctionS238S0000000_38, Object obj) {
        C1ADL it = (C1ADL) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static final Object apply$1(AFunctionS238S0000000_38 aFunctionS238S0000000_38, Object obj) {
        C1ADL it = (C1ADL) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }

    public static final Object apply$2(AFunctionS238S0000000_38 aFunctionS238S0000000_38, Object obj) {
        C1ADL it = (C1ADL) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.LIZ;
    }
}
