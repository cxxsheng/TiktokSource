package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dzm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C361590Dzm {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ;
    public final String LIZIZ;
    public C0E05 LIZJ;

    public C361590Dzm(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ = sessionId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("YATA-OrderSearchResultStarter-");
        sb.append(sessionId);
        this.LIZIZ = StringBuilderCache.release(sb);
    }
}
