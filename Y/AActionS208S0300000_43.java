package Y;

import X.C1627510sLS;
import X.C17A1;
import X.C183R;
import X.C183S;
import X.C20868716eg;
import X.C210139175a;
import X.InterfaceC20896516jA;
import X.InterfaceC20996416zH;
import com.bytedance.android.live.revlink.impl.behavior.IvPkId;
import com.bytedance.android.live.revlink.impl.behavior.PkPanelType;
import com.bytedance.android.live.revlink.impl.behavior.ToolbarPkIdleHolder;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import kotlin.jvm.functions.Function0;

/* loaded from: classes39.dex */
public class AActionS208S0300000_43 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public static final void run$0(AActionS208S0300000_43 aActionS208S0300000_43) {
        C1627510sLS c1627510sLS;
        C183R c183rRemove;
        Disposable disposable;
        C183S c183s = (C183S) aActionS208S0300000_43.l0;
        Object obj = aActionS208S0300000_43.l1;
        C1627510sLS c1627510sLS2 = (C1627510sLS) aActionS208S0300000_43.l2;
        synchronized (c183s) {
            C183R c183r = c183s.LIZ.get(obj);
            if (c183r != null) {
                c1627510sLS = c183r.LIZ;
            } else {
                c1627510sLS = null;
            }
            if (c1627510sLS == c1627510sLS2 && (c183rRemove = c183s.LIZ.remove(obj)) != null && (disposable = c183rRemove.LIZIZ) != null) {
                disposable.dispose();
            }
        }
    }

    public static final void run$1(AActionS208S0300000_43 aActionS208S0300000_43) {
        NextLiveData<String> nextLiveDataCt0;
        NextLiveData<Integer> nextLiveDataMV;
        int i;
        PkPanelType pkPanelType = (PkPanelType) aActionS208S0300000_43.l0;
        ToolbarPkIdleHolder toolbarPkIdleHolder = (ToolbarPkIdleHolder) aActionS208S0300000_43.l1;
        Function0 function0 = (Function0) aActionS208S0300000_43.l2;
        InterfaceC20896516jA interfaceC20896516jALIZ = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ != null && (nextLiveDataMV = interfaceC20896516jALIZ.MV()) != null) {
            if (pkPanelType == PkPanelType.PK) {
                i = 2;
            } else {
                i = 1;
            }
            nextLiveDataMV.setValue(i);
        }
        InterfaceC20996416zH interfaceC20996416zHLIZ = C210139175a.LIZ();
        toolbarPkIdleHolder.LIZ.getClass();
        interfaceC20996416zHLIZ.LJIIIIZZ(C17A1.LJ(pkPanelType));
        InterfaceC20896516jA interfaceC20896516jALIZ2 = C20868716eg.LIZ();
        if (interfaceC20896516jALIZ2 != null && (nextLiveDataCt0 = interfaceC20896516jALIZ2.Ct0()) != null) {
            toolbarPkIdleHolder.LIZ.getClass();
            nextLiveDataCt0.setValue(C17A1.LJFF(pkPanelType));
        }
        toolbarPkIdleHolder.LIZLLL(pkPanelType, IvPkId.MAIN, true);
        function0.invoke();
        toolbarPkIdleHolder.LJ.clear();
    }

    public AActionS208S0300000_43(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
