package Y;

import X.C846290X1s;
import X.C846300X1t;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFHomePageControllerComponent;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class AContinuationS94S1100000_20 implements Continuation {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS94S1100000_20 aContinuationS94S1100000_20, Task task) throws Throwable {
        ((MPFHomePageControllerComponent) aContinuationS94S1100000_20.l1).LLII(aContinuationS94S1100000_20.s0);
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS94S1100000_20 aContinuationS94S1100000_20, Task task) throws Throwable {
        ((MPFHomePageControllerComponent) aContinuationS94S1100000_20.l1).LLII(aContinuationS94S1100000_20.s0);
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS94S1100000_20 aContinuationS94S1100000_20, Task task) {
        Activity activity = (Activity) aContinuationS94S1100000_20.l1;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C846290X1s c846290X1sLIZ = C846300X1t.LIZ((FragmentActivity) activity);
        if (c846290X1sLIZ != null) {
            String str = aContinuationS94S1100000_20.s0;
            if (str == null) {
                str = "";
            }
            c846290X1sLIZ.d.postValue(str);
            return Unit.INSTANCE;
        }
        return null;
    }

    public AContinuationS94S1100000_20(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
