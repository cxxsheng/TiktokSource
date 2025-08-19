package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.16iq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC20894516iq {
    public final String LIZ;
    public final String LIZIZ;

    public final String toString() {
        String str = this.LIZIZ;
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append('_');
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                return strRelease;
            }
        }
        return this.LIZ;
    }

    public AbstractC20894516iq(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
