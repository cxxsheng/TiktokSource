package X;

import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FVo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2312131FVo<DATA> extends AbstractC2312141FVp<DATA> {
    public final DATA LIZ;
    public final int LIZIZ;
    public final MaterialSelectedState LIZJ;
    public final InterfaceC546960LQl LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2312131FVo)) {
            return false;
        }
        C2312131FVo c2312131FVo = (C2312131FVo) obj;
        return Intrinsics.areEqual(this.LIZ, c2312131FVo.LIZ) && this.LIZIZ == c2312131FVo.LIZIZ && this.LIZJ == c2312131FVo.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2312131FVo.LIZLLL);
    }

    public final int hashCode() {
        DATA data = this.LIZ;
        return ((((((data == null ? 0 : data.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Selector(data=");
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

    public C2312131FVo(DATA data, int i, MaterialSelectedState state, InterfaceC546960LQl categoryType) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(categoryType, "categoryType");
        this.LIZ = data;
        this.LIZIZ = i;
        this.LIZJ = state;
        this.LIZLLL = categoryType;
    }
}
