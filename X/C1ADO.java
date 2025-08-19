package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ADO, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ADO<RequestParam> {
    public final C1ADX LIZ;
    public final RequestParam LIZIZ;
    public final C1ADP LIZJ;
    public final boolean LIZLLL;

    public /* synthetic */ C1ADO() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("status(param: ");
        sb.append(this.LIZIZ);
        sb.append(", type: ");
        sb.append(this.LIZ);
        sb.append(", trigger: ");
        sb.append(this.LIZJ);
        sb.append(", isOtherReqRunning: ");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1ADO(C1ADX statusType, RequestParam requestparam, C1ADP triggerType, boolean z) {
        Intrinsics.checkNotNullParameter(statusType, "statusType");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        this.LIZ = statusType;
        this.LIZIZ = requestparam;
        this.LIZJ = triggerType;
        this.LIZLLL = z;
    }
}
