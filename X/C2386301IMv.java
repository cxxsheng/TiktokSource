package X;

import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSet;
import androidx.collection.ScatterSetKt;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.1IMv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2386301IMv {
    public final Set<InterfaceC2386311IMw> LIZ;
    public final List<InterfaceC2386311IMw> LIZIZ = new ArrayList();
    public final List<Object> LIZJ = new ArrayList();
    public final List<Function0<Unit>> LIZLLL = new ArrayList();
    public MutableScatterSet<InterfaceC2386321IMx> LJ;

    public final void LIZIZ() {
        if (!this.LIZ.isEmpty()) {
            Object objCom_bytedance_kmp_performance_LancetTrace_beginSection = GlobalProxyLancet.com_bytedance_kmp_performance_LancetTrace_beginSection(C0FQV.LIZ, "Compose:abandons");
            try {
                Iterator<InterfaceC2386311IMw> it = this.LIZ.iterator();
                while (it.hasNext()) {
                    InterfaceC2386311IMw next = it.next();
                    it.remove();
                    next.LIZJ();
                }
            } finally {
                GlobalProxyLancet.com_bytedance_kmp_performance_LancetTrace_endSection(C0FQV.LIZ, objCom_bytedance_kmp_performance_LancetTrace_beginSection);
            }
        }
    }

    public final void LIZLLL() {
        if (!this.LIZLLL.isEmpty()) {
            Object objCom_bytedance_kmp_performance_LancetTrace_beginSection = GlobalProxyLancet.com_bytedance_kmp_performance_LancetTrace_beginSection(C0FQV.LIZ, "Compose:sideeffects");
            try {
                ArrayList arrayList = (ArrayList) this.LIZLLL;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((Function0) arrayList.get(i)).invoke();
                }
                ((ArrayList) this.LIZLLL).clear();
            } finally {
                GlobalProxyLancet.com_bytedance_kmp_performance_LancetTrace_endSection(C0FQV.LIZ, objCom_bytedance_kmp_performance_LancetTrace_beginSection);
            }
        }
    }

    public final void LIZJ() {
        Object objCom_bytedance_kmp_performance_LancetTrace_beginSection;
        if (!this.LIZJ.isEmpty()) {
            objCom_bytedance_kmp_performance_LancetTrace_beginSection = GlobalProxyLancet.com_bytedance_kmp_performance_LancetTrace_beginSection(C0FQV.LIZ, "Compose:onForgotten");
            try {
                ScatterSet scatterSet = this.LJ;
                for (int size = ((ArrayList) this.LIZJ).size() - 1; -1 < size; size--) {
                    Object obj = ((ArrayList) this.LIZJ).get(size);
                    TypeIntrinsics.asMutableCollection(this.LIZ).remove(obj);
                    if (obj instanceof InterfaceC2386311IMw) {
                        ((InterfaceC2386311IMw) obj).LIZIZ();
                    }
                    if (obj instanceof InterfaceC2386321IMx) {
                        if (scatterSet != null && scatterSet.contains(obj)) {
                            ((InterfaceC2386321IMx) obj).onRelease();
                        } else {
                            ((InterfaceC2386321IMx) obj).LJIIIZ();
                        }
                    }
                }
            } finally {
            }
        }
        if (!this.LIZIZ.isEmpty()) {
            objCom_bytedance_kmp_performance_LancetTrace_beginSection = GlobalProxyLancet.com_bytedance_kmp_performance_LancetTrace_beginSection(C0FQV.LIZ, "Compose:onRemembered");
            try {
                ArrayList arrayList = (ArrayList) this.LIZIZ;
                int size2 = arrayList.size();
                for (int i = 0; i < size2; i++) {
                    InterfaceC2386311IMw interfaceC2386311IMw = (InterfaceC2386311IMw) arrayList.get(i);
                    this.LIZ.remove(interfaceC2386311IMw);
                    interfaceC2386311IMw.LIZLLL();
                }
            } finally {
            }
        }
    }

    public final void LIZ(InterfaceC2386321IMx interfaceC2386321IMx) {
        this.LIZJ.add(interfaceC2386321IMx);
    }

    public final void LJ(InterfaceC2386311IMw interfaceC2386311IMw) {
        ((ArrayList) this.LIZJ).add(interfaceC2386311IMw);
    }

    public final void LJI(InterfaceC2386311IMw interfaceC2386311IMw) {
        ((ArrayList) this.LIZIZ).add(interfaceC2386311IMw);
    }

    public final void LJII(Function0<Unit> function0) {
        this.LIZLLL.add(function0);
    }

    public C2386301IMv(Set<InterfaceC2386311IMw> set) {
        this.LIZ = set;
    }

    public final void LJFF(InterfaceC2386321IMx interfaceC2386321IMx) {
        MutableScatterSet<InterfaceC2386321IMx> mutableScatterSetMutableScatterSetOf = this.LJ;
        if (mutableScatterSetMutableScatterSetOf == null) {
            mutableScatterSetMutableScatterSetOf = ScatterSetKt.mutableScatterSetOf();
            this.LJ = mutableScatterSetMutableScatterSetOf;
        }
        mutableScatterSetMutableScatterSetOf.plusAssign((MutableScatterSet<InterfaceC2386321IMx>) interfaceC2386321IMx);
        this.LIZJ.add(interfaceC2386321IMx);
    }
}
