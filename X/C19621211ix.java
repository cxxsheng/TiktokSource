package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11ix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19621211ix implements InterfaceC19675511ri {
    public final C19663611pn LIZ;
    public final JSONObject LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19621211ix)) {
            return false;
        }
        C19621211ix c19621211ix = (C19621211ix) obj;
        return Intrinsics.areEqual(this.LIZ, c19621211ix.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19621211ix.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        JSONObject jSONObject = this.LIZIZ;
        return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScaffoldDataUpdateIntent(props=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19621211ix(C19663611pn props, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(props, "props");
        this.LIZ = props;
        this.LIZIZ = jSONObject;
    }
}
