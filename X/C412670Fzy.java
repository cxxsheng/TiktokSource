package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fzy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412670Fzy {
    public final String LIZ;
    public final JsonObject LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412670Fzy)) {
            return false;
        }
        C412670Fzy c412670Fzy = (C412670Fzy) obj;
        return Intrinsics.areEqual(this.LIZ, c412670Fzy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c412670Fzy.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        JsonObject jsonObject = this.LIZIZ;
        return iHashCode + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowCarnivalRedPacketEggEvent(schema=");
        sb.append(this.LIZ);
        sb.append(", eventParams=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C412670Fzy(String str, JsonObject jsonObject) {
        this.LIZ = str;
        this.LIZIZ = jsonObject;
        System.currentTimeMillis();
    }
}
