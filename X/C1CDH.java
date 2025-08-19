package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1CDH, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CDH {
    public volatile C1CDB LIZ;

    public C1CDH(C1CD6 c1cd6, C1CDR c1cdr) {
        this.LIZ = new C1CDB(c1cd6, c1cdr);
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("null == mImpl?");
        sb.append(this.LIZ == null);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("MP.ad.Ctrl.GameBanner", objArr);
    }
}
