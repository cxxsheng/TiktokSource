package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103770eii {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("dialog_show_schema")
    public String LIZIZ;

    @SerializedName("params")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1103770eii)) {
            return false;
        }
        C1103770eii c1103770eii = (C1103770eii) obj;
        return this.LIZ == c1103770eii.LIZ && Intrinsics.areEqual(this.LIZIZ, c1103770eii.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1103770eii.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickAction(type=");
        sb.append(this.LIZ);
        sb.append(", dialogShowSchema=");
        sb.append(this.LIZIZ);
        sb.append(", dialogParams=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C1103770eii() {
        this(0, null, null);
    }

    public final void LIZJ(String str) {
        this.LIZIZ = str;
    }

    public C1103770eii(int i, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
