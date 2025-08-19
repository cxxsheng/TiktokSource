package X;

import Y.AObserverS240S0100000_8;
import com.bytedance.kmp.live.ug.livetab.experiment.LiveTabSkyLightTopLabelConfig;
import com.bytedance.kmp.live.ug.livetab.experiment.LiveTabSkyLightTopLabelSetting;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveTabSkylightEnvironment;
import com.bytedance.kmp.live.ug.livetab.skylight.util.KMPLiveTabMobHelper;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0EvU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384410EvU extends AbstractC384490Evc {
    public final MutableStateFlow<C384430EvW> LIZIZ;
    public final C384470Eva LIZJ;
    public boolean LIZLLL;
    public C384350EvO LJ;
    public boolean LJFF;
    public boolean LJI;

    @Override // X.AbstractC384500Evd
    public final String LIZ() {
        return "TopAreaViewModel";
    }

    public final void LJI() {
        if (!Intrinsics.areEqual(this.LIZJ.LJ.getValue(), Boolean.FALSE)) {
            return;
        }
        KMPLiveTabMobHelper.LJII("my_history_live_top");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C384410EvU(C384470Eva context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = StateFlowKt.MutableStateFlow(new C384430EvW(null));
        this.LJFF = true;
        this.LJI = true;
        AObserverS240S0100000_8 aObserverS240S0100000_8 = new AObserverS240S0100000_8(this, 6);
        this.LIZJ = context;
        context.LJ.observeForever(aObserverS240S0100000_8);
    }

    @Override // X.AbstractC384490Evc
    public final void LJ(boolean z) {
        boolean zLIZJ;
        InterfaceC384360EvP interfaceC384360EvP;
        if (this.LJI) {
            this.LJI = false;
            return;
        }
        LiveTabSkylightEnvironment liveTabSkylightEnvironment = this.LIZJ.LIZIZ;
        if (liveTabSkylightEnvironment != null && (interfaceC384360EvP = liveTabSkylightEnvironment.LIZIZ) != null) {
            zLIZJ = interfaceC384360EvP.LIZJ();
        } else {
            zLIZJ = false;
        }
        if (zLIZJ != this.LIZLLL) {
            this.LIZLLL = zLIZJ;
            C384350EvO c384350EvO = this.LJ;
            if (c384350EvO != null) {
                LJII(c384350EvO, false);
            }
        }
        if (z) {
            LJI();
        }
    }

    public final void LJII(C384350EvO data, boolean z) {
        boolean zLIZJ;
        LiveTabSkyLightTopLabelConfig liveTabSkyLightTopLabelConfigLIZ;
        String str;
        LiveTabSkyLightTopLabelConfig liveTabSkyLightTopLabelConfigLIZ2;
        C384430EvW value;
        C384420EvV c384420EvV;
        boolean z2;
        LiveTabSkyLightTopLabelConfig liveTabSkyLightTopLabelConfigLIZ3;
        InterfaceC384360EvP interfaceC384360EvP;
        Intrinsics.checkNotNullParameter(data, "data");
        LiveTabSkyLightTopLabelConfig liveTabSkyLightTopLabelConfigLIZ4 = LiveTabSkyLightTopLabelSetting.LIZ();
        if (liveTabSkyLightTopLabelConfigLIZ4 != null && liveTabSkyLightTopLabelConfigLIZ4.LIZ) {
            LiveTabSkylightEnvironment liveTabSkylightEnvironment = this.LIZJ.LIZIZ;
            if (liveTabSkylightEnvironment != null && (interfaceC384360EvP = liveTabSkylightEnvironment.LIZIZ) != null) {
                zLIZJ = interfaceC384360EvP.LIZJ();
            } else {
                zLIZJ = false;
            }
            this.LIZLLL = zLIZJ;
            this.LJ = data;
            if (data.LIZ != 0 ? zLIZJ ? (liveTabSkyLightTopLabelConfigLIZ = LiveTabSkyLightTopLabelSetting.LIZ()) == null || (str = liveTabSkyLightTopLabelConfigLIZ.LIZIZ) == null : (liveTabSkyLightTopLabelConfigLIZ2 = LiveTabSkyLightTopLabelSetting.LIZ()) == null || (str = liveTabSkyLightTopLabelConfigLIZ2.LIZJ) == null : (liveTabSkyLightTopLabelConfigLIZ3 = LiveTabSkyLightTopLabelSetting.LIZ()) == null || (str = liveTabSkyLightTopLabelConfigLIZ3.LIZLLL) == null) {
                str = "";
            }
            Pair pair = TuplesKt.to(data.LIZIZ, data.LIZJ);
            MutableStateFlow<C384430EvW> mutableStateFlow = this.LIZIZ;
            do {
                value = mutableStateFlow.getValue();
                C384430EvW value2 = this.LIZIZ.getValue();
                String str2 = (String) pair.getFirst();
                String str3 = (String) pair.getSecond();
                if (data.LIZ != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c384420EvV = new C384420EvV(str, str2, str3, z2);
                value2.getClass();
            } while (!mutableStateFlow.compareAndSet(value, new C384430EvW(c384420EvV)));
            if (z) {
                LJI();
            }
        }
    }
}
