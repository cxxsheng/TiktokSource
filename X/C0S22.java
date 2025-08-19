package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.filter.FilterBean;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S22, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S22 {
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0S2P] */
    @JvmStatic
    public static C0S2P LIZ(final String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        final C0S2T c0s2t = new C0S2T("filter_intensity_resId");
        return new InterfaceC718980S2b(tag, c0s2t) { // from class: X.0S2P
            public static final /* synthetic */ int LIZJ = 0;
            public final String LIZ;
            public final C0S2R LIZIZ;

            {
                this.LIZ = tag;
                this.LIZIZ = c0s2t;
            }

            @Override // X.InterfaceC718980S2b
            public final void LIZ(FilterBean filterBean, int i) {
                Intrinsics.checkNotNullParameter(filterBean, "filterBean");
                C0S2R c0s2r = this.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append('-');
                sb.append(filterBean.getResId());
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
                sb.append(filterBean.getResId());
                int iLIZ = c0s2r.LIZ(StringBuilderCache.release(sb), filterBean.getCompareKey());
                if (iLIZ == -1) {
                    return C0S6L.LJ(filterBean, C0S6L.LIZIZ(filterBean, getter), getter);
                }
                return iLIZ;
            }
        };
    }
}
