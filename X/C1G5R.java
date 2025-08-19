package X;

import java.util.Objects;

/* renamed from: X.1G5R, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G5R {
    public final String LIZ;
    public C1G5G LIZIZ;

    public final C1G5Q LIZ() {
        String str = this.LIZ;
        C1G5G c1g5g = this.LIZIZ;
        if (c1g5g == null) {
            c1g5g = C1G5J.d;
        }
        Objects.requireNonNull(str, "name");
        Objects.requireNonNull(c1g5g, "attributes");
        return new C1G5Q(str, c1g5g);
    }

    public C1G5R(String str) {
        this.LIZ = str;
    }
}
