package X;

import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.sticker.types.DiyPropParser;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ROK, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0ROK extends C0RQ2 {
    public final Function1<List<String>, Unit> b;
    public C0ROY c;

    public C0ROK() {
        this(null);
    }

    @Override // X.C0RQ2
    public final void LJ() {
        DiyPropParser.LIZ = null;
        this.c = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0ROK(Function1<? super List<String>, Unit> function1) {
        this.b = function1;
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (DiyPropParser.LIZJ(session.LIZ)) {
            return false;
        }
        return C0RQX.LJIJI(session.LIZ);
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        Function1<List<String>, Unit> function1;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        List<String> listLIZLLL = DiyPropParser.LIZLLL(session.LIZ.getUnzipPath());
        if (listLIZLLL != null && (function1 = this.b) != null) {
            function1.invoke(listLIZLLL);
        }
        this.c = new C0ROY(C697470RHi.LIZLLL(session.LIZ), session.LIZ.getEffect_source_id(), session.LIZ.getEffectId(), null, null);
    }
}
