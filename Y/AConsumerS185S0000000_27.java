package Y;

import X.C1289590jYQ;
import X.C1289910jYw;
import X.C20234413zf;
import X.RunnableC1278360jGJ;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.legoImp.task.FastEventBusConfigTask;
import com.ss.android.ugc.aweme.utils.BootFlowMonitorLifecycle;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.ALambdaS858S0100000_27;

/* loaded from: classes21.dex */
public class AConsumerS185S0000000_27 implements Consumer {
    public final int $t;

    public static final void accept$1(AConsumerS185S0000000_27 aConsumerS185S0000000_27, Object obj) {
        ALambdaS858S0100000_27.m3179lambda$semisugar$invoke$lambda0$0$3((String) obj);
    }

    public static final void accept$2(AConsumerS185S0000000_27 aConsumerS185S0000000_27, Object obj) {
        ALambdaS858S0100000_27.m3189lambda$semisugar$invoke$lambda1$0$4((Throwable) obj);
    }

    public static final void accept$7(AConsumerS185S0000000_27 aConsumerS185S0000000_27, Object obj) {
        BootFlowMonitorLifecycle.lambda$monitorLifecycle$0((Boolean) obj);
    }

    public static final void accept$9(AConsumerS185S0000000_27 aConsumerS185S0000000_27, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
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
                FastEventBusConfigTask.a;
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
        }
    }

    public AConsumerS185S0000000_27(int i) {
        this.$t = i;
    }

    public static final void accept$3(AConsumerS185S0000000_27 aConsumerS185S0000000_27, Object obj) {
    }

    public static final void accept$4(AConsumerS185S0000000_27 aConsumerS185S0000000_27, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
    }

    public static final void accept$5(AConsumerS185S0000000_27 aConsumerS185S0000000_27, Object obj) {
        int i = C20234413zf.Z;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
    }

    public static final void accept$0(AConsumerS185S0000000_27 aConsumerS185S0000000_27, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C1289910jYw.LIZJ = true;
        }
    }

    public static final void accept$8(AConsumerS185S0000000_27 aConsumerS185S0000000_27, Object obj) {
        if (C1289590jYQ.LJIIZILJ && C1289590jYQ.LJIILJJIL == null) {
            C1289590jYQ.LJIILJJIL = obj.getClass().getSimpleName();
            C1289590jYQ.LJIILLIIL = obj.hashCode();
        }
    }

    public AConsumerS185S0000000_27(TransmitHandler transmitHandler, RunnableC1278360jGJ runnableC1278360jGJ, int i) {
        this.$t = i;
    }
}
