package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cZy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021470cZy implements InterfaceC1007790cDu {
    public final AbstractC1021500ca1 LIZ;
    public final String LIZIZ;
    public final List<C1021510ca2> LIZJ;
    public final Object LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1021470cZy)) {
            return false;
        }
        C1021470cZy c1021470cZy = (C1021470cZy) obj;
        return Intrinsics.areEqual(this.LIZ, c1021470cZy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1021470cZy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1021470cZy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1021470cZy.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgReachUpdateGroup(trigger=");
        sb.append(this.LIZ);
        sb.append(", uid=");
        sb.append(this.LIZIZ);
        sb.append(", updates=");
        sb.append(this.LIZJ);
        sb.append(", mrContextRef=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1007790cDu
    public final Object LIZ() {
        return this.LIZLLL;
    }

    public C1021470cZy(AbstractC1021500ca1 trigger, String str, List updates, MsgReachGlobalContext mrContextRef) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(updates, "updates");
        Intrinsics.checkNotNullParameter(mrContextRef, "mrContextRef");
        this.LIZ = trigger;
        this.LIZIZ = str;
        this.LIZJ = updates;
        this.LIZLLL = mrContextRef;
    }
}
