package com.bytedance.android.live.revlink.link.domain.anchorimpl;

import X.AbstractC20975316vs;
import X.C20900316jm;
import X.C20913116lq;
import X.C20953416sL;
import X.C20953616sN;
import X.C20954816sZ;
import X.C20954916sa;
import X.C20976116w0;
import X.C20976516w4;
import X.C20977516wE;
import X.C20996216zF;
import X.InterfaceC20889516i2;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20908316l4;
import X.InterfaceC20913416lt;
import Y.AObjectS521S0100000_43;
import android.graphics.RectF;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RenderControl implements InterfaceC20889516i2 {
    public final InterfaceC20908316l4 a;
    public final InterfaceC20900716jq b;
    public final Lazy c;

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.b;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.b;
    }

    public RenderControl(InterfaceC20908316l4 frameRenderService, InterfaceC20900716jq context) {
        Intrinsics.checkNotNullParameter(frameRenderService, "frameRenderService");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = frameRenderService;
        this.b = context;
        this.c = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 238));
    }

    public final void LIZ(List<? extends InterfaceC20913416lt> mics, C20977516wE layoutFrame) {
        boolean z;
        RectF rectF;
        int i;
        int i2;
        String key;
        C20953416sL c20953416sLLLLLLIL;
        C20953416sL c20953416sLLLLLLIL2;
        Intrinsics.checkNotNullParameter(mics, "mics");
        Intrinsics.checkNotNullParameter(layoutFrame, "layoutFrame");
        AbstractC20975316vs abstractC20975316vs = layoutFrame.LJFF;
        if (FoldScreenUtils.LJFF() && FoldScreenUtils.LIZ() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mics, 10));
            Iterator<? extends InterfaceC20913416lt> it = mics.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().LIZJ());
            }
            rectF = C20976516w4.LIZJ(arrayList);
        } else {
            Pair<Integer, Integer> pairLIZIZ = C20900316jm.LJJIII(this).LIZIZ(abstractC20975316vs);
            rectF = new RectF(0.0f, 0.0f, pairLIZIZ.getFirst().intValue(), pairLIZIZ.getSecond().intValue());
        }
        if (rectF.width() != 0.0f && rectF.height() != 0.0f) {
            int size = ((ArrayList) mics).size();
            InterfaceC20901816k1 interfaceC20901816k1 = C20900316jm.LJJIII(this).LIZJ;
            if (interfaceC20901816k1 != null && (c20953416sLLLLLLIL2 = interfaceC20901816k1.LLLLLIL()) != null) {
                c20953416sLLLLLLIL2.Gj0();
            }
            C20954916sa c20954916sa = layoutFrame.LJII;
            if (c20954916sa != null) {
                i = c20954916sa.LIZIZ;
                i2 = c20954916sa.LIZ;
            } else {
                i = 0;
                i2 = 0;
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mics, 10));
            for (InterfaceC20913416lt interfaceC20913416lt : mics) {
                String str = interfaceC20913416lt.LIZJ().LIZ;
                C20954816sZ c20954816sZLIZJ = interfaceC20913416lt.LIZJ();
                Intrinsics.checkNotNullParameter(c20954816sZLIZJ, "<this>");
                RectF rectF2 = new RectF(c20954816sZLIZJ.LIZIZ, c20954816sZLIZJ.LIZJ, r1 + c20954816sZLIZJ.LIZLLL, r6 + c20954816sZLIZJ.LJ);
                float f = i;
                RectF rectF3 = new RectF(((rectF2.left - rectF.left) - i2) / rectF.width(), ((rectF2.top - rectF.top) - f) / rectF.height(), (rectF2.right - rectF.left) / rectF.width(), ((rectF2.bottom - rectF.top) - f) / rectF.height());
                if (Intrinsics.areEqual(str, this.b.Gc1())) {
                    key = C20900316jm.LJJIII(this).LIZ();
                } else {
                    key = str;
                }
                C20953616sN c20953616sNLJJIII = C20900316jm.LJJIII(this);
                c20953616sNLJJIII.getClass();
                Intrinsics.checkNotNullParameter(key, "key");
                InterfaceC20901816k1 interfaceC20901816k12 = c20953616sNLJJIII.LIZJ;
                if (interfaceC20901816k12 != null && (c20953416sLLLLLLIL = interfaceC20901816k12.LLLLLIL()) != null) {
                    c20953416sLLLLLLIL.LH(key, rectF3);
                }
                arrayList2.add(new C20996216zF(str, interfaceC20913416lt.LIZJ().LJIIIIZZ, rectF2, rectF3, interfaceC20913416lt.LIZJ().LJI, new RenderControl$updateRender$renderStates$1$1(new C20913116lq(interfaceC20913416lt, this.b, size))));
            }
            if (arrayList2.size() <= 1) {
                this.a.LIZLLL(CollectionsKt__CollectionsJVMKt.listOf(this.c.getValue()), false);
            }
            this.a.LIZLLL(arrayList2, abstractC20975316vs instanceof C20976116w0);
            C20953416sL c20953416sLLJJLJ = C20900316jm.LJJLJ(this);
            if (c20953416sLLJJLJ != null) {
                c20953416sLLJJLJ.mD();
            }
        }
    }
}
