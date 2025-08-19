package X;

import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ChronoUnit;
import bytedance.jvm.time.temporal.UnsupportedTemporalTypeException;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1HsE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final /* synthetic */ class C2375551HsE {
    public static InterfaceC2375371Hrw LIZ(InterfaceC2374931HrE interfaceC2374931HrE, InterfaceC2375371Hrw interfaceC2375371Hrw) {
        return interfaceC2375371Hrw.with(ChronoField.ERA, interfaceC2374931HrE.getValue());
    }

    public static int LIZIZ(InterfaceC2374931HrE interfaceC2374931HrE, InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg == ChronoField.ERA) {
            return interfaceC2374931HrE.getValue();
        }
        return C2375201Hrf.LIZ(interfaceC2374931HrE, interfaceC2375211Hrg);
    }

    public static Object LJ(InterfaceC2374931HrE interfaceC2374931HrE, InterfaceC2374941HrF interfaceC2374941HrF) {
        if (interfaceC2374941HrF == C2375101HrV.LIZJ) {
            return ChronoUnit.ERAS;
        }
        return C2375201Hrf.LIZIZ(interfaceC2374931HrE, interfaceC2374941HrF);
    }

    public static boolean LIZLLL(InterfaceC2374931HrE interfaceC2374931HrE, InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg instanceof ChronoField) {
            if (interfaceC2375211Hrg == ChronoField.ERA) {
                return true;
            }
            return false;
        }
        if (interfaceC2375211Hrg != null && interfaceC2375211Hrg.isSupportedBy(interfaceC2374931HrE)) {
            return true;
        }
        return false;
    }

    public static long LIZJ(InterfaceC2374931HrE interfaceC2374931HrE, InterfaceC2375211Hrg interfaceC2375211Hrg) {
        if (interfaceC2375211Hrg == ChronoField.ERA) {
            return interfaceC2374931HrE.getValue();
        }
        if (!(interfaceC2375211Hrg instanceof ChronoField)) {
            return interfaceC2375211Hrg.getFrom(interfaceC2374931HrE);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unsupported field: ");
        sb.append(interfaceC2375211Hrg);
        throw new UnsupportedTemporalTypeException(StringBuilderCache.release(sb));
    }
}
