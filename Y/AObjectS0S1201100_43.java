package Y;

import X.C0PMN;
import X.C0PMO;
import X.C1442730nXQ;
import X.C20867316eS;
import X.C20926516o0;
import X.C20929216oR;
import X.InterfaceC20928216oH;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes39.dex */
public class AObjectS0S1201100_43 implements Function1 {
    public final int $t;
    public int i3;
    public long j4;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS0S1201100_43 aObjectS0S1201100_43, Object obj) {
        PkAnchorLauncher pkAnchorLauncher = (PkAnchorLauncher) aObjectS0S1201100_43.l1;
        String str = aObjectS0S1201100_43.s0;
        int i = aObjectS0S1201100_43.i3;
        long j = aObjectS0S1201100_43.j4;
        InterfaceC20928216oH interfaceC20928216oH = (InterfaceC20928216oH) aObjectS0S1201100_43.l2;
        Throwable th = (Throwable) obj;
        C20926516o0 c20926516o0LJIJ = pkAnchorLauncher.LJIJ();
        if (c20926516o0LJIJ != null) {
            c20926516o0LJIJ.LJII(i, pkAnchorLauncher.LIZ.invoke().intValue(), C20867316eS.LIZ(j), str, th);
        }
        C1442730nXQ.LIZLLL(th);
        pkAnchorLauncher.LJIILL.setValue(C20929216oR.LIZ);
        if (interfaceC20928216oH != null) {
            interfaceC20928216oH.onFailed(th);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS0S1201100_43 aObjectS0S1201100_43, Object obj) {
        PkAnchorLauncher pkAnchorLauncher = (PkAnchorLauncher) aObjectS0S1201100_43.l1;
        String str = aObjectS0S1201100_43.s0;
        int i = aObjectS0S1201100_43.i3;
        long j = aObjectS0S1201100_43.j4;
        InterfaceC20928216oH interfaceC20928216oH = (InterfaceC20928216oH) aObjectS0S1201100_43.l2;
        C20926516o0 c20926516o0LJIJ = pkAnchorLauncher.LJIJ();
        if (c20926516o0LJIJ != null) {
            c20926516o0LJIJ.LJII(i, pkAnchorLauncher.LIZ.invoke().intValue(), C20867316eS.LIZ(j), str, null);
        }
        pkAnchorLauncher.LJIILL.setValue(C20929216oR.LIZ);
        C0PMO c0pmo = new C0PMO();
        c0pmo.LIZ = 1;
        if (interfaceC20928216oH != null) {
            interfaceC20928216oH.LIZ(c0pmo);
        }
        return Unit.INSTANCE;
    }

    public AObjectS0S1201100_43(PkAnchorLauncher pkAnchorLauncher, String str, int i, long j, C0PMN c0pmn, int i2) {
        this.$t = i2;
        this.l1 = pkAnchorLauncher;
        this.s0 = str;
        this.i3 = i;
        this.j4 = j;
        this.l2 = c0pmn;
    }
}
