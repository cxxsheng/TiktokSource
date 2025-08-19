package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Pv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19284410Pv {

    @SerializedName("guide_type")
    public final int LIZ;

    @SerializedName("top_bar")
    public final C19284510Pw LIZIZ;

    @SerializedName("bottom_bar")
    public final C19284610Px LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19284410Pv)) {
            return false;
        }
        C19284410Pv c19284410Pv = (C19284410Pv) obj;
        return this.LIZ == c19284410Pv.LIZ && Intrinsics.areEqual(this.LIZIZ, c19284410Pv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19284410Pv.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C19284510Pw c19284510Pw = this.LIZIZ;
        int iHashCode = (i + (c19284510Pw == null ? 0 : c19284510Pw.hashCode())) * 31;
        C19284610Px c19284610Px = this.LIZJ;
        return iHashCode + (c19284610Px != null ? c19284610Px.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideBarData(guideType=");
        sb.append(this.LIZ);
        sb.append(", topBar=");
        sb.append(this.LIZIZ);
        sb.append(", bottomBar=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C19284610Px LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final C19284510Pw LIZJ() {
        return this.LIZIZ;
    }

    public C19284410Pv() {
        this(-1, null, null);
    }

    public C19284410Pv(int i, C19284510Pw c19284510Pw, C19284610Px c19284610Px) {
        this.LIZ = i;
        this.LIZIZ = c19284510Pw;
        this.LIZJ = c19284610Px;
    }
}
