package X;

import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FVn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2312121FVn<DATA> extends AbstractC2312141FVp<DATA> {
    public final DATA LIZ;
    public final int LIZIZ;
    public final MaterialSelectedState LIZJ;
    public final InterfaceC546960LQl LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2312121FVn)) {
            return false;
        }
        C2312121FVn c2312121FVn = (C2312121FVn) obj;
        return Intrinsics.areEqual(this.LIZ, c2312121FVn.LIZ) && this.LIZIZ == c2312121FVn.LIZIZ && this.LIZJ == c2312121FVn.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2312121FVn.LIZLLL);
    }

    public final int hashCode() {
        DATA data = this.LIZ;
        return ((((((data == null ? 0 : data.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Content(data=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", state=");
        sb.append(this.LIZJ);
        sb.append(", categoryType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2312121FVn(DATA data, int i, MaterialSelectedState state, InterfaceC546960LQl categoryType) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(categoryType, "categoryType");
        this.LIZ = data;
        this.LIZIZ = i;
        this.LIZJ = state;
        this.LIZLLL = categoryType;
    }
}
