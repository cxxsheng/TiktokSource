package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UCC, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UCC {

    @SerializedName("icon_url")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("support_close")
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UCC)) {
            return false;
        }
        C0UCC c0ucc = (C0UCC) obj;
        return Intrinsics.areEqual(this.LIZ, c0ucc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ucc.LIZIZ) && this.LIZJ == c0ucc.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplateEntranceConfig(iconUrl=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", supportClose=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public C0UCC() {
        this("", "一键成片", true);
    }

    public C0UCC(String str, String str2, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
    }
}
