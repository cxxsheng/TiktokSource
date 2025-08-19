package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08xJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2326608xJ {

    @SerializedName("to_sec_uid")
    public final String LIZ;

    @SerializedName("enter_conversation_ext")
    public final Map<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2326608xJ)) {
            return false;
        }
        C2326608xJ c2326608xJ = (C2326608xJ) obj;
        return Intrinsics.areEqual(this.LIZ, c2326608xJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2326608xJ.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuestRequest(toSecUid=");
        sb.append(this.LIZ);
        sb.append(", ext=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2326608xJ() {
        this(null, null);
    }

    public C2326608xJ(String str, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = map;
    }
}
