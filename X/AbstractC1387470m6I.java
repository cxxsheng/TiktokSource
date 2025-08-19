package X;

import com.ss.android.ugc.aweme.services.social.memories.sharememories.Memory;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.MemoryType;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.coroutines.Continuation;

/* renamed from: X.0m6I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1387470m6I {
    public final CopyOnWriteArrayList<InterfaceC1387650m6a<? extends Memory>> LIZ = new CopyOnWriteArrayList<>();

    public abstract void LIZ(List<? extends MemoryType> list);

    public abstract boolean LIZIZ();

    public abstract boolean LIZJ(MemoryType memoryType);

    public abstract Object LIZLLL(int i, Continuation<? super Pair<Integer, ? extends List<? extends Memory>>> continuation);

    public abstract void LJ(List<? extends MemoryType> list);

    public abstract Long LJI(MemoryType memoryType);

    public void LJFF() {
        Iterator<InterfaceC1387650m6a<? extends Memory>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
    }
}
