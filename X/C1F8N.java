package X;

import Y.AObjectS53S0000000_52;
import bytedance.jvm.time.DateTimeException;
import bytedance.jvm.time.ZoneOffset;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.datetime.DateTimeFormatException;
import kotlinx.datetime.UtcOffset;

/* renamed from: X.1F8N, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F8N {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new AObjectS53S0000000_52(0));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS53S0000000_52(1));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new AObjectS53S0000000_52(2));

    public static final UtcOffset LIZ(CharSequence charSequence, C2374961HrH c2374961HrH) {
        try {
            return new UtcOffset((ZoneOffset) c2374961HrH.LIZIZ(charSequence, new InterfaceC2374941HrF() { // from class: X.1F8O
                @Override // X.InterfaceC2374941HrF
                public final Object LIZ(InterfaceC2375081HrT interfaceC2375081HrT) {
                    return ZoneOffset.from(interfaceC2375081HrT);
                }
            }));
        } catch (DateTimeException e) {
            throw new DateTimeFormatException(e);
        }
    }
}
