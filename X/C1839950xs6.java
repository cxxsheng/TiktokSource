package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xs6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1839950xs6 {
    public final Function2<AbstractC1840860xtZ, InterfaceC1838970xqW, Unit> LIZ;
    public final Function3<Context, AbstractC1840860xtZ, InterfaceC1838970xqW, Unit> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1839950xs6)) {
            return false;
        }
        C1839950xs6 c1839950xs6 = (C1839950xs6) obj;
        return Intrinsics.areEqual(this.LIZ, c1839950xs6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1839950xs6.LIZIZ);
    }

    public final int hashCode() {
        Function2<AbstractC1840860xtZ, InterfaceC1838970xqW, Unit> function2 = this.LIZ;
        int iHashCode = (function2 == null ? 0 : function2.hashCode()) * 31;
        Function3<Context, AbstractC1840860xtZ, InterfaceC1838970xqW, Unit> function3 = this.LIZIZ;
        return iHashCode + (function3 != null ? function3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IndicatorConfig(onShowIndicator=");
        sb.append(this.LIZ);
        sb.append(", onClickIndicator=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1839950xs6() {
        this(null, null);
    }

    public C1839950xs6(Function3 function3, Function2 function2) {
        this.LIZ = function2;
        this.LIZIZ = function3;
    }
}
