package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.scene.State;
import com.bytedance.scene.navigation.NavigationScene;
import com.bytedance.scene.navigation.Record;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1DvW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2275671DvW implements InterfaceC2276221DwP {
    public final InterfaceC2276271DwU LIZ;
    public final C2275581DvN LIZIZ;
    public final AbstractC2275091Dua LIZJ;
    public final C673800QOh LIZLLL;
    public final int LJ;
    public final NavigationScene LJFF;

    /* JADX WARN: Type inference failed for: r0v25, types: [X.1Dvp] */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.1DvV] */
    @Override // X.InterfaceC2276221DwP
    public final void execute(final Runnable runnable) {
        ((C2275461DvB) this.LIZ).LJIIZILJ();
        if (((C2275461DvB) this.LIZ).LIZ()) {
            List<Record> listLJ = ((C2275461DvB) this.LIZ).LJ();
            int i = this.LJ;
            if (i > 0) {
                ArrayList arrayList = (ArrayList) listLJ;
                if (i >= arrayList.size()) {
                    if (arrayList.size() > 1) {
                        new C2275671DvW(this.LIZ, this.LIZIZ, this.LIZJ, arrayList.size() - 1, this.LIZLLL).execute(new Runnable() { // from class: X.1Dw1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ((C2275461DvB) this.b.LIZ).LIZ.LLJLLIL();
                                runnable.run();
                            }
                        });
                        return;
                    }
                    return;
                }
                final ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 <= this.LJ - 1; i2++) {
                    arrayList2.add(arrayList.get((arrayList.size() - 1) - i2));
                }
                final Record record = (Record) arrayList.get((arrayList.size() - this.LJ) - 1);
                final Record recordLIZLLL = ((C2275461DvB) this.LIZ).LIZLLL();
                Scene scene = recordLIZLLL.a;
                View view = scene.getView();
                final InterfaceC2276271DwU interfaceC2276271DwU = this.LIZ;
                InterfaceC2276221DwP interfaceC2276221DwP = new InterfaceC2276221DwP(interfaceC2276271DwU, arrayList2) { // from class: X.1Dvh
                    public final InterfaceC2276271DwU LIZ;
                    public final NavigationScene LIZIZ;
                    public final List<Record> LIZJ;

                    @Override // X.InterfaceC2276221DwP
                    public final void execute(Runnable runnable2) {
                        Iterator<Record> it = this.LIZJ.iterator();
                        while (it.hasNext()) {
                            Scene scene2 = it.next().a;
                            ((C2275461DvB) this.LIZ).LJFF(this.LIZIZ, scene2, State.STARTED, null, false, null);
                        }
                        runnable2.run();
                    }

                    {
                        this.LIZ = interfaceC2276271DwU;
                        this.LIZIZ = ((C2275461DvB) interfaceC2276271DwU).LIZ;
                        this.LIZJ = arrayList2;
                    }
                };
                final InterfaceC2276271DwU interfaceC2276271DwU2 = this.LIZ;
                ?? r2 = new InterfaceC2276221DwP(interfaceC2276271DwU2, recordLIZLLL, record) { // from class: X.1DvV
                    public final InterfaceC2276271DwU LIZ;
                    public final NavigationScene LIZIZ;
                    public final Record LIZJ;
                    public final Record LIZLLL;

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:28:0x009e  */
                    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.Runnable] */
                    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Runnable] */
                    /* JADX WARN: Type inference failed for: r9v1, types: [X.1DvB] */
                    @Override // X.InterfaceC2276221DwP
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void execute(java.lang.Runnable r17) {
                        /*
                            r16 = this;
                            r0 = r16
                            com.bytedance.scene.navigation.Record r1 = r0.LIZLLL
                            com.bytedance.scene.Scene r4 = r1.a
                            com.bytedance.scene.navigation.NavigationScene r1 = r0.LIZIZ
                            com.bytedance.scene.State r5 = r1.getState()
                            X.1DwU r2 = r0.LIZ
                            X.1DvB r2 = (X.C2275461DvB) r2
                            boolean r1 = r2.LJIIIIZZ
                            r8 = 0
                            if (r1 == 0) goto La4
                            com.bytedance.scene.navigation.Record r1 = r0.LIZLLL
                            android.os.Bundle r6 = r1.g
                            r1.g = r8
                            com.bytedance.scene.navigation.NavigationScene r3 = r0.LIZIZ
                            r7 = 0
                            r2.LJFF(r3, r4, r5, r6, r7, r8)
                        L21:
                            com.bytedance.scene.navigation.Record r5 = r0.LIZJ
                            X.1DwT r4 = r5.h
                            r2 = 1
                            if (r4 == 0) goto L3b
                            com.bytedance.scene.navigation.NavigationScene r1 = r0.LIZIZ
                            X.1Dtu r1 = r1.c
                            if (r1 == 0) goto L9e
                            float r3 = r1.LJII
                            r1 = 0
                            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                            if (r1 <= 0) goto L9e
                            r1 = 1065353216(0x3f800000, float:1.0)
                            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                            if (r1 >= 0) goto L9e
                        L3b:
                            com.bytedance.scene.navigation.Record r1 = r0.LIZLLL
                            boolean r1 = r1.b
                            if (r1 == 0) goto Lb2
                            X.1DwU r1 = r0.LIZ
                            X.1DvB r1 = (X.C2275461DvB) r1
                            java.util.List r4 = r1.LJ()
                            java.util.ArrayList r4 = (java.util.ArrayList) r4
                            int r1 = r4.size()
                            if (r1 <= r2) goto Lb2
                            com.bytedance.scene.navigation.Record r1 = r0.LIZLLL
                            int r3 = r4.indexOf(r1)
                            if (r3 <= 0) goto Lb2
                            int r3 = r3 - r2
                        L5a:
                            if (r3 < 0) goto Lb2
                            java.lang.Object r5 = r4.get(r3)
                            com.bytedance.scene.navigation.Record r5 = (com.bytedance.scene.navigation.Record) r5
                            X.1DwU r9 = r0.LIZ
                            X.1DvB r9 = (X.C2275461DvB) r9
                            boolean r1 = r9.LJIIIIZZ
                            if (r1 == 0) goto L88
                            com.bytedance.scene.navigation.NavigationScene r10 = r0.LIZIZ
                            com.bytedance.scene.Scene r11 = r5.a
                            com.bytedance.scene.State r2 = r10.getState()
                            com.bytedance.scene.State r1 = com.bytedance.scene.State.STARTED
                            com.bytedance.scene.State r12 = X.C2275461DvB.LIZJ(r2, r1)
                            android.os.Bundle r13 = r5.g
                            r14 = r7
                            r15 = r8
                            r9.LJFF(r10, r11, r12, r13, r14, r15)
                            r5.g = r8
                        L81:
                            boolean r1 = r5.b
                            if (r1 == 0) goto Lb2
                            int r3 = r3 + (-1)
                            goto L5a
                        L88:
                            com.bytedance.scene.navigation.NavigationScene r10 = r0.LIZIZ
                            com.bytedance.scene.Scene r11 = r5.a
                            com.bytedance.scene.State r2 = r10.getState()
                            com.bytedance.scene.State r1 = com.bytedance.scene.State.STARTED
                            com.bytedance.scene.State r12 = X.C2275461DvB.LIZJ(r2, r1)
                            r9 = r9
                            r13 = r8
                            r14 = r7
                            r15 = r8
                            r9.LJFF(r10, r11, r12, r13, r14, r15)
                            goto L81
                        L9e:
                            java.lang.Object r1 = r5.e
                            r4.onResult(r1)
                            goto L3b
                        La4:
                            com.bytedance.scene.navigation.NavigationScene r3 = r0.LIZIZ
                            r7 = 0
                            r2 = r2
                            r4 = r4
                            r5 = r5
                            r6 = r8
                            r7 = r7
                            r8 = r8
                            r2.LJFF(r3, r4, r5, r6, r7, r8)
                            goto L21
                        Lb2:
                            r17.run()
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2275661DvV.execute(java.lang.Runnable):void");
                    }

                    {
                        this.LIZ = interfaceC2276271DwU2;
                        this.LIZIZ = ((C2275461DvB) interfaceC2276271DwU2).LIZ;
                        this.LIZJ = recordLIZLLL;
                        this.LIZLLL = record;
                    }
                };
                final C2275531DvI c2275531DvI = new C2275531DvI(this.LIZ, this.LIZJ, arrayList2, recordLIZLLL, record, scene, view);
                final C2275841Dvn c2275841Dvn = new C2275841Dvn(this, r2, new AbstractRunnableC2276191DwM() { // from class: X.1Dvp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String strLJIIJJI = ((C2275461DvB) this.c.LIZ).LJIIJJI("NavigationManager execute operation directly");
                        ((C2275461DvB) this.c.LIZ).LIZIZ(c2275531DvI, runnable);
                        ((C2275461DvB) this.c.LIZ).LJIILIIL(strLJIIJJI);
                        ((C2275461DvB) this.c.LIZ).LJIIJ = true;
                    }
                });
                interfaceC2276221DwP.execute(new Runnable() { // from class: X.1Dw7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.LIZIZ.LIZ(c2275841Dvn);
                    }
                });
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("popCount can not be ");
            sb.append(this.LJ);
            sb.append(" stackSize is ");
            sb.append(((ArrayList) listLJ).size());
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Can't pop, current NavigationScene state ");
        sb2.append(this.LJFF.getState().name);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    public C2275671DvW(InterfaceC2276271DwU interfaceC2276271DwU, C2275581DvN c2275581DvN, AbstractC2275091Dua abstractC2275091Dua, int i, C673800QOh c673800QOh) {
        this(interfaceC2276271DwU, c2275581DvN, abstractC2275091Dua, i, c673800QOh, 0);
    }

    public C2275671DvW(InterfaceC2276271DwU interfaceC2276271DwU, C2275581DvN c2275581DvN, AbstractC2275091Dua abstractC2275091Dua, int i, C673800QOh c673800QOh, int i2) {
        this.LIZ = interfaceC2276271DwU;
        this.LIZIZ = c2275581DvN;
        this.LIZJ = abstractC2275091Dua;
        this.LJ = i;
        this.LIZLLL = c673800QOh;
        this.LJFF = ((C2275461DvB) interfaceC2276271DwU).LIZ;
    }
}
