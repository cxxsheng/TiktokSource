package Y;

import X.C625110OXa;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;

/* loaded from: classes7.dex */
public class ARunnableS350S0100000_14 implements Runnable {
    public final int $t;
    public Object l0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS350S0100000_14 aRunnableS350S0100000_14) {
        ECEventV3 eCEventV3 = (ECEventV3) aRunnableS350S0100000_14.l0;
        C625110OXa.LJ(eCEventV3.LIZ, eCEventV3.LIZJ.LIZ);
    }

    public static final void run$1(ARunnableS350S0100000_14 aRunnableS350S0100000_14) {
        Single.fromCallable(new ACallableS401S0100000_14((Runnable) aRunnableS350S0100000_14.l0, 3)).subscribeOn(Schedulers.io()).subscribe();
    }

    public ARunnableS350S0100000_14(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
