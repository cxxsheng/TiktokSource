package X;

import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RBL, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RBL extends C0RQ2 {
    public final List<String> b;
    public final Function2<List<String>, Function1<? super List<? extends AVChallenge>, Unit>, Unit> c;
    public List<? extends AVChallenge> d;

    @Override // X.C0RQ2
    public final void LJ() {
        this.d = null;
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return !C0RQX.LJIIIZ(session.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0RBL(List<String> alreadyIds, Function2<? super List<String>, ? super Function1<? super List<? extends AVChallenge>, Unit>, Unit> fetchChallenge) {
        Intrinsics.checkNotNullParameter(alreadyIds, "alreadyIds");
        Intrinsics.checkNotNullParameter(fetchChallenge, "fetchChallenge");
        this.b = alreadyIds;
        this.c = fetchChallenge;
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        Effect effect = session.LIZ;
        this.d = null;
        List<String> challenge = effect.getChallenge();
        if (challenge != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : challenge) {
                String str = (String) obj;
                if (str.length() > 0 && !this.b.contains(str)) {
                    arrayList.add(obj);
                }
            }
            this.c.invoke(arrayList, new ALambdaS900S0100000_16(this, 847));
        }
    }
}
