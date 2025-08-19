package X;

import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244061Cld implements InterfaceC2244081Clf {
    public final String LIZ;
    public InterfaceC2244091Clg LIZIZ;
    public final C2244031Cla LIZJ;
    public InterfaceC2244081Clf LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public int LJI;
    public long LJII;

    @Override // X.InterfaceC2244081Clf
    public final String getName() {
        String name;
        InterfaceC2244081Clf interfaceC2244081Clf = this.LIZLLL;
        if (interfaceC2244081Clf == null || (name = interfaceC2244081Clf.getName()) == null) {
            return "";
        }
        return name;
    }

    public C2244061Cld(String discoverFrom) {
        Intrinsics.checkNotNullParameter(discoverFrom, "discoverFrom");
        this.LIZ = discoverFrom;
        this.LIZJ = new C2244031Cla(discoverFrom);
    }

    @Override // X.InterfaceC2244081Clf
    public final void LIZIZ(InterfaceC2244091Clg callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ = callback;
        C2244031Cla c2244031Cla = this.LIZJ;
        InterfaceC2244091Clg interfaceC2244091Clg = new InterfaceC2244091Clg() { // from class: X.1Clc
            @Override // X.InterfaceC2244091Clg
            public final void LJIIIZ(SummonFriendList users, boolean z) {
                Intrinsics.checkNotNullParameter(users, "users");
                InterfaceC2244091Clg interfaceC2244091Clg2 = this.LIZ.LIZIZ;
                if (interfaceC2244091Clg2 != null) {
                    interfaceC2244091Clg2.LJIIIZ(users, z);
                }
            }

            @Override // X.InterfaceC2244091Clg
            public final void LJIIJ(int i, boolean z) {
                InterfaceC2244091Clg interfaceC2244091Clg2 = this.LIZ.LIZIZ;
                if (interfaceC2244091Clg2 != null) {
                    interfaceC2244091Clg2.LJIIJ(i, z);
                }
            }

            @Override // X.InterfaceC2244091Clg
            public final void LJ(int i, String keyword, boolean z) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                InterfaceC2244091Clg interfaceC2244091Clg2 = this.LIZ.LIZIZ;
                if (interfaceC2244091Clg2 != null) {
                    interfaceC2244091Clg2.LJ(i, keyword, z);
                }
            }

            @Override // X.InterfaceC2244091Clg
            public final void LJII(String keyword, SummonFriendList users, boolean z) {
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                Intrinsics.checkNotNullParameter(users, "users");
                InterfaceC2244091Clg interfaceC2244091Clg2 = this.LIZ.LIZIZ;
                if (interfaceC2244091Clg2 != null) {
                    interfaceC2244091Clg2.LJII(keyword, users, z);
                }
            }
        };
        c2244031Cla.getClass();
        c2244031Cla.LIZLLL = interfaceC2244091Clg;
        InterfaceC2244081Clf interfaceC2244081Clf = this.LIZLLL;
        if (interfaceC2244081Clf != null) {
            interfaceC2244081Clf.LIZIZ(new InterfaceC2244091Clg() { // from class: X.1Cle
                @Override // X.InterfaceC2244091Clg
                public final void LJIIIZ(SummonFriendList users, boolean z) {
                    List<SummonFriendItem> items;
                    Intrinsics.checkNotNullParameter(users, "users");
                    if (!z && ((items = users.getItems()) == null || items.isEmpty())) {
                        this.LIZ.LIZJ.LIZ(0L, true);
                        this.LIZ.LJ = true;
                    } else {
                        InterfaceC2244091Clg interfaceC2244091Clg2 = this.LIZ.LIZIZ;
                        if (interfaceC2244091Clg2 == null) {
                            return;
                        }
                        interfaceC2244091Clg2.LJIIIZ(users, z);
                    }
                }

                @Override // X.InterfaceC2244091Clg
                public final void LJIIJ(int i, boolean z) {
                    if (z) {
                        this.LIZ.LIZJ.LIZ(0L, z);
                        this.LIZ.LJ = true;
                        return;
                    }
                    if (Intrinsics.areEqual(this.LIZ.LIZ, "publish")) {
                        C2244061Cld c2244061Cld = this.LIZ;
                        if (c2244061Cld.LJI < 3) {
                            c2244061Cld.LIZ(c2244061Cld.LJII, z);
                            this.LIZ.LJI++;
                            return;
                        }
                    }
                    InterfaceC2244091Clg interfaceC2244091Clg2 = this.LIZ.LIZIZ;
                    if (interfaceC2244091Clg2 == null) {
                        return;
                    }
                    interfaceC2244091Clg2.LJIIJ(i, false);
                }

                @Override // X.InterfaceC2244091Clg
                public final void LJ(int i, String keyword, boolean z) {
                    Intrinsics.checkNotNullParameter(keyword, "keyword");
                    if (z) {
                        this.LIZ.LIZJ.LIZJ(keyword, null, z);
                        this.LIZ.LJFF = true;
                    } else {
                        InterfaceC2244091Clg interfaceC2244091Clg2 = this.LIZ.LIZIZ;
                        if (interfaceC2244091Clg2 == null) {
                            return;
                        }
                        interfaceC2244091Clg2.LJ(i, keyword, false);
                    }
                }

                @Override // X.InterfaceC2244091Clg
                public final void LJII(String keyword, SummonFriendList users, boolean z) {
                    Intrinsics.checkNotNullParameter(keyword, "keyword");
                    Intrinsics.checkNotNullParameter(users, "users");
                    InterfaceC2244091Clg interfaceC2244091Clg2 = this.LIZ.LIZIZ;
                    if (interfaceC2244091Clg2 != null) {
                        interfaceC2244091Clg2.LJII(keyword, users, z);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC2244081Clf
    public final void LIZ(long j, boolean z) {
        InterfaceC2244081Clf interfaceC2244081Clf;
        if (!this.LJ && (interfaceC2244081Clf = this.LIZLLL) != null) {
            interfaceC2244081Clf.LIZ(j, z);
            this.LJII = j;
        } else {
            this.LIZJ.LIZ(j, z);
        }
    }

    @Override // X.InterfaceC2244081Clf
    public final void LIZJ(String keyword, SummonFriendList summonFriendList, boolean z) {
        InterfaceC2244081Clf interfaceC2244081Clf;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (!this.LJFF && (interfaceC2244081Clf = this.LIZLLL) != null) {
            interfaceC2244081Clf.LIZJ(keyword, summonFriendList, z);
        } else {
            this.LIZJ.LIZJ(keyword, summonFriendList, z);
        }
    }
}
