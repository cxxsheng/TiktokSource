package X;

import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MD7, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MD7<DATA> extends C0MD9<DATA> {
    public final DATA LIZ;
    public final int LIZIZ;
    public final MaterialSelectedState LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MD7)) {
            return false;
        }
        C0MD7 c0md7 = (C0MD7) obj;
        return Intrinsics.areEqual(this.LIZ, c0md7.LIZ) && this.LIZIZ == c0md7.LIZIZ && this.LIZJ == c0md7.LIZJ;
    }

    public final int hashCode() {
        DATA data = this.LIZ;
        return ((((data == null ? 0 : data.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaterialClick(data=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", state=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0MD7(DATA data, int i, MaterialSelectedState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = data;
        this.LIZIZ = i;
        this.LIZJ = state;
    }
}
