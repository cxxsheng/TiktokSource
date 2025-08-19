package X;

import com.bytedance.android.live.v2.Bridge;
import com.bytedance.android.live.v2.StrategyType;
import com.bytedance.rts.foundation.RTSStringKt;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aj1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950200aj1 {
    public final String LIZ;
    public final String LIZIZ;
    public ArrayList<C950170aiy> LIZJ;
    public ArrayList<C950190aj0> LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final int LJI;
    public final StrategyType LJII;
    public final boolean LJIIIIZZ;
    public final String LJIIIZ;
    public final boolean LJIIJ;
    public long LJIIJJI;

    public final ArrayList<C950170aiy> LIZ() {
        ArrayList<C950170aiy> arrayList = this.LIZJ;
        if (arrayList != null) {
            return arrayList;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fa_list");
        return null;
    }

    public C950200aj1(C950180aiz strategy, String sid, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(sid, "sid");
        this.LIZ = "";
        this.LIZIZ = "";
        this.LJ = "";
        this.LJII = StrategyType.Online;
        this.LIZ = strategy.LIZ;
        this.LIZIZ = sid;
        ArrayList<C950170aiy> arrayList = strategy.LIZIZ;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fa_list");
            arrayList = null;
        }
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.LIZJ = arrayList;
        ArrayList<C950190aj0> arrayList2 = strategy.LIZJ;
        if (arrayList2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ch_list");
            arrayList2 = null;
        }
        Intrinsics.checkNotNullParameter(arrayList2, "<set-?>");
        this.LIZLLL = arrayList2;
        this.LJ = strategy.LIZLLL;
        this.LJFF = strategy.LJ;
        this.LJI = strategy.LJFF;
        String str = strategy.LJI;
        if (str != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LJIIIIZZ = z2;
        this.LJIIIZ = str;
        int i = 0;
        while (true) {
            ArrayList<C950190aj0> arrayList3 = strategy.LIZJ;
            if (arrayList3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ch_list");
                arrayList3 = null;
            }
            if (i >= C948920agx.LJ(arrayList3)) {
                break;
            }
            ArrayList<C950190aj0> arrayList4 = strategy.LIZJ;
            if (arrayList4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ch_list");
                arrayList4 = null;
            }
            C950190aj0 c950190aj0 = arrayList4.get(i);
            Intrinsics.checkNotNullExpressionValue(c950190aj0, "get(...)");
            if (c950190aj0.LJI == 1) {
                this.LJIIJ = true;
                break;
            }
            i++;
        }
        if (z) {
            this.LJII = StrategyType.Online;
            return;
        }
        if (this.LJIIIIZZ) {
            Bridge bridge = Bridge.LIZIZ;
            String key = strategy.LJI;
            Intrinsics.checkNotNull(key);
            Intrinsics.checkNotNullParameter(key, "key");
            InterfaceC950150aiw interfaceC950150aiw = bridge.LIZ;
            Intrinsics.checkNotNull(interfaceC950150aiw);
            Boolean boolLIZIZ = interfaceC950150aiw.LIZIZ(key, false);
            if (boolLIZIZ != null && boolLIZIZ.booleanValue()) {
                this.LJII = StrategyType.ControlGroup;
                return;
            } else {
                this.LJII = StrategyType.ExperimentalGroup;
                return;
            }
        }
        if (RTSStringKt.includes(0, this.LIZ, "mock")) {
            this.LJII = StrategyType.ControlGroup;
        } else {
            this.LJII = StrategyType.ExperimentalGroup;
        }
    }
}
