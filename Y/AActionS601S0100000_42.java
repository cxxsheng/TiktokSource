package Y;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel;
import io.reactivex.functions.Action;
import kotlin.jvm.functions.Function0;

/* loaded from: classes38.dex */
public class AActionS601S0100000_42 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
        }
    }

    public static final void run$0(AActionS601S0100000_42 aActionS601S0100000_42) {
        ((Function0) aActionS601S0100000_42.l0).invoke();
    }

    public static final void run$1(AActionS601S0100000_42 aActionS601S0100000_42) {
        ((Function0) aActionS601S0100000_42.l0).invoke();
    }

    public static final void run$3(AActionS601S0100000_42 aActionS601S0100000_42) {
        ((Function0) aActionS601S0100000_42.l0).invoke();
    }

    public static final void run$4(AActionS601S0100000_42 aActionS601S0100000_42) {
        ((AddCompilationViewModel) aActionS601S0100000_42.l0).c = false;
    }

    public static final void run$5(AActionS601S0100000_42 aActionS601S0100000_42) {
        ((AddCompilationViewModel) aActionS601S0100000_42.l0).b = false;
    }

    public static final void run$6(AActionS601S0100000_42 aActionS601S0100000_42) {
        ((Bitmap) aActionS601S0100000_42.l0).recycle();
    }

    public static final void run$7(AActionS601S0100000_42 aActionS601S0100000_42) {
        ((Bitmap) aActionS601S0100000_42.l0).recycle();
    }

    public static final void run$2(AActionS601S0100000_42 aActionS601S0100000_42) {
        Function0 function0 = (Function0) aActionS601S0100000_42.l0;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void run$8(AActionS601S0100000_42 aActionS601S0100000_42) {
        Function0 function0 = (Function0) aActionS601S0100000_42.l0;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public AActionS601S0100000_42(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
