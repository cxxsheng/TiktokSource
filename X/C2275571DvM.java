package X;

import android.view.View;
import com.bytedance.scene.Scene;
import com.bytedance.scene.State;
import com.bytedance.scene.navigation.NavigationScene;
import com.bytedance.scene.navigation.Record;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;

/* renamed from: X.1DvM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2275571DvM implements InterfaceC2276221DwP {
    public final InterfaceC2276271DwU LIZ;
    public final NavigationScene LIZIZ;
    public final Record LIZJ;
    public final View LIZLLL;

    @Override // X.InterfaceC2276221DwP
    public final void execute(final Runnable runnable) {
        ArrayList arrayList = (ArrayList) ((C2275461DvB) this.LIZ).LJ();
        boolean z = true;
        Record record = (Record) arrayList.get(arrayList.size() - 1);
        record.LIZIZ();
        if (this.LIZJ == null) {
            ((C2275461DvB) this.LIZ).LIZJ.LJZL(null, record.a, true);
            runnable.run();
            return;
        }
        if (!record.b && arrayList.size() > 1) {
            State stateLIZJ = C2275461DvB.LIZJ(State.ACTIVITY_CREATED, this.LIZIZ.getState());
            for (int size = arrayList.size() - 2; size >= 0; size--) {
                Record record2 = (Record) arrayList.get(size);
                ((C2275461DvB) this.LIZ).LJFF(this.LIZIZ, record2.a, stateLIZJ, null, false, null);
                if (!record2.b) {
                    break;
                }
            }
        }
        ((C2275461DvB) this.LIZ).LIZJ.LJZL(this.LIZJ.a, record.a, true);
        if (this.LIZIZ.getState().value < State.STARTED.value) {
            z = false;
        }
        if (!((C2275461DvB) this.LIZ).LJIILLIIL && z && this.LIZLLL != null) {
            AbstractC2275091Dua abstractC2275091DuaLLL = record.d;
            if (abstractC2275091DuaLLL != null) {
                abstractC2275091DuaLLL.LJ(this.LIZJ.a.getClass(), record.a.getClass());
            } else {
                abstractC2275091DuaLLL = this.LIZIZ.LLL();
            }
            if (abstractC2275091DuaLLL != null) {
                abstractC2275091DuaLLL.LJ(this.LIZJ.a.getClass(), record.a.getClass());
                Scene scene = this.LIZJ.a;
                C2276281DwV.LIZIZ(this.LIZIZ);
                abstractC2275091DuaLLL.LIZ = this.LIZIZ.LLJLLL();
                C2275191Duk c2275191Duk = new C2275191Duk(scene, this.LIZLLL, scene.getState(), this.LIZJ.b);
                Scene scene2 = record.a;
                C2275191Duk c2275191Duk2 = new C2275191Duk(scene2, scene2.getView(), record.a.getState(), record.b);
                final C2275031DuU c2275031DuU = new C2275031DuU();
                ((ArrayList) ((C2275461DvB) this.LIZ).LJI.LIZ).add(c2275031DuU);
                NavigationScene navigationScene = this.LIZIZ;
                abstractC2275091DuaLLL.LIZJ(navigationScene, navigationScene.getView().getRootView(), c2275191Duk, c2275191Duk2, c2275031DuU, new Runnable() { // from class: X.1Dvt
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2276091DwC c2276091DwC = ((C2275461DvB) this.c.LIZ).LJI;
                        ((ArrayList) c2276091DwC.LIZ).remove(c2275031DuU);
                        runnable.run();
                    }
                });
                return;
            }
            runnable.run();
            return;
        }
        runnable.run();
    }

    public C2275571DvM(InterfaceC2276271DwU interfaceC2276271DwU, Record record) {
        View view;
        this.LIZ = interfaceC2276271DwU;
        this.LIZIZ = ((C2275461DvB) interfaceC2276271DwU).LIZ;
        this.LIZJ = record;
        if (record != null) {
            view = record.a.getView();
        } else {
            view = null;
        }
        this.LIZLLL = view;
    }
}
