package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.scene.State;
import com.bytedance.scene.navigation.NavigationScene;
import com.bytedance.scene.navigation.Record;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;

/* renamed from: X.1DvS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2275631DvS implements InterfaceC2276221DwP {
    public final InterfaceC2276271DwU LIZ;
    public final NavigationScene LIZIZ;
    public final C2275581DvN LIZJ;
    public final Scene LIZLLL;
    public final C2268891Dka LJ;

    /* JADX WARN: Type inference failed for: r0v17, types: [X.1Dvq] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.1Dvb] */
    @Override // X.InterfaceC2276221DwP
    public final void execute(final Runnable runnable) {
        ((C2275461DvB) this.LIZ).LJIIZILJ();
        if (((C2275461DvB) this.LIZ).LIZ()) {
            if (this.LIZLLL.getParentScene() != null) {
                if (this.LIZLLL.getParentScene() == ((C2275461DvB) this.LIZ).LIZ) {
                    runnable.run();
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Scene already has a parent, parent ");
                sb.append(this.LIZLLL.getParentScene());
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            Record recordLIZLLL = ((C2275461DvB) this.LIZ).LIZLLL();
            final InterfaceC2276271DwU interfaceC2276271DwU = this.LIZ;
            final C2268891Dka c2268891Dka = this.LJ;
            InterfaceC2276221DwP interfaceC2276221DwP = new InterfaceC2276221DwP(interfaceC2276271DwU, c2268891Dka) { // from class: X.1DvR
                public final InterfaceC2276271DwU LIZ;
                public final C2268891Dka LIZIZ;
                public final boolean LIZJ;
                public final NavigationScene LIZLLL;

                @Override // X.InterfaceC2276221DwP
                public final void execute(Runnable runnable2) {
                    State state;
                    InterfaceC2268921Dkd<Scene> interfaceC2268921Dkd = this.LIZIZ.LIZLLL;
                    if (interfaceC2268921Dkd != null) {
                        ArrayList arrayList = (ArrayList) ((C2275461DvB) this.LIZ).LJ();
                        int size = arrayList.size();
                        while (true) {
                            size--;
                            if (size < 0) {
                                break;
                            }
                            Record record = (Record) arrayList.get(size);
                            Scene scene = record.a;
                            if (interfaceC2268921Dkd.LIZ(scene)) {
                                ((C2275461DvB) this.LIZ).LJFF(this.LIZLLL, scene, State.NONE, null, false, null);
                                ((C2275461DvB) this.LIZ).LIZIZ.LJ(record);
                            }
                        }
                    }
                    Record recordLIZLLL2 = ((C2275461DvB) this.LIZ).LIZLLL();
                    if (recordLIZLLL2 != null && ((ArrayList) ((C2275461DvB) this.LIZ).LJ()).contains(recordLIZLLL2)) {
                        recordLIZLLL2.LIZJ();
                        Scene scene2 = recordLIZLLL2.a;
                        if (this.LIZJ) {
                            state = State.STARTED;
                        } else {
                            state = State.ACTIVITY_CREATED;
                        }
                        State stateLIZJ = C2275461DvB.LIZJ(state, this.LIZLLL.getState());
                        State state2 = State.STARTED;
                        if (stateLIZJ == state2 || stateLIZJ == State.ACTIVITY_CREATED) {
                            ((C2275461DvB) this.LIZ).LJFF(this.LIZLLL, scene2, state2, null, false, null);
                        }
                    }
                    runnable2.run();
                }

                {
                    this.LIZ = interfaceC2276271DwU;
                    this.LIZLLL = ((C2275461DvB) interfaceC2276271DwU).LIZ;
                    this.LIZIZ = c2268891Dka;
                    this.LIZJ = c2268891Dka.LIZJ;
                }
            };
            final InterfaceC2276271DwU interfaceC2276271DwU2 = this.LIZ;
            final Scene scene = this.LIZLLL;
            final C2268891Dka c2268891Dka2 = this.LJ;
            ?? r3 = new InterfaceC2276221DwP(interfaceC2276271DwU2, scene, c2268891Dka2) { // from class: X.1Dvb
                public final InterfaceC2276271DwU LIZ;
                public final Scene LIZIZ;
                public final C2268891Dka LIZJ;
                public final boolean LIZLLL;
                public final NavigationScene LJ;

                @Override // X.InterfaceC2276221DwP
                public final void execute(Runnable runnable2) {
                    Record recordLIZ = Record.LIZ(this.LIZIZ, this.LIZLLL, this.LIZJ.LIZ);
                    recordLIZ.h = this.LIZJ.LIZIZ;
                    ((ArrayList) ((C2275461DvB) this.LIZ).LIZIZ.LIZ).add(recordLIZ);
                    InterfaceC2276271DwU interfaceC2276271DwU3 = this.LIZ;
                    NavigationScene navigationScene = this.LJ;
                    ((C2275461DvB) interfaceC2276271DwU3).LJFF(navigationScene, this.LIZIZ, navigationScene.getState(), null, false, null);
                    runnable2.run();
                }

                {
                    boolean z;
                    this.LIZ = interfaceC2276271DwU2;
                    this.LJ = ((C2275461DvB) interfaceC2276271DwU2).LIZ;
                    this.LIZIZ = scene;
                    this.LIZJ = c2268891Dka2;
                    if (!c2268891Dka2.LIZJ) {
                        z = false;
                    } else {
                        z = true;
                    }
                    this.LIZLLL = z;
                }
            };
            final C2275571DvM c2275571DvM = new C2275571DvM(this.LIZ, recordLIZLLL);
            final C2275851Dvo c2275851Dvo = new C2275851Dvo(this, r3, new AbstractRunnableC2276191DwM() { // from class: X.1Dvq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strLJIIJJI = ((C2275461DvB) this.c.LIZ).LJIIJJI("NavigationManager execute operation directly");
                    ((C2275461DvB) this.c.LIZ).LIZIZ(c2275571DvM, runnable);
                    ((C2275461DvB) this.c.LIZ).LJIILIIL(strLJIIJJI);
                    ((C2275461DvB) this.c.LIZ).LJIIJ = true;
                }
            });
            if (recordLIZLLL != null) {
                interfaceC2276221DwP.execute(new Runnable() { // from class: X.1Dw8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.LIZJ.LIZ(c2275851Dvo);
                    }
                });
                return;
            }
            interfaceC2276221DwP.execute(new Runnable() { // from class: X.1A9I
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                }
            });
            r3.execute(new Runnable() { // from class: X.1A9J
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                }
            });
            c2275571DvM.execute(runnable);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Can't push, current NavigationScene state ");
        sb2.append(this.LIZIZ.getState().name);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    public C2275631DvS(InterfaceC2276271DwU interfaceC2276271DwU, C2275581DvN c2275581DvN, Scene scene, C2268891Dka c2268891Dka) {
        this.LIZ = interfaceC2276271DwU;
        this.LIZIZ = ((C2275461DvB) interfaceC2276271DwU).LIZ;
        this.LIZJ = c2275581DvN;
        this.LIZLLL = scene;
        this.LJ = c2268891Dka;
        scene.getClass();
    }
}
