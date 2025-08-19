package Y;

import X.C1585380rFV;
import X.C2251271CxG;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import io.reactivex.functions.Function;

/* loaded from: classes38.dex */
public class AFunctionS240S0000000_42 implements Function {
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
            case 3:
                return apply$3(this, obj);
            default:
                return null;
        }
    }

    public AFunctionS240S0000000_42(int i) {
        this.$t = i;
    }

    public static final Object apply$0(AFunctionS240S0000000_42 aFunctionS240S0000000_42, Object obj) {
        return C2251271CxG.LIZ((IMContact) obj);
    }

    public static final Object apply$2(AFunctionS240S0000000_42 aFunctionS240S0000000_42, Object obj) {
        return C2251271CxG.LIZ((IMContact) obj);
    }

    public static final Object apply$3(AFunctionS240S0000000_42 aFunctionS240S0000000_42, Object obj) {
        return C2251271CxG.LIZ((IMContact) obj);
    }

    public static final Object apply$1(AFunctionS240S0000000_42 aFunctionS240S0000000_42, Object obj) {
        Object obj2 = ((C1585380rFV) obj).LIZ;
        if (!(obj2 instanceof IMContact)) {
            return null;
        }
        return obj2;
    }
}
