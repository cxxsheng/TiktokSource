package X;

import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob;

/* renamed from: X.0Y38, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y38 extends SearchVideoMob {
    public boolean e;

    public final void LJIILLIIL() {
        super.LJIIL();
    }

    @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob
    public final void LJIIL() {
        if (PhotosService.LIZIZ.LJJIZ()) {
            return;
        }
        super.LJIIL();
    }

    public C0Y38(SearchVideoDataProvider searchVideoDataProvider) {
        super(searchVideoDataProvider);
    }

    @Override // com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        if (!this.e) {
            this.e = true;
            super.onPlayCompletedFirstTime(str);
        }
    }
}
