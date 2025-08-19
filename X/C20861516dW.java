package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16dW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20861516dW {

    @SerializedName("enabled")
    public final boolean LIZ;

    @SerializedName("libra_key")
    public final String LIZIZ;

    @SerializedName("button_text")
    public final String LIZJ;

    @SerializedName("style")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20861516dW)) {
            return false;
        }
        C20861516dW c20861516dW = (C20861516dW) obj;
        return this.LIZ == c20861516dW.LIZ && Intrinsics.areEqual(this.LIZIZ, c20861516dW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20861516dW.LIZJ) && this.LIZLLL == c20861516dW.LIZLLL;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImUserRecommendLightInteractionExperimentConf(enabled=");
        sb.append(this.LIZ);
        sb.append(", libraKey=");
        sb.append(this.LIZIZ);
        sb.append(", buttonText=");
        sb.append(this.LIZJ);
        sb.append(", style=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public C20861516dW() {
        this(true, "user_recommend_v2", "", 1);
    }

    public C20861516dW(boolean z, String str, String str2, int i) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i;
    }
}
