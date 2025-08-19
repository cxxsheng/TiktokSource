package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05JL, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05JL {
    public final int LIZ;
    public final String LIZIZ;
    public final UrlModel LIZJ;
    public final Aweme LIZLLL;
    public boolean LJ;
    public final Function3<Integer, String, String, Unit> LJFF;
    public final Function2<Integer, String, Unit> LJI;
    public final Function3<Integer, String, Integer, Unit> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C05JL)) {
            return false;
        }
        C05JL c05jl = (C05JL) obj;
        return this.LIZ == c05jl.LIZ && Intrinsics.areEqual(this.LIZIZ, c05jl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c05jl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c05jl.LIZLLL) && this.LJ == c05jl.LJ && Intrinsics.areEqual(this.LJFF, c05jl.LJFF) && Intrinsics.areEqual(this.LJI, c05jl.LJI) && Intrinsics.areEqual(this.LJII, c05jl.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        UrlModel urlModel = this.LIZJ;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        Aweme aweme = this.LIZLLL;
        int iHashCode3 = (((iHashCode2 + (aweme == null ? 0 : aweme.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        Function3<Integer, String, String, Unit> function3 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (function3 == null ? 0 : function3.hashCode())) * 31;
        Function2<Integer, String, Unit> function2 = this.LJI;
        int iHashCode5 = (iHashCode4 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function3<Integer, String, Integer, Unit> function32 = this.LJII;
        return iHashCode5 + (function32 != null ? function32.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECGiftListCardData(horizontalCardType=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", backgroundImage=");
        sb.append(this.LIZJ);
        sb.append(", awemeStruct=");
        sb.append(this.LIZLLL);
        sb.append(", checked=");
        sb.append(this.LJ);
        sb.append(", onRadioClick=");
        sb.append(this.LJFF);
        sb.append(", onCardClick=");
        sb.append(this.LJI);
        sb.append(", onVideoScroll=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C05JL(int i, String schema, UrlModel urlModel, Aweme aweme, Function3 function3, Function2 function2, Function3 function32) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = i;
        this.LIZIZ = schema;
        this.LIZJ = urlModel;
        this.LIZLLL = aweme;
        this.LJ = false;
        this.LJFF = function3;
        this.LJI = function2;
        this.LJII = function32;
    }
}
