package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0M9c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC567930M9c {
    public boolean LIZ;

    public abstract String[] LIZIZ();

    public abstract String LIZJ();

    public abstract AbstractC567930M9c LIZLLL();

    public final String toString() {
        return LIZ();
    }

    public final String LIZ() {
        if (this.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NOT ");
            sb.append(LIZJ());
            return StringBuilderCache.release(sb);
        }
        return LIZJ();
    }
}
