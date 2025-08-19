package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.filter.FilterBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S2Q, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S2Q implements InterfaceC718980S2b {
    public static final /* synthetic */ int LIZJ = 0;
    public final String LIZ;
    public final C0S2R LIZIZ;

    public C0S2Q(String str, C0S2T c0s2t) {
        this.LIZ = str;
        this.LIZIZ = c0s2t;
    }

    @Override // X.InterfaceC718980S2b
    public final void LIZ(FilterBean filterBean, int i) {
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        C0S2R c0s2r = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('-');
        sb.append(filterBean.getId());
        c0s2r.LIZIZ(i, StringBuilderCache.release(sb), filterBean.getCompareKey());
    }

    @Override // X.InterfaceC718980S2b
    public final int LIZIZ(FilterBean filterBean, InterfaceC713140RrR getter) {
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        Intrinsics.checkNotNullParameter(getter, "getter");
        C0S2R c0s2r = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('-');
        sb.append(filterBean.getId());
        int iLIZ = c0s2r.LIZ(StringBuilderCache.release(sb), filterBean.getCompareKey());
        if (iLIZ == -1) {
            return C0S6L.LJ(filterBean, C0S6L.LIZIZ(filterBean, getter), getter);
        }
        return iLIZ;
    }
}
