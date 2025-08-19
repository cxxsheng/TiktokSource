package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0XP1, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XP1 {
    public final JSONObject LIZ;
    public final List<String> LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XP1)) {
            return false;
        }
        C0XP1 c0xp1 = (C0XP1) obj;
        return Intrinsics.areEqual(this.LIZ, c0xp1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xp1.LIZIZ) && this.LIZJ == c0xp1.LIZJ;
    }

    public final int hashCode() {
        JSONObject jSONObject = this.LIZ;
        return ((((jSONObject == null ? 0 : jSONObject.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilteredDataInfo(dataJson=");
        sb.append(this.LIZ);
        sb.append(", businessIds=");
        sb.append(this.LIZIZ);
        sb.append(", hasProfileSideBar=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0XP1(List businessIds, JSONObject jSONObject, boolean z) {
        Intrinsics.checkNotNullParameter(businessIds, "businessIds");
        this.LIZ = jSONObject;
        this.LIZIZ = businessIds;
        this.LIZJ = z;
    }
}
