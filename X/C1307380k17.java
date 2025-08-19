package X;

import android.os.Handler;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.playcontrol.TeenAlbumPlayControlContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k17, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307380k17 extends AbstractC1307410k1A {
    public final C1307400k19 LIZJ;

    @Override // X.AbstractC1307410k1A
    public final void LIZIZ() {
        TeenAlbumPlayControlContext teenAlbumPlayControlContext = this.LIZ;
        C1307400k19 action = this.LIZJ;
        teenAlbumPlayControlContext.getClass();
        Intrinsics.checkNotNullParameter(action, "action");
        ((Handler) teenAlbumPlayControlContext.LIZLLL.getValue()).postDelayed(action, 5000L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0k19] */
    public C1307380k17(TeenAlbumPlayControlContext playControlContext) {
        super(playControlContext);
        Intrinsics.checkNotNullParameter(playControlContext, "playControlContext");
        this.LIZJ = new AbstractRunnableC1307440k1D() { // from class: X.0k19
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1307380k17 c1307380k17 = this.a;
                c1307380k17.LIZ.LJ(c1307380k17.LIZJ);
                TeenAlbumPlayControlContext teenAlbumPlayControlContext = c1307380k17.LIZ;
                teenAlbumPlayControlContext.LIZ((AbstractC1307410k1A) teenAlbumPlayControlContext.LJI.getValue());
                c1307380k17.LIZ.LIZLLL();
            }
        };
    }

    @Override // X.AbstractC1307410k1A
    public final void LIZ(C1307460k1F event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if (i != 101) {
            if (i != 105) {
                if (i != 106) {
                    if (i != 202) {
                        if (i != 203) {
                            if (i != 301 && i != 302) {
                                return;
                            }
                        } else {
                            this.LIZ.LJ(this.LIZJ);
                            TeenAlbumPlayControlContext teenAlbumPlayControlContext = this.LIZ;
                            teenAlbumPlayControlContext.LIZ(new C1307360k15(teenAlbumPlayControlContext));
                            this.LIZ.LIZLLL();
                            return;
                        }
                    } else {
                        this.LIZ.LJ(this.LIZJ);
                        TeenAlbumPlayControlContext teenAlbumPlayControlContext2 = this.LIZ;
                        teenAlbumPlayControlContext2.LIZ((AbstractC1307410k1A) teenAlbumPlayControlContext2.LJII.getValue());
                        return;
                    }
                } else {
                    TeenAlbumPlayControlContext teenAlbumPlayControlContext3 = this.LIZ;
                    C1307400k19 action = this.LIZJ;
                    teenAlbumPlayControlContext3.getClass();
                    Intrinsics.checkNotNullParameter(action, "action");
                    ((Handler) teenAlbumPlayControlContext3.LIZLLL.getValue()).postDelayed(action, 5000L);
                    return;
                }
            } else {
                this.LIZ.LJ(this.LIZJ);
                return;
            }
        }
        this.LIZ.LJ(this.LIZJ);
        TeenAlbumPlayControlContext teenAlbumPlayControlContext4 = this.LIZ;
        teenAlbumPlayControlContext4.LIZ((AbstractC1307410k1A) teenAlbumPlayControlContext4.LJI.getValue());
        this.LIZ.LIZLLL();
    }
}
