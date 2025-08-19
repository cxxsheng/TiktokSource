package Y;

import X.C1556020qU9;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class AObjectS66S1200000_31 implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$2(AObjectS66S1200000_31 aObjectS66S1200000_31, Object obj) {
        Activity activity = (Activity) aObjectS66S1200000_31.l1;
        String str = aObjectS66S1200000_31.s0;
        Bundle bundle = (Bundle) aObjectS66S1200000_31.l2;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, str);
        smartRouteBuildRoute.withParam("global_props", bundle);
        return smartRouteBuildRoute;
    }

    public static final Object invoke$0(AObjectS66S1200000_31 aObjectS66S1200000_31, Object obj) {
        String str = aObjectS66S1200000_31.s0;
        ComponentCallbacks2 componentCallbacks2 = (Activity) aObjectS66S1200000_31.l1;
        Aweme aweme = (Aweme) aObjectS66S1200000_31.l2;
        C1556020qU9 c1556020qU9 = (C1556020qU9) obj;
        c1556020qU9.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1556020qU9.LIZ = str;
        c1556020qU9.LIZIZ = (LifecycleOwner) componentCallbacks2;
        c1556020qU9.LIZJ = aweme;
        c1556020qU9.LJ = false;
        return null;
    }

    public static final Object invoke$1(AObjectS66S1200000_31 aObjectS66S1200000_31, Object obj) {
        String str = aObjectS66S1200000_31.s0;
        ComponentCallbacks2 componentCallbacks2 = (Activity) aObjectS66S1200000_31.l1;
        Aweme aweme = (Aweme) aObjectS66S1200000_31.l2;
        C1556020qU9 c1556020qU9 = (C1556020qU9) obj;
        c1556020qU9.LIZLLL = Integer.valueOf(R.id._0e_res_0x7f0a0475);
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c1556020qU9.LIZ = str;
        c1556020qU9.LIZIZ = (LifecycleOwner) componentCallbacks2;
        c1556020qU9.LIZJ = aweme;
        c1556020qU9.LJ = false;
        return null;
    }

    public AObjectS66S1200000_31(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
        this.l2 = obj2;
    }
}
