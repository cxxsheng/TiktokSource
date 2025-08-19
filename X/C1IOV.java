package X;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterMap;
import androidx.compose.runtime.InvalidationResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.1IOV, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IOV implements C0FTN {
    public static final /* synthetic */ int LJII = 0;
    public int LIZ;
    public C1IOY LIZIZ;
    public C1GOJ LIZJ;
    public Function2<? super C0F5S, ? super Integer, Unit> LIZLLL;
    public int LJ;
    public MutableObjectIntMap<Object> LJFF;
    public MutableScatterMap<C0FOM<?>, Object> LJI;

    @Override // X.C0FTN
    public final void invalidate() {
        C1IOY c1ioy = this.LIZIZ;
        if (c1ioy != null) {
            c1ioy.LJIIJ(this, null);
        }
    }

    public final boolean LIZ() {
        C1GOJ c1goj;
        if (this.LIZIZ == null || (c1goj = this.LIZJ) == null || c1goj.LIZ == Integer.MIN_VALUE) {
            return false;
        }
        return true;
    }

    public C1IOV(C1IOU c1iou) {
        this.LIZIZ = c1iou;
    }

    public final InvalidationResult LIZIZ(Object obj) {
        InvalidationResult invalidationResultLJIIJ;
        C1IOY c1ioy = this.LIZIZ;
        if (c1ioy == null || (invalidationResultLJIIJ = c1ioy.LJIIJ(this, obj)) == null) {
            return InvalidationResult.IGNORED;
        }
        return invalidationResultLJIIJ;
    }
}
