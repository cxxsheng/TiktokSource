package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LZS, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LZS extends AbstractC547890LUa implements C0LZT {
    public Aweme LIZIZ;
    public boolean LIZJ;

    @Override // X.C0LZT
    public final void LIZJ() {
        this.LIZJ = true;
    }

    @Override // X.C0LZT
    public final Aweme getAweme() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC547890LUa
    public final C0LUY LIZLLL(InterfaceC550250LbI managerContext) {
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        return new C0LZR(this, managerContext);
    }

    @Override // X.C0LUZ
    public final boolean LIZ(Aweme aweme, FeedParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZIZ = aweme;
        String eventType = param.getEventType();
        if (!this.LIZJ && Intrinsics.areEqual(eventType, "welfare_task")) {
            return true;
        }
        return false;
    }
}
