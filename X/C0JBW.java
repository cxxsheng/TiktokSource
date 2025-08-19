package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0JBW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JBW {
    public String LIZ;
    public int LIZIZ;

    public C0JBW() {
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserSubscription{tpl_id=");
        sb.append(this.LIZ);
        sb.append(", action=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0JBW(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
