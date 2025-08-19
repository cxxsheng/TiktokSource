package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072310dty extends C1072320dtz implements InterfaceC1072220dtp {
    public final int LIZIZ;
    public final String LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public final int LJFF;

    @Override // X.InterfaceC1072220dtp
    public final String getId() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1072310dty(Aweme aweme) {
        super(aweme);
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZIZ = 0;
        String aid = aweme.getAid();
        this.LIZJ = aid == null ? String.valueOf(hashCode()) : aid;
        this.LJ = true;
        this.LJFF = 1;
    }
}
