package X;

import com.ss.android.ugc.aweme.power.monitor.ABConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13nG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20157513nG {
    public final C1281950jM6 LIZ;
    public final C20157613nH LIZIZ;
    public C20158713nS LIZJ;
    public final C1281970jM8 LIZLLL;
    public boolean LJ;
    public C20156813n9 LJFF;
    public final /* synthetic */ C20157413nF LJI;

    public final void LIZ() {
        C20157413nF c20157413nF;
        HandlerC20157313nE handlerC20157313nE;
        C20157613nH c20157613nH;
        C1281950jM6 c1281950jM6 = this.LIZ;
        if (c1281950jM6 != null) {
            c1281950jM6.start();
        }
        if (this.LJ && (c20157613nH = this.LIZIZ) != null) {
            c20157613nH.LIZ();
        }
        C20158713nS c20158713nS = this.LIZJ;
        if (c20158713nS != null) {
            Intrinsics.checkNotNull(c20158713nS);
            if (c20158713nS.LIZIZ > 0 && (handlerC20157313nE = (c20157413nF = this.LJI).LIZLLL) != null) {
                int i = c20157413nF.LIZIZ;
                Intrinsics.checkNotNull(this.LIZJ);
                handlerC20157313nE.sendEmptyMessageDelayed(i, r0.LIZIZ * 1000);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(X.C20158713nS r7) {
        /*
            r6 = this;
            r5 = 1
            r1 = 0
            if (r7 == 0) goto L8e
            X.13nS r0 = r6.LIZJ
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L6b
            X.0jM8 r3 = r6.LIZLLL
            boolean r1 = r3.LIZJ
            boolean r0 = r7.LJ
            if (r1 == r0) goto L69
            r3.LIZJ = r0
            r4 = 1
        L17:
            boolean r2 = r3.LJFF
            boolean r1 = r7.LJFF
            if (r1 != 0) goto L67
            X.13nF r0 = r6.LJI
            boolean r0 = r0.LJIIJ
            if (r0 != 0) goto L67
            r0 = 0
        L24:
            if (r2 == r0) goto L32
            if (r1 != 0) goto L65
            X.13nF r0 = r6.LJI
            boolean r0 = r0.LJIIJ
            if (r0 != 0) goto L65
            r0 = 0
        L2f:
            r3.LJFF = r0
            r4 = 1
        L32:
            boolean r1 = r7.LIZLLL
            boolean r0 = r6.LJ
            if (r1 == r0) goto L63
            r6.LJ = r1
            r3 = 1
        L3b:
            r6.LIZJ = r7
        L3d:
            if (r4 == 0) goto L46
        L3f:
            X.0jM6 r0 = r6.LIZ
            if (r0 == 0) goto L46
            r0.LJIILL()
        L46:
            if (r3 == 0) goto L5e
            X.13nH r2 = r6.LIZIZ
            if (r2 == 0) goto L5e
            r0 = 0
            r2.LIZ = r0
            r0 = 0
            r2.LIZIZ = r0
            X.13nF r0 = r2.LIZLLL
            X.13nE r1 = r0.LIZLLL
            if (r1 == 0) goto L5e
            X.13nL r0 = r2.LIZJ
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
        L5e:
            if (r4 != 0) goto L62
            if (r3 == 0) goto L9b
        L62:
            return r5
        L63:
            r3 = 0
            goto L3b
        L65:
            r0 = 1
            goto L2f
        L67:
            r0 = 1
            goto L24
        L69:
            r4 = 0
            goto L17
        L6b:
            X.0jM8 r3 = r6.LIZLLL
            boolean r2 = r3.LJFF
            boolean r1 = r7.LJFF
            if (r1 != 0) goto L8c
            X.13nF r0 = r6.LJI
            boolean r0 = r0.LJIIJ
            if (r0 != 0) goto L8c
            r0 = 0
        L7a:
            if (r2 == r0) goto L9b
            if (r1 != 0) goto L8a
            X.13nF r0 = r6.LJI
            boolean r0 = r0.LJIIJ
            if (r0 != 0) goto L8a
            r0 = 0
        L85:
            r3.LJFF = r0
            r4 = 1
            r3 = 0
            goto L3f
        L8a:
            r0 = 1
            goto L85
        L8c:
            r0 = 1
            goto L7a
        L8e:
            r6.LJ = r1
            X.0jM8 r0 = r6.LIZLLL
            r0.LIZJ = r1
            r0.LJFF = r1
            r6.LIZJ = r7
            r4 = 1
            r3 = r4
            goto L3d
        L9b:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20157513nG.LIZIZ(X.13nS):boolean");
    }

    public C20157513nG(C20157413nF c20157413nF, C20158713nS c20158713nS) {
        List<Long> list;
        this.LJI = c20157413nF;
        C1281970jM8 c1281970jM8 = new C1281970jM8();
        this.LIZLLL = c1281970jM8;
        c1281970jM8.LIZ(2);
        c1281970jM8.LIZ(4);
        c1281970jM8.LIZ(8);
        if (ABConfig.LIZIZ()) {
            c1281970jM8.LJIIIZ = true;
        }
        if (((Boolean) ABConfig.LJFF.getValue()).booleanValue()) {
            c1281970jM8.LJII = true;
        }
        this.LIZ = C1282060jMH.LIZIZ(c20157413nF.LJII, c1281970jM8);
        if (ABConfig.LIZIZ()) {
            List<Long> listSubList = (List) ABConfig.LJI.getValue();
            synchronized (C1281850jLw.class) {
                List<Long> list2 = C1281850jLw.LJ;
                list = list2;
                if (list2 == null) {
                    List<C1275200jBD> listLIZJ = C1281850jLw.LIZJ();
                    ArrayList arrayList = new ArrayList();
                    Iterator<C1275200jBD> it = listLIZJ.iterator();
                    while (it.hasNext()) {
                        List<Long> list3 = it.next().LIZJ;
                        if (list3.size() > 0) {
                            arrayList.add(list3.get(list3.size() - 1));
                        }
                    }
                    C1281850jLw.LJ = arrayList;
                    list = arrayList;
                }
            }
            if (listSubList != null && listSubList.size() != 0) {
                if (list.size() > 0) {
                    if (listSubList.size() > list.size()) {
                        listSubList = listSubList.subList(0, list.size() - 1);
                    } else if (listSubList.size() < list.size()) {
                        for (int size = list.size() - listSubList.size(); size > 0; size--) {
                            listSubList.add(listSubList.get(listSubList.size() - 1));
                        }
                    }
                }
            } else {
                Intrinsics.checkNotNull(list);
                listSubList = list;
            }
            C1281950jM6 c1281950jM6 = this.LIZ;
            if (c1281950jM6 != null) {
                c1281950jM6.LJIL(listSubList);
            }
        }
        this.LIZIZ = new C20157613nH(c20157413nF);
        LIZIZ(c20158713nS);
    }
}
