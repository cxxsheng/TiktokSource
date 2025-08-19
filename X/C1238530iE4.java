package X;

import com.ss.android.ugc.aweme.lego.utils.LazyInitUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0iE4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238530iE4 implements InterfaceC1238550iE6 {
    public static final C1238530iE4 LIZ = new C1238530iE4();
    public static final AtomicInteger LIZIZ = new AtomicInteger(0);
    public static final CopyOnWriteArrayList<InterfaceC1238550iE6> LIZJ = new CopyOnWriteArrayList<>();

    @Override // X.InterfaceC1238550iE6
    public final boolean LIZ() {
        System.currentTimeMillis();
        AtomicInteger atomicInteger = LIZIZ;
        if (atomicInteger.get() < 2) {
            LazyInitUtils.initValueSafe(atomicInteger, RunnableC1238540iE5.a);
        }
        Iterator<InterfaceC1238550iE6> it = LIZJ.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (it.next().LIZ()) {
                z = true;
            }
        }
        return z;
    }
}
