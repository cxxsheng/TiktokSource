package X;

import Y.AObjectS159S0100000_21;
import android.app.Activity;
import android.graphics.drawable.Animatable;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.discover.absettings.SearchTextureViewSizeSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XmI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C862830XmI extends SearchBasePresenter {
    public RemoteImageView j;
    public boolean k;
    public final String i = "NormalCoverPresenter";
    public final AObjectS159S0100000_21 l = new AObjectS159S0100000_21(this, 78);

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS159S0100000_21 f2452m = new AObjectS159S0100000_21(this, 77);
    public final AObjectS159S0100000_21 n = new AObjectS159S0100000_21(this, 76);
    public final AObjectS159S0100000_21 o = new AObjectS159S0100000_21(this, 79);

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void a0() {
        showCover();
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.k = false;
    }

    public final void d0() {
        Integer numValueOf;
        String str = this.i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[hideCover] cover:");
        RemoteImageView remoteImageView = this.j;
        String strT = null;
        if (remoteImageView != null) {
            numValueOf = Integer.valueOf(remoteImageView.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        Aweme aweme = getAweme();
        if (aweme != null) {
            strT = T(aweme);
        }
        sb.append(strT);
        C1181120gjT.LIZ(str, StringBuilderCache.release(sb));
        RemoteImageView remoteImageView2 = this.j;
        if (remoteImageView2 != null) {
            remoteImageView2.setVisibility(8);
        }
    }

    public final void showCover() {
        String strT;
        RemoteImageView remoteImageView;
        String str = this.i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[showCover] ");
        Aweme aweme = getAweme();
        if (aweme != null) {
            strT = T(aweme);
        } else {
            strT = null;
        }
        sb.append(strT);
        C1181120gjT.LIZ(str, StringBuilderCache.release(sb));
        if (!C0Y4Z.LIZJ(getAweme())) {
            if (!C1694520u5X.LIZIZ.LJIIIIZZ(getAweme()) && (remoteImageView = this.j) != null) {
                remoteImageView.setVisibility(0);
            }
        }
    }

    public final void c0(UrlModel urlModel) {
        RemoteImageView remoteImageView = this.j;
        Intrinsics.checkNotNull(remoteImageView);
        int width = remoteImageView.getWidth();
        RemoteImageView remoteImageView2 = this.j;
        Intrinsics.checkNotNull(remoteImageView2);
        C1883260yzx.LIZ(remoteImageView, urlModel, width, remoteImageView2.getHeight(), null, new ControllerListener<ImageInfo>() { // from class: X.0QdZ
            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String id, Throwable throwable) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageFailed(String id, Throwable throwable) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String id) {
                Intrinsics.checkNotNullParameter(id, "id");
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onSubmit(String id, Object callerContext) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(callerContext, "callerContext");
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageSet(String id, ImageInfo imageInfo) {
                Intrinsics.checkNotNullParameter(id, "id");
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String id, ImageInfo imageInfo, Animatable animatable) {
                Intrinsics.checkNotNullParameter(id, "id");
            }
        }, "FollowViewHolderCover");
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        Aweme aweme;
        Video video;
        UrlModel originCover;
        String strT;
        String str;
        WeakReference<Activity> weakReferenceQ;
        Activity activity;
        Video video2;
        QLiveData<C861550XkE> qLiveData;
        QLiveData<Unit> qLiveData2;
        QLiveData<C868170Xuu> qLiveData3;
        QLiveData<C860990XjK> qLiveData4;
        Intrinsics.checkNotNullParameter(model, "model");
        String str2 = this.i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onBindSafe] ");
        sb.append(T(model.f8617m));
        C1181120gjT.LIZ(str2, StringBuilderCache.release(sb));
        this.j = (RemoteImageView) getQuery().viewNullable();
        Aweme aweme2 = getAweme();
        if (aweme2 != null && aweme2.getSearchRecalled()) {
            d0();
        } else if (C870700Xyz.LJIIJ(getAweme())) {
            Aweme aweme3 = getAweme();
            String title = null;
            if (((aweme3 != null && (video2 = aweme3.getVideo()) != null && (originCover = video2.getResetCover()) != null) || ((aweme = getAweme()) != null && (video = aweme.getVideo()) != null && (originCover = video.getOriginCover()) != null)) && this.j != null) {
                String str3 = this.i;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[bindCover] ");
                Aweme aweme4 = getAweme();
                if (aweme4 != null) {
                    strT = T(aweme4);
                } else {
                    strT = null;
                }
                sb2.append(strT);
                sb2.append(", url:");
                List<String> urlList = originCover.getUrlList();
                if (urlList != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                } else {
                    str = null;
                }
                sb2.append(str);
                sb2.append(", ");
                Aweme aweme5 = getAweme();
                if (aweme5 != null) {
                    title = aweme5.getTitle();
                }
                sb2.append(title);
                C1181120gjT.LIZ(str3, StringBuilderCache.release(sb2));
                if (SearchTextureViewSizeSettings.LIZIZ && C865420XqT.LIZLLL(getAweme()) && (weakReferenceQ = C1IUN.LIZJ.Q()) != null && (activity = weakReferenceQ.get()) != null) {
                    C865420XqT.LIZ(activity, getAweme(), originCover, this.j);
                    C1181120gjT.LIZ(this.i, "SearchTextureViewUtils bindCoverUrlWithModel");
                } else {
                    c0(originCover);
                }
            }
        }
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData4 = c865370XqOU.d) != null) {
            qLiveData4.observe(getQContext().lifecycleOwner(), this.l);
        }
        C865370XqO c865370XqOU2 = U();
        if (c865370XqOU2 != null && (qLiveData3 = c865370XqOU2.f) != null) {
            qLiveData3.observe(getQContext().lifecycleOwner(), this.f2452m);
        }
        C865370XqO c865370XqOU3 = U();
        if (c865370XqOU3 != null && (qLiveData2 = c865370XqOU3.v) != null) {
            qLiveData2.observe(getQContext().lifecycleOwner(), this.o);
        }
        C865370XqO c865370XqOU4 = U();
        if (c865370XqOU4 != null && (qLiveData = c865370XqOU4.l) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.n);
        }
    }
}
