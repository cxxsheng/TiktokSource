package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1CDJ, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CDJ {
    public volatile C1CDY LIZ;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1CDY] */
    public C1CDJ(final C1CD6 c1cd6, final C1CDR c1cdr) {
        this.LIZ = new C1CD2(c1cd6, c1cdr) { // from class: X.1CDY
        };
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("null == mImpl?");
        sb.append(this.LIZ == null);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("MP.ad.Ctrl.GameBanner", objArr);
    }
}
