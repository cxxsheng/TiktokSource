package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.SearchMovie;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YlT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887800YlT {

    @SerializedName("type")
    public int LIZ;
    public int LIZIZ;
    public String LIZJ = "";
    public int LIZLLL;

    @SerializedName("movie_info")
    public SearchMovie LJ;

    @SerializedName("topic_list")
    public C409380Fuf LJFF;

    @SerializedName("module_list")
    public AnonymousClass0349 LJI;

    @SerializedName("series_info")
    public C2218931BmC LJII;

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final AnonymousClass0349 LIZ() {
        if (this.LJI != null) {
            Intrinsics.checkNotNullParameter(this.LIZJ, "<set-?>");
        }
        return this.LJI;
    }

    public final SearchMovie LIZIZ() {
        SearchMovie searchMovie = this.LJ;
        if (searchMovie != null) {
            searchMovie.setFeedType(this.LIZIZ);
        }
        SearchMovie searchMovie2 = this.LJ;
        if (searchMovie2 != null) {
            searchMovie2.setDocId(this.LIZJ);
        }
        SearchMovie searchMovie3 = this.LJ;
        if (searchMovie3 != null) {
            searchMovie3.setRank(this.LIZLLL);
        }
        return this.LJ;
    }

    public final C409380Fuf LIZJ() {
        C409380Fuf c409380Fuf = this.LJFF;
        if (c409380Fuf != null) {
            c409380Fuf.LJ = this.LIZIZ;
            String str = this.LIZJ;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c409380Fuf.LJFF = str;
        }
        C409380Fuf c409380Fuf2 = this.LJFF;
        if (c409380Fuf2 != null) {
            c409380Fuf2.LJI = this.LIZLLL;
        }
        return c409380Fuf2;
    }

    public final int hashCode() {
        return (((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C887800YlT.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.EntertainmentData");
        C887800YlT c887800YlT = (C887800YlT) obj;
        if (this.LIZ == c887800YlT.LIZ && this.LIZIZ == c887800YlT.LIZIZ && Intrinsics.areEqual(this.LIZJ, c887800YlT.LIZJ) && this.LIZLLL == c887800YlT.LIZLLL) {
            return true;
        }
        return false;
    }
}
