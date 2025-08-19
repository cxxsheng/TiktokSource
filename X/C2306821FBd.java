package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1FBd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2306821FBd extends AbstractC2306811FBc {
    /* JADX WARN: Illegal instructions before constructor call */
    public C2306821FBd(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("strategy_verify_failed - ");
        sb.append(str);
        super(StringBuilderCache.release(sb));
    }
}
