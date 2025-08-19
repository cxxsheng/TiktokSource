package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18DW, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18DW {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final Function1<Boolean, Unit> LIZJ;
    public final Aweme LIZLLL;
    public final String LJ;

    public C18DW() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18DW)) {
            return false;
        }
        C18DW c18dw = (C18DW) obj;
        return Intrinsics.areEqual(this.LIZ, c18dw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c18dw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c18dw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c18dw.LIZLLL) && Intrinsics.areEqual(this.LJ, c18dw.LJ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (((aweme == null ? 0 : aweme.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        Function1<Boolean, Unit> function1 = this.LIZJ;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        Aweme aweme2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (aweme2 == null ? 0 : aweme2.hashCode())) * 31;
        String str = this.LJ;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(aweme=");
        sb.append(this.LIZ);
        sb.append(", closeText=");
        sb.append(this.LIZIZ);
        sb.append(", close=");
        sb.append(this.LIZJ);
        sb.append(", seedAweme=");
        sb.append(this.LIZLLL);
        sb.append(", title=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C18DW(Aweme aweme, Function1 function1, Aweme aweme2, String str, int i) {
        String closeText;
        if ((i & 2) != 0) {
            closeText = "关闭";
        } else {
            closeText = null;
        }
        function1 = (i & 4) != 0 ? null : function1;
        aweme2 = (i & 8) != 0 ? null : aweme2;
        str = (i & 16) != 0 ? null : str;
        Intrinsics.checkNotNullParameter(closeText, "closeText");
        this.LIZ = aweme;
        this.LIZIZ = closeText;
        this.LIZJ = function1;
        this.LIZLLL = aweme2;
        this.LJ = str;
    }
}
