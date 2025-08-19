package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.wavepublish.infini.utils.CompileType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T85, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T85<INPUT, OUTPUT> {
    public final CompileType LIZ;
    public final INPUT LIZIZ;
    public final OUTPUT LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0T85)) {
            return false;
        }
        C0T85 c0t85 = (C0T85) obj;
        return this.LIZ == c0t85.LIZ && Intrinsics.areEqual(this.LIZIZ, c0t85.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0t85.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        INPUT input = this.LIZIZ;
        int iHashCode2 = (iHashCode + (input == null ? 0 : input.hashCode())) * 31;
        OUTPUT output = this.LIZJ;
        return iHashCode2 + (output != null ? output.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaterialData(compileType=");
        sb.append(this.LIZ);
        sb.append(", sourceData=");
        sb.append(this.LIZIZ);
        sb.append(", syntheticData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0T85(CompileType compileType, Object obj, InfiniPackSyntheticData infiniPackSyntheticData) {
        Intrinsics.checkNotNullParameter(compileType, "compileType");
        this.LIZ = compileType;
        this.LIZIZ = obj;
        this.LIZJ = infiniPackSyntheticData;
    }
}
