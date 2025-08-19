package com.bytedance.android.livesdk.ktvimpl.base.lyricmodule;

import X.AbstractC654000PeF;
import X.C0PYK;
import X.C269880Ab9;
import X.C652880PcR;
import X.C656730Pie;
import X.InterfaceC1445140nbJ;
import X.InterfaceC653610Pdc;
import X.InterfaceC656740Pif;
import X.InterfaceC656760Pih;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public abstract class AbsLyricService implements InterfaceC653610Pdc {
    public final AbstractC654000PeF LIZIZ;
    public final InterfaceC656760Pih LIZJ;
    public final InterfaceC656740Pif LIZLLL;
    public C656730Pie LJ;
    public C0PYK LJFF;
    public final Function1<? super Long, Boolean> LJI;

    @Override // X.InterfaceC653610Pdc
    public void reset() {
        this.LIZLLL.clear();
        this.LIZJ.clear();
    }

    @Override // X.InterfaceC653610Pdc
    public void LJIILL(C656730Pie request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (request.LIZ == null) {
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepareShow fail, url is null");
            sb.append(", invoke class :");
            sb.append(AbsLyricService.class.getSimpleName());
            ALogger.e(strLIZIZ, StringBuilderCache.release(sb));
        }
        this.LJ = request;
        ALambdaS488S0200000_15 aLambdaS488S0200000_15 = new ALambdaS488S0200000_15(this, request, 83);
        String str = request.LIZLLL;
        boolean z = false;
        if (str != null && str.length() > 0) {
            z = true;
        }
        String str2 = "";
        if (z) {
            InterfaceC656760Pih interfaceC656760Pih = this.LIZJ;
            long j = request.LIZIZ;
            int i = request.LIZJ;
            String str3 = request.LIZLLL;
            if (str3 != null) {
                str2 = str3;
            }
            C0PYK c0pykLIZIZ = interfaceC656760Pih.LIZIZ(i, j, str2);
            if (c0pykLIZIZ != null) {
                aLambdaS488S0200000_15.invoke(c0pykLIZIZ);
                return;
            }
            return;
        }
        InterfaceC656760Pih interfaceC656760Pih2 = this.LIZJ;
        String str4 = request.LIZ;
        if (str4 == null) {
            str4 = "";
        }
        interfaceC656760Pih2.LIZ(request.LIZJ, str4, request.LIZIZ, new ALambdaS899S0100000_15(aLambdaS488S0200000_15, (Function1<? super InterfaceC1445140nbJ, Unit>) 464));
    }

    @Override // X.InterfaceC653610Pdc
    public void LJIIIIZZ(long j, boolean z, Boolean bool) {
        this.LIZLLL.LIZIZ(j);
    }

    public AbsLyricService(AbstractC654000PeF displayConfig, InterfaceC656760Pih resourceManager, InterfaceC656740Pif displayModel) {
        Intrinsics.checkNotNullParameter(displayConfig, "displayConfig");
        Intrinsics.checkNotNullParameter(resourceManager, "resourceManager");
        Intrinsics.checkNotNullParameter(displayModel, "displayModel");
        this.LIZIZ = displayConfig;
        this.LIZJ = resourceManager;
        this.LIZLLL = displayModel;
        this.LJI = new ALambdaS899S0100000_15(this, 463);
    }

    public static List LJIJ(long j, long j2, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C652880PcR c652880PcR = (C652880PcR) it.next();
            long j3 = c652880PcR.LIZIZ;
            if (j3 <= j || c652880PcR.LIZJ >= j2) {
                long j4 = c652880PcR.LIZJ;
                if ((j4 <= j || j3 >= j) && (j3 >= j2 || j4 <= j2)) {
                }
            }
            arrayList.add(c652880PcR);
        }
        return arrayList;
    }
}
