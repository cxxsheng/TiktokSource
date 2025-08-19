package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.revlink.impl.pk.feedview.machine.FeedPkMachinePresenter;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17BI, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17BI {
    public final Function1<AbstractC909630Zfa<? extends AbstractC21034217Cv, ? extends AbstractC21030417Bj, ? extends C17DB>, Unit> LIZ;
    public C17EP LIZIZ;
    public C17EO LIZJ;
    public C17EN LIZLLL;
    public final C17G1 LJ;
    public final C17G1 LJFF;
    public final C17BM LJI;
    public final C17BL LJII;
    public final FeedPkMachinePresenter LJIIIIZZ;
    public final StateMachine<AbstractC21034217Cv, AbstractC21030417Bj, C17DB> LJIIIZ;

    public final AbstractC21034217Cv LIZ() {
        return this.LJIIIZ.LIZIZ();
    }

    public C17BI(AObjectS332S0100000_43 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        C17BH c17bh = new C17BH(this);
        this.LJ = new C17G1("pk_left_timer", c17bh);
        this.LJFF = new C17G1("penal_left_timer", c17bh);
        this.LJI = new C17BM("link_timer", c17bh);
        this.LJII = new C17BL(c17bh);
        this.LJIIIIZZ = new FeedPkMachinePresenter(c17bh);
        this.LJIIIZ = C909600ZfX.LIZ(new AObjectS332S0100000_43(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
    }
}
