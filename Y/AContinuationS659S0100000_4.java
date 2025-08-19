package Y;

import X.C09DE;
import X.C09EY;
import X.C21629419e5;
import X.C2379809Eb;
import androidx.core.util.Pair;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes45.dex */
public class AContinuationS659S0100000_4 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            default:
                return null;
        }
    }

    public AContinuationS659S0100000_4(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$2(AContinuationS659S0100000_4 aContinuationS659S0100000_4, Task task) {
        ((C09EY) aContinuationS659S0100000_4.l0).e = null;
        return Unit.INSTANCE;
    }

    public static final Object then$3(AContinuationS659S0100000_4 aContinuationS659S0100000_4, Task task) {
        C09EY c09ey = (C09EY) aContinuationS659S0100000_4.l0;
        c09ey.d = false;
        c09ey.e = null;
        c09ey.invalidate();
        return Unit.INSTANCE;
    }

    public static final Object then$4(AContinuationS659S0100000_4 aContinuationS659S0100000_4, Task task) {
        C2379809Eb c2379809Eb = (C2379809Eb) aContinuationS659S0100000_4.l0;
        c2379809Eb.c = true;
        c2379809Eb.e = null;
        c2379809Eb.invalidate();
        return Unit.INSTANCE;
    }

    public static final Object then$5(AContinuationS659S0100000_4 aContinuationS659S0100000_4, Task task) {
        C2379809Eb c2379809Eb = (C2379809Eb) aContinuationS659S0100000_4.l0;
        c2379809Eb.c = false;
        c2379809Eb.e = null;
        c2379809Eb.invalidate();
        return Unit.INSTANCE;
    }

    public static final Object then$0(AContinuationS659S0100000_4 aContinuationS659S0100000_4, Task task) {
        if (task.isCompleted()) {
            ((Function1) aContinuationS659S0100000_4.l0).invoke(task.getResult());
        } else {
            ((Function1) aContinuationS659S0100000_4.l0).invoke(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$1(AContinuationS659S0100000_4 aContinuationS659S0100000_4, Task task) {
        int iIntValue;
        if (task.isCompleted()) {
            Pair pair = (Pair) task.getResult();
            if (pair != null) {
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                String str = (String) pair.first;
                Integer num = (Integer) pair.second;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                iAwemeServiceLJIJI.LIZJ(iIntValue, str);
                EventBusWrapper.post(new C21629419e5(13, pair.first));
                return null;
            }
            C09DE c09de = (C09DE) aContinuationS659S0100000_4.l0;
            if (c09de == null) {
                return null;
            }
            c09de.onFail();
            return null;
        }
        C09DE c09de2 = (C09DE) aContinuationS659S0100000_4.l0;
        if (c09de2 == null) {
            return null;
        }
        c09de2.onFail();
        return null;
    }
}
