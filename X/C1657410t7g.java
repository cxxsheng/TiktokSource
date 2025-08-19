package X;

import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t7g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1657410t7g implements InterfaceC1657270t7S {
    public final Function0<FeedItemFragmentVM> LIZ;
    public final Function0<IFeedSlidesPhotosVM> LIZIZ;
    public final Function0<IPinchViewModel> LIZJ;
    public final Function0<InterfaceC1657860t8P> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C1657410t7g(Function0<? extends FeedItemFragmentVM> provideFeedItemFragmentVM, Function0<? extends IFeedSlidesPhotosVM> provideFeedSlidesPhotosVM, Function0<? extends IPinchViewModel> providePinchPhotosVM, Function0<? extends InterfaceC1657860t8P> provideStoryFeedViewModel) {
        Intrinsics.checkNotNullParameter(provideFeedItemFragmentVM, "provideFeedItemFragmentVM");
        Intrinsics.checkNotNullParameter(provideFeedSlidesPhotosVM, "provideFeedSlidesPhotosVM");
        Intrinsics.checkNotNullParameter(providePinchPhotosVM, "providePinchPhotosVM");
        Intrinsics.checkNotNullParameter(provideStoryFeedViewModel, "provideStoryFeedViewModel");
        this.LIZ = provideFeedItemFragmentVM;
        this.LIZIZ = provideFeedSlidesPhotosVM;
        this.LIZJ = providePinchPhotosVM;
        this.LIZLLL = provideStoryFeedViewModel;
    }
}
