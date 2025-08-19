package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;

/* renamed from: X.0R9a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C695310R9a {
    public long LIZ;
    public final ShortVideoContext LIZIZ;

    public C695310R9a() {
    }

    public C695310R9a(ShortVideoContext shortVideoContext) {
        this.LIZIZ = shortVideoContext;
    }

    public final long LIZ(String str) {
        ShortVideoContext shortVideoContext;
        int i;
        long jLIZIZ = C694460R5t.LIZIZ();
        if (C686960QqJ.LIZ(this.LIZIZ) && (shortVideoContext = this.LIZIZ) != null && ((i = shortVideoContext.x2) == 15 || i == 2)) {
            jLIZIZ = shortVideoContext.X6;
        }
        if (!C2268221DjV.LIZ().LJIJJLI().getDurationMode(true)) {
            jLIZIZ = this.LIZ;
            if (jLIZIZ <= 0) {
                jLIZIZ = 15000;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            long jLJJJI = C2268221DjV.LIZ().LJLJLLL().LJJJI(str);
            if (jLJJJI != -1) {
                return Math.min(jLIZIZ, jLJJJI);
            }
        }
        return jLIZIZ;
    }
}
