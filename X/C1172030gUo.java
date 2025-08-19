package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gUo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1172030gUo extends C1171950gUg {
    public final C1172020gUn LIZIZ() {
        C1172020gUn c1172020gUn = new C1172020gUn(this.LIZ);
        c1172020gUn.LIZ(this);
        return c1172020gUn;
    }

    public final void LIZJ(boolean z) {
        this.LJJIIZI = Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1172030gUo(SearchRequestTrigger trigger) {
        super(trigger);
        Intrinsics.checkNotNullParameter(trigger, "trigger");
    }

    public final void LIZLLL(String str) {
        this.LIZIZ = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setKeyword: ");
        sb.append(str);
        CachalotALog.LJ("SearchRequestParamsEnv", StringBuilderCache.release(sb));
    }

    public final void LJ(String str) {
        this.LIZJ = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSearchSource: ");
        sb.append(str);
        CachalotALog.LJ("SearchRequestParamsEnv", StringBuilderCache.release(sb));
    }
}
