package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0yDM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1853130yDM {
    public final String LIZ;
    public final float LIZIZ;
    public final float LIZJ;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColorRingInfo {uid = ");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1853130yDM(String str, int i) {
        float f;
        str = (i & 1) != 0 ? "" : str;
        if ((i & 4) != 0) {
            f = 360.0f;
        } else {
            f = 0.0f;
        }
        this(str, 0.0f, f);
    }

    public C1853130yDM(String str, float f, float f2) {
        this.LIZ = str;
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
