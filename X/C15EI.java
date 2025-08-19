package X;

import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15EI, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15EI {
    public final PushGuideMessage LIZ;
    public final Throwable LIZIZ;
    public final Map<String, String> LIZJ;

    public C15EI() {
        this(null, null, 7);
    }

    public C15EI(PushGuideMessage pushGuideMessage, Throwable th, int i) {
        pushGuideMessage = (i & 1) != 0 ? null : pushGuideMessage;
        th = (i & 2) != 0 ? null : th;
        HashMap extra = (i & 4) != 0 ? new HashMap() : null;
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = pushGuideMessage;
        this.LIZIZ = th;
        this.LIZJ = extra;
    }
}
