package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0abO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945470abO implements QModel, InterfaceC945440abL {
    public final Aweme a;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    @Override // X.InterfaceC1686310tsI
    public final C2372809Bj getAwemeInfo() {
        return new C2372809Bj(this.a);
    }

    @Override // X.C0Y56
    public final InterfaceC1684060tof getPlayModel() {
        return new C1686240tsB(this);
    }

    public C945470abO(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.a = aweme;
    }
}
