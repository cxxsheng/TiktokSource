package Y;

import X.C0S1J;
import X.C0S1K;
import X.C2268221DjV;
import X.C718650S0u;
import X.InterfaceC718640S0t;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import kotlin.Pair;

/* loaded from: classes10.dex */
public class AObserverS388S0200000_17 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObserverS388S0200000_17 aObserverS388S0200000_17, Object obj) {
        ((C0S1K) aObserverS388S0200000_17.l1).LIZ(((C0S1J) aObserverS388S0200000_17.l0).a, obj);
    }

    public static final void onChanged$0(AObserverS388S0200000_17 aObserverS388S0200000_17, Object obj) {
        C718650S0u c718650S0u = (C718650S0u) aObserverS388S0200000_17.l0;
        InterfaceC718640S0t interfaceC718640S0t = (InterfaceC718640S0t) aObserverS388S0200000_17.l1;
        InfoStickerModel infoStickerModel = (InfoStickerModel) obj;
        c718650S0u.getClass();
        int iIntValue = interfaceC718640S0t.getOutputSize().getFirst().intValue();
        int iIntValue2 = interfaceC718640S0t.getOutputSize().getSecond().intValue();
        if (c718650S0u.LJJIJ == 6) {
            Pair<Integer, Integer> singleImageSize = interfaceC718640S0t.getSingleImageSize();
            iIntValue = singleImageSize.getFirst().intValue();
            iIntValue2 = singleImageSize.getSecond().intValue();
        } else if (interfaceC718640S0t.isEnableOptimizedRatioMask()) {
            iIntValue2 = (int) (iIntValue / 0.75f);
        }
        c718650S0u.LJIIIIZZ(infoStickerModel, iIntValue, iIntValue2, interfaceC718640S0t);
        C718650S0u.LJIIJ(infoStickerModel, C2268221DjV.LIZ().LJIIZILJ().LJJIIJ());
    }

    public AObserverS388S0200000_17(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
