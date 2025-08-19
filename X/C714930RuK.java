package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.editor.EditorType;
import com.ss.android.vesdk.VEUserConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RuK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714930RuK {
    public final EditorType LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final VEUserConfig LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C714930RuK)) {
            return false;
        }
        C714930RuK c714930RuK = (C714930RuK) obj;
        return this.LIZ == c714930RuK.LIZ && Intrinsics.areEqual(this.LIZIZ, c714930RuK.LIZIZ) && this.LIZJ == c714930RuK.LIZJ && Intrinsics.areEqual(this.LIZLLL, c714930RuK.LIZLLL) && this.LJ == c714930RuK.LJ && this.LJFF == c714930RuK.LJFF && this.LJI == c714930RuK.LJI;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        VEUserConfig vEUserConfig = this.LIZLLL;
        return ((((((i + (vEUserConfig == null ? 0 : vEUserConfig.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(type=");
        sb.append(this.LIZ);
        sb.append(", workSpace=");
        sb.append(this.LIZIZ);
        sb.append(", handler=");
        sb.append(this.LIZJ);
        sb.append(", veUserConfig=");
        sb.append(this.LIZLLL);
        sb.append(", useVEPubic=");
        sb.append(this.LJ);
        sb.append(", useGlobalEffect=");
        sb.append(this.LJFF);
        sb.append(", enableVEOperationEvent=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C714930RuK(EditorType type, String workSpace, long j, VEUserConfig vEUserConfig, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(workSpace, "workSpace");
        this.LIZ = type;
        this.LIZIZ = workSpace;
        this.LIZJ = j;
        this.LIZLLL = vEUserConfig;
        this.LJ = z;
        this.LJFF = false;
        this.LJI = false;
    }
}
