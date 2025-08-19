package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.absettings.SearchDulRecommendCardConfigExpTest;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886630Yja {
    public final InterfaceC886530YjQ LIZ;
    public final C886620YjZ LIZIZ;
    public final C886740Yjl LIZJ;

    public C886630Yja(C886710Yji cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.LIZ = cardContext;
        this.LIZIZ = new C886620YjZ(cardContext);
        this.LIZJ = new C886740Yjl(cardContext);
    }

    public final void LIZ(String str) {
        if (SearchTool.LJIIJJI() && SearchDulRecommendCardConfigExpTest.LIZ().LIZ()) {
            InterfaceC886480YjL interfaceC886480YjLLJJJLZIJ = this.LIZ.LJJJLZIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wsy_logger --> msg: ");
            sb.append(str);
            interfaceC886480YjLLJJJLZIJ.e(StringBuilderCache.release(sb));
        }
    }
}
