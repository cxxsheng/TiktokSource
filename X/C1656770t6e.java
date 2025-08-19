package X;

import com.bytedance.ies.ugc.aweme.horizon.photo.SlidesPhotosLoader;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoColdLaunchAB;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t6e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1656770t6e extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public boolean f3564m;

    @Override // X.C818380Vwn, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null && !this.f3564m && Intrinsics.areEqual(videoItemParams.getEventType(), "homepage_hot") && videoItemParams.LJIJ() == 0) {
            int preloadBitmapBindCnt = PhotoColdLaunchAB.LIZ().getPreloadBitmapBindCnt();
            if (preloadBitmapBindCnt > 0) {
                SlidesPhotosLoader slidesPhotosLoader = SlidesPhotosLoader.LIZ;
                SlidesPhotosLoader.LJIIIIZZ(0, preloadBitmapBindCnt, videoItemParams.getAweme(), this.a);
            }
            this.f3564m = true;
        }
    }
}
