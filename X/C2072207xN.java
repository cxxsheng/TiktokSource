package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07xN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2072207xN implements InterfaceC879330YUu {
    public final InterfaceC19319110bK LIZ = C19471010zp.LIZIZ.LIZJ();

    @Override // X.InterfaceC879330YUu
    public final void LIZ(final InterfaceC2072407xP view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.LJIIIZ(new InterfaceC19359610hr() { // from class: X.07xO
            @Override // X.InterfaceC19359610hr
            public final void onFollowFail(Exception exc) {
                view.onFollowFail(exc);
            }

            @Override // X.InterfaceC19359610hr
            public final void onFollowSuccess(FollowStatus followStatus) {
                view.onFollowSuccess(followStatus);
            }
        });
    }

    @Override // X.InterfaceC879330YUu
    public final boolean LIZJ(int i, String str, String str2) {
        InterfaceC19319110bK interfaceC19319110bK = this.LIZ;
        C19358810hj c19358810hj = new C19358810hj();
        c19358810hj.LIZJ(str);
        c19358810hj.LIZIZ(str2);
        c19358810hj.LIZ.LIZJ = i;
        return interfaceC19319110bK.LJIIZILJ(c19358810hj.LIZ());
    }

    @Override // X.InterfaceC879330YUu
    public final boolean LIZIZ(String str, String str2, int i, int i2, String str3, String str4, Aweme aweme) {
        InterfaceC19319110bK interfaceC19319110bK = this.LIZ;
        C19358810hj c19358810hj = new C19358810hj();
        C19358710hi c19358710hi = c19358810hj.LIZ;
        c19358710hi.LIZLLL = i;
        c19358710hi.LJIIJ = str4;
        c19358710hi.LJIIIZ = str3;
        c19358710hi.LJIIIIZZ = aweme;
        c19358710hi.LJ = i2;
        c19358810hj.LIZJ(str);
        c19358810hj.LIZIZ(str2);
        c19358810hj.LIZ.LIZJ = 1;
        return interfaceC19319110bK.LJIIZILJ(c19358810hj.LIZ());
    }
}
