package Y;

import X.C0D93;
import X.C330200CqF;
import X.C343480DRv;
import X.C343500DRx;
import X.InterfaceC330220CqH;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.concurrent.Callable;

/* loaded from: classes53.dex */
public class ACallableS0S6100000_7 implements Callable {
    public final int $t;
    public Object l6;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public String s4;
    public String s5;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS0S6100000_7 aCallableS0S6100000_7) {
        C343500DRx c343500DRx = new C343500DRx();
        c343500DRx.a = aCallableS0S6100000_7.s0;
        c343500DRx.b = aCallableS0S6100000_7.s1;
        c343500DRx.c = aCallableS0S6100000_7.s2;
        c343500DRx.d = aCallableS0S6100000_7.s3;
        c343500DRx.e = aCallableS0S6100000_7.s4;
        c343500DRx.f = aCallableS0S6100000_7.s5;
        Integer num = (Integer) aCallableS0S6100000_7.l6;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c343500DRx, null, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c343500DRx, null);
            }
        }
        c343500DRx.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c343500DRx.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c343500DRx;
    }

    public static final Object call$1(ACallableS0S6100000_7 aCallableS0S6100000_7) {
        C343480DRv c343480DRv = new C343480DRv();
        c343480DRv.a = aCallableS0S6100000_7.s0;
        c343480DRv.b = aCallableS0S6100000_7.s1;
        c343480DRv.c = aCallableS0S6100000_7.s2;
        c343480DRv.d = aCallableS0S6100000_7.s3;
        c343480DRv.e = aCallableS0S6100000_7.s4;
        c343480DRv.f = aCallableS0S6100000_7.s5;
        Integer num = (Integer) aCallableS0S6100000_7.l6;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c343480DRv, null, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c343480DRv, null);
            }
        }
        c343480DRv.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c343480DRv.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c343480DRv;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACallableS0S6100000_7(java.lang.Integer r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, int r10) {
        /*
            r2 = this;
            r2.$t = r10
            if (r10 == 0) goto L19
            r1 = r2
            r1.l6 = r3
            r1.s0 = r4
            r1.s1 = r5
            java.lang.String r0 = "0"
            r1.s2 = r0
            r1.s3 = r7
            r1.s4 = r8
            r1.s5 = r9
        L15:
            r1.<init>()
            return
        L19:
            r1 = r2
            r1.l6 = r3
            r1.s0 = r4
            r1.s1 = r5
            r1.s2 = r6
            r1.s3 = r7
            r1.s4 = r8
            r1.s5 = r9
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS0S6100000_7.<init>(java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int):void");
    }
}
