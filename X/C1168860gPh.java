package X;

import com.ss.android.ugc.aweme.search.tasks.RunMode;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gPh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168860gPh {
    public final C0ZC8 LIZ;
    public final InterfaceC1168880gPj LIZIZ;
    public final LinkedList<C1168870gPi> LIZJ;
    public C1168870gPi LIZLLL;

    public final void LIZ() {
        LIZIZ();
        this.LIZIZ.LIZIZ(new C1169930gRQ(this.LIZ, this.LIZJ));
    }

    public final void LIZIZ() {
        this.LIZJ.add(this.LIZLLL);
        this.LIZLLL = new C1168870gPi(RunMode.PARALLEL);
    }

    public final void LIZJ(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LIZIZ();
        ArrayList arrayList = new ArrayList();
        block.invoke(arrayList);
        this.LIZJ.add(new C1168870gPi(arrayList, RunMode.PARALLEL));
    }

    public final void LIZLLL(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LIZIZ();
        ArrayList arrayList = new ArrayList();
        block.invoke(arrayList);
        this.LIZJ.add(new C1168870gPi(arrayList, RunMode.SERIAL));
    }

    public C1168860gPh(C0ZC8 scene, InterfaceC1168880gPj ts) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(ts, "ts");
        this.LIZ = scene;
        this.LIZIZ = ts;
        this.LIZJ = new LinkedList<>();
        this.LIZLLL = new C1168870gPi(RunMode.PARALLEL);
    }
}
