package X;

import Y.AObjectS165S0100000_28;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.utils.LongVideoMetaContainer;
import com.ss.android.ugc.aweme.longervideo.landscape.view.LandscapeCollectViewProxy;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.platform.collect.base.CollectClient;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS130S1100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08us, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2311508us extends LandscapeFragmentBasePresenter {
    public CollectClient<C414090G5k, C414100G5l, LandscapeCollectViewProxy, BaseResponse> u;
    public Aweme v;
    public LandscapeFeedItem w;
    public final CompositeDisposable x;
    public final AObjectS165S0100000_28 y;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.x.dispose();
        CollectClient<C414090G5k, C414100G5l, LandscapeCollectViewProxy, BaseResponse> collectClient = this.u;
        if (collectClient != null) {
            collectClient.LJIIIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2311508us(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.x = new CompositeDisposable();
        this.y = new AObjectS165S0100000_28(this, 85);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Aweme aweme;
        Aweme aweme2;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) qModel;
        this.w = landscapeFeedItem;
        if (landscapeFeedItem != null) {
            aweme = landscapeFeedItem.getAweme();
        } else {
            aweme = null;
        }
        this.v = aweme;
        if (aweme != null) {
            Intrinsics.checkNotNull(aweme);
            if (aweme.isCopyRightLongVideo()) {
                ILongVideoPlusService.LIZ.getClass();
                if (!ILongVideoPlusService.Companion.LIZ().LJJ(aweme) && !hasBind()) {
                    Aweme aweme3 = this.v;
                    if (aweme3 != null) {
                        Intrinsics.checkNotNull(aweme3);
                        if (aweme3.isCopyRightLongVideo()) {
                            ILongVideoPlusService.LIZ.getClass();
                            if (!ILongVideoPlusService.Companion.LIZ().LJJ(aweme3) && LLJZ().D.getValue() == null && (aweme2 = this.v) != null && (lVideoBriefStruct = aweme2.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (str = albumInfoStruct.albumId) != null) {
                                AnonymousClass0944 anonymousClass0944LIZJ = C092P.LIZJ(str);
                                if (anonymousClass0944LIZJ != null) {
                                    LLJZ().D.postValue(anonymousClass0944LIZJ);
                                } else {
                                    Disposable disposableLIZ = LongVideoMetaContainer.LIZ(this.w, LLJZ().v1, new ALambdaS130S1100000_4(str, this, 28), AFLambdaS356S0000000_4.get$arr$(409));
                                    if (disposableLIZ != null) {
                                        this.x.add(disposableLIZ);
                                    }
                                }
                            }
                        }
                    }
                    LLJZ().D.observe(getQContext().lifecycleOwner(), this.y);
                }
            }
        }
    }
}
