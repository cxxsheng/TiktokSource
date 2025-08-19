package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FuC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325811FuC {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("limit_line")
    public final int LIZIZ;

    @SerializedName("close_stream_show")
    public final boolean LIZJ;

    @SerializedName("close_search_word_request")
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2325811FuC)) {
            return false;
        }
        C2325811FuC c2325811FuC = (C2325811FuC) obj;
        return Intrinsics.areEqual(this.LIZ, c2325811FuC.LIZ) && this.LIZIZ == c2325811FuC.LIZIZ && this.LIZJ == c2325811FuC.LIZJ && this.LIZLLL == c2325811FuC.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NativeTextInfo(text=");
        sb.append(this.LIZ);
        sb.append(", limitLine=");
        sb.append(this.LIZIZ);
        sb.append(", closeStreamShow=");
        sb.append(this.LIZJ);
        sb.append(", closeSearchWordRequest=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C2325811FuC() {
        this(null, 0, false, false);
    }

    public C2325811FuC(String str, int i, boolean z, boolean z2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
