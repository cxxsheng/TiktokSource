package X;

import android.os.Bundle;
import com.bytedance.ies.uikit.base.AbsFragment;

/* renamed from: X.0jvE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1303730jvE {
    public final Class<? extends AbsFragment> LIZ;
    public final String LIZIZ;
    public final Bundle LIZJ = null;
    public final float LIZLLL;
    public final int LJ;

    public final int hashCode() {
        return (this.LIZIZ.hashCode() * 31) + this.LJ;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1303730jvE) {
            C1303730jvE c1303730jvE = (C1303730jvE) obj;
            if (this.LIZIZ.equals(c1303730jvE.LIZIZ) && this.LJ == c1303730jvE.LJ) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C1303730jvE(Class cls, String str, int i, float f) {
        this.LIZ = cls;
        this.LIZIZ = str;
        this.LJ = i;
        this.LIZLLL = f;
    }
}
