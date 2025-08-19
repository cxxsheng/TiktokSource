package X;

import com.ss.ttvideoengine.utils.Error;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IKF, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IKF implements InterfaceC468880IKd {
    public final List<InterfaceC468880IKd> LIZ = new CopyOnWriteArrayList();

    @Override // X.InterfaceC468880IKd
    public final void LIZ() {
        Iterator<InterfaceC468880IKd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.InterfaceC468880IKd
    public final void LIZJ() {
        Iterator<InterfaceC468880IKd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
    }

    @Override // X.InterfaceC468880IKd
    public final void LJII() {
        Iterator<InterfaceC468880IKd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJII();
        }
    }

    @Override // X.InterfaceC468880IKd
    public final void LJIILJJIL() {
        Iterator<InterfaceC468880IKd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIILJJIL();
        }
    }

    @Override // X.InterfaceC468880IKd
    public final void onRelease() {
        Iterator<InterfaceC468880IKd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onRelease();
        }
    }

    @Override // X.InterfaceC468880IKd
    public final void onRenderStart() {
        Iterator<InterfaceC468880IKd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onRenderStart();
        }
    }

    @Override // X.InterfaceC468880IKd
    public final void onStop() {
        Iterator<InterfaceC468880IKd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onStop();
        }
    }

    @Override // X.InterfaceC468880IKd
    public final void LIZIZ(Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Iterator<InterfaceC468880IKd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(error);
        }
    }

    @Override // X.InterfaceC468880IKd
    public final void LJ(int i) {
        Iterator it = ((CopyOnWriteArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC468880IKd) it.next()).LJ(i);
        }
    }

    @Override // X.InterfaceC468880IKd
    public final void LJFF(int i) {
        Iterator<InterfaceC468880IKd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJFF(i);
        }
    }

    @Override // X.InterfaceC468880IKd
    public final void LJI(Map<String, ? extends Object> map) {
        Iterator<InterfaceC468880IKd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJI(map);
        }
    }

    @Override // X.InterfaceC468880IKd
    public final void LJIIIIZZ(Error error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Iterator<InterfaceC468880IKd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIIIZZ(error);
        }
    }

    @Override // X.InterfaceC468880IKd
    public final void LJIIJJI(boolean z) {
        Iterator<InterfaceC468880IKd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIJJI(z);
        }
    }

    @Override // X.InterfaceC468880IKd
    public final void LJIIL(int i) {
        Iterator<InterfaceC468880IKd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIL(i);
        }
    }

    @Override // X.InterfaceC468880IKd
    public final void LJIILIIL(boolean z) {
        Iterator<InterfaceC468880IKd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIILIIL(z);
        }
    }

    @Override // X.InterfaceC468880IKd
    public final void onBufferEnd(int i) {
        Iterator<InterfaceC468880IKd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onBufferEnd(i);
        }
    }

    @Override // X.InterfaceC468880IKd
    public final void LJIIIZ(String url, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(url, "url");
        Iterator<InterfaceC468880IKd> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJIIIZ(url, map);
        }
    }
}
