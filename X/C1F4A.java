package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.1F4A, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F4A<Receiver> extends C1F40<Receiver> {
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final C11I8<Receiver, Integer> LJ;
    public final boolean LJFF;

    @Override // X.C1F40
    public final InterfaceC1757080viR LIZ(CharSequence input, int i, int i2, C1F45 c1f45) {
        Intrinsics.checkNotNullParameter(input, "input");
        Integer num = this.LIZLLL;
        if (num != null && i2 - i > num.intValue()) {
            return new C1757070viQ(this.LIZLLL.intValue());
        }
        Integer num2 = this.LIZJ;
        if (num2 != null && i2 - i < num2.intValue()) {
            return new C1757060viP(this.LIZJ.intValue());
        }
        int iCharAt = 0;
        while (true) {
            if (i < i2) {
                iCharAt = (iCharAt * 10) + (((String) input).charAt(i) - '0');
                if (iCharAt < 0) {
                    break;
                }
                i++;
            } else {
                Integer numValueOf = Integer.valueOf(iCharAt);
                if (numValueOf != null) {
                    C11I8<Receiver, Integer> c11i8 = this.LJ;
                    boolean z = this.LJFF;
                    int iIntValue = numValueOf.intValue();
                    if (z) {
                        iIntValue = -iIntValue;
                    }
                    Integer numLIZJ = c11i8.LIZJ(c1f45, Integer.valueOf(iIntValue));
                    if (numLIZJ == null) {
                        return null;
                    }
                    return new C1757040viN(numLIZJ);
                }
            }
        }
        return new InterfaceC1757080viR() { // from class: X.0viS
            @Override // X.InterfaceC1757080viR
            public final String errorMessage() {
                return "expected an Int value";
            }
        };
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1F4A(Integer num, Integer num2, InterfaceC2304971F4a setter, String name, boolean z) {
        Integer num3;
        Intrinsics.checkNotNullParameter(setter, "setter");
        Intrinsics.checkNotNullParameter(name, "name");
        if (Intrinsics.areEqual(num, num2)) {
            num3 = num;
        } else {
            num3 = null;
        }
        super(num3, name);
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = setter;
        this.LJFF = z;
        if (num3 != null && !new IntRange(1, 9).contains(num3.intValue())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid length for field ");
            sb.append(name);
            sb.append(": ");
            sb.append(num3);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
    }
}
