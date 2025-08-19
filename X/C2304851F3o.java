package X;

import Y.AObjectS755S0100000_50;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F3o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304851F3o<Output> implements InterfaceC2304871F3q<Output> {
    public final Function2<Output, Boolean, Unit> LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;

    public final String toString() {
        return this.LIZJ;
    }

    public C2304851F3o(boolean z, String whatThisExpects, AObjectS755S0100000_50 isNegativeSetter) {
        Intrinsics.checkNotNullParameter(isNegativeSetter, "isNegativeSetter");
        Intrinsics.checkNotNullParameter(whatThisExpects, "whatThisExpects");
        this.LIZ = isNegativeSetter;
        this.LIZIZ = z;
        this.LIZJ = whatThisExpects;
    }

    @Override // X.InterfaceC2304871F3q
    public final Object LIZ(CharSequence input, C1F45 c1f45, int i) {
        Intrinsics.checkNotNullParameter(input, "input");
        String str = (String) input;
        if (i >= str.length()) {
            return Integer.valueOf(i);
        }
        final char cCharAt = str.charAt(i);
        if (cCharAt == '-') {
            this.LIZ.invoke(c1f45, Boolean.TRUE);
            return Integer.valueOf(i + 1);
        }
        if (cCharAt == '+' && this.LIZIZ) {
            this.LIZ.invoke(c1f45, Boolean.FALSE);
            return Integer.valueOf(i + 1);
        }
        return C2304881F3r.LIZ(i, new Function0() { // from class: X.1F3p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                C2304851F3o this$0 = this.a;
                char c = cCharAt;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Expected ");
                sb.append(this$0.LIZJ);
                sb.append(" but got ");
                sb.append(c);
                return StringBuilderCache.release(sb);
            }
        });
    }
}
