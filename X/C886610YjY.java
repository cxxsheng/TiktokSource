package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.absettings.SearchDulRecommendCardConfigExpTest;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YjY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886610YjY {
    public final InterfaceC886530YjQ LIZ;
    public final C886630Yja LIZIZ;
    public final C886600YjX LIZJ;
    public final C886620YjZ LIZLLL;

    public final boolean LIZ() {
        int iLIZ = this.LIZLLL.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DoubleCardWaterfallHelper isInsertCardInScreen - index = ");
        sb.append(iLIZ);
        LIZIZ(StringBuilderCache.release(sb));
        if (iLIZ > 0) {
            return true;
        }
        return false;
    }

    public C886610YjY(C886710Yji cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.LIZ = cardContext;
        this.LIZIZ = new C886630Yja(cardContext);
        this.LIZJ = new C886600YjX(cardContext);
        this.LIZLLL = new C886620YjZ(cardContext);
    }

    public final void LIZIZ(String str) {
        if (SearchTool.LJIIJJI() && SearchDulRecommendCardConfigExpTest.LIZ().LIZ()) {
            InterfaceC886480YjL interfaceC886480YjLLJJJLZIJ = this.LIZ.LJJJLZIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wsy_logger --> msg: ");
            sb.append(str);
            interfaceC886480YjLLJJJLZIJ.e(StringBuilderCache.release(sb));
        }
    }

    public final void LIZJ(String str) {
        if (SearchTool.LJIIJJI() && SearchDulRecommendCardConfigExpTest.LIZ().LIZ()) {
            InterfaceC886480YjL interfaceC886480YjLLJJJLZIJ = this.LIZ.LJJJLZIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wsy_logger --> msg: ");
            sb.append(str);
            interfaceC886480YjLLJJJLZIJ.e(StringBuilderCache.release(sb));
            SearchTool.LJIILL(str);
        }
    }
}
