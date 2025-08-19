package Y;

import X.InterfaceC1258270iju;
import android.content.Context;
import com.bytedance.liko.leakdetector.LeakDetectorInstaller;
import com.bytedance.mt.protector.MethodTrace;
import io.reactivex.functions.Consumer;

/* loaded from: classes21.dex */
public class AConsumerS73S0101000_27 implements Consumer {
    public final int $t;
    public int i1;
    public Object l0;

    public static final void accept$1(AConsumerS73S0101000_27 aConsumerS73S0101000_27, Object obj) {
        MethodTrace.lambda$init$0((InterfaceC1258270iju) aConsumerS73S0101000_27.l0, aConsumerS73S0101000_27.i1, (Long) obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS73S0101000_27 aConsumerS73S0101000_27, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            LeakDetectorInstaller leakDetectorInstaller = LeakDetectorInstaller.INSTANCE;
            if (!leakDetectorInstaller.getHasExcuteBackgroud()) {
                leakDetectorInstaller.setHasExcuteBackgroud(true);
                leakDetectorInstaller.excuteStrategy((Context) aConsumerS73S0101000_27.l0, aConsumerS73S0101000_27.i1);
            }
        }
    }

    public AConsumerS73S0101000_27(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
