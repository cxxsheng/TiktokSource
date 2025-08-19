package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01gc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C439501gc {

    @SerializedName("mix_cards")
    public final List<C407400FrT> LIZ;

    @SerializedName("cursor")
    public final long LIZIZ;

    @SerializedName("has_more")
    public final int LIZJ;

    @SerializedName("status_code")
    public final int LIZLLL;

    @SerializedName("status_msg")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C439501gc)) {
            return false;
        }
        C439501gc c439501gc = (C439501gc) obj;
        return Intrinsics.areEqual(this.LIZ, c439501gc.LIZ) && this.LIZIZ == c439501gc.LIZIZ && this.LIZJ == c439501gc.LIZJ && this.LIZLLL == c439501gc.LIZLLL && Intrinsics.areEqual(this.LJ, c439501gc.LJ);
    }

    public final int hashCode() {
        List<C407400FrT> list = this.LIZ;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.LIZIZ;
        int i = ((((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        return i + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompilationTabResponse(tabCardList=");
        sb.append(this.LIZ);
        sb.append(", cursor=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(", statusCode=");
        sb.append(this.LIZLLL);
        sb.append(", statusMsg=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final List<C407400FrT> LIZLLL() {
        return this.LIZ;
    }

    public C439501gc() {
        this(new ArrayList(), 0L, 0, 0, "");
    }

    public C439501gc(List<C407400FrT> list, long j, int i, int i2, String str) {
        this.LIZ = list;
        this.LIZIZ = j;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = str;
    }
}
