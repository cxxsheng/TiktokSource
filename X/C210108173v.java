package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.173v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210108173v implements C173P, InterfaceC1095710eVi, C173T, InterfaceC1095700eVh {
    public List<? extends IAnchorLinkUser> LJ;
    public List<? extends IAnchorLinkUser> LJFF;
    public String LJII;
    public Map<String, Long> LJIIIIZZ;
    public long LJIIIZ;
    public PlayMode LJIIJ;
    public AnonymousClass1741 LJIIJJI;
    public final C173N LIZ = new C173N();
    public final C173B LIZIZ = new C173B();
    public final AnonymousClass1745 LIZJ = new AnonymousClass1745();
    public final C173A LIZLLL = new C173A();
    public List<? extends IBaseUser> LJI = CollectionsKt__CollectionsKt.emptyList();

    @Override // X.C173T
    public final void Mb() {
        AnonymousClass1741 anonymousClass1741 = this.LJIIJJI;
        if (anonymousClass1741 != null) {
            anonymousClass1741.Mb();
        }
    }

    @Override // X.C173P
    public final void d3(int i) {
        AnonymousClass1741 anonymousClass1741 = this.LJIIJJI;
        if (anonymousClass1741 != null) {
            anonymousClass1741.d3(i);
        }
    }

    @Override // X.C173T, X.InterfaceC1095700eVh
    public final void LIZ(long j) {
        if (j < this.LJIIIZ) {
            return;
        }
        this.LJIIIZ = j;
        LJIIIIZZ(PlayMode.PERSONAL_PK);
    }

    @Override // X.C173P
    public final void LIZIZ(List<? extends IBaseUser> list) {
        this.LJI = list;
        AnonymousClass1741 anonymousClass1741 = this.LJIIJJI;
        if (anonymousClass1741 != null) {
            anonymousClass1741.ZQ(this.LJII, list);
        }
    }

    @Override // X.C173P
    public final void LJFF(String str) {
        this.LJII = str;
        AnonymousClass1741 anonymousClass1741 = this.LJIIJJI;
        if (anonymousClass1741 != null) {
            anonymousClass1741.ZQ(str, this.LJI);
        }
    }

    @Override // X.InterfaceC1095710eVi
    public final void LJII(long j) {
        if (j < this.LJIIIZ) {
            return;
        }
        this.LJIIIZ = j;
        LJIIIIZZ(PlayMode.PERSONAL_PK);
    }

    public final void LJIIIIZZ(PlayMode playMode) {
        AnonymousClass1741 anonymousClass1741;
        AnonymousClass1741 anonymousClass17412;
        AnonymousClass1741 anonymousClass17413;
        AnonymousClass1741 anonymousClass17414;
        if (this.LJIIJ != playMode) {
            this.LJIIJ = playMode;
            if (playMode == PlayMode.PERSONAL_PK && (anonymousClass17414 = this.LJIIJJI) != null) {
                List<? extends IAnchorLinkUser> listEmptyList = this.LJ;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                List<? extends IAnchorLinkUser> listEmptyList2 = this.LJFF;
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                anonymousClass17414.qf0(listEmptyList, listEmptyList2, this.LJI);
            }
            Map<String, Long> map = this.LJIIIIZZ;
            if (playMode == PlayMode.TEAM_PK && map != null && (anonymousClass17413 = this.LJIIJJI) != null) {
                List<? extends IAnchorLinkUser> listEmptyList3 = this.LJ;
                if (listEmptyList3 == null) {
                    listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
                }
                List<? extends IAnchorLinkUser> listEmptyList4 = this.LJFF;
                if (listEmptyList4 == null) {
                    listEmptyList4 = CollectionsKt__CollectionsKt.emptyList();
                }
                anonymousClass17413.S21(listEmptyList3, listEmptyList4, this.LJI, this.LJII, map, true);
                return;
            }
            return;
        }
        if (playMode == PlayMode.PERSONAL_PK && (anonymousClass17412 = this.LJIIJJI) != null) {
            List<? extends IAnchorLinkUser> listEmptyList5 = this.LJ;
            if (listEmptyList5 == null) {
                listEmptyList5 = CollectionsKt__CollectionsKt.emptyList();
            }
            List<? extends IAnchorLinkUser> listEmptyList6 = this.LJFF;
            if (listEmptyList6 == null) {
                listEmptyList6 = CollectionsKt__CollectionsKt.emptyList();
            }
            anonymousClass17412.qf0(listEmptyList5, listEmptyList6, this.LJI);
        }
        Map<String, Long> map2 = this.LJIIIIZZ;
        if (playMode == PlayMode.TEAM_PK && map2 != null && (anonymousClass1741 = this.LJIIJJI) != null) {
            List<? extends IAnchorLinkUser> listEmptyList7 = this.LJ;
            if (listEmptyList7 == null) {
                listEmptyList7 = CollectionsKt__CollectionsKt.emptyList();
            }
            List<? extends IAnchorLinkUser> listEmptyList8 = this.LJFF;
            if (listEmptyList8 == null) {
                listEmptyList8 = CollectionsKt__CollectionsKt.emptyList();
            }
            anonymousClass1741.S21(listEmptyList7, listEmptyList8, this.LJI, this.LJII, map2, false);
        }
    }

    @Override // X.C173T, X.InterfaceC1095700eVh
    public final void LIZJ(long j, Map<String, Long> userIdToTeamId) {
        Intrinsics.checkNotNullParameter(userIdToTeamId, "userIdToTeamId");
        if (j < this.LJIIIZ) {
            return;
        }
        this.LJIIIZ = j;
        this.LJIIIIZZ = userIdToTeamId;
        LJIIIIZZ(PlayMode.TEAM_PK);
    }

    @Override // X.InterfaceC1095710eVi
    public final void LIZLLL(long j, Map<String, Long> userIdToTeamId) {
        Intrinsics.checkNotNullParameter(userIdToTeamId, "userIdToTeamId");
        if (j < this.LJIIIZ) {
            return;
        }
        this.LJIIIZ = j;
        this.LJIIIIZZ = userIdToTeamId;
        LJIIIIZZ(PlayMode.TEAM_PK);
    }

    @Override // X.C173P
    public final void LJ(long j, List<? extends IAnchorLinkUser> anchorList, List<? extends IAnchorLinkUser> waitingList, List<? extends IBaseUser> list, String str) {
        Intrinsics.checkNotNullParameter(anchorList, "anchorList");
        Intrinsics.checkNotNullParameter(waitingList, "waitingList");
        if (j < this.LJIIIZ) {
            return;
        }
        this.LJIIIZ = j;
        this.LJ = anchorList;
        this.LJFF = waitingList;
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        this.LJI = list;
        this.LJII = str;
        LJIIIIZZ(PlayMode.PERSONAL_PK);
    }

    @Override // X.C173P
    public final void LJI(long j, List<? extends IAnchorLinkUser> anchorList, List<? extends IAnchorLinkUser> waitingList, List<? extends IBaseUser> list, String str, Map<String, Long> userIdToTeamId) {
        Intrinsics.checkNotNullParameter(anchorList, "anchorList");
        Intrinsics.checkNotNullParameter(waitingList, "waitingList");
        Intrinsics.checkNotNullParameter(userIdToTeamId, "userIdToTeamId");
        if (j < this.LJIIIZ) {
            return;
        }
        this.LJIIIZ = j;
        this.LJ = anchorList;
        this.LJFF = waitingList;
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        this.LJI = list;
        this.LJII = str;
        this.LJIIIIZZ = userIdToTeamId;
        LJIIIIZZ(PlayMode.TEAM_PK);
    }
}
