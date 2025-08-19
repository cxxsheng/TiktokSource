package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cdc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023730cdc extends AbstractC1023740cdd {
    public final Aweme LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Succeeded(");
        sb.append(this.LIZLLL);
        sb.append(" position=");
        sb.append(this.LIZIZ);
        sb.append(", cardType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1023730cdc(String cardType, int i, Aweme aweme, String insertReason) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        Intrinsics.checkNotNullParameter(insertReason, "insertReason");
        this.LIZ = aweme;
        this.LIZIZ = i;
        this.LIZJ = cardType;
        this.LIZLLL = insertReason;
    }
}
