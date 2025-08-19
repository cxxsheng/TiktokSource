package Y;

import androidx.core.view.MotionEventCompat;
import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class AConsumerS108S0100000_21 implements Consumer {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void accept$0(AConsumerS108S0100000_21 aConsumerS108S0100000_21, Object obj) {
        ((Function1) aConsumerS108S0100000_21.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$1(AConsumerS108S0100000_21 aConsumerS108S0100000_21, Object obj) {
        ((Function1) aConsumerS108S0100000_21.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$10(AConsumerS108S0100000_21 aConsumerS108S0100000_21, Object obj) {
        ((Function1) aConsumerS108S0100000_21.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$11(AConsumerS108S0100000_21 aConsumerS108S0100000_21, Object obj) {
        ((Function1) aConsumerS108S0100000_21.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$12(AConsumerS108S0100000_21 aConsumerS108S0100000_21, Object obj) {
        ((Function1) aConsumerS108S0100000_21.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$13(AConsumerS108S0100000_21 aConsumerS108S0100000_21, Object obj) {
        ((Function1) aConsumerS108S0100000_21.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$14(AConsumerS108S0100000_21 aConsumerS108S0100000_21, Object obj) {
        ((Function1) aConsumerS108S0100000_21.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$15(AConsumerS108S0100000_21 aConsumerS108S0100000_21, Object obj) {
        ((Function1) aConsumerS108S0100000_21.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$16(AConsumerS108S0100000_21 aConsumerS108S0100000_21, Object obj) {
        ((Function1) aConsumerS108S0100000_21.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$17(AConsumerS108S0100000_21 aConsumerS108S0100000_21, Object obj) {
        ((Function1) aConsumerS108S0100000_21.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$18(AConsumerS108S0100000_21 aConsumerS108S0100000_21, Object obj) {
        ((Function1) aConsumerS108S0100000_21.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$19(AConsumerS108S0100000_21 aConsumerS108S0100000_21, Object obj) {
        ((Function1) aConsumerS108S0100000_21.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$2(AConsumerS108S0100000_21 aConsumerS108S0100000_21, Object obj) {
        ((Function1) aConsumerS108S0100000_21.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$3(AConsumerS108S0100000_21 aConsumerS108S0100000_21, Object obj) {
        ((Function1) aConsumerS108S0100000_21.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$4(AConsumerS108S0100000_21 aConsumerS108S0100000_21, Object obj) {
        ((Function1) aConsumerS108S0100000_21.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$5(AConsumerS108S0100000_21 aConsumerS108S0100000_21, Object obj) {
        ((Function1) aConsumerS108S0100000_21.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$6(AConsumerS108S0100000_21 aConsumerS108S0100000_21, Object obj) {
        ((Function1) aConsumerS108S0100000_21.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$7(AConsumerS108S0100000_21 aConsumerS108S0100000_21, Object obj) {
        ((Function1) aConsumerS108S0100000_21.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$8(AConsumerS108S0100000_21 aConsumerS108S0100000_21, Object obj) {
        ((Function1) aConsumerS108S0100000_21.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$9(AConsumerS108S0100000_21 aConsumerS108S0100000_21, Object obj) {
        ((Function1) aConsumerS108S0100000_21.l0).invoke(obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final /* synthetic */ void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
            case 10:
                accept$10(this, obj);
                break;
            case 11:
                accept$11(this, obj);
                break;
            case 12:
                accept$12(this, obj);
                break;
            case 13:
                accept$13(this, obj);
                break;
            case 14:
                accept$14(this, obj);
                break;
            case 15:
                accept$15(this, obj);
                break;
            case 16:
                accept$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                accept$17(this, obj);
                break;
            case 18:
                accept$18(this, obj);
                break;
            case 19:
                accept$19(this, obj);
                break;
        }
    }

    public AConsumerS108S0100000_21(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }
}
