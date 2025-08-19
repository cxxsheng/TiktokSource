package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.18LK, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18LK {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean LIZ() {
        int i = this.LIZ;
        if (i != -7 && i != -6) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CalendarRemindResult{code=");
        sb.append(this.LIZ);
        sb.append(", message='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C18LK(int i, String str) {
        this.LIZIZ = "";
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
