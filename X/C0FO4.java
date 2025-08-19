package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* renamed from: X.0FO4, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FO4 {
    public final Object LIZ = new Object();
    public List<Continuation<Unit>> LIZIZ = new ArrayList();
    public List<Continuation<Unit>> LIZJ = new ArrayList();
    public boolean LIZLLL = true;

    public final boolean LIZ() {
        boolean z;
        synchronized (this.LIZ) {
            z = this.LIZLLL;
        }
        return z;
    }
}
