package Y;

import X.C1457360nv1;
import X.C1457370nv2;
import X.C1459290ny8;
import X.C1481120oXL;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* loaded from: classes25.dex */
public class AFunctionS469S0200000_30 implements Function {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public static final Object apply$0(AFunctionS469S0200000_30 aFunctionS469S0200000_30, Object obj) {
        C1459290ny8 c1459290ny8 = (C1459290ny8) aFunctionS469S0200000_30.l0;
        File file = (File) aFunctionS469S0200000_30.l1;
        c1459290ny8.getClass();
        return ((Flowable) obj).LJIILL(new AFunctionS469S0200000_30(c1459290ny8, file, 1));
    }

    public static final Object apply$1(AFunctionS469S0200000_30 aFunctionS469S0200000_30, Object obj) {
        C1459290ny8 c1459290ny8 = (C1459290ny8) aFunctionS469S0200000_30.l0;
        File file = (File) aFunctionS469S0200000_30.l1;
        Throwable th = (Throwable) obj;
        c1459290ny8.getClass();
        if (file.length() <= 0) {
            Flowable.LJJIL(500L, TimeUnit.MILLISECONDS);
        }
        return Flowable.LJIILIIL(th);
    }

    public static final Object apply$2(AFunctionS469S0200000_30 aFunctionS469S0200000_30, Object obj) {
        C1481120oXL c1481120oXL = (C1481120oXL) aFunctionS469S0200000_30.l0;
        File file = (File) aFunctionS469S0200000_30.l1;
        String str = (String) obj;
        if (c1481120oXL.A != 1 && !c1481120oXL.z) {
            return new C1457360nv1(true, str);
        }
        if (TextUtils.equals(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(c1481120oXL.e.getContext()), file.getName()).getAbsolutePath(), str)) {
            return new C1457360nv1(true, str);
        }
        return C1457370nv2.LIZ(c1481120oXL.e.getContext(), str);
    }

    public AFunctionS469S0200000_30(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
