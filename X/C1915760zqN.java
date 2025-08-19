package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zqN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915760zqN {
    public final String LIZ;
    public final JsonObject LIZIZ;

    public C1915760zqN() {
        this(null, null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1915760zqN)) {
            return false;
        }
        C1915760zqN c1915760zqN = (C1915760zqN) obj;
        return Intrinsics.areEqual(this.LIZ, c1915760zqN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1915760zqN.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        JsonObject jsonObject = this.LIZIZ;
        return iHashCode + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsonQueryResult(stringResult=");
        sb.append(this.LIZ);
        sb.append(", jsonObjResult=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1915760zqN(String str, JsonObject jsonObject, int i) {
        str = (i & 1) != 0 ? null : str;
        jsonObject = (i & 2) != 0 ? null : jsonObject;
        this.LIZ = str;
        this.LIZIZ = jsonObject;
    }
}
