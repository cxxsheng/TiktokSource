package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;

/* renamed from: X.0dZS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059590dZS implements InterfaceC1052840dOZ {
    public final /* synthetic */ FeedPlayerContext a;
    public final /* synthetic */ Aweme b;

    @Override // X.InterfaceC1052840dOZ
    public final void h() {
    }

    @Override // X.InterfaceC1052840dOZ
    public final void seek(float f) {
    }

    @Override // X.InterfaceC1052840dOZ
    public final boolean LLIL() {
        FeedPlayerContext feedPlayerContext = this.a;
        if (feedPlayerContext == null || !feedPlayerContext.LJIJJLI(this.b)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1052840dOZ
    public final boolean LLILLIZIL(C1053950dQM c1053950dQM) {
        FeedPlayerContext feedPlayerContext = this.a;
        if (feedPlayerContext == null) {
            return false;
        }
        feedPlayerContext.LJJIL(this.b);
        return true;
    }

    @Override // X.InterfaceC1052840dOZ
    public final boolean B(C1053950dQM c1053950dQM) {
        FeedPlayerContext feedPlayerContext = this.a;
        if (feedPlayerContext == null) {
            return false;
        }
        if (!feedPlayerContext.LJIJI(this.b)) {
            this.a.LJJIJIL(this.b, false);
        }
        return true;
    }

    public C1059590dZS(Aweme aweme, FeedPlayerContext feedPlayerContext) {
        this.a = feedPlayerContext;
        this.b = aweme;
    }
}
