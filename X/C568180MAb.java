package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0MAb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568180MAb extends AbstractC568190MAc {
    public final String LIZ = "date_modified";

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" DESC");
        return StringBuilderCache.release(sb);
    }
}
