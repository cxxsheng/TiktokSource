package X;

import com.bytedance.android.format.player.task.PlayerTaskQueue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E1o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2278851E1o {
    public final List<AbstractC2278851E1o> LIZ = new ArrayList();
    public boolean LIZIZ;
    public PlayerTaskQueue LIZJ;

    public void LIZLLL(int i) {
    }

    public void LJ() {
    }

    public void LJI() {
    }

    public abstract void LJII();

    public boolean LIZIZ() {
        return this.LIZIZ;
    }

    public void LJFF() {
        this.LIZIZ = false;
        this.LIZJ = null;
    }

    public final boolean LIZJ() {
        if (!((ArrayList) this.LIZ).isEmpty()) {
            List<AbstractC2278851E1o> list = this.LIZ;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<AbstractC2278851E1o> it = list.iterator();
                while (it.hasNext()) {
                    if (!it.next().LIZIZ()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final void LIZ(AbstractC2278851E1o task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ((ArrayList) this.LIZ).add(task);
    }
}
