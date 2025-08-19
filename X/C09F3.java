package X;

import android.util.LruCache;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.juggle.ab.FeedColouringExperiment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.o.videocolouring.utils.DVideoColouring;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.ALambdaS130S1100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* renamed from: X.09F3, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09F3 extends LandscapeFragmentBasePresenter implements CoroutineScope {
    public final MainCoroutineDispatcher u;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.u;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C09F3(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = Dispatchers.getMain();
    }

    public final void LLLIILIL(int i) {
        int horizontalColorTransparency = FeedColouringExperiment.LIZ().getHorizontalColorTransparency();
        LruCache<String, Integer> lruCache = DVideoColouring.LIZ;
        int i2 = i & ViewCompat.MEASURED_SIZE_MASK;
        getQuery().backgroundColor(i2 | (horizontalColorTransparency << 24));
        LLJLLL().f1305O.setValue(Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Aweme aweme;
        String aid;
        Video video;
        Intrinsics.checkNotNullParameter(view, "view");
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null && (aid = aweme.getAid()) != null && (video = aweme.getVideo()) != null) {
            Integer num = DVideoColouring.LIZ.get(aid);
            if (num != null) {
                LLLIILIL(num.intValue());
            } else {
                C2221308gK.LIZ(video, new ALambdaS130S1100000_4(this, aid, 27));
            }
        }
    }
}
