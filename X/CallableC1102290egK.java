package X;

import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;

/* renamed from: X.0egK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class CallableC1102290egK<V> implements Callable {
    public final /* synthetic */ C1107010enw a;
    public final /* synthetic */ String b;

    public CallableC1102290egK(C1107010enw c1107010enw, String str) {
        this.a = c1107010enw;
        this.b = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        CopyOnWriteArrayList<InterfaceC1102280egJ> copyOnWriteArrayList = this.a.g;
        String str = this.b;
        Iterator<InterfaceC1102280egJ> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            it.next().onComplete(str);
        }
        return Unit.INSTANCE;
    }
}
