package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kio, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529430Kio {

    @SerializedName("source")
    public final String LIZ;

    @SerializedName("conv_short_id")
    public final String LIZIZ;

    @SerializedName("message_range")
    public String LIZJ;

    @SerializedName("round")
    public int LIZLLL;

    @SerializedName("need_gen_topic")
    public boolean LJ;

    @SerializedName("gen_topic_request")
    public C529490Kiu LJFF;

    @SerializedName("need_gen_archive")
    public boolean LJI;

    @SerializedName("gen_archive_request")
    public C529470Kis LJII;

    public final void LJII() {
        this.LJI = false;
    }

    public final void LJIIIIZZ() {
        this.LJ = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C529430Kio)) {
            return false;
        }
        C529430Kio c529430Kio = (C529430Kio) obj;
        return Intrinsics.areEqual(this.LIZ, c529430Kio.LIZ) && Intrinsics.areEqual(this.LIZIZ, c529430Kio.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c529430Kio.LIZJ) && this.LIZLLL == c529430Kio.LIZLLL && this.LJ == c529430Kio.LJ && Intrinsics.areEqual(this.LJFF, c529430Kio.LJFF) && this.LJI == c529430Kio.LJI && Intrinsics.areEqual(this.LJII, c529430Kio.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        C529490Kiu c529490Kiu = this.LJFF;
        int iHashCode3 = (((iHashCode2 + (c529490Kiu == null ? 0 : c529490Kiu.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        C529470Kis c529470Kis = this.LJII;
        return iHashCode3 + (c529470Kis != null ? c529470Kis.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenMemoryRequest(source=");
        sb.append(this.LIZ);
        sb.append(", convShortId=");
        sb.append(this.LIZIZ);
        sb.append(", messageRange=");
        sb.append(this.LIZJ);
        sb.append(", round=");
        sb.append(this.LIZLLL);
        sb.append(", needGenTopic=");
        sb.append(this.LJ);
        sb.append(", genTopicRequest=");
        sb.append(this.LJFF);
        sb.append(", needGenArchive=");
        sb.append(this.LJI);
        sb.append(", genArchiveRequest=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C529470Kis LIZ() {
        return this.LJII;
    }

    public final C529490Kiu LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LJI;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final void LJFF(C529470Kis c529470Kis) {
        this.LJII = c529470Kis;
    }

    public final void LJI(C529490Kiu c529490Kiu) {
        this.LJFF = c529490Kiu;
    }

    public final void LJIIIZ(int i) {
        this.LIZLLL = i;
    }

    public C529430Kio(String source, String convShortId, String str, int i, boolean z, C529490Kiu c529490Kiu, boolean z2, C529470Kis c529470Kis) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(convShortId, "convShortId");
        this.LIZ = source;
        this.LIZIZ = convShortId;
        this.LIZJ = str;
        this.LIZLLL = i;
        this.LJ = z;
        this.LJFF = c529490Kiu;
        this.LJI = z2;
        this.LJII = c529470Kis;
    }
}
