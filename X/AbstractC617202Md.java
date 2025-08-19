package X;

import com.ss.android.ugc.aweme.common.circle.label.ICircleLabel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Md, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC617202Md<T> implements ICircleLabel {
    public abstract T LJ();

    public abstract List<T> LJFF();

    public abstract T LJI();

    public abstract T LJII(C19786812Nb c19786812Nb);

    public abstract List<T> LJIIIIZZ();

    @Override // com.ss.android.ugc.aweme.common.circle.label.ICircleLabel
    public final List<String> LIZIZ() {
        return C617102Mc.LIZIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.common.circle.label.ICircleLabel
    public final boolean LIZLLL() {
        return C617102Mc.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.common.circle.label.ICircleLabel
    public final boolean LIZ(C19786812Nb c19786812Nb) {
        T tLJ;
        List<T> listLJFF = LJFF();
        List<T> listLJIIIIZZ = LJIIIIZZ();
        if (listLJFF != null && !listLJFF.isEmpty() && listLJIIIIZZ != null && !listLJIIIIZZ.isEmpty()) {
            return false;
        }
        if (c19786812Nb == null || (tLJ = LJII(c19786812Nb)) == null) {
            tLJ = LJ();
        }
        if (listLJFF != null && !listLJFF.isEmpty()) {
            return listLJFF.contains(tLJ);
        }
        if (listLJIIIIZZ != null && !listLJIIIIZZ.isEmpty()) {
            if (Intrinsics.areEqual(tLJ, LJI()) || listLJIIIIZZ.contains(tLJ)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
