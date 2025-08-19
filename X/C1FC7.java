package X;

import android.text.TextUtils;
import java.io.File;

/* renamed from: X.1FC7, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FC7 {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public File LIZLLL;
    public boolean LJ = true;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C1FC7)) {
            return false;
        }
        C1FC7 c1fc7 = (C1FC7) obj;
        if (TextUtils.equals(this.LIZIZ, c1fc7.LIZIZ) && TextUtils.equals(this.LIZJ, c1fc7.LIZJ) && TextUtils.equals(this.LIZ, c1fc7.LIZ)) {
            return true;
        }
        return false;
    }
}
