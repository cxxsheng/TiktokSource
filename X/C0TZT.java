package X;

import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TZT, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TZT implements C0T73 {
    public final PublishCallback LIZ;
    public final Function2<Integer, Boolean, Unit> LIZIZ;
    public C0T5N LIZJ;
    public C0T40 LIZLLL;
    public C764960Tsp LJ;

    /* JADX WARN: Removed duplicated region for block: B:74:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0150 A[LOOP:2: B:76:0x014a->B:78:0x0150, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0195  */
    @Override // X.C0T73
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onEvent(X.AbstractC745520T6d r12) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TZT.onEvent(X.0T6d):void");
    }

    public final void LIZ(float f, Object obj) {
        boolean z;
        int iLIZ = this.LJ.LIZ(f, obj);
        if (iLIZ > 100) {
            iLIZ = 100;
        } else if (iLIZ < 0) {
            return;
        }
        Function2<Integer, Boolean, Unit> function2 = this.LIZIZ;
        Integer numValueOf = Integer.valueOf(iLIZ);
        C0T5N c0t5n = this.LIZJ;
        if (c0t5n != null) {
            z = c0t5n.LIZ;
        } else {
            z = false;
        }
        function2.invoke(numValueOf, Boolean.valueOf(z));
        PublishCallback publishCallback = this.LIZ;
        if (publishCallback != null) {
            publishCallback.onStageUpdateV2(obj.toString(), f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0TZT(ArrayList<C756210Tei> stageOrder, PublishCallback publishCallback, Function2<? super Integer, ? super Boolean, Unit> onProgress) {
        Intrinsics.checkNotNullParameter(stageOrder, "stageOrder");
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        this.LIZ = publishCallback;
        this.LIZIZ = onProgress;
        Iterator<C756210Tei> it = stageOrder.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            i2 += it.next().LIZIZ;
        }
        this.LJ = new C764960Tsp(stageOrder, i2);
        Iterator<C756210Tei> it2 = stageOrder.iterator();
        while (it2.hasNext()) {
            i += it2.next().LIZIZ;
        }
        if (i != 100) {
            C1G59.LJIJ(C0GHI.LIZIZ, "PublishProgressCalculator | sum not 100 size:" + stageOrder.size());
        }
    }
}
