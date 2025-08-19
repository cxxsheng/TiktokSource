package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18DY, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18DY {
    public final String LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C18DY() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18DY)) {
            return false;
        }
        C18DY c18dy = (C18DY) obj;
        return Intrinsics.areEqual(this.LIZ, c18dy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c18dy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c18dy.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        JSONObject jSONObject = this.LIZJ;
        return iHashCode2 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorEventData(tag=");
        sb.append(this.LIZ);
        sb.append(", refer=");
        sb.append(this.LIZIZ);
        sb.append(", extraData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C18DY(String str, String str2, JSONObject jSONObject) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = jSONObject;
    }

    public /* synthetic */ C18DY(String str, String str2, JSONObject jSONObject, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : jSONObject);
    }
}
