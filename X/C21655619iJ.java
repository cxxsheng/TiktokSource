package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.19iJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21655619iJ {
    public int LIZ;
    public String LIZLLL;
    public String LJ;
    public String LJI;
    public long LIZIZ = 60000;
    public final Set<String> LIZJ = new HashSet();
    public int LJFF = 0;

    public final String LIZ() {
        String str;
        String str2;
        if (this.LJFF == 0 || TextUtils.isEmpty(this.LIZLLL)) {
            return null;
        }
        if (TextUtils.isEmpty(this.LJI)) {
            if (this.LIZLLL.startsWith("https://") && !this.LIZLLL.endsWith("/")) {
                str = this.LIZLLL;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                this.LJI = null;
                return null;
            }
            if (!TextUtils.isEmpty(this.LJ) && this.LJ.startsWith("/") && this.LJ.endsWith("/")) {
                str2 = this.LJ;
            } else {
                str2 = "/service/2/app_log/";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            this.LJI = StringBuilderCache.release(sb);
        }
        return this.LJI;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C21655619iJ) {
            C21655619iJ c21655619iJ = (C21655619iJ) obj;
            if (c21655619iJ.LIZ == this.LIZ && c21655619iJ.LIZIZ == this.LIZIZ && TextUtils.equals(c21655619iJ.LIZLLL, this.LIZLLL) && TextUtils.equals(c21655619iJ.LJ, this.LJ) && c21655619iJ.LJFF == this.LJFF && c21655619iJ.LIZJ.containsAll(this.LIZJ) && this.LIZJ.containsAll(c21655619iJ.LIZJ)) {
                return true;
            }
            return false;
        }
        return super.equals(obj);
    }
}
