package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0snP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644840snP extends AbstractC1644770snI {
    public final String LIZLLL;

    @Override // X.AbstractC1644790snK
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InvalidEnv, errMessage is ");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1644840snP(int i, String errMsg) {
        super(i);
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        this.LIZLLL = errMsg;
    }
}
