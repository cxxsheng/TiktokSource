package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19gR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21644019gR extends C21644119gS<List<? extends C411260Fxh>> implements C0XH9<Aweme> {
    public final QLiveData<Boolean> b;
    public BaseListPresenter<AbstractC1023460cdB<Aweme, FeedItemList>> c;
    public boolean d;
    public String e;
    public String f;
    public boolean g;
    public final ArrayList<C411260Fxh> h;
    public boolean i;

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Aweme> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
    }

    @Override // X.C0XH9
    public final void showLoading() {
    }

    @Override // X.C21644119gS
    public final void LIZJ() {
        LJI();
        super.LIZJ();
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        this.b.postValue(Boolean.TRUE);
        this.g = true;
    }

    @Override // X.C21644119gS
    public final boolean LIZ() {
        C21644419gV c21644419gV = C21644519gW.LIZ;
        if (c21644419gV == null) {
            return true;
        }
        return Intrinsics.areEqual(c21644419gV.LIZIZ(), Boolean.TRUE);
    }

    @Override // X.C21644119gS
    public final long LIZLLL() {
        Long lLIZ;
        C21644419gV c21644419gV = C21644519gW.LIZ;
        if (c21644419gV != null && (lLIZ = c21644419gV.LIZ()) != null) {
            return lLIZ.longValue();
        }
        return 1000L;
    }

    @Override // X.InterfaceC23649098i
    public final void unBind() {
        QmiHandler.removeCallbacksAndMessages2(this.a, null);
        BaseListPresenter<AbstractC1023460cdB<Aweme, FeedItemList>> baseListPresenter = this.c;
        if (baseListPresenter != null) {
            baseListPresenter.unBindView();
            baseListPresenter.unBindModel();
        }
        this.g = false;
        this.h.clear();
    }

    @Override // X.C21644119gS
    public final void LIZIZ() {
        QmiHandler.removeCallbacksAndMessages2(this.a, null);
        LJI();
        BaseListPresenter<AbstractC1023460cdB<Aweme, FeedItemList>> baseListPresenter = this.c;
        if (baseListPresenter != null) {
            Intrinsics.checkNotNull(baseListPresenter);
            if (!baseListPresenter.isLoading()) {
                this.g = false;
                BaseListPresenter<AbstractC1023460cdB<Aweme, FeedItemList>> baseListPresenter2 = this.c;
                if (baseListPresenter2 != null) {
                    baseListPresenter2.sendRequest(1);
                }
            }
        }
    }

    public final void LJI() {
        if (this.i) {
            return;
        }
        if (this.c == null) {
            this.c = new BaseListPresenter<>();
        }
        BaseListPresenter<AbstractC1023460cdB<Aweme, FeedItemList>> baseListPresenter = this.c;
        if (baseListPresenter != null && !baseListPresenter.isBindView()) {
            baseListPresenter.bindModel(ProfileServiceImpl.LIZ().getProfilePostAwemeModel(this.e, this.f, this.d, 10));
            baseListPresenter.LJJ(this);
        }
        this.i = true;
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        this.b.postValue(Boolean.TRUE);
        this.g = false;
    }

    public C21644019gR(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new QLiveData<>();
        this.e = "";
        this.f = "";
        this.h = new ArrayList<>();
    }

    public final boolean LJ(UrlModel urlModel) {
        String str;
        if (urlModel == null || CollectionUtils.isEmpty(urlModel.getUrlList())) {
            return false;
        }
        List<String> urlList = urlModel.getUrlList();
        if (urlList != null) {
            str = urlList.get(0);
        } else {
            str = null;
        }
        return !TextUtils.isEmpty(str);
    }

    public final UrlModel LJFF(Aweme aweme) {
        boolean z;
        ImageInfo imageInfo;
        if (aweme.getVideo() != null && !aweme.isImage()) {
            if (aweme.isMeteor()) {
                Video video = aweme.getVideo();
                Intrinsics.checkNotNull(video);
                if (LJ(video.blurCover)) {
                    Video video2 = aweme.getVideo();
                    Intrinsics.checkNotNull(video2);
                    return video2.blurCover;
                }
            }
            Video video3 = aweme.getVideo();
            Intrinsics.checkNotNull(video3);
            if (LJ(video3.getOptimizedCover())) {
                Video video4 = aweme.getVideo();
                Intrinsics.checkNotNull(video4);
                return video4.getOptimizedCover();
            }
            Video video5 = aweme.getVideo();
            Intrinsics.checkNotNull(video5);
            return video5.getCover();
        }
        List<ImageInfo> imageInfos = aweme.getImageInfos();
        if (imageInfos != null && !imageInfos.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z || (imageInfo = imageInfos.get(0)) == null) {
            return null;
        }
        return imageInfo.getLabelThumb();
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) {
        long diggCount;
        this.h.clear();
        if (list != null && !list.isEmpty()) {
            int iMin = Math.min(4, list.size());
            for (int i = 0; i < iMin; i++) {
                try {
                    ArrayList<C411260Fxh> arrayList = this.h;
                    AwemeStatistics statistics = list.get(i).getStatistics();
                    if (statistics != null) {
                        diggCount = statistics.getDiggCount();
                    } else {
                        diggCount = 0;
                    }
                    arrayList.add(new C411260Fxh(diggCount, LJFF(list.get(i)), list.get(i)));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.coc.pa.dat.coc6", "orefres", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        this.b.postValue(Boolean.TRUE);
        this.g = true;
    }
}
