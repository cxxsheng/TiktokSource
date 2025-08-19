package com.bytedance.android.live.effect.composer;

import X.C1435700nM5;
import X.C1435750nMA;
import X.C1435800nMF;
import com.byted.mgl.merge.local.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS125S1000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveComposerNodeListCache {
    public final Lazy LIZ;
    public final List<C1435700nM5> LIZIZ;
    public final List<String> LIZJ;

    public final List<C1435700nM5> LIZ() {
        List<C1435700nM5> list = this.LIZIZ;
        ArrayList arrayList = new ArrayList();
        for (C1435700nM5 c1435700nM5 : list) {
            if (c1435700nM5.LJIIJ) {
                arrayList.add(c1435700nM5);
            }
        }
        return arrayList;
    }

    public LiveComposerNodeListCache(String dbName) {
        Intrinsics.checkNotNullParameter(dbName, "dbName");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS125S1000000_30(dbName, 0));
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayList();
    }

    public final void LIZIZ(C1435700nM5 node) {
        Intrinsics.checkNotNullParameter(node, "node");
        if (((ArrayList) this.LIZIZ).contains(node)) {
            ((ArrayList) this.LIZIZ).remove(node);
        }
        if (((ArrayList) this.LIZJ).contains(node.LIZ)) {
            C1435750nMA c1435750nMA = (C1435750nMA) this.LIZ.getValue();
            c1435750nMA.getClass();
            c1435750nMA.LJFF();
            ArrayList arrayList = (ArrayList) c1435750nMA.a;
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                Object objPrevious = listIterator.previous();
                C1435800nMF c1435800nMF = (C1435800nMF) objPrevious;
                if (Intrinsics.areEqual(c1435800nMF.LIZ.LIZIZ, node.LIZIZ) && c1435800nMF.LIZIZ == 10001) {
                    if (objPrevious != null) {
                        ((ArrayList) c1435750nMA.a).remove(objPrevious);
                    }
                }
            }
            ((ArrayList) c1435750nMA.a).add(new C1435800nMF(node, BuildConfig.VERSION_CODE));
            ArrayList arrayList2 = (ArrayList) c1435750nMA.a;
            ListIterator listIterator2 = arrayList2.listIterator(arrayList2.size());
            while (listIterator2.hasPrevious()) {
                Object objPrevious2 = listIterator2.previous();
                C1435800nMF c1435800nMF2 = (C1435800nMF) objPrevious2;
                if (Intrinsics.areEqual(c1435800nMF2.LIZ.LIZIZ, node.LIZIZ) && c1435800nMF2.LIZIZ == 10003) {
                    if (objPrevious2 != null) {
                        ((ArrayList) c1435750nMA.a).remove(objPrevious2);
                        return;
                    }
                    return;
                }
            }
        }
    }
}
