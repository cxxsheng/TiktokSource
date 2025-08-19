package Y;

import X.C271440Adf;
import X.C274600Ail;
import X.InterfaceC273820AhV;
import X.InterfaceC274590Aik;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.slideuptip.SlideUpTipsTriggerSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes52.dex */
public class AObjectS325S0200000_6 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS325S0200000_6 aObjectS325S0200000_6) {
        ((MutableLiveData) aObjectS325S0200000_6.l0).removeObserver((AObjectS146S0100000_6) aObjectS325S0200000_6.l1);
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS325S0200000_6 aObjectS325S0200000_6) {
        ((LiveData) aObjectS325S0200000_6.l0).removeObserver((AObjectS146S0100000_6) aObjectS325S0200000_6.l1);
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS325S0200000_6 aObjectS325S0200000_6) {
        C271440Adf c271440Adf = (C271440Adf) aObjectS325S0200000_6.l0;
        final InterfaceC273820AhV interfaceC273820AhV = (InterfaceC273820AhV) aObjectS325S0200000_6.l1;
        int i = C271440Adf.J5;
        C274600Ail.LJIIJ(c271440Adf.getActivity(), c271440Adf.getArguments(), c271440Adf.P2, false, c271440Adf.u2, c271440Adf.HV(), c271440Adf.IV(), SlideUpTipsTriggerSource.STRATEGY_TRIGGER, new InterfaceC274590Aik() { // from class: X.0AgD
            @Override // X.InterfaceC274590Aik
            public final boolean LIZ() {
                InterfaceC273820AhV interfaceC273820AhV2 = interfaceC273820AhV;
                if (interfaceC273820AhV2 != null) {
                    return interfaceC273820AhV2.LIZ();
                }
                return false;
            }
        });
        return null;
    }

    public AObjectS325S0200000_6(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
