package X;

import com.bytedance.locallife.pdp.container.view.lynx.LynxLoader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Up, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20825616Up {
    public final List<Pair<C20825816Ur, LynxLoader>> LIZ = new ArrayList();
    public final List<Pair<C20825816Ur, LynxLoader>> LIZIZ = new ArrayList();
    public final List<C20825816Ur> LIZJ = new ArrayList();
    public final List<String> LIZLLL = new ArrayList();

    public final void LIZ() {
        ((ArrayList) this.LIZLLL).clear();
        Iterator<Pair<C20825816Ur, LynxLoader>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().getSecond().cancel();
        }
        Iterator<Pair<C20825816Ur, LynxLoader>> it2 = this.LIZIZ.iterator();
        while (it2.hasNext()) {
            it2.next().getSecond().cancel();
        }
        ((ArrayList) this.LIZIZ).clear();
        ((ArrayList) this.LIZ).clear();
        ((ArrayList) this.LIZJ).clear();
    }

    public final void LIZIZ(C20825816Ur task, LynxLoader loader) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(loader, "loader");
        ((ArrayList) this.LIZ).remove(new Pair(task, loader));
        ((ArrayList) this.LIZIZ).remove(new Pair(task, loader));
    }
}
