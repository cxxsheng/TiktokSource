package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.format.OffsetFields$sign$1;

/* renamed from: X.1F4U, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F4U<Target> extends C1F4T<Target, Integer> {
    public final InterfaceC2304971F4a<Target, Integer> LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final C1F4Z<Target> LJFF;
    public final int LJI;

    @Override // X.C1F4S
    public final InterfaceC2304971F4a<Target, Integer> LIZ() {
        return this.LIZ;
    }

    @Override // X.C1F4S
    public final Object getDefaultValue() {
        return this.LJ;
    }

    @Override // X.C1F4S
    public final String getName() {
        return this.LIZLLL;
    }

    @Override // X.C1F4S
    public final C1F4Z<Target> getSign() {
        return this.LJFF;
    }

    public C1F4U(C2304981F4b accessor, int i, int i2, Integer num, OffsetFields$sign$1 offsetFields$sign$1, int i3) {
        String name;
        int i4;
        if ((i3 & 8) != 0) {
            name = accessor.getName();
        } else {
            name = null;
        }
        num = (i3 & 16) != 0 ? null : num;
        offsetFields$sign$1 = (i3 & 32) != 0 ? null : offsetFields$sign$1;
        Intrinsics.checkNotNullParameter(accessor, "accessor");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = accessor;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = name;
        this.LJ = num;
        this.LJFF = offsetFields$sign$1;
        if (i2 < 10) {
            i4 = 1;
        } else if (i2 < 100) {
            i4 = 2;
        } else if (i2 < 1000) {
            i4 = 3;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Max value ");
            sb.append(i2);
            sb.append(" is too large");
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        this.LJI = i4;
    }
}
