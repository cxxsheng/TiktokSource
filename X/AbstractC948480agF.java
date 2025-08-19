package X;

/* renamed from: X.0agF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC948480agF {
    public final double LIZ() {
        if (this instanceof C948460agD) {
            return ((C948460agD) this).LIZ;
        }
        if (this instanceof C948450agC) {
            return ((C948450agC) this).LIZ;
        }
        if (this instanceof C948470agE) {
            return ((C948470agE) this).LIZ;
        }
        throw new Error("Illegal conversion");
    }

    public final long LIZIZ() {
        if (this instanceof C948470agE) {
            return ((C948470agE) this).LIZ;
        }
        if (this instanceof C948450agC) {
            return ((C948450agC) this).LIZ;
        }
        if (this instanceof C948460agD) {
            double d = ((C948460agD) this).LIZ;
            if (d >= -9.223372036854776E18d && d <= 9.223372036854776E18d) {
                return (long) d;
            }
            throw new Error("Unsafe conversion from Double to Long");
        }
        throw new Error("Illegal conversion");
    }
}
