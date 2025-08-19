package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0vll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759140vll implements InterfaceC19626311jm {
    public static final /* synthetic */ int LIZJ = 0;
    public final Boolean LIZ;
    public final JSONObject LIZIZ;

    public C1759140vll() {
        this((Boolean) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1759140vll)) {
            return false;
        }
        C1759140vll c1759140vll = (C1759140vll) obj;
        return Intrinsics.areEqual(this.LIZ, c1759140vll.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1759140vll.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        JSONObject jSONObject = this.LIZIZ;
        return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColListPageState(resultSuccess=");
        sb.append(this.LIZ);
        sb.append(", nextPageData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1759140vll(Boolean bool, int i) {
        this((i & 1) != 0 ? null : bool, (JSONObject) null);
    }

    public C1759140vll(Boolean bool, JSONObject jSONObject) {
        this.LIZ = bool;
        this.LIZIZ = jSONObject;
    }
}
