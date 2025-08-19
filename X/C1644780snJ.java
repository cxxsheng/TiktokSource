package X;

import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0snJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1644780snJ extends AbstractC1644770snI {
    public final ApiException LIZLLL;
    public final boolean LJ;

    @Override // X.AbstractC1644790snK
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApiFailed , code is ");
        sb.append(this.LIZLLL.getErrorCode());
        sb.append(", message is : ");
        sb.append(this.LIZLLL.getMessage());
        sb.append(", isHandler is : ");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1644780snJ(ApiException originException, boolean z, int i) {
        super(i);
        Intrinsics.checkNotNullParameter(originException, "originException");
        this.LIZLLL = originException;
        this.LJ = z;
    }
}
