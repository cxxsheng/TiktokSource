package Y;

import X.C1685406c5;
import X.C1685506c6;
import X.C1707606ff;
import X.InterfaceC1692906dI;
import X.RunnableC1685606c7;
import X.RunnableC1696106do;
import android.app.Activity;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import io.reactivex.functions.Function;

/* loaded from: classes34.dex */
public class AFunctionS11S1400000_3 implements Function {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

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

    public static final Object apply$0(AFunctionS11S1400000_3 aFunctionS11S1400000_3, Object obj) {
        C1707606ff c1707606ff = (C1707606ff) aFunctionS11S1400000_3.l4;
        Activity activity = (Activity) aFunctionS11S1400000_3.l1;
        String str = aFunctionS11S1400000_3.s0;
        Runnable runnable = (Runnable) aFunctionS11S1400000_3.l2;
        LiveFollowScene liveFollowScene = (LiveFollowScene) aFunctionS11S1400000_3.l3;
        c1707606ff.getClass();
        return C1707606ff.LIZIZ(activity, str, runnable, liveFollowScene);
    }

    public static final Object apply$1(AFunctionS11S1400000_3 aFunctionS11S1400000_3, Object obj) {
        C1685506c6 c1685506c6 = (C1685506c6) aFunctionS11S1400000_3.l4;
        Activity activity = (Activity) aFunctionS11S1400000_3.l1;
        String str = aFunctionS11S1400000_3.s0;
        Long lValueOf = Long.valueOf(((InterfaceC1692906dI) aFunctionS11S1400000_3.l2).getRoomId());
        Runnable runnable = (Runnable) aFunctionS11S1400000_3.l3;
        c1685506c6.getClass();
        return C1685506c6.LIZ(activity, str, lValueOf, runnable);
    }

    public AFunctionS11S1400000_3(Activity activity, String str, InterfaceC1692906dI interfaceC1692906dI, RunnableC1685606c7 runnableC1685606c7, int i) {
        this.$t = i;
        this.l4 = C1685406c5.LIZ;
        this.l1 = activity;
        this.s0 = str;
        this.l2 = interfaceC1692906dI;
        this.l3 = runnableC1685606c7;
    }

    public AFunctionS11S1400000_3(C1707606ff c1707606ff, Activity activity, String str, RunnableC1696106do runnableC1696106do, LiveFollowScene liveFollowScene, int i) {
        this.$t = i;
        this.l4 = c1707606ff;
        this.l1 = activity;
        this.s0 = str;
        this.l2 = runnableC1696106do;
        this.l3 = liveFollowScene;
    }
}
