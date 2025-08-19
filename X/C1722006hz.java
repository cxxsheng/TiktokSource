package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06hz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1722006hz {
    public boolean LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;

    public /* synthetic */ C1722006hz(boolean z, String str, int i) {
        this(z, 0, (i & 4) != 0 ? "default" : str);
    }

    public C1722006hz(boolean z, int i, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = source;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("block:");
        sb.append(this.LIZ);
        sb.append(",token:");
        sb.append(i);
        sb.append(",source:");
        sb.append(source);
        ALogger.w("ToolbarLandscapeBlockEvent", StringBuilderCache.release(sb));
    }
}
