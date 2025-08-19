package X;

import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchLepus;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Nvt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613980Nvt {
    public NativePrefetchLepus.SyncCallback LIZ;
    public C614010Nvw LIZIZ;
    public C0NHP LIZJ;
    public JSONObject LIZLLL;

    public C613980Nvt() {
        this(null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C613980Nvt)) {
            return false;
        }
        C613980Nvt c613980Nvt = (C613980Nvt) obj;
        return Intrinsics.areEqual(this.LIZ, c613980Nvt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c613980Nvt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c613980Nvt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c613980Nvt.LIZLLL);
    }

    public final int hashCode() {
        NativePrefetchLepus.SyncCallback syncCallback = this.LIZ;
        int iHashCode = (syncCallback == null ? 0 : syncCallback.hashCode()) * 31;
        C614010Nvw c614010Nvw = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c614010Nvw == null ? 0 : c614010Nvw.hashCode())) * 31;
        C0NHP c0nhp = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c0nhp == null ? 0 : c0nhp.hashCode())) * 31;
        JSONObject jSONObject = this.LIZLLL;
        return iHashCode3 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SyncApiKeyRequestModel(prefetchSyncCallback=");
        sb.append(this.LIZ);
        sb.append(", prefetchingSync=");
        sb.append(this.LIZIZ);
        sb.append(", prefetchTimingSync=");
        sb.append(this.LIZJ);
        sb.append(", extraInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C613980Nvt(C614010Nvw c614010Nvw, int i) {
        c614010Nvw = (i & 2) != 0 ? null : c614010Nvw;
        this.LIZ = null;
        this.LIZIZ = c614010Nvw;
        this.LIZJ = null;
        this.LIZLLL = null;
    }
}
