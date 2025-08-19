package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.MineCommentResponse;
import com.ss.android.ugc.aweme.socialnotice.quick.repository.datasource.AbsNoticeDataSource;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cgq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2241091Cgq implements InterfaceC2241131Cgu<MineCommentResponse>, InterfaceC2241151Cgw<MineCommentResponse> {
    public final InterfaceC2241031Cgk LIZ;
    public final C2241101Cgr<MineCommentResponse> LIZIZ;
    public final Lazy LIZJ;
    public boolean LIZLLL;

    @Override // X.InterfaceC2241151Cgw
    public final boolean LIZIZ(String str) {
        return this.LIZIZ.LIZIZ(str);
    }

    @Override // X.InterfaceC2241151Cgw
    public final List<BaseNotice> LIZJ() {
        return this.LIZIZ.LIZJ();
    }

    @Override // X.InterfaceC2241151Cgw
    public final boolean LIZLLL() {
        return this.LIZIZ.LIZLLL();
    }

    @Override // X.InterfaceC2241151Cgw
    public final void LJFF(C2240691CgC notice) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        this.LIZIZ.LJFF(notice);
    }

    @Override // X.InterfaceC2241151Cgw
    public final void clear() {
        this.LIZIZ.clear();
    }

    @Override // X.InterfaceC2241151Cgw
    public final C14G8 LJ() {
        return this.LIZIZ.LIZ;
    }

    @Override // X.InterfaceC2241131Cgu
    public final void unBind() {
        ((AbsNoticeDataSource) this.LIZJ.getValue()).LIZIZ();
    }

    @Override // X.InterfaceC2241131Cgu
    public final void loadMore() {
        C2240901CgX c2240901CgX = (C2240901CgX) this.LIZJ.getValue();
        c2240901CgX.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mine comment net loadMore start ==> reqSubType: ");
        sb.append(c2240901CgX.LJ);
        sb.append(" isLoading: ");
        sb.append(c2240901CgX.LIZLLL);
        C20277214Fr.LIZJ(StringBuilderCache.release(sb));
        if (!c2240901CgX.LIZLLL) {
            c2240901CgX.LIZLLL = true;
            c2240901CgX.LIZJ = 4;
            c2240901CgX.LJI();
        }
    }

    @Override // X.InterfaceC2241131Cgu
    public final void LIZ(boolean z) {
        String str;
        if (this.LIZLLL) {
            str = "req_subtype_init";
        } else {
            str = "req_subtype_refresh_real";
        }
        this.LIZ.LIZJ(z);
        this.LIZLLL = false;
        C2240901CgX c2240901CgX = (C2240901CgX) this.LIZJ.getValue();
        c2240901CgX.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mine comment net refresh start ==> reqSubType: ");
        sb.append(str);
        sb.append(" isLoading: ");
        sb.append(c2240901CgX.LIZLLL);
        C20277214Fr.LIZJ(StringBuilderCache.release(sb));
        if (!c2240901CgX.LIZLLL) {
            c2240901CgX.LJ = str;
            c2240901CgX.LIZLLL = true;
            c2240901CgX.LIZJ = 1;
            c2240901CgX.LJIIIZ = 0L;
            c2240901CgX.LJI();
        }
    }

    public C2241091Cgq(C2241191Ch0 callback, C2241141Cgv nCtx) {
        C2241101Cgr<MineCommentResponse> c2241101Cgr = new C2241101Cgr<>();
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(nCtx, "nCtx");
        this.LIZ = callback;
        this.LIZIZ = c2241101Cgr;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 537));
        this.LIZLLL = true;
    }
}
