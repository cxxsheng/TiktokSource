package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02fS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C687102fS {

    @SerializedName("activity")
    public final String LIZ;

    @SerializedName("delay")
    public final int LIZIZ;

    @SerializedName("interval")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C687102fS)) {
            return false;
        }
        C687102fS c687102fS = (C687102fS) obj;
        return Intrinsics.areEqual(this.LIZ, c687102fS.LIZ) && this.LIZIZ == c687102fS.LIZIZ && this.LIZJ == c687102fS.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PauseDrawForegroundWhiteListItem(activity=");
        sb.append(this.LIZ);
        sb.append(", delay=");
        sb.append(this.LIZIZ);
        sb.append(", interval=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C687102fS() {
        this("", 300, 0);
    }

    public C687102fS(String str, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
