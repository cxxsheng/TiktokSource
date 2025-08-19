package X;

import com.ss.android.ugc.aweme.profile.model.FollowStatus;

/* renamed from: X.116N, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C116N implements InterfaceC205053155k {
    public static final C116N LIZ = new C116N();
    public static final InterfaceC19319110bK LIZIZ = C19471010zp.LIZIZ.LIZJ();

    @Override // X.InterfaceC205053155k
    public final void LIZ(String str, String str2, int i, int i2, int i3, int i4, String str3, final C116P c116p) {
        if (c116p != null) {
            LIZIZ.LJIIIZ(new InterfaceC19359610hr() { // from class: X.116O
                @Override // X.InterfaceC19359610hr
                public final void onFollowFail(Exception exc) {
                    c116p.onFailed(exc);
                }

                @Override // X.InterfaceC19359610hr
                public final void onFollowSuccess(FollowStatus followStatus) {
                    Integer numValueOf = Integer.valueOf(followStatus.getFollowStatus());
                    if (numValueOf != null) {
                        if (numValueOf.intValue() == 4) {
                            c116p.LIZ();
                            return;
                        }
                        if (numValueOf.intValue() != 1 && numValueOf.intValue() != 2) {
                            if (numValueOf.intValue() != 0) {
                                return;
                            }
                            c116p.LIZIZ(followStatus.getSecUserId());
                            return;
                        }
                        c116p.LIZJ();
                    }
                }
            });
        }
        InterfaceC19319110bK interfaceC19319110bK = LIZIZ;
        C19358810hj c19358810hj = new C19358810hj();
        c19358810hj.LIZJ(str);
        c19358810hj.LIZIZ(str2);
        C19358710hi c19358710hi = c19358810hj.LIZ;
        c19358710hi.LIZJ = i;
        c19358710hi.LIZLLL = i2;
        c19358710hi.LJI = str3;
        c19358710hi.LJ = i3;
        c19358710hi.LJIIJJI = i4;
        interfaceC19319110bK.LJIIZILJ(c19358810hj.LIZ());
    }
}
