package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0JBy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492230JBy {
    public final String LIZ;
    public String LIZIZ;
    public boolean LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscriptionFromServer{tpl_id=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", accept=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C492230JBy(String str) {
        this.LIZ = str;
    }

    public C492230JBy(String str, String str2, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
    }
}
