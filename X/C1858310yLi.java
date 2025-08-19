package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yLi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1858310yLi {

    @SerializedName("normal_group_config")
    public final C1858320yLj LIZ;

    @SerializedName("fans_group_config")
    public final C1858320yLj LIZIZ;

    @SerializedName("private_chat_config")
    public final C1858320yLj LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1858310yLi)) {
            return false;
        }
        C1858310yLi c1858310yLi = (C1858310yLi) obj;
        return Intrinsics.areEqual(this.LIZ, c1858310yLi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1858310yLi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1858310yLi.LIZJ);
    }

    public final int hashCode() {
        C1858320yLj c1858320yLj = this.LIZ;
        int iHashCode = (c1858320yLj == null ? 0 : c1858320yLj.hashCode()) * 31;
        C1858320yLj c1858320yLj2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1858320yLj2 == null ? 0 : c1858320yLj2.hashCode())) * 31;
        C1858320yLj c1858320yLj3 = this.LIZJ;
        return iHashCode2 + (c1858320yLj3 != null ? c1858320yLj3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SessionExpireExperimentConfig(normalGroupConfig=");
        sb.append(this.LIZ);
        sb.append(", fansGroupConfig=");
        sb.append(this.LIZIZ);
        sb.append(", privateConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1858320yLj LIZ() {
        return this.LIZIZ;
    }

    public final C1858320yLj LIZIZ() {
        return this.LIZ;
    }

    public final C1858320yLj LIZJ() {
        return this.LIZJ;
    }

    public C1858310yLi() {
        this(new C1858320yLj(7, 5, 10, true), new C1858320yLj(7, 5, 10, true), new C1858320yLj(7, 0, 0, false));
    }

    public C1858310yLi(C1858320yLj c1858320yLj, C1858320yLj c1858320yLj2, C1858320yLj c1858320yLj3) {
        this.LIZ = c1858320yLj;
        this.LIZIZ = c1858320yLj2;
        this.LIZJ = c1858320yLj3;
    }
}
