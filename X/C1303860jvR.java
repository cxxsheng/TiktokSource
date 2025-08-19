package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;

/* renamed from: X.0jvR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1303860jvR {
    public final Class<? extends TeenAmeBaseFragment> LIZ;
    public final String LIZIZ;
    public final Bundle LIZJ = null;
    public float LIZLLL;
    public final int LJ;

    public final int hashCode() {
        return (this.LIZIZ.hashCode() * 31) + this.LJ;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1303860jvR) {
            C1303860jvR c1303860jvR = (C1303860jvR) obj;
            if (this.LIZIZ.equals(c1303860jvR.LIZIZ) && this.LJ == c1303860jvR.LJ) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C1303860jvR(Class cls, String str, int i, float f) {
        this.LIZ = cls;
        this.LIZIZ = str;
        this.LJ = i;
        this.LIZLLL = f;
    }
}
