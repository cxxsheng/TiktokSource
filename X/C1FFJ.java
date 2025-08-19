package X;

import android.text.TextUtils;
import java.io.File;

/* renamed from: X.1FFJ, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FFJ {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public File LIZLLL;
    public boolean LJ = true;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C1FFJ)) {
            return false;
        }
        C1FFJ c1ffj = (C1FFJ) obj;
        if (TextUtils.equals(this.LIZIZ, c1ffj.LIZIZ) && TextUtils.equals(this.LIZJ, c1ffj.LIZJ) && TextUtils.equals(this.LIZ, c1ffj.LIZ)) {
            return true;
        }
        return false;
    }
}
