package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;

/* renamed from: X.0jAd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1274840jAd {
    public volatile boolean LIZ;
    public final C1274830jAc[] LIZIZ;
    public int LIZJ;

    public C1274840jAd() {
        C1274830jAc[] c1274830jAcArr = new C1274830jAc[1];
        this.LIZIZ = c1274830jAcArr;
        for (int length = c1274830jAcArr.length - 1; length >= 0; length--) {
            this.LIZIZ[length] = new C1274830jAc();
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BigJankPool{isUse=");
        sb.append(this.LIZ);
        sb.append(", bigJankInfos=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", index=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
