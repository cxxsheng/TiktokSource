package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ED, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18ED {
    public final int LIZ;
    public final String LIZIZ;

    @SerializedName("resource_type")
    public final int LIZJ;

    @SerializedName("sticker_id")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18ED)) {
            return false;
        }
        C18ED c18ed = (C18ED) obj;
        return this.LIZ == c18ed.LIZ && Intrinsics.areEqual(this.LIZIZ, c18ed.LIZIZ) && this.LIZJ == c18ed.LIZJ && Intrinsics.areEqual(this.LIZLLL, c18ed.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginResItem(resCate=");
        sb.append(this.LIZ);
        sb.append(", resPath=");
        sb.append(this.LIZIZ);
        sb.append(", resType=");
        sb.append(this.LIZJ);
        sb.append(", stickerId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public C18ED() {
        this(0, "", 0, "");
    }

    public C18ED(int i, String resPath, int i2, String str) {
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        this.LIZ = i;
        this.LIZIZ = resPath;
        this.LIZJ = i2;
        this.LIZLLL = str;
    }
}
