package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o6D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1464300o6D {

    @SerializedName("xplay_info")
    public final C1466870oAM LIZ;

    @SerializedName("version")
    public final String LIZIZ;

    @SerializedName("is_debug_unity")
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1464300o6D)) {
            return false;
        }
        C1464300o6D c1464300o6D = (C1464300o6D) obj;
        return Intrinsics.areEqual(this.LIZ, c1464300o6D.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1464300o6D.LIZIZ) && this.LIZJ == c1464300o6D.LIZJ;
    }

    public final int hashCode() {
        C1466870oAM c1466870oAM = this.LIZ;
        int iHashCode = (c1466870oAM == null ? 0 : c1466870oAM.hashCode()) * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameEngineInfo(xplayInfo=");
        sb.append(this.LIZ);
        sb.append(", version=");
        sb.append(this.LIZIZ);
        sb.append(", isDebugUnity=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final C1466870oAM LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public C1464300o6D() {
        this(null, null, false);
    }

    public C1464300o6D(C1466870oAM c1466870oAM, String str, boolean z) {
        this.LIZ = c1466870oAM;
        this.LIZIZ = str;
        this.LIZJ = z;
    }
}
