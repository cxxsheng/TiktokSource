package Y;

import X.C1527130pjY;
import X.C1GCT;
import X.C1GDC;
import X.C1GDN;
import X.C2062407vn;
import X.C786480UmR;
import X.InterfaceC1508420pFN;
import android.util.SparseArray;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.ability.HunterDecodeBundleAbility;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.bridge.protocol.ProtocolMessage;
import com.bytedance.pia.core.utils.GsonUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.ALambdaS9S3200000_50;

/* loaded from: classes47.dex */
public class ARunnableS7S1400000_50 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    public static final void run$0(ARunnableS7S1400000_50 aRunnableS7S1400000_50) {
        ALambdaS9S3200000_50.lambda$semisugar$invoke$lambda$2$0$0((C1527130pjY) aRunnableS7S1400000_50.l1, (C2062407vn) aRunnableS7S1400000_50.l2, aRunnableS7S1400000_50.s0, (HunterDecodeBundleAbility) aRunnableS7S1400000_50.l3, (C786480UmR) aRunnableS7S1400000_50.l4);
    }

    @Override // java.lang.Runnable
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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$2(ARunnableS7S1400000_50 aRunnableS7S1400000_50) {
        JsonObject jsonObject;
        int i;
        final C1GCT c1gct = (C1GCT) aRunnableS7S1400000_50.l1;
        final Object obj = aRunnableS7S1400000_50.l2;
        final String str = aRunnableS7S1400000_50.s0;
        final InterfaceC1508420pFN interfaceC1508420pFN = (InterfaceC1508420pFN) aRunnableS7S1400000_50.l3;
        final InterfaceC1508420pFN interfaceC1508420pFN2 = (InterfaceC1508420pFN) aRunnableS7S1400000_50.l4;
        c1gct.getClass();
        if (obj != null) {
            try {
                if (obj instanceof JsonObject) {
                    jsonObject = (JsonObject) obj;
                } else {
                    try {
                        jsonObject = (JsonObject) GsonUtils.LIZIZ().toJsonTree(obj);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.pi.co.br.pia", "lam45", "java/lang/Throwable", ProfileManager.VERSION);
                        c1gct.LIZJ(-3, str, "parse data failed.", th);
                        C1GCT.LIZLLL(interfaceC1508420pFN, new PiaMethod.InvalidParamsError());
                        return;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                CatcherTrace.reportThrowable(th, "c.b.pi.co.br.pia", "lam45", "java/lang/Throwable", ProfileManager.VERSION);
                C1GCT.LIZLLL(interfaceC1508420pFN, new PiaMethod.InvalidParamsError(th.toString()));
                return;
            }
        } else {
            jsonObject = null;
        }
        if (interfaceC1508420pFN2 == null && interfaceC1508420pFN == null) {
            i = 0;
        } else {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                InterfaceC1508420pFN<C1GDC> interfaceC1508420pFN3 = new InterfaceC1508420pFN(interfaceC1508420pFN2, str, obj, jCurrentTimeMillis, interfaceC1508420pFN) { // from class: X.1GCW
                    public final /* synthetic */ InterfaceC1508420pFN LIZIZ;
                    public final /* synthetic */ String LIZJ;
                    public final /* synthetic */ Object LIZLLL;
                    public final /* synthetic */ InterfaceC1508420pFN LJ;

                    {
                        this.LJ = interfaceC1508420pFN;
                    }

                    @Override // X.InterfaceC1508420pFN
                    public final void accept(Object obj2) {
                        C1GCT c1gct2 = this.LIZ;
                        InterfaceC1508420pFN interfaceC1508420pFN4 = this.LIZIZ;
                        String str2 = this.LIZJ;
                        InterfaceC1508420pFN interfaceC1508420pFN5 = this.LJ;
                        C1GDC c1gdc = (C1GDC) obj2;
                        c1gct2.getClass();
                        try {
                            int i2 = c1gdc.LIZIZ;
                            if (i2 == 1) {
                                if (interfaceC1508420pFN4 != null) {
                                    Class clsLIZ = C1291830jc2.LIZ(0, InterfaceC1508420pFN.class, interfaceC1508420pFN4);
                                    if (clsLIZ.isInstance(c1gdc.LIZJ)) {
                                        interfaceC1508420pFN4.accept(c1gdc.LIZJ);
                                        return;
                                    } else {
                                        interfaceC1508420pFN4.accept(GsonUtils.LIZIZ().fromJson((JsonElement) c1gdc.LIZJ, clsLIZ));
                                        return;
                                    }
                                }
                                return;
                            }
                            if (i2 < 1 && interfaceC1508420pFN5 != null) {
                                c1gct2.LIZJ(i2, str2, c1gdc.LIZLLL, null);
                                interfaceC1508420pFN5.accept(new PiaMethod.Error(c1gdc.LIZIZ, c1gdc.LIZLLL));
                            }
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.pi.co.br.pia", "lambda$send$1", "java/lang/Throwable", ProfileManager.VERSION);
                            c1gct2.LIZJ(-4, str2, "invoke callback failed.", th3);
                            C1GCT.LIZLLL(interfaceC1508420pFN5, new PiaMethod.InvalidResultError(th3.toString()));
                        }
                    }
                };
                SparseArray<InterfaceC1508420pFN<C1GDC>> sparseArray = c1gct.LJII;
                int i2 = c1gct.LJI - 1;
                c1gct.LJI = i2;
                sparseArray.append(i2, interfaceC1508420pFN3);
                i = c1gct.LJI;
            } catch (Throwable th3) {
                th = th3;
                CatcherTrace.reportThrowable(th, "c.b.pi.co.br.pia", "lam45", "java/lang/Throwable", ProfileManager.VERSION);
                C1GCT.LIZLLL(interfaceC1508420pFN, new PiaMethod.InvalidParamsError(th.toString()));
                return;
            }
        }
        JsonObject jsonObjectLIZLLL = ProtocolMessage.LIZLLL(new C1GDN(jsonObject, str, i));
        if (jsonObjectLIZLLL == null) {
            c1gct.LIZJ(-3, str, "create protocol message failed.", null);
            C1GCT.LIZLLL(interfaceC1508420pFN, new PiaMethod.InvalidParamsError());
        } else {
            c1gct.LJ.LIZ(jsonObjectLIZLLL);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0107 A[Catch: all -> 0x0135, TryCatch #0 {all -> 0x0135, blocks: (B:3:0x001f, B:5:0x0034, B:7:0x003c, B:9:0x0060, B:11:0x006c, B:13:0x0079, B:15:0x007f, B:16:0x0082, B:17:0x008f, B:19:0x009b, B:22:0x00a8, B:25:0x00b0, B:28:0x00b6, B:33:0x00c6, B:35:0x00d6, B:49:0x0107, B:51:0x0116, B:41:0x00f8, B:39:0x00e7, B:29:0x00bf, B:37:0x00da), top: B:59:0x001f, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$1(Y.ARunnableS7S1400000_50 r24) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS7S1400000_50.run$1(Y.ARunnableS7S1400000_50):void");
    }

    public ARunnableS7S1400000_50(C1GCT c1gct, Object obj, String str, int i) {
        this.$t = i;
        this.l1 = c1gct;
        this.l2 = obj;
        this.s0 = str;
        this.l3 = null;
        this.l4 = null;
    }

    public ARunnableS7S1400000_50(Object obj, Object obj2, String str, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
        this.l3 = obj3;
        this.l4 = obj4;
    }
}
