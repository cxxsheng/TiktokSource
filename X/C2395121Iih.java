package X;

import android.view.View;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.CommonFeedService;
import com.ss.android.ugc.aweme.feed.service.ICommonFeedService;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Iih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2395121Iih implements ICommonFeedService {
    public static final C2395121Iih LIZIZ = new C2395121Iih();
    public final /* synthetic */ ICommonFeedService LIZ = CommonFeedService.LIZ();

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final String LIZJ(String str) {
        return this.LIZ.LIZJ(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final void LJ(String str) {
        this.LIZ.LJ(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final void LJFF(ICommonFeedService.ItemSignature itemSignature, String zipUri, C765490Ttg c765490Ttg) {
        Intrinsics.checkNotNullParameter(itemSignature, "itemSignature");
        Intrinsics.checkNotNullParameter(zipUri, "zipUri");
        this.LIZ.LJFF(itemSignature, zipUri, c765490Ttg);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final void LJI(ICommonFeedService.ItemSignature itemSignature, C765490Ttg c765490Ttg) {
        Intrinsics.checkNotNullParameter(itemSignature, "itemSignature");
        this.LIZ.LJI(itemSignature, c765490Ttg);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final View LJII(String hash) {
        Intrinsics.checkNotNullParameter(hash, "hash");
        return this.LIZ.LJII(hash);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final InterfaceC1240890iHs LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final BaseComponentGroup<ViewModel> LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final long LJIIJ(Aweme aweme) {
        return this.LIZ.LJIIJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final boolean LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final BaseComponentGroup<ViewModel> LJIIL() {
        return this.LIZ.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final boolean LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final void LJIILJJIL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ.LJIILJJIL(id);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final boolean LJIILL(String str) {
        return this.LIZ.LJIILL(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.service.ICommonFeedService
    public final String LJIILLIIL(String str) {
        return this.LIZ.LJIILLIIL(str);
    }
}
