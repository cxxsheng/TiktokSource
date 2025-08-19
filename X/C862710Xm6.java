package X;

import Y.AObserverS251S0100000_21;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.utils.RxUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.discover.absettings.SearchTagOptSettings;
import com.ss.android.ugc.aweme.discover.model.VideoTag;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xm6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C862710Xm6 extends SearchBasePresenter {
    public Disposable i;
    public C865800Xr5 j;
    public final AObserverS251S0100000_21 k = new AObserverS251S0100000_21(this, 3);

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        Aweme aweme;
        CooperationInfoStruct cooperationInfoStruct;
        List<CoCreatorStruct> list;
        String nickname;
        QLiveData<C860990XjK> qLiveData;
        Aweme aweme2;
        User author;
        Aweme aweme3;
        Video video;
        List<VideoTag> videoTags;
        super.onUnBind();
        if (SearchTagOptSettings.LIZ()) {
            SearchCardParams searchCardParams = this.h;
            if ((searchCardParams != null && (aweme3 = searchCardParams.f8617m) != null && (video = aweme3.getVideo()) != null && (videoTags = video.getVideoTags()) != null && (!videoTags.isEmpty())) || ((aweme = getAweme()) != null && (cooperationInfoStruct = aweme.cooperationInfo) != null && (list = cooperationInfoStruct.coCreators) != null && (!list.isEmpty()))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SearchVideoTagPresenter.onUnBind: nick=");
                SearchCardParams searchCardParams2 = this.h;
                if (searchCardParams2 != null && (aweme2 = searchCardParams2.f8617m) != null && (author = aweme2.getAuthor()) != null) {
                    nickname = author.getNickname();
                } else {
                    nickname = null;
                }
                sb.append(nickname);
                sb.append(' ');
                StringBuilderCache.release(sb);
                Disposable disposable = this.i;
                if (disposable != null && !RxUtilsKt.LIZ(disposable)) {
                    Disposable disposable2 = this.i;
                    if (disposable2 != null) {
                        disposable2.dispose();
                    }
                    this.i = null;
                }
                C865370XqO c865370XqOU = U();
                if (c865370XqOU != null && (qLiveData = c865370XqOU.h) != null) {
                    qLiveData.removeObserver(this.k);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        String nickname;
        Video video;
        Aweme aweme;
        Aweme aweme2;
        CooperationInfoStruct cooperationInfoStruct;
        List<CoCreatorStruct> list;
        C865370XqO c865370XqOU;
        QLiveData<C860990XjK> qLiveData;
        Video video2;
        List<VideoTag> videoTags;
        Fragment fragment;
        String str;
        String str2;
        QUIManager uiManager;
        User author;
        Intrinsics.checkNotNullParameter(model, "model");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchVideoTagPresenter.onBindSafe: nick=");
        Aweme aweme3 = model.f8617m;
        List<VideoTag> videoTags2 = null;
        if (aweme3 != null && (author = aweme3.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(' ');
        StringBuilderCache.release(sb);
        ViewGroup viewGroup = (ViewGroup) getQuery().findViewByIdFromParent(R.id.lk0);
        if (viewGroup != null) {
            if (this.j == null) {
                QContext qContext = getQContext();
                if (qContext != null && (uiManager = qContext.getUiManager()) != null) {
                    fragment = uiManager.getFragment();
                } else {
                    fragment = null;
                }
                WeakReference weakReference = new WeakReference(fragment);
                ItemMobParam itemMobParamLIZJ = model.LIZJ();
                if (itemMobParamLIZJ != null) {
                    str = itemMobParamLIZJ.LJII;
                } else {
                    str = null;
                }
                ItemMobParam itemMobParamLIZJ2 = model.LIZJ();
                if (itemMobParamLIZJ2 != null) {
                    str2 = itemMobParamLIZJ2.LJIIL;
                } else {
                    str2 = null;
                }
                this.j = new C865800Xr5(viewGroup, weakReference, str, str2);
            }
            if (SearchTagOptSettings.LIZ() && ((((aweme = model.f8617m) != null && (video2 = aweme.getVideo()) != null && (videoTags = video2.getVideoTags()) != null && (!videoTags.isEmpty())) || ((aweme2 = getAweme()) != null && (cooperationInfoStruct = aweme2.cooperationInfo) != null && (list = cooperationInfoStruct.coCreators) != null && (!list.isEmpty()))) && (c865370XqOU = U()) != null && (qLiveData = c865370XqOU.h) != null)) {
                qLiveData.observe(getQContext().lifecycleOwner(), this.k);
            }
            C865800Xr5 c865800Xr5 = this.j;
            if (c865800Xr5 != null) {
                Aweme aweme4 = model.f8617m;
                if (aweme4 != null && (video = aweme4.getVideo()) != null) {
                    videoTags2 = video.getVideoTags();
                }
                c865800Xr5.LIZ(model.f8617m, videoTags2);
                c865800Xr5.LIZLLL();
            }
        }
        if (model.f8615J != null) {
            C864710XpK.LJI(this.j, model.f8617m);
        }
    }
}
