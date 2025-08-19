package X;

import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Nvs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613970Nvs {
    public ECBaseBridgeMethod.IReturn LIZ;
    public C614010Nvw LIZIZ;
    public C0NHP LIZJ;
    public JSONObject LIZLLL;

    public C613970Nvs() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C613970Nvs)) {
            return false;
        }
        C613970Nvs c613970Nvs = (C613970Nvs) obj;
        return Intrinsics.areEqual(this.LIZ, c613970Nvs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c613970Nvs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c613970Nvs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c613970Nvs.LIZLLL);
    }

    public final int hashCode() {
        ECBaseBridgeMethod.IReturn iReturn = this.LIZ;
        int iHashCode = (iReturn == null ? 0 : iReturn.hashCode()) * 31;
        C614010Nvw c614010Nvw = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c614010Nvw == null ? 0 : c614010Nvw.hashCode())) * 31;
        C0NHP c0nhp = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c0nhp == null ? 0 : c0nhp.hashCode())) * 31;
        JSONObject jSONObject = this.LIZLLL;
        return iHashCode3 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApiKeyRequestModel(prefetchCallback=");
        sb.append(this.LIZ);
        sb.append(", prefetching=");
        sb.append(this.LIZIZ);
        sb.append(", prefetchTiming=");
        sb.append(this.LIZJ);
        sb.append(", extraInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C613970Nvs(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }
}
