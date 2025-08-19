package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group.ButtonState;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0df2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063050df2 implements InterfaceC374110Ees {
    public final C1063160dfD<AbstractC1049740dJZ> LIZ;
    public final AbstractC1058070dX0 LIZIZ;
    public final C1063060df3 LIZJ;

    public C1063050df2() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1063050df2)) {
            return false;
        }
        C1063050df2 c1063050df2 = (C1063050df2) obj;
        return Intrinsics.areEqual(this.LIZ, c1063050df2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1063050df2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1063050df2.LIZJ);
    }

    public final int hashCode() {
        C1063160dfD<AbstractC1049740dJZ> c1063160dfD = this.LIZ;
        int iHashCode = (c1063160dfD == null ? 0 : c1063160dfD.hashCode()) * 31;
        AbstractC1058070dX0 abstractC1058070dX0 = this.LIZIZ;
        return ((iHashCode + (abstractC1058070dX0 != null ? abstractC1058070dX0.hashCode() : 0)) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Mention2GroupState(pageEvent=");
        sb.append(this.LIZ);
        sb.append(", lifeCycleEvent=");
        sb.append(this.LIZIZ);
        sb.append(", mention2GroupButton=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C1063050df2(int i) {
        this(null, null, new C1063060df3((ButtonState) null, (List) (0 == true ? 1 : 0), 7));
    }

    public C1063050df2(C1063160dfD<AbstractC1049740dJZ> c1063160dfD, AbstractC1058070dX0 abstractC1058070dX0, C1063060df3 mention2GroupButton) {
        Intrinsics.checkNotNullParameter(mention2GroupButton, "mention2GroupButton");
        this.LIZ = c1063160dfD;
        this.LIZIZ = abstractC1058070dX0;
        this.LIZJ = mention2GroupButton;
    }

    public static C1063050df2 LIZ(C1063050df2 c1063050df2, C1063160dfD c1063160dfD, AbstractC1058070dX0 abstractC1058070dX0, C1063060df3 mention2GroupButton, int i) {
        if ((i & 1) != 0) {
            c1063160dfD = c1063050df2.LIZ;
        }
        if ((i & 2) != 0) {
            abstractC1058070dX0 = c1063050df2.LIZIZ;
        }
        if ((i & 4) != 0) {
            mention2GroupButton = c1063050df2.LIZJ;
        }
        c1063050df2.getClass();
        Intrinsics.checkNotNullParameter(mention2GroupButton, "mention2GroupButton");
        return new C1063050df2(c1063160dfD, abstractC1058070dX0, mention2GroupButton);
    }
}
