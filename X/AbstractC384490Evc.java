package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Evc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC384490Evc extends AbstractC384500Evd {
    public final C384470Eva LIZ;

    public void LIZJ() {
    }

    public void LIZLLL() {
    }

    public void LJ(boolean z) {
    }

    public void LJFF() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC384490Evc(C384470Eva context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    public final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live_tab_");
        sb.append(LIZ());
        C370440EXn.LIZJ(StringBuilderCache.release(sb), msg);
    }
}
