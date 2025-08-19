package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fJD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1126400fJD implements InterfaceC1126290fJ2 {
    public final C1125260fHN a = new C1125260fHN();

    @Override // X.InterfaceC1126050fIe
    public final List<InterfaceC1125270fHO> LIZLLL() {
        return this.a.LIZIZ();
    }

    @Override // X.InterfaceC1126050fIe
    public final <T extends InterfaceC1125270fHO> T query(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.a.LIZ(clazz);
    }

    @Override // X.InterfaceC1126370fJA
    public final <T extends InterfaceC1133400fUV> T LJIILIIL(String tag) {
        InterfaceC1126510fJO topView;
        Intrinsics.checkNotNullParameter(tag, "tag");
        InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) query(InterfaceC1126420fJF.class);
        if (interfaceC1126420fJF != null && (topView = interfaceC1126420fJF.getTopView()) != null) {
            return (T) topView.LJIILIIL(tag);
        }
        return null;
    }

    @Override // X.InterfaceC1126370fJA
    public final <T extends InterfaceC1133400fUV> T LJJ(Class<T> clazz) {
        InterfaceC1126510fJO topView;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) query(InterfaceC1126420fJF.class);
        if (interfaceC1126420fJF != null && (topView = interfaceC1126420fJF.getTopView()) != null) {
            return (T) topView.LJJ(clazz);
        }
        return null;
    }

    @Override // X.InterfaceC1126370fJA
    public final <T extends InterfaceC1133400fUV> List<T> LJL(String tag) {
        List listLLJL;
        Intrinsics.checkNotNullParameter(tag, "tag");
        ArrayList arrayList = new ArrayList();
        InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) query(InterfaceC1126420fJF.class);
        if (interfaceC1126420fJF != null && (listLLJL = interfaceC1126420fJF.LLJL()) != null) {
            Iterator it = listLLJL.iterator();
            while (it.hasNext()) {
                InterfaceC1133400fUV interfaceC1133400fUVLJIILIIL = ((InterfaceC1126510fJO) it.next()).LJIILIIL(tag);
                if (interfaceC1133400fUVLJIILIIL != null) {
                    arrayList.add(interfaceC1133400fUVLJIILIIL);
                }
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC1126370fJA
    public final <T extends InterfaceC1133400fUV> List<T> LLJZIJLIL(Class<T> clazz) {
        List listLLJL;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ArrayList arrayList = new ArrayList();
        InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) query(InterfaceC1126420fJF.class);
        if (interfaceC1126420fJF != null && (listLLJL = interfaceC1126420fJF.LLJL()) != null) {
            Iterator it = listLLJL.iterator();
            while (it.hasNext()) {
                InterfaceC1133400fUV interfaceC1133400fUVLJJ = ((InterfaceC1126510fJO) it.next()).LJJ(clazz);
                if (interfaceC1133400fUVLJJ != null) {
                    arrayList.add(interfaceC1133400fUVLJJ);
                }
            }
        }
        return arrayList;
    }

    public final <T extends InterfaceC1125270fHO> void LJJIJL(Class<T> clazz, T ability) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        C1125260fHN c1125260fHN = this.a;
        c1125260fHN.getClass();
        c1125260fHN.LIZ.put(clazz, ability);
    }
}
