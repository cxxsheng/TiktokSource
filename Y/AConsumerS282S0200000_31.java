package Y;

import X.C1502820p6L;
import X.C1514090pOW;
import X.C1516740pSn;
import X.C1537080pzb;
import X.C1537140pzh;
import X.C1537400q07;
import X.C1891780zDh;
import X.InterfaceC1502810p6K;
import X.InterfaceC537170KvI;
import com.GlobalProxyLancet;
import com.bytedance.android.latch.LatchProcessOptions;
import com.bytedance.android.latch.internal.BaseLatchProcess;
import com.bytedance.android.latch.internal.util.LatchException;
import com.bytedance.android.latch.prefetch.internal.NativePrefetchProcess;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.commercialize.depend.CommercialFlowFeedDependImpl;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import io.reactivex.functions.Consumer;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class AConsumerS282S0200000_31 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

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
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                accept$8(this, obj);
                break;
        }
    }

    public static final void accept$1(AConsumerS282S0200000_31 aConsumerS282S0200000_31, Object obj) {
        Pair pair = (Pair) obj;
        ((BaseLatchProcess) aConsumerS282S0200000_31.l0).g.LJIIIZ((String) pair.getFirst());
        ((Function1) aConsumerS282S0200000_31.l1).invoke(pair.getSecond());
    }

    public static final void accept$2(AConsumerS282S0200000_31 aConsumerS282S0200000_31, Object obj) {
        Pair pair = (Pair) obj;
        ((NativePrefetchProcess) aConsumerS282S0200000_31.l0).g.LJIIIZ((String) pair.getFirst());
        ((Function1) aConsumerS282S0200000_31.l1).invoke(pair.getSecond());
    }

    public static final void accept$6(AConsumerS282S0200000_31 aConsumerS282S0200000_31, Object obj) {
        C1502820p6L c1502820p6L = (C1502820p6L) aConsumerS282S0200000_31.l0;
        InterfaceC1502810p6K interfaceC1502810p6K = (InterfaceC1502810p6K) aConsumerS282S0200000_31.l1;
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        c1502820p6L.getClass();
        C1502820p6L.LIZ(interfaceC1502810p6K, 0, message);
    }

    public static final void accept$7(AConsumerS282S0200000_31 aConsumerS282S0200000_31, Object obj) {
        Throwable th = (Throwable) obj;
        ((C1514090pOW) aConsumerS282S0200000_31.l0).a = false;
        if (th != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        ((InterfaceC537170KvI) aConsumerS282S0200000_31.l1).onFailed(0, "failed");
    }

    public static final void accept$8(AConsumerS282S0200000_31 aConsumerS282S0200000_31, Object obj) {
        Throwable th = (Throwable) obj;
        ((C1514090pOW) aConsumerS282S0200000_31.l0).a = false;
        if (th != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        ((InterfaceC537170KvI) aConsumerS282S0200000_31.l1).onFailed(0, "failed");
    }

    public static final void accept$3(AConsumerS282S0200000_31 aConsumerS282S0200000_31, Object obj) {
        Throwable th = (Throwable) obj;
        ((CommercialFlowFeedDependImpl) aConsumerS282S0200000_31.l0).LIZ = false;
        DmtToast.makeNeutralToast(C1891780zDh.LIZ(), ((AwemeRawAd) aConsumerS282S0200000_31.l1).getAppointmentFailToast()).show();
        if (th != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static final void accept$4(AConsumerS282S0200000_31 aConsumerS282S0200000_31, Object obj) {
        Throwable th = (Throwable) obj;
        ((CommercialFlowFeedDependImpl) aConsumerS282S0200000_31.l0).LIZ = false;
        DmtToast.makeNeutralToast(C1891780zDh.LIZ(), ((AwemeRawAd) aConsumerS282S0200000_31.l1).getAppointmentFailToast()).show();
        if (th != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static final void accept$0(AConsumerS282S0200000_31 aConsumerS282S0200000_31, Object obj) {
        LatchException latchException;
        Throwable throwable = (Throwable) obj;
        BaseLatchProcess baseLatchProcess = (BaseLatchProcess) aConsumerS282S0200000_31.l0;
        C1516740pSn c1516740pSn = LatchException.Companion;
        Intrinsics.checkNotNullExpressionValue(throwable, "throwable");
        c1516740pSn.getClass();
        if (throwable instanceof LatchException) {
            latchException = (LatchException) throwable;
        } else {
            String message = throwable.getMessage();
            if (message == null) {
                message = "[unknown error]";
            }
            latchException = new LatchException(-1000, message, throwable);
        }
        baseLatchProcess.LJII(new C1537140pzh(latchException));
        C1537400q07 c1537400q07 = ((LatchProcessOptions) aConsumerS282S0200000_31.l1).LIZLLL;
        if (c1537400q07 != null) {
            c1537400q07.LIZJ((BaseLatchProcess) aConsumerS282S0200000_31.l0, new C1537080pzb("failed to load latch process", 3, 4));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void accept$5(Y.AConsumerS282S0200000_31 r4, java.lang.Object r5) {
        /*
            java.lang.Integer r5 = (java.lang.Integer) r5
            r0 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r5 == 0) goto L47
            int r1 = r5.intValue()
            r0 = -1
            if (r1 != r0) goto L35
            java.lang.String r0 = "forest not init"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r2, r0)
        L16:
            java.lang.Object r0 = r1.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r3 = r0.intValue()
            java.lang.Object r2 = r1.getSecond()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r4.l0
            X.0p6L r1 = (X.C1502820p6L) r1
            java.lang.Object r0 = r4.l1
            X.0p6K r0 = (X.InterfaceC1502810p6K) r0
            r1.getClass()
            X.C1502820p6L.LIZ(r0, r3, r2)
            return
        L35:
            int r0 = r5.intValue()
            if (r0 != 0) goto L47
            r0 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = ""
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            goto L16
        L47:
            java.lang.String r0 = "unknown case"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r2, r0)
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AConsumerS282S0200000_31.accept$5(Y.AConsumerS282S0200000_31, java.lang.Object):void");
    }

    public AConsumerS282S0200000_31(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
