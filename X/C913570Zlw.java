package X;

import com.bytedance.android.live.ai.api.engine.AlgorithmPackageInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Zlw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913570Zlw {
    public final JSONObject LIZ;
    public final AlgorithmPackageInfo LIZIZ;
    public final C913580Zlx LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C913570Zlw)) {
            return false;
        }
        C913570Zlw c913570Zlw = (C913570Zlw) obj;
        return Intrinsics.areEqual(this.LIZ, c913570Zlw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c913570Zlw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c913570Zlw.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        AlgorithmPackageInfo algorithmPackageInfo = this.LIZIZ;
        int iHashCode2 = (iHashCode + (algorithmPackageInfo == null ? 0 : algorithmPackageInfo.hashCode())) * 31;
        C913580Zlx c913580Zlx = this.LIZJ;
        return iHashCode2 + (c913580Zlx != null ? c913580Zlx.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContentDetectResult(resultJson=");
        sb.append(this.LIZ);
        sb.append(", detectPackageInfo=");
        sb.append(this.LIZIZ);
        sb.append(", timingStats=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C913570Zlw(JSONObject resultJson, AlgorithmPackageInfo algorithmPackageInfo, C913580Zlx c913580Zlx) {
        Intrinsics.checkNotNullParameter(resultJson, "resultJson");
        this.LIZ = resultJson;
        this.LIZIZ = algorithmPackageInfo;
        this.LIZJ = c913580Zlx;
    }
}
