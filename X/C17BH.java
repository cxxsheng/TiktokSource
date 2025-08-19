package X;

import com.bytedance.android.live.revlink.impl.pk.feedview.machine.FeedPkMachinePresenter;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.17BH, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17BH implements C17E8, C17G2, C17ER, C17E7 {
    public final /* synthetic */ C17BI LIZ;

    @Override // X.C17DM
    public final AbstractC21034217Cv getState() {
        return this.LIZ.LIZ();
    }

    @Override // X.C17E7
    public final void LIZ() {
        final FeedPkMachinePresenter feedPkMachinePresenter = this.LIZ.LJIIIIZZ;
        IRoom iRoom = feedPkMachinePresenter.LIZJ;
        if (iRoom != null) {
            feedPkMachinePresenter.LIZJ(iRoom, new C17E9() { // from class: X.17BG
                @Override // X.InterfaceC21037117Dy
                public final void onFailed() {
                    FeedPkMachinePresenter feedPkMachinePresenter2 = feedPkMachinePresenter;
                    feedPkMachinePresenter2.getClass();
                    AbstractC21034217Cv state = feedPkMachinePresenter2.LIZ.getState();
                    if (state instanceof C17D3) {
                        feedPkMachinePresenter2.LJIIIIZZ(new C21033017Cj(new C21030717Bm(FeedPkMachinePresenter.LIZ(((C17D3) state).LIZJ.LIZLLL, null, 0), null)));
                    }
                    feedPkMachinePresenter.LJFF(null);
                }

                @Override // X.InterfaceC21037117Dy
                public final void LIZ(IBattleStatsMeta battleStatsMeta, IAnchorLinkUserList.IBizExtra iBizExtra) {
                    Intrinsics.checkNotNullParameter(battleStatsMeta, "battleStatsMeta");
                    feedPkMachinePresenter.LJFF(battleStatsMeta);
                }
            });
        }
    }

    @Override // X.C17E7
    public final boolean LIZIZ() {
        C17D3 c17d3;
        C17CU c17cu;
        AbstractC21034217Cv abstractC21034217CvLIZ = this.LIZ.LIZ();
        if ((abstractC21034217CvLIZ instanceof C17D3) && (c17d3 = (C17D3) abstractC21034217CvLIZ) != null && (c17cu = c17d3.LIZJ) != null) {
            return c17cu.LJI;
        }
        return false;
    }

    @Override // X.C17DM
    public final void LIZLLL() {
        C17BI c17bi = this.LIZ;
        AbstractC21034217Cv abstractC21034217CvLIZ = c17bi.LIZ();
        if (abstractC21034217CvLIZ instanceof C17D3) {
            ((C17D3) abstractC21034217CvLIZ).LIZJ.LJI = false;
            c17bi.LJII.LIZ();
        }
    }

    public C17BH(C17BI c17bi) {
        this.LIZ = c17bi;
    }

    @Override // X.C17DM
    public final void LJFF(AbstractC21030417Bj event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ.LJIIIZ.transition(event, null);
    }

    @Override // X.C17EQ
    public final void LIZJ(long j) {
        C17BI c17bi = this.LIZ;
        c17bi.getClass();
        if (C671080QDv.LIZ.LIZ()) {
            AbstractC21034217Cv abstractC21034217CvLIZ = c17bi.LIZ();
            if (abstractC21034217CvLIZ instanceof C17D1) {
                C17E4 c17e4 = ((C17D1) abstractC21034217CvLIZ).LIZJ;
                c17e4.LIZ = j;
                c17e4.LIZIZ = true;
                C17BM c17bm = c17bi.LJI;
                int iCoerceAtLeast = (int) (RangesKt___RangesKt.coerceAtLeast(C946800adX.LIZ() - j, 0L) / 1000);
                c17bm.LIZJ = iCoerceAtLeast;
                c17bm.LIZLLL = true;
                c17bm.LIZIZ.LJ(iCoerceAtLeast, c17bm.LIZ);
            }
        }
    }

    @Override // X.C17ER
    public final void LJ(int i, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C17EN c17en = this.LIZ.LIZLLL;
        if (c17en != null) {
            c17en.LIZJ(i);
        }
    }

    @Override // X.C17G2
    public final void LJI(int i, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C17BI c17bi = this.LIZ;
        c17bi.getClass();
        if (Intrinsics.areEqual(name, "pk_left_timer")) {
            if (i == 0) {
                c17bi.LJII.LIZIZ();
            }
            C17EP c17ep = c17bi.LIZIZ;
            if (c17ep != null) {
                c17ep.LJII(i);
            }
        }
        if (Intrinsics.areEqual(name, "penal_left_timer")) {
            if (i == 0) {
                FeedPkMachinePresenter feedPkMachinePresenter = c17bi.LJIIIIZZ;
                feedPkMachinePresenter.getClass();
                feedPkMachinePresenter.LJIIIIZZ(new C17DD(feedPkMachinePresenter.LJ()));
            }
            C17EO c17eo = c17bi.LIZJ;
            if (c17eo != null) {
                c17eo.LJI(i);
            }
        }
    }
}
