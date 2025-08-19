package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.quick.repository.datasource.AbsNoticeDataSource;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cgp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2241081Cgp implements InterfaceC2241131Cgu<NoticeResponse>, InterfaceC2241151Cgw<NoticeResponse> {
    public final InterfaceC2241031Cgk LIZ;
    public final C2241141Cgv LIZIZ;
    public final C2241101Cgr<NoticeResponse> LIZJ;
    public final Lazy LIZLLL;
    public boolean LJ;
    public final InterfaceC2241121Cgt LJFF;

    @Override // X.InterfaceC2241151Cgw
    public final boolean LIZIZ(String str) {
        return this.LIZJ.LIZIZ(str);
    }

    @Override // X.InterfaceC2241151Cgw
    public final List<BaseNotice> LIZJ() {
        return this.LIZJ.LIZJ();
    }

    @Override // X.InterfaceC2241151Cgw
    public final boolean LIZLLL() {
        return this.LIZJ.LIZLLL();
    }

    @Override // X.InterfaceC2241151Cgw
    public final void LJFF(C2240691CgC notice) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        this.LIZJ.LJFF(notice);
    }

    @Override // X.InterfaceC2241151Cgw
    public final void clear() {
        this.LIZJ.clear();
    }

    @Override // X.InterfaceC2241151Cgw
    public final C14G8 LJ() {
        return this.LIZJ.LIZ;
    }

    @Override // X.InterfaceC2241131Cgu
    public final void unBind() {
        ((AbsNoticeDataSource) this.LIZLLL.getValue()).LIZIZ();
    }

    @Override // X.InterfaceC2241131Cgu
    public final void loadMore() {
        C2240931Cga c2240931Cga = (C2240931Cga) this.LIZLLL.getValue();
        c2240931Cga.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notice net loadMore start ==> reqSubType: ");
        sb.append((String) null);
        sb.append(" isLoading: ");
        sb.append(c2240931Cga.LIZLLL);
        sb.append(" detailType: ");
        sb.append(c2240931Cga.LIZ);
        sb.append(" group:");
        sb.append(c2240931Cga.LIZIZ);
        sb.append(" reqParams: ");
        C20277214Fr.LIZJ(StringBuilderCache.release(sb));
        if (!c2240931Cga.LIZLLL) {
            c2240931Cga.LJ = null;
            c2240931Cga.LIZLLL = true;
            c2240931Cga.LIZJ = 4;
            c2240931Cga.LJI(c2240931Cga.LJIIIZ.b.LJ);
        }
    }

    @Override // X.InterfaceC2241131Cgu
    public final void LIZ(boolean z) {
        String str;
        if (this.LJ) {
            str = "req_subtype_init";
            InterfaceC2241121Cgt interfaceC2241121Cgt = this.LJFF;
            if (interfaceC2241121Cgt != null) {
                interfaceC2241121Cgt.LIZIZ("network_start_request_stage");
            }
        } else {
            str = "req_subtype_refresh_real";
        }
        this.LIZ.LIZJ(z);
        this.LJ = false;
        C2240931Cga c2240931Cga = (C2240931Cga) this.LIZLLL.getValue();
        c2240931Cga.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notice net refresh start ==> reqSubType: ");
        sb.append(str);
        sb.append(" isLoading: ");
        sb.append(c2240931Cga.LIZLLL);
        sb.append(" detailType: ");
        sb.append(c2240931Cga.LIZ);
        sb.append(" group:");
        sb.append(c2240931Cga.LIZIZ);
        sb.append(" reqParams: ");
        C20277214Fr.LIZJ(StringBuilderCache.release(sb));
        if (!c2240931Cga.LIZLLL) {
            c2240931Cga.LJ = str;
            c2240931Cga.LIZLLL = true;
            c2240931Cga.LIZJ = 1;
            c2240931Cga.LJIIJ = 0L;
            c2240931Cga.LJIIJJI = 0L;
            c2240931Cga.LJI(c2240931Cga.LJIIIZ.b.LJ);
        }
    }

    public C2241081Cgp(C2241191Ch0 callback, C2241141Cgv nCtx) {
        C2241101Cgr<NoticeResponse> c2241101Cgr = new C2241101Cgr<>();
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(nCtx, "nCtx");
        this.LIZ = callback;
        this.LIZIZ = nCtx;
        this.LIZJ = c2241101Cgr;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 539));
        this.LJ = true;
        this.LJFF = C159V.LIZIZ();
    }
}
