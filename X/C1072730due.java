package X;

import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommentConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.CommentCompatConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.CommentListConfig;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0due, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072730due {
    public final CommentListScene LIZ;
    public long LIZIZ;
    public InterfaceC1051350dMA LIZJ;
    public final C0LNF LIZLLL;
    public final C1072760duh LJ;
    public final C1072770dui LJFF;
    public final C1072780duj LJI;

    public final BravoCommentConfig LIZIZ() {
        CommentListScene commentListScene = this.LIZ;
        C1072760duh c1072760duh = this.LJ;
        c1072760duh.getClass();
        C1056210dU0 c1056210dU0 = new C1056210dU0(c1072760duh.LIZIZ, c1072760duh.LIZJ, c1072760duh.LIZLLL, c1072760duh.LJ, c1072760duh.LJFF, c1072760duh.LJI, c1072760duh.LJII, c1072760duh.LJIIIIZZ, c1072760duh.LIZ, c1072760duh.LJIIIZ, c1072760duh.LJIIJ, c1072760duh.LJIIJJI, c1072760duh.LJIIL, c1072760duh.LJIILIIL, c1072760duh.LJIILJJIL, c1072760duh.LJIILL, c1072760duh.LJIILLIIL, c1072760duh.LJIIZILJ, c1072760duh.LJIJ, c1072760duh.LJIJI, c1072760duh.LJIJJ, c1072760duh.LJIJJLI, c1072760duh.LJIL, c1072760duh.LJJ, c1072760duh.LJJI, c1072760duh.LJJIFFI, c1072760duh.LJJII, c1072760duh.LJJIII, c1072760duh.LJJIIJ, c1072760duh.LJJIIJZLJL, c1072760duh.LJJIIZ);
        long j = this.LIZIZ;
        C0LNF c0lnf = this.LIZLLL;
        CommentListConfig commentListConfig = new CommentListConfig(c0lnf.LIZ, c0lnf.LIZIZ, c0lnf.LIZJ, c0lnf.LIZLLL, c0lnf.LJIJJ, c0lnf.LJ, false, c0lnf.LJFF, c0lnf.LJI, c0lnf.LJII, c0lnf.LJIIIIZZ, c0lnf.LJIIIZ, false, c0lnf.LJIIJ, c0lnf.LJIIJJI, c0lnf.LJIIL, c0lnf.LJIILIIL, c0lnf.LJIILJJIL, c0lnf.LJIILL, c0lnf.LJIILLIIL, c0lnf.LJIIZILJ, c0lnf.LJIJ, c0lnf.LJIJI, c0lnf.LJIJJLI, null, 4160);
        InterfaceC1051350dMA interfaceC1051350dMA = this.LIZJ;
        C1072770dui c1072770dui = this.LJFF;
        return new BravoCommentConfig(commentListScene, j, null, commentListConfig, null, null, interfaceC1051350dMA, c1056210dU0, null, new CommentCompatConfig(c1072770dui.LIZ, c1072770dui.LIZIZ, c1072770dui.LIZJ, c1072770dui.LIZLLL, c1072770dui.LJ, c1072770dui.LJFF, c1072770dui.LJI, c1072770dui.LJII, c1072770dui.LJIILLIIL, c1072770dui.LJIIZILJ, c1072770dui.LJIIIIZZ, c1072770dui.LJIIIZ, c1072770dui.LJIIJ, c1072770dui.LJIIJJI, c1072770dui.LJIIL, c1072770dui.LJIILIIL, c1072770dui.LJIILJJIL, c1072770dui.LJIILL, c1072770dui.LJIJ, c1072770dui.LJIJI, c1072770dui.LJIJJ, c1072770dui.LJIJJLI, c1072770dui.LJIL), OpenOptimizeTakePhotoMaxH.OPTION_H);
    }

    public final void LIZ(AbstractC1054570dRM abstractC1054570dRM) {
        InterfaceC1051350dMA interfaceC1051350dMA = this.LIZJ;
        if (interfaceC1051350dMA != null) {
            Intrinsics.checkNotNull(interfaceC1051350dMA);
            this.LIZJ = new C1054520dRH(abstractC1054570dRM, interfaceC1051350dMA);
        } else {
            this.LIZJ = abstractC1054570dRM;
        }
    }

    public C1072730due(CommentListScene scene, long j) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = j;
        this.LIZLLL = new C0LNF();
        this.LJ = new C1072760duh();
        this.LJFF = new C1072770dui();
        this.LJI = new C1072780duj();
    }
}
