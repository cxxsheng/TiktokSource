package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14PM, reason: invalid class name */
/* loaded from: classes37.dex */
public class C14PM extends C14PL {
    public final float LIZJ;

    @Override // X.C14PL
    public final String LIZ(Object obj) {
        if (obj instanceof Float) {
            if (((Number) obj).floatValue() > this.LIZJ) {
                return "fast";
            }
            if (((Number) obj).floatValue() <= this.LIZJ) {
                return "slow";
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14PM(float f, String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZJ = f;
    }
}
