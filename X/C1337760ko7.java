package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ko7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337760ko7 {
    public static C0LMC LIZ(FeedParam feedParam, Bundle bundle, String str) {
        if (ToolsDetailServiceImpl.LJJIJIIJI().LJJII().contains(str)) {
            InterfaceC1668680tPr interfaceC1668680tPrLJIILL = C1337670kny.LIZIZ.LJIILL(feedParam, bundle);
            Intrinsics.checkNotNull(interfaceC1668680tPrLJIILL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel");
            return (C0LMC) interfaceC1668680tPrLJIILL;
        }
        InterfaceC1668680tPr interfaceC1668680tPrLIZJ = C1337670kny.LIZIZ.LIZJ(feedParam, bundle);
        Intrinsics.checkNotNull(interfaceC1668680tPrLIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.panel.DetailFragmentPanel");
        return (C0LMC) interfaceC1668680tPrLIZJ;
    }
}
