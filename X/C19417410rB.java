package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10rB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19417410rB {
    public final int LIZ;
    public final boolean LIZIZ;
    public final Pair<Integer, View> LIZJ;
    public final InterfaceC19418210rJ LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C19417410rB() {
        this(0, 0 == true ? 1 : 0, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19417410rB)) {
            return false;
        }
        C19417410rB c19417410rB = (C19417410rB) obj;
        return this.LIZ == c19417410rB.LIZ && this.LIZIZ == c19417410rB.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19417410rB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19417410rB.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Pair<Integer, View> pair = this.LIZJ;
        int iHashCode = (i + (pair == null ? 0 : pair.hashCode())) * 31;
        InterfaceC19418210rJ interfaceC19418210rJ = this.LIZLLL;
        return iHashCode + (interfaceC19418210rJ != null ? interfaceC19418210rJ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ManageModel(type=");
        sb.append(this.LIZ);
        sb.append(", isEditable=");
        sb.append(this.LIZIZ);
        sb.append(", content=");
        sb.append(this.LIZJ);
        sb.append(", editOperatorListener=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C19417410rB(int i, boolean z, int i2) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? false : z, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19417410rB(int i, boolean z, Pair<Integer, ? extends View> pair, InterfaceC19418210rJ interfaceC19418210rJ) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = pair;
        this.LIZLLL = interfaceC19418210rJ;
    }
}
