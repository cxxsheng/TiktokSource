package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1CD4, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CD4 {
    public volatile C1CDU LIZ;

    public C1CD4(C1CD6 c1cd6, C1CDR c1cdr) {
        this.LIZ = new C1CDU(new C2230811CCu(c1cd6, c1cdr), c1cd6, c1cdr);
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("null == mImpl?");
        sb.append(this.LIZ == null);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("MP.ad.Ctrl.Interstitial", objArr);
    }
}
