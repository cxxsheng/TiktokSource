package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CCF, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CCF extends C0CCV {
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public /* synthetic */ C0CCF() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowServer(scene=");
        sb.append(this.LIZIZ);
        sb.append(",uiLayout=");
        sb.append(this.LIZJ);
        sb.append(",reqFrom=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0CCF(int i, int i2, String reqFrom, String str) {
        super(reqFrom);
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = str;
    }
}
