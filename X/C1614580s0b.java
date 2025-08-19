package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0s0b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614580s0b extends AbstractC1614710s0o {
    public final String LIZ;
    public final JSONObject LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1614580s0b)) {
            return false;
        }
        C1614580s0b c1614580s0b = (C1614580s0b) obj;
        return Intrinsics.areEqual(this.LIZ, c1614580s0b.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1614580s0b.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        JSONObject jSONObject = this.LIZIZ;
        return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsEventViewState(eventName=");
        sb.append(this.LIZ);
        sb.append(", jsonData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1614580s0b(String str, JSONObject jSONObject) {
        this.LIZ = str;
        this.LIZIZ = jSONObject;
    }
}
