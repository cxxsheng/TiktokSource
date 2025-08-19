package X;

import com.bytedance.ies.ugc.aweme.classroom.player.seekbar.model.EPSeekbarConfigHolder;
import com.bytedance.ies.ugc.aweme.classroom.player.seekbar.uimodule.EPSeekbarContainerUIModule;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wvj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843200Wvj {
    public final C843180Wvh LIZ = new C843180Wvh();
    public final C843210Wvk LIZIZ = new C843210Wvk();
    public final C843240Wvn LIZJ;
    public final C843240Wvn LIZLLL;
    public final C843240Wvn LJ;
    public final C843240Wvn LJFF;
    public final C843190Wvi LJI;
    public final C843160Wvf LJII;
    public int LJIIIIZZ;

    public C843200Wvj() {
        Lazy lazy = EPSeekbarConfigHolder.LIZ;
        this.LIZJ = new C843240Wvn();
        this.LIZLLL = EPSeekbarConfigHolder.LIZIZ();
        this.LJ = EPSeekbarConfigHolder.LIZJ();
        this.LJFF = EPSeekbarConfigHolder.LIZLLL();
        this.LJI = new C843190Wvi();
        this.LJII = new C843160Wvf();
        this.LJIIIIZZ = -1;
    }

    public final EPSeekbarContainerUIModule LIZ() {
        C843210Wvk c843210Wvk = this.LIZIZ;
        C843240Wvn c843240Wvn = this.LIZJ;
        c843210Wvk.getClass();
        Intrinsics.checkNotNullParameter(c843240Wvn, "<set-?>");
        c843210Wvk.LIZ = c843240Wvn;
        C843210Wvk c843210Wvk2 = this.LIZIZ;
        C843240Wvn c843240Wvn2 = this.LIZLLL;
        c843210Wvk2.getClass();
        Intrinsics.checkNotNullParameter(c843240Wvn2, "<set-?>");
        c843210Wvk2.LIZIZ = c843240Wvn2;
        C843210Wvk c843210Wvk3 = this.LIZIZ;
        C843240Wvn c843240Wvn3 = this.LJ;
        c843210Wvk3.getClass();
        Intrinsics.checkNotNullParameter(c843240Wvn3, "<set-?>");
        c843210Wvk3.LIZJ = c843240Wvn3;
        C843210Wvk c843210Wvk4 = this.LIZIZ;
        C843240Wvn c843240Wvn4 = this.LJFF;
        c843210Wvk4.getClass();
        Intrinsics.checkNotNullParameter(c843240Wvn4, "<set-?>");
        c843210Wvk4.LIZLLL = c843240Wvn4;
        C843180Wvh c843180Wvh = this.LIZ;
        C843210Wvk c843210Wvk5 = this.LIZIZ;
        c843180Wvh.getClass();
        Intrinsics.checkNotNullParameter(c843210Wvk5, "<set-?>");
        c843180Wvh.a = c843210Wvk5;
        C843180Wvh c843180Wvh2 = this.LIZ;
        C843190Wvi c843190Wvi = this.LJI;
        c843180Wvh2.getClass();
        Intrinsics.checkNotNullParameter(c843190Wvi, "<set-?>");
        c843180Wvh2.b = c843190Wvi;
        C843180Wvh c843180Wvh3 = this.LIZ;
        C843160Wvf c843160Wvf = this.LJII;
        c843180Wvh3.getClass();
        Intrinsics.checkNotNullParameter(c843160Wvf, "<set-?>");
        c843180Wvh3.c = c843160Wvf;
        int i = this.LJIIIIZZ;
        C843180Wvh c843180Wvh4 = this.LIZ;
        return new EPSeekbarContainerUIModule(i, c843180Wvh4, c843180Wvh4.e, c843180Wvh4.d);
    }
}
