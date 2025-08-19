package X;

import com.ss.android.ugc.aweme.tools.infini.erase.EditEraseComponent$undoRedoManager$2$1;
import com.ss.android.ugc.aweme.tools.infini.erase.utils.EditEraseSwitch;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375950lni {
    public final int LIZ;
    public final InterfaceC1376010lno LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public Boolean LJI;
    public Boolean LJII;

    public final ArrayDeque<C1375940lnh> LIZIZ() {
        return (ArrayDeque) this.LIZLLL.getValue();
    }

    public final ArrayDeque<C1375940lnh> LIZJ() {
        return (ArrayDeque) this.LJFF.getValue();
    }

    public final ArrayDeque<C1375940lnh> LIZLLL() {
        return (ArrayDeque) this.LIZJ.getValue();
    }

    public final ArrayDeque<C1375940lnh> LJ() {
        return (ArrayDeque) this.LJ.getValue();
    }

    public final void LIZ() {
        LJ().clear();
        LIZJ().clear();
        LIZLLL().clear();
        LIZIZ().clear();
        LJIIIIZZ();
    }

    public final boolean LJFF() {
        if (LJ().isEmpty()) {
            return false;
        }
        ArrayDeque<C1375940lnh> arrayDequeLJ = LJ();
        if (!(arrayDequeLJ instanceof Collection) || !arrayDequeLJ.isEmpty()) {
            Iterator<C1375940lnh> it = arrayDequeLJ.iterator();
            while (it.hasNext()) {
                if (it.next().LIZJ == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean LJI() {
        if (LJ().isEmpty()) {
            return false;
        }
        ArrayDeque<C1375940lnh> arrayDequeLJ = LJ();
        if (!(arrayDequeLJ instanceof Collection) || !arrayDequeLJ.isEmpty()) {
            Iterator<C1375940lnh> it = arrayDequeLJ.iterator();
            while (it.hasNext()) {
                if (it.next().LIZJ == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean LJII() {
        if (LJ().isEmpty()) {
            return false;
        }
        ArrayDeque<C1375940lnh> arrayDequeLJ = LJ();
        if (!(arrayDequeLJ instanceof Collection) || !arrayDequeLJ.isEmpty()) {
            Iterator<C1375940lnh> it = arrayDequeLJ.iterator();
            while (it.hasNext()) {
                if (it.next().LIZJ == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void LJIIIIZZ() {
        boolean z;
        boolean z2 = false;
        if (LIZLLL().isEmpty() && LJ().isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!Intrinsics.areEqual(this.LJI, Boolean.valueOf(z))) {
            this.LJI = Boolean.valueOf(z);
            this.LIZIZ.LIZJ(z);
        }
        if (!LIZIZ().isEmpty() || !LIZJ().isEmpty()) {
            z2 = true;
        }
        if (!Intrinsics.areEqual(this.LJII, Boolean.valueOf(z2))) {
            this.LJII = Boolean.valueOf(z2);
            this.LIZIZ.LIZIZ(z2);
        }
    }

    public C1375950lni(EditEraseComponent$undoRedoManager$2$1 listener) {
        int limitMaxNode = EditEraseSwitch.LIZ().getLimitMaxNode();
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = limitMaxNode;
        this.LIZIZ = listener;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(655));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(653));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(656));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(654));
    }
}
