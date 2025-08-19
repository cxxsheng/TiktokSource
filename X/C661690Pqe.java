package X;

import android.graphics.Canvas;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pqe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C661690Pqe implements InterfaceC661910Pr0 {
    public final CopyOnWriteArrayList<C661820Pqr> LIZ;
    public final CopyOnWriteArrayList<C661820Pqr> LIZIZ;

    public final void LIZIZ() {
        this.LIZ.clear();
        this.LIZIZ.clear();
    }

    public final void LIZJ() {
        Iterator<C661820Pqr> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
        Iterator<C661820Pqr> it2 = this.LIZIZ.iterator();
        while (it2.hasNext()) {
            it2.next().LIZJ();
        }
    }

    public C661690Pqe(int i) {
        CopyOnWriteArrayList<C661820Pqr> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        for (int i2 = 0; i2 < i; i2++) {
            copyOnWriteArrayList.add(new C661820Pqr());
        }
        this.LIZ = copyOnWriteArrayList;
        this.LIZIZ = new CopyOnWriteArrayList<>();
    }

    @Override // X.InterfaceC661910Pr0
    public final void LIZ(C661820Pqr particle) {
        Intrinsics.checkNotNullParameter(particle, "particle");
        if (this.LIZIZ.remove(particle)) {
            particle.LJI = false;
            this.LIZ.add(particle);
        }
    }

    public final void LIZLLL(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Iterator<C661820Pqr> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().LIZIZ(canvas);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.ktv14", "odra", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
