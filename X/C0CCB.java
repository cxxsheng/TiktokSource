package X;

import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CCB, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CCB extends C0CCV {
    public final SeiAppData LIZIZ;
    public final int LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeiUpdate(ver=");
        sb.append(this.LIZIZ.LJIILIIL());
        sb.append(",style=");
        sb.append(this.LIZIZ.LJII());
        sb.append(",uiLayout=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0CCB(SeiAppData sei, int i) {
        super("SeiUpdate");
        Intrinsics.checkNotNullParameter(sei, "sei");
        this.LIZIZ = sei;
        this.LIZJ = i;
    }
}
