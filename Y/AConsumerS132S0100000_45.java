package Y;

import X.C21753719y8;
import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public class AConsumerS132S0100000_45 implements Consumer {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ void accept$0(AConsumerS132S0100000_45 aConsumerS132S0100000_45, Object obj) {
        ((Function1) aConsumerS132S0100000_45.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$1(AConsumerS132S0100000_45 aConsumerS132S0100000_45, Object obj) {
        ((Function1) aConsumerS132S0100000_45.l0).invoke(obj);
    }

    public static final /* synthetic */ void accept$2(AConsumerS132S0100000_45 aConsumerS132S0100000_45, Object obj) {
        ((Function1) aConsumerS132S0100000_45.l0).invoke(obj);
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
        }
    }

    public static final void accept$3(AConsumerS132S0100000_45 aConsumerS132S0100000_45, Object obj) {
        ((C21753719y8) aConsumerS132S0100000_45.l0).LIZ();
    }

    public static final void accept$4(AConsumerS132S0100000_45 aConsumerS132S0100000_45, Object obj) {
        ((C21753719y8) aConsumerS132S0100000_45.l0).LIZ();
    }

    public static final void accept$5(AConsumerS132S0100000_45 aConsumerS132S0100000_45, Object obj) {
        ((Function1) aConsumerS132S0100000_45.l0).invoke(obj);
    }

    public AConsumerS132S0100000_45(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public AConsumerS132S0100000_45(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
