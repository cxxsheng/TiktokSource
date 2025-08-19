package X;

import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.aweme.FakeMomentAweme;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mUi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1402610mUi extends FakeMomentAweme implements InterfaceC1400690mRc {
    public static final C1402610mUi LIZJ = new C1402610mUi();

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.aweme.FakeMomentAweme
    public final String LJJ() {
        return "moment_status_STATUS_LOADING";
    }

    @Override // X.InterfaceC1400690mRc
    public final Aweme LJII() {
        return LJJIFFI();
    }

    @Override // X.InterfaceC1400690mRc
    public final String LJIIJJI() {
        return C1400680mRb.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.aweme.FakeMomentAweme
    public final void LJJI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        aweme.authorUserId = 0L;
        aweme.cfItemType = -1;
        aweme.setExtra("STATUS_LOADING");
    }
}
