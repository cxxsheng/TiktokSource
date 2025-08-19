package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Txd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767940Txd {
    public final List<AbstractC767830TxS> LIZ;
    public final C767920Txb LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C767940Txd)) {
            return false;
        }
        C767940Txd c767940Txd = (C767940Txd) obj;
        return Intrinsics.areEqual(this.LIZ, c767940Txd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c767940Txd.LIZIZ) && this.LIZJ == c767940Txd.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C767920Txb c767920Txb = this.LIZIZ;
        return ((iHashCode + (c767920Txb == null ? 0 : c767920Txb.hashCode())) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnifyEditorNavigationState(middleBtns=");
        sb.append(this.LIZ);
        sb.append(", itemUpdateEvent=");
        sb.append(this.LIZIZ);
        sb.append(", importantForAccessibility=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C767940Txd(List<? extends AbstractC767830TxS> middleBtns, C767920Txb c767920Txb, int i) {
        Intrinsics.checkNotNullParameter(middleBtns, "middleBtns");
        this.LIZ = middleBtns;
        this.LIZIZ = c767920Txb;
        this.LIZJ = i;
    }

    public static C767940Txd LIZ(C767940Txd c767940Txd, C767920Txb c767920Txb, int i, int i2) {
        List<AbstractC767830TxS> middleBtns;
        if ((i2 & 1) != 0) {
            middleBtns = c767940Txd.LIZ;
        } else {
            middleBtns = null;
        }
        if ((i2 & 2) != 0) {
            c767920Txb = c767940Txd.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            i = c767940Txd.LIZJ;
        }
        c767940Txd.getClass();
        Intrinsics.checkNotNullParameter(middleBtns, "middleBtns");
        return new C767940Txd(middleBtns, c767920Txb, i);
    }
}
