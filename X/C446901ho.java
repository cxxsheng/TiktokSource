package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C446901ho {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("args")
    public final Map<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C446901ho)) {
            return false;
        }
        C446901ho c446901ho = (C446901ho) obj;
        return Intrinsics.areEqual(this.LIZ, c446901ho.LIZ) && Intrinsics.areEqual(this.LIZIZ, c446901ho.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WatchBallMatchRequestBody(key=");
        sb.append(this.LIZ);
        sb.append(", args=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C446901ho() {
        this("", null);
    }

    public C446901ho(String str, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = map;
    }
}
