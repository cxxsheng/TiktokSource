package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachService;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachServiceImpl;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Csz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248621Csz implements IMsgReachService {
    public static final /* synthetic */ C2248621Csz b = new C2248621Csz();
    public final /* synthetic */ IMsgReachService a = MsgReachServiceImpl.LIZ();

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final BaseComponentGroup<? extends ViewModel> LIZLLL() {
        return this.a.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final void LJ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.a.LJ(message);
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final List<C1021510ca2> LJFF() {
        return this.a.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final LegoTask LJI() {
        return this.a.LJI();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final void LJII() {
        this.a.LJII();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final Set<String> LJIIIIZZ() {
        return this.a.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final void LJIIIZ() {
        this.a.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final void LJIIJ(AbstractC1021500ca1 trigger, C1013470cN4 c1013470cN4) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.a.LJIIJ(trigger, c1013470cN4);
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final int LJIIJJI() {
        return this.a.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final Set<String> LJIIL() {
        return this.a.LJIIL();
    }
}
