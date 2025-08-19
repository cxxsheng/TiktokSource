package Y;

import X.C2314061FbF;
import com.GlobalProxyLancet;
import io.reactivex.functions.Function;
import java.io.File;

/* loaded from: classes47.dex */
public class AFunctionS244S0000000_50 implements Function {
    public final int $t;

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

    public AFunctionS244S0000000_50(int i) {
        this.$t = i;
    }

    public static final Object apply$0(AFunctionS244S0000000_50 aFunctionS244S0000000_50, Object obj) {
        return ((C2314061FbF) obj).LIZ;
    }

    public static final Object apply$1(AFunctionS244S0000000_50 aFunctionS244S0000000_50, Object obj) {
        File file = (File) obj;
        return new C2314061FbF(file.getName().replace(".ttf", ""), GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(file));
    }
}
