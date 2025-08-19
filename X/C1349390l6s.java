package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l6s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349390l6s {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Function1<EventMapBuilder, EventMapBuilder> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C1349390l6s() {
        this((String) null, (String) (0 == true ? 1 : 0), (Function1) (0 == true ? 1 : 0), 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1349390l6s)) {
            return false;
        }
        C1349390l6s c1349390l6s = (C1349390l6s) obj;
        return Intrinsics.areEqual(this.LIZ, c1349390l6s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1349390l6s.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1349390l6s.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1349390l6s.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVSceneInfo(name=");
        sb.append(this.LIZ);
        sb.append(", tag=");
        sb.append(this.LIZIZ);
        sb.append(", action=");
        sb.append(this.LIZJ);
        sb.append(", paramsBuilder=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1349390l6s(String name, String str, String str2, Function1<? super EventMapBuilder, ? extends EventMapBuilder> paramsBuilder) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(paramsBuilder, "paramsBuilder");
        this.LIZ = name;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = paramsBuilder;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1349390l6s(String str, String str2, AFLambdaS386S0000000_28 aFLambdaS386S0000000_28, int i) {
        String str3;
        str = (i & 1) != 0 ? "" : str;
        if ((i & 2) != 0) {
            str3 = "";
        } else {
            str3 = null;
        }
        this(str, str3, (i & 4) != 0 ? "" : str2, (Function1<? super EventMapBuilder, ? extends EventMapBuilder>) ((i & 8) != 0 ? AFLambdaS386S0000000_28.get$arr$(140) : aFLambdaS386S0000000_28));
    }
}
