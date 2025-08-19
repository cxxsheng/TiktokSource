package X;

import android.animation.TimeInterpolator;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;

/* renamed from: X.1HtA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2376131HtA implements Cloneable {
    public ArrayList<InterfaceC2376201HtH> a;
    public ArrayList<Object> b;

    public abstract boolean LIZJ();

    public void LJII() {
    }

    public abstract AbstractC2376131HtA LJIIIIZZ(long j);

    public abstract void LJIIIZ(TimeInterpolator timeInterpolator);

    public synchronized void LJIIJJI() {
    }

    public synchronized void cancel() {
    }

    @Override // 
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public AbstractC2376131HtA clone() {
        try {
            AbstractC2376131HtA abstractC2376131HtA = (AbstractC2376131HtA) super.clone();
            if (this.a != null) {
                abstractC2376131HtA.a = new ArrayList<>(this.a);
            }
            if (this.b != null) {
                abstractC2376131HtA.b = new ArrayList<>(this.b);
            }
            return abstractC2376131HtA;
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.can.gl.ani.gla1", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            throw new AssertionError();
        }
    }

    public final void LIZ(InterfaceC2376201HtH interfaceC2376201HtH) {
        if (this.a == null) {
            this.a = new ArrayList<>();
        }
        this.a.add(interfaceC2376201HtH);
    }

    public final synchronized void LJFF(InterfaceC2376201HtH interfaceC2376201HtH) {
        ArrayList<InterfaceC2376201HtH> arrayList = this.a;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(interfaceC2376201HtH);
        if (this.a.size() == 0) {
            this.a = null;
        }
    }
}
