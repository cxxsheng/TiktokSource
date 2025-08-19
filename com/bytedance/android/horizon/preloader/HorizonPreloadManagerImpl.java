package com.bytedance.android.horizon.preloader;

import X.AbstractC1663820tI1;
import X.AbstractC1664000tIJ;
import X.C1664010tIK;
import X.C1664040tIN;
import X.InterfaceC1661330tE0;
import X.InterfaceC1664060tIP;
import X.RunnableC1664030tIM;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.util.HorizonExecutors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonPreloadManagerImpl extends AbstractC1664000tIJ {
    public static final CopyOnWriteArraySet<Integer> LJII = new CopyOnWriteArraySet<>();
    public static final CopyOnWriteArraySet<Integer> LJIIIIZZ = new CopyOnWriteArraySet<>();
    public static final CopyOnWriteArraySet<Integer> LJIIIZ = new CopyOnWriteArraySet<>();
    public final List<HorizonStruct> LIZJ;
    public final C1664010tIK LIZLLL;
    public int LJ;
    public final Context LJFF;
    public final CopyOnWriteArrayList<C1664040tIN> LJI;

    @Override // X.AbstractC1664000tIJ
    public final void LIZIZ() {
    }

    @Override // X.AbstractC1664000tIJ
    public final void LIZJ() {
    }

    @Override // X.AbstractC1664000tIJ
    public final void LIZ() {
        this.LJ = -1;
        this.LJI.clear();
    }

    @Override // X.AbstractC1664000tIJ
    public final void LIZLLL(int i) {
        if (i == this.LJ) {
            return;
        }
        this.LJ = i;
        LJFF(i);
    }

    @Override // X.AbstractC1664000tIJ
    public final void LJ(List<? extends HorizonStruct> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ((ArrayList) this.LIZJ).clear();
        ((ArrayList) this.LIZJ).addAll(list);
        LJFF(this.LJ);
    }

    public final void LJFF(int i) {
        C1664010tIK c1664010tIK = this.LIZLLL;
        if (c1664010tIK == null) {
            return;
        }
        if (i == -1) {
            LJII(0, c1664010tIK.LIZ, false, AFLambdaS391S0000000_33.get$arr$(17));
            LJII(0, this.LIZLLL.LJ, false, AFLambdaS391S0000000_33.get$arr$(18));
        } else {
            int i2 = i + 1;
            LJII(i2, c1664010tIK.LIZIZ + i + 1, false, AFLambdaS391S0000000_33.get$arr$(19));
            LJII(i - this.LIZLLL.LIZJ, i, true, AFLambdaS391S0000000_33.get$arr$(20));
            LJII(i2, i + this.LIZLLL.LJFF + 1, false, AFLambdaS391S0000000_33.get$arr$(21));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizonPreloadManagerImpl(HorizonParams horizonParams, List<? extends InterfaceC1664060tIP> providers) {
        super(horizonParams, providers);
        Intrinsics.checkNotNullParameter(horizonParams, "horizonParams");
        Intrinsics.checkNotNullParameter(providers, "providers");
        this.LIZJ = new ArrayList();
        this.LIZLLL = horizonParams.LIZIZ().LJJIJIIJI;
        this.LJ = -1;
        Context context = horizonParams.LIZIZ;
        if (context == null) {
            Fragment fragment = horizonParams.getFragment();
            if (fragment != null) {
                context = fragment.getContext();
            } else {
                context = null;
            }
        }
        this.LJFF = context;
        this.LJI = new CopyOnWriteArrayList<>();
    }

    public final void LJI(int i, Function1<? super AbstractC1663820tI1, Boolean> function1) {
        Object next;
        AbstractC1663820tI1 abstractC1663820tI1LIZLLL;
        HorizonStruct horizonStruct = (HorizonStruct) ((ArrayList) this.LIZJ).get(i);
        int iHashCode = horizonStruct.hashCode();
        CopyOnWriteArraySet<Integer> copyOnWriteArraySet = LJIIIIZZ;
        if (!copyOnWriteArraySet.contains(Integer.valueOf(iHashCode)) && !LJII.contains(Integer.valueOf(iHashCode)) && !LJIIIZ.contains(Integer.valueOf(iHashCode))) {
            CopyOnWriteArraySet<Integer> copyOnWriteArraySet2 = LJII;
            Iterator<T> it = this.LIZIZ.iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            } while (!((InterfaceC1664060tIP) next).LIZJ(horizonStruct, i, this.LIZ));
            InterfaceC1664060tIP interfaceC1664060tIP = (InterfaceC1664060tIP) next;
            if (interfaceC1664060tIP != null && (abstractC1663820tI1LIZLLL = interfaceC1664060tIP.LIZLLL(horizonStruct, this.LIZ)) != null) {
                if (!function1.invoke(abstractC1663820tI1LIZLLL).booleanValue()) {
                    return;
                }
                Iterator it2 = ((ArrayList) this.LIZ.LIZIZ().LJJIJ.LJFF).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1661330tE0) it2.next()).LJIILLIIL(abstractC1663820tI1LIZLLL);
                }
                copyOnWriteArraySet2.add(Integer.valueOf(iHashCode));
                HorizonExecutors.LJFF.execute(new C1664040tIN(horizonStruct, abstractC1663820tI1LIZLLL, new RunnableC1664030tIM(this, copyOnWriteArraySet2, iHashCode, copyOnWriteArraySet, abstractC1663820tI1LIZLLL)).LIZ);
                return;
            }
            LJIIIZ.add(Integer.valueOf(iHashCode));
        }
    }

    public final void LJII(int i, int i2, boolean z, Function1<? super AbstractC1663820tI1, Boolean> function1) {
        int iMax;
        int iMin;
        if (i >= ((ArrayList) this.LIZJ).size() || i2 <= 0 || (iMin = Math.min(i2, ((ArrayList) this.LIZJ).size())) <= (iMax = Math.max(0, i))) {
            return;
        }
        if (z) {
            int i3 = iMin - 1;
            if (i3 < iMax) {
                return;
            }
            while (true) {
                LJI(i3, function1);
                if (i3 != iMax) {
                    i3--;
                } else {
                    return;
                }
            }
        } else {
            while (iMax < iMin) {
                LJI(iMax, function1);
                iMax++;
            }
        }
    }
}
