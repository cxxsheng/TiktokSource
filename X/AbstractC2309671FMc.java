package X;

import com.ss.android.ugc.aweme.juggle.ability.pile.PileActionType;
import java.lang.ref.WeakReference;

/* renamed from: X.1FMc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2309671FMc implements C1FNF {
    public WeakReference<C2309651FMa> LIZ;

    public PileActionType LIZIZ() {
        return PileActionType.DEFAULT_TYPE;
    }

    public final int hashCode() {
        PileActionType pileActionTypeLIZIZ = LIZIZ();
        if (pileActionTypeLIZIZ == PileActionType.DEFAULT_TYPE) {
            return super.hashCode();
        }
        return pileActionTypeLIZIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        PileActionType pileActionTypeLIZIZ = LIZIZ();
        if (pileActionTypeLIZIZ == PileActionType.DEFAULT_TYPE) {
            return super.equals(obj);
        }
        if (pileActionTypeLIZIZ == obj) {
            return true;
        }
        return false;
    }
}
