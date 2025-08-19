package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b2Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962230b2Q {
    public final String LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;

    public C962230b2Q() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C962230b2Q)) {
            return false;
        }
        C962230b2Q c962230b2Q = (C962230b2Q) obj;
        return Intrinsics.areEqual(this.LIZ, c962230b2Q.LIZ) && Intrinsics.areEqual(this.LIZIZ, c962230b2Q.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c962230b2Q.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c962230b2Q.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendBubbleStruct(text=");
        sb.append(this.LIZ);
        sb.append(", doOnShow=");
        sb.append(this.LIZIZ);
        sb.append(", doOnDismiss=");
        sb.append(this.LIZJ);
        sb.append(", doOnClick=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C962230b2Q(String str, Function0 doOnShow, Function0 doOnDismiss) {
        AFLambdaS321S0000000_23 doOnClick = AFLambdaS321S0000000_23.get$arr$(530);
        Intrinsics.checkNotNullParameter(doOnShow, "doOnShow");
        Intrinsics.checkNotNullParameter(doOnDismiss, "doOnDismiss");
        Intrinsics.checkNotNullParameter(doOnClick, "doOnClick");
        this.LIZ = str;
        this.LIZIZ = doOnShow;
        this.LIZJ = doOnDismiss;
        this.LIZLLL = doOnClick;
    }
}
