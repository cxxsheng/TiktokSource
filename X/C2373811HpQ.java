package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1HpQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373811HpQ {
    public static AbstractC2372851Hns LIZ(Object obj) {
        if (obj == null) {
            return C2374611Hqi.a;
        }
        if (obj instanceof Boolean) {
            if (((Boolean) obj).booleanValue()) {
                return C2374531Hqa.c;
            }
            return C2374531Hqa.b;
        }
        if (obj instanceof Byte) {
            return new C2374071Hpq(((Byte) obj).byteValue());
        }
        if (obj instanceof Character) {
            return new C2374081Hpr(((Character) obj).charValue());
        }
        if (obj instanceof Double) {
            return new C2374321HqF(Double.doubleToLongBits(((Double) obj).doubleValue()));
        }
        if (obj instanceof Float) {
            return new C2374051Hpo(Float.floatToIntBits(((Float) obj).floatValue()));
        }
        if (obj instanceof Integer) {
            return C2374331HqG.LJIIIIZZ(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            return new C2374341HqH(((Long) obj).longValue());
        }
        if (obj instanceof Short) {
            return new C2374061Hpp(((Short) obj).shortValue());
        }
        if (obj instanceof String) {
            return new C2372681Hnb((String) obj);
        }
        if (obj instanceof Class) {
            return new C2372771Hnk(C2372751Hni.LIZ((Class) obj).LIZIZ);
        }
        if (obj instanceof C2372751Hni) {
            return new C2372771Hnk(((C2372751Hni) obj).LIZIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Not a constant: ");
        sb.append(obj);
        throw new UnsupportedOperationException(StringBuilderCache.release(sb));
    }
}
