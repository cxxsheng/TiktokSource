package X;

import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XvL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C868440XvL extends QViewModel {
    public static final /* synthetic */ int e = 0;
    public final QLiveData<Boolean> a = C0Y5K.LIZ();
    public final QLiveData<InterfaceC861170Xjc> b = C0Y5K.LIZ();
    public final Set<Runnable> c = new HashSet();
    public final boolean d = C230500o0.LIZ;

    public final void Zk1() {
        Iterator it = ((HashSet) this.c).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((HashSet) this.c).clear();
    }

    public final void Yk1(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (this.d) {
            runnable.run();
        } else {
            ((HashSet) this.c).add(runnable);
        }
    }
}
