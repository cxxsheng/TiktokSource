package X;

import com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachShowingStateFixAB;
import com.ss.android.ugc.aweme.homepage.touch.utils.ConflatedEventBus;

/* renamed from: X.0cam, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021970cam {
    public final C1021060cZJ LIZ;
    public final int LIZIZ;
    public final ConflatedEventBus<MsgReachHandler.MsgReachNextSignal> LIZJ;
    public AbstractC1005910cAs LIZLLL;
    public C1021060cZJ LJ;

    public C1021970cam() {
        throw null;
    }

    public final C1021060cZJ LIZ() {
        C1021060cZJ c1021060cZJ = this.LJ;
        if (c1021060cZJ == null) {
            return this.LIZ;
        }
        return c1021060cZJ;
    }

    public final boolean LIZIZ() {
        if (((Boolean) MsgReachShowingStateFixAB.LIZ.getValue()).booleanValue() && this.LIZJ.LIZ.getValue().getSecond() != null) {
            return true;
        }
        return false;
    }

    public C1021970cam(C1021060cZJ c1021060cZJ, int i) {
        ConflatedEventBus<MsgReachHandler.MsgReachNextSignal> conflatedEventBus = new ConflatedEventBus<>(null);
        this.LIZ = c1021060cZJ;
        this.LIZIZ = i;
        this.LIZJ = conflatedEventBus;
        this.LIZLLL = null;
        this.LJ = null;
    }
}
