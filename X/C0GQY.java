package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GQY, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GQY {
    public final String LIZ;
    public final String LIZIZ;
    public final AigcResource LIZJ;
    public final AigcResource LIZLLL;
    public List<String> LJ;

    public C0GQY() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GQY)) {
            return false;
        }
        C0GQY c0gqy = (C0GQY) obj;
        return Intrinsics.areEqual(this.LIZ, c0gqy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gqy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gqy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0gqy.LIZLLL) && Intrinsics.areEqual(this.LJ, c0gqy.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        AigcResource aigcResource = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (aigcResource == null ? 0 : aigcResource.hashCode())) * 31;
        AigcResource aigcResource2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (aigcResource2 == null ? 0 : aigcResource2.hashCode())) * 31;
        List<String> list = this.LJ;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Request(scene=");
        sb.append(this.LIZ);
        sb.append(", modelId=");
        sb.append(this.LIZIZ);
        sb.append(", originImage=");
        sb.append(this.LIZJ);
        sb.append(", referenceImage=");
        sb.append(this.LIZLLL);
        sb.append(", shortWordList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GQY(String str, AigcResource aigcResource, AigcResource aigcResource2, int i) {
        str = (i & 2) != 0 ? null : str;
        aigcResource = (i & 4) != 0 ? null : aigcResource;
        aigcResource2 = (i & 8) != 0 ? null : aigcResource2;
        this.LIZ = "ai_creation_tool";
        this.LIZIZ = str;
        this.LIZJ = aigcResource;
        this.LIZLLL = aigcResource2;
        this.LJ = null;
    }
}
