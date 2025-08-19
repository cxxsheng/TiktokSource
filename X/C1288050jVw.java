package X;

import java.util.Objects;

/* renamed from: X.0jVw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288050jVw {
    public final int LIZ;
    public final int LIZIZ = 0;
    public final C2377911Hw2 LIZJ;
    public final C1288060jVx LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1288050jVw.class != obj.getClass()) {
            return false;
        }
        C1288050jVw c1288050jVw = (C1288050jVw) obj;
        if (this.LIZ == c1288050jVw.LIZ && this.LIZIZ == c1288050jVw.LIZIZ && Objects.equals(this.LIZJ, c1288050jVw.LIZJ) && Objects.equals(this.LIZLLL, c1288050jVw.LIZLLL)) {
            return true;
        }
        return false;
    }

    public C1288050jVw(int i, C2377911Hw2 c2377911Hw2, C1288060jVx c1288060jVx) {
        this.LIZ = i;
        this.LIZJ = c2377911Hw2;
        this.LIZLLL = c1288060jVx;
    }
}
