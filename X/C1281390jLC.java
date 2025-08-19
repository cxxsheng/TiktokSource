package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;

/* renamed from: X.0jLC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281390jLC {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public Boolean LIZLLL;
    public Set<String> LJ;
    public int LJFF;
    public long LJI;
    public long LJII;

    public C1281390jLC() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append("_");
        sb.append(this.LIZJ);
        String strRelease = StringBuilderCache.release(sb);
        if (!TextUtils.isEmpty(this.LIZ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("_");
            sb2.append(this.LIZ);
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }

    public C1281390jLC(String str, String str2, String str3) {
        this.LJI = -1L;
        this.LJII = -1L;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZ = str3;
    }
}
