package X;

import com.bytedance.android.live.core.resources.IAssetsModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.17tB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21213417tB extends AbstractC21213517tC {
    @Override // X.InterfaceC21213017t7
    public final boolean LIZIZ(IAssetsModel iAssetsModel) {
        if (!AbstractC21213517tC.LJI(iAssetsModel) && !AbstractC21213517tC.LJII(iAssetsModel)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC21213017t7
    public final boolean LIZJ(IAssetsModel iAssetsModel) {
        Iterator it = ((ArrayList) LJIIIIZZ(iAssetsModel, 0)).iterator();
        while (it.hasNext()) {
            C21215217tT c21215217tT = (C21215217tT) it.next();
            InterfaceC1645930spA interfaceC1645930spALIZ = C1645910sp8.LIZ();
            if (interfaceC1645930spALIZ != null && interfaceC1645930spALIZ.LJ(c21215217tT)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC21213017t7
    public final C21128817fX LIZ(IAssetsModel iAssetsModel, int i) {
        if (i != 10) {
            if (i != 20) {
                if (i != 30) {
                    return null;
                }
                return LJFF(iAssetsModel, 2);
            }
            return LJ(iAssetsModel, 2);
        }
        return LIZLLL(iAssetsModel, 2);
    }

    public final List<C21215217tT> LJIIIIZZ(IAssetsModel iAssetsModel, int i) {
        ArrayList arrayList = new ArrayList();
        C21128817fX c21128817fXLIZLLL = LIZLLL(iAssetsModel, i);
        if (c21128817fXLIZLLL != null) {
            arrayList.add(c21128817fXLIZLLL);
        }
        C21214117tI c21214117tILJ = LJ(iAssetsModel, i);
        if (c21214117tILJ != null) {
            arrayList.add(c21214117tILJ);
        }
        C21128817fX c21128817fXLJFF = LJFF(iAssetsModel, i);
        if (c21128817fXLJFF != null) {
            arrayList.add(c21128817fXLJFF);
        }
        return arrayList;
    }
}
