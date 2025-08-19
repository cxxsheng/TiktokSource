package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.110O, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C110O {
    public int LIZ;

    public C110O(int i) {
        this.LIZ = i;
    }

    public final void LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUnReadCount: old=");
        sb.append(this.LIZ);
        sb.append(", new=");
        sb.append(i);
        C19437810uT.LIZ(StringBuilderCache.release(sb));
        this.LIZ = Math.max(0, i);
    }
}
