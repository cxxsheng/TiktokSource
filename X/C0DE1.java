package X;

import android.os.Looper;
import android.os.MessageQueue;
import java.util.LinkedList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DE1, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DE1<T> {
    public final Function0<T> LIZ;
    public int LIZIZ;
    public final LinkedList<T> LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public final C0DE0 LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0DE0] */
    public C0DE1(Function0<? extends T> creator, int i) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        this.LIZ = creator;
        this.LIZIZ = i;
        this.LIZJ = new LinkedList<>();
        this.LJFF = new MessageQueue.IdleHandler(this) { // from class: X.0DE0
            public final /* synthetic */ C0DE1<T> LIZ;

            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                C0DE1<T> c0de1 = this.LIZ;
                if (c0de1.LIZLLL < c0de1.LIZIZ && c0de1.LJ) {
                    this.LIZ.LIZJ.add(c0de1.LIZ.invoke());
                    this.LIZ.LIZLLL++;
                    Looper.myQueue().addIdleHandler(this);
                    return false;
                }
                c0de1.LJ = false;
                return false;
            }

            {
                this.LIZ = this;
            }
        };
    }
}
