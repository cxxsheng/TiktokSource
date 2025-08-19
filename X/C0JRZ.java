package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0JRZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JRZ {
    public final boolean LIZ;
    public final JSONObject LIZIZ;

    public C0JRZ() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0JRZ)) {
            return false;
        }
        C0JRZ c0jrz = (C0JRZ) obj;
        return this.LIZ == c0jrz.LIZ && Intrinsics.areEqual(this.LIZIZ, c0jrz.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        JSONObject jSONObject = this.LIZIZ;
        return i + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExternalAppInfo(isInstalled=");
        sb.append(this.LIZ);
        sb.append(", metaData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0JRZ(int i) {
        this(false, null);
    }

    public C0JRZ(boolean z, JSONObject jSONObject) {
        this.LIZ = z;
        this.LIZIZ = jSONObject;
    }
}
