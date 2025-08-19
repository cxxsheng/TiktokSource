package X;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1BFh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2205981BFh implements InterfaceC202449143g {
    public final CopyOnWriteArrayList<C2205991BFi> LIZ = new CopyOnWriteArrayList<>();

    @Override // X.InterfaceC202449143g
    public final /* synthetic */ void LIZ(boolean z) {
    }

    @Override // X.InterfaceC202449143g
    public final void onRefreshFinish() {
        Iterator<C2205991BFi> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onRefreshFinish();
        }
    }

    @Override // X.InterfaceC202449143g
    public final void onRefreshStartManually() {
        Iterator<C2205991BFi> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onRefreshStartManually();
        }
    }

    @Override // X.InterfaceC202449143g
    public final void onReleaseAndRefresh() {
        Iterator<C2205991BFi> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onReleaseAndRefresh();
        }
    }

    @Override // X.InterfaceC202449143g
    public final void onReleaseAndScrollBack() {
        Iterator<C2205991BFi> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onReleaseAndScrollBack();
        }
    }

    public final void LIZIZ(C2205991BFi c2205991BFi) {
        CopyOnWriteArrayList<C2205991BFi> copyOnWriteArrayList = this.LIZ;
        if (c2205991BFi != null && !copyOnWriteArrayList.contains(c2205991BFi)) {
            copyOnWriteArrayList.add(c2205991BFi);
        }
    }

    public final void LIZJ(C2205991BFi c2205991BFi) {
        CopyOnWriteArrayList<C2205991BFi> copyOnWriteArrayList = this.LIZ;
        if (c2205991BFi != null && copyOnWriteArrayList.contains(c2205991BFi)) {
            copyOnWriteArrayList.remove(c2205991BFi);
        }
    }

    @Override // X.InterfaceC202449143g
    public final void onOverScroll(float f, float f2) {
        Iterator<C2205991BFi> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onOverScroll(f, f2);
        }
    }
}
