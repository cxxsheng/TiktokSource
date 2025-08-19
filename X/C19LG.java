package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19LG, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19LG {
    public final C19LF LIZ;
    public final Keva LIZIZ;

    public C19LG(String pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = new C19LF(0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("btn_not_consumed_keva_");
        sb.append(pageType);
        this.LIZIZ = Keva.getRepo(StringBuilderCache.release(sb));
    }
}
