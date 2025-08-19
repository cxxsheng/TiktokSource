package X;

import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter;

/* renamed from: X.0QXS, reason: invalid class name */
/* loaded from: classes9.dex */
public class C0QXS extends AbstractViewOnClickListenerC693200R0x {
    public final /* synthetic */ C0QXO d;
    public final /* synthetic */ MyMediaModel e;
    public final /* synthetic */ MvImageChooseAdapter f;

    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007d  */
    @Override // X.AbstractViewOnClickListenerC693200R0x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final android.view.View r4) {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter r0 = r3.f
            androidx.recyclerview.widget.RecyclerView r2 = r0.x
            r0 = 300(0x12c, double:1.48E-321)
            boolean r0 = X.C13384055n.LIZIZ(r2, r0)
            if (r0 == 0) goto Ld
            return
        Ld:
            com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter r0 = r3.f
            boolean r0 = r0.B
            if (r0 != 0) goto L14
            return
        L14:
            X.0QXO r0 = r3.d
            com.ss.android.ugc.aweme.album.model.MyMediaModel r0 = r0.g
            boolean r0 = r0.isVideoType()
            if (r0 != 0) goto L3b
            com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter r0 = r3.f
            X.0QXV r0 = r0.o
            boolean r0 = r0.LJII()
            if (r0 != 0) goto L3b
            X.0QXO r0 = r3.d
            com.ss.android.ugc.aweme.album.model.MyMediaModel r0 = r0.g
            int r0 = r0.b
            if (r0 >= 0) goto L9c
            com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter r0 = r3.f
            X.0QXV r0 = r0.o
            boolean r0 = r0.LJIIIIZZ()
            if (r0 == 0) goto L9c
        L3a:
            return
        L3b:
            X.0QXO r0 = r3.d
            com.ss.android.ugc.aweme.album.model.MyMediaModel r0 = r0.g
            boolean r0 = r0.isVideoType()
            if (r0 != 0) goto L5c
            com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter r1 = r3.f
            int r0 = r1.d
            if (r0 <= 0) goto L5c
            X.0QXO r0 = r3.d
            com.ss.android.ugc.aweme.album.model.MyMediaModel r0 = r0.g
            int r0 = r0.b
            if (r0 >= 0) goto L9c
            X.0QXV r0 = r1.o
            boolean r0 = r0.LIZLLL()
            if (r0 == 0) goto L9c
            return
        L5c:
            X.0QXO r0 = r3.d
            com.ss.android.ugc.aweme.album.model.MyMediaModel r0 = r0.g
            boolean r0 = r0.isVideoType()
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter r1 = r3.f
            int r0 = r1.c
            if (r0 <= 0) goto L7d
            X.0QXO r0 = r3.d
            com.ss.android.ugc.aweme.album.model.MyMediaModel r0 = r0.g
            int r0 = r0.b
            if (r0 >= 0) goto L9c
            X.0QXV r0 = r1.o
            boolean r0 = r0.LJIILL()
            if (r0 == 0) goto L9c
            return
        L7d:
            X.0QXO r0 = r3.d
            com.ss.android.ugc.aweme.album.model.MyMediaModel r0 = r0.g
            int r0 = r0.b
            if (r0 >= 0) goto L8f
            com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter r0 = r3.f
            X.0QXV r0 = r0.o
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L3a
        L8f:
            com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter r1 = r3.f
            X.0QXO r0 = r3.d
            com.ss.android.ugc.aweme.album.model.MyMediaModel r0 = r0.g
            boolean r0 = r1.LLLLLJLJLL(r0)
            if (r0 != 0) goto L9c
            return
        L9c:
            com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter r0 = r3.f
            X.0QXk r0 = r0.n
            if (r0 == 0) goto L3a
            com.ss.android.ugc.aweme.album.model.MyMediaModel r2 = r3.e
            java.lang.String r0 = "media"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.concurrent.ExecutorService r1 = com.ss.android.ugc.aweme.thread.ThreadPoolHelper.getIOExecutor()
            X.0QYu r0 = new X.0QYu
            r0.<init>(r2)
            r1.execute(r0)
            com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter r0 = r3.f
            X.0QXV r2 = r0.o
            com.ss.android.ugc.aweme.album.model.MyMediaModel r1 = r3.e
            X.0QXd r0 = new X.0QXd
            r0.<init>()
            r2.LJ(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0QXS.LIZ(android.view.View):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0QXS(MvImageChooseAdapter mvImageChooseAdapter, C0QXO c0qxo, MyMediaModel myMediaModel) {
        super(600L);
        this.f = mvImageChooseAdapter;
        this.d = c0qxo;
        this.e = myMediaModel;
    }
}
