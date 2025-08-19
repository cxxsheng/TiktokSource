package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01fl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C434201fl {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("score")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C434201fl)) {
            return false;
        }
        C434201fl c434201fl = (C434201fl) obj;
        return Intrinsics.areEqual(this.LIZ, c434201fl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c434201fl.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GamePredictResult(gameId=");
        sb.append(this.LIZ);
        sb.append(", predictScore=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C434201fl(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
