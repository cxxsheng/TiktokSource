package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WeI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832390WeI implements InterfaceC1101630efG {
    public final String LIZ;

    public C832390WeI(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = tag;
    }

    @Override // X.InterfaceC1101630efG
    public final void log(String message, Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lvt_");
        sb.append(this.LIZ);
        CrashlyticsWrapper.log(4, StringBuilderCache.release(sb), message);
        if (th != null) {
            CrashlyticsWrapper.logException(th);
        }
    }
}
