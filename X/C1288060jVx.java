package X;

import java.util.Arrays;

/* renamed from: X.0jVx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288060jVx {
    public final String[] LIZ;

    public C1288060jVx(String[] strArr) {
        this.LIZ = strArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1288060jVx.class == obj.getClass()) {
            return Arrays.equals(this.LIZ, ((C1288060jVx) obj).LIZ);
        }
        return false;
    }
}
