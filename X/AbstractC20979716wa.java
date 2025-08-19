package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.16wa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC20979716wa {
    public final C20975716vw LIZ;
    public final String LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("State.");
        sb.append(this.LIZIZ);
        sb.append('=');
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public AbstractC20979716wa(C20975716vw c20975716vw, String str) {
        this.LIZ = c20975716vw;
        this.LIZIZ = str;
    }
}
