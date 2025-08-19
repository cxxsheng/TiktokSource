package Y;

import X.C808400Vgh;
import X.C808420Vgj;
import X.InterfaceC808780VhJ;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.vcd.Vcd;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public class AObjectS11S2200000_19 implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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

    public static final Object invoke$0(AObjectS11S2200000_19 aObjectS11S2200000_19, Object obj) {
        InterfaceC808780VhJ interfaceC808780VhJ = (InterfaceC808780VhJ) aObjectS11S2200000_19.l2;
        String str = aObjectS11S2200000_19.s0;
        String str2 = aObjectS11S2200000_19.s1;
        FragmentActivity fragmentActivity = (FragmentActivity) aObjectS11S2200000_19.l3;
        C808400Vgh c808400Vgh = (C808400Vgh) obj;
        C808420Vgj c808420VgjLJI = c808400Vgh.LJI();
        if (c808420VgjLJI == null) {
            interfaceC808780VhJ.LIZIZ();
            return null;
        }
        c808420VgjLJI.LJII = "live";
        c808420VgjLJI.LJIIIIZZ = str;
        c808420VgjLJI.LJI(str2);
        if (c808400Vgh.LJ() == 2) {
            if (TextUtils.equals(str, "room_create")) {
                Vcd.LIZ().LJII(fragmentActivity, c808420VgjLJI, c808400Vgh, new AObjectS310S0100000_19(interfaceC808780VhJ, 13));
                return null;
            }
            interfaceC808780VhJ.LIZIZ();
            return null;
        }
        Vcd.LIZ().LIZ(fragmentActivity, c808420VgjLJI, new AObjectS310S0100000_19(interfaceC808780VhJ, 14));
        return null;
    }

    public static final Object invoke$1(AObjectS11S2200000_19 aObjectS11S2200000_19, Object obj) {
        InterfaceC808780VhJ interfaceC808780VhJ = (InterfaceC808780VhJ) aObjectS11S2200000_19.l2;
        String str = aObjectS11S2200000_19.s0;
        String str2 = aObjectS11S2200000_19.s1;
        FragmentActivity fragmentActivity = (FragmentActivity) aObjectS11S2200000_19.l3;
        C808400Vgh c808400Vgh = (C808400Vgh) obj;
        if (c808400Vgh == null) {
            interfaceC808780VhJ.LIZIZ();
            return null;
        }
        C808420Vgj c808420VgjLIZ = c808400Vgh.LIZ();
        if (c808420VgjLIZ == null) {
            interfaceC808780VhJ.LIZIZ();
            return null;
        }
        c808420VgjLIZ.LJII = "live";
        c808420VgjLIZ.LJIIIIZZ = str;
        c808420VgjLIZ.LJI(str2);
        if (c808400Vgh.LJ() == 2) {
            if (TextUtils.equals(str, "room_create")) {
                Vcd.LIZ().LJII(fragmentActivity, c808420VgjLIZ, c808400Vgh, new AObjectS310S0100000_19(interfaceC808780VhJ, 15));
                return null;
            }
            interfaceC808780VhJ.LIZIZ();
            return null;
        }
        Vcd.LIZ().LJII(fragmentActivity, c808420VgjLIZ, null, new AObjectS310S0100000_19(interfaceC808780VhJ, 16));
        return null;
    }

    public AObjectS11S2200000_19(FragmentActivity fragmentActivity, String str, String str2, InterfaceC808780VhJ interfaceC808780VhJ, int i) {
        this.$t = i;
        this.l2 = interfaceC808780VhJ;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = fragmentActivity;
    }
}
