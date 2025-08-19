package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675390tag {
    public final Function1<Aweme, Integer> LIZ;
    public final Function1<Aweme, Integer> LIZIZ;
    public final C1675410tai LIZJ;
    public final C1675400tah LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C1675390tag() {
        this(null, 0 == true ? 1 : 0, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1675390tag)) {
            return false;
        }
        C1675390tag c1675390tag = (C1675390tag) obj;
        return Intrinsics.areEqual(this.LIZ, c1675390tag.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1675390tag.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1675390tag.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1675390tag.LIZLLL);
    }

    public final int hashCode() {
        Function1<Aweme, Integer> function1 = this.LIZ;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        Function1<Aweme, Integer> function12 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (function12 == null ? 0 : function12.hashCode())) * 31;
        C1675410tai c1675410tai = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1675410tai == null ? 0 : c1675410tai.hashCode())) * 31;
        C1675400tah c1675400tah = this.LIZLLL;
        return iHashCode3 + (c1675400tah != null ? c1675400tah.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ACTInteractionConfig(bottomMargin=");
        sb.append(this.LIZ);
        sb.append(", horizontalMargin=");
        sb.append(this.LIZIZ);
        sb.append(", dislikeConfig=");
        sb.append(this.LIZJ);
        sb.append(", actionConfig=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C1675390tag(C1675410tai c1675410tai, C1675400tah c1675400tah, int i) {
        C1675400tah c1675400tah2 = c1675400tah;
        C1675410tai c1675410tai2 = c1675410tai;
        if ((i & 4) != 0) {
            c1675410tai2 = new C1675410tai(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 63);
        }
        if ((i & 8) != 0) {
            c1675400tah2 = new C1675400tah((Function1) null, (Function1) (0 == true ? 1 : 0), (Function1) (0 == true ? 1 : 0), (Function1) (0 == true ? 1 : 0), (Function2) (0 == true ? 1 : 0), 63);
        }
        this(null, null, c1675410tai2, c1675400tah2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1675390tag(Function1<? super Aweme, Integer> function1, Function1<? super Aweme, Integer> function12, C1675410tai c1675410tai, C1675400tah c1675400tah) {
        this.LIZ = function1;
        this.LIZIZ = function12;
        this.LIZJ = c1675410tai;
        this.LIZLLL = c1675400tah;
    }
}
