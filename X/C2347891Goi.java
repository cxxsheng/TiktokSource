package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Goi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2347891Goi extends AbstractC2347881Goh {
    public final String a;
    public final AbstractC2347881Goh b;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append(" ");
        sb.append(this.b);
        return StringBuilderCache.release(sb);
    }

    public C2347891Goi(String str, AbstractC2347881Goh abstractC2347881Goh) {
        this.a = str;
        this.b = abstractC2347881Goh;
    }
}
