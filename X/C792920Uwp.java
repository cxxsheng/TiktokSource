package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uwp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C792920Uwp extends C21607119aU {
    @Override // X.C21607119aU
    public final String LJJJZ() {
        return "赞";
    }

    @Override // X.C21607119aU
    public final String LJJLJ(long j, Aweme aweme, boolean z, boolean z2) {
        getQuery().LJIIJ(R.id.f6g).LJJIJLIJ(0);
        String strLJJL = LJJL(j, aweme);
        getQuery().LJIIJ(R.id.f6g).LJJIII(strLJJL);
        Intrinsics.checkNotNull(strLJJL);
        return strLJJL;
    }
}
