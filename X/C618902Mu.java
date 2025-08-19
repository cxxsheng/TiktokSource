package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Mu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C618902Mu {

    @SerializedName("param")
    public final String[] LIZ;

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof C618902Mu) && Intrinsics.areEqual(this.LIZ, ((C618902Mu) obj).LIZ);
        }
        return true;
    }

    public final int hashCode() {
        String[] strArr = this.LIZ;
        if (strArr != null) {
            return Arrays.hashCode(strArr);
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraAuthorityEntry(param=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final String[] LIZ() {
        return this.LIZ;
    }

    public C618902Mu(String[] strArr) {
        this.LIZ = strArr;
    }
}
