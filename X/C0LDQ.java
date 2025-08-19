package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.ShareException;
import com.ss.android.ugc.aweme.openplatform.share.handler.ShareHandlerImpl;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LDQ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LDQ implements C0LDA {
    public final /* synthetic */ C0LDA LIZ;
    public final String LIZIZ;

    @Override // X.C0LDA
    public final Single<Boolean> LIZ(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        return this.LIZ.LIZ(wrap);
    }

    @Override // X.C0LDA
    public final Single<ShareDataWrapService> LIZIZ(ShareDataWrapService wrap, InterfaceC544500LGz interfaceC544500LGz) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        return this.LIZ.LIZIZ(wrap, interfaceC544500LGz);
    }

    @Override // X.C0LDA
    public final void LIZJ(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        this.LIZ.LIZJ(shareData);
    }

    @Override // X.C0LDA
    public final boolean LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // X.C0LDA
    public final Single<C543730LEa> LJI(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        return this.LIZ.LJI(shareData);
    }

    @Override // X.C0LDA
    public final boolean LJIIIIZZ(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        return this.LIZ.LJIIIIZZ(shareData);
    }

    @Override // X.C0LDA
    public final void LJIIIZ(int i, VideoComposer videoComposer, ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        this.LIZ.LJIIIZ(i, videoComposer, wrap);
    }

    @Override // X.C0LDA
    public final boolean LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // X.C0LDA
    public final void LJIIJJI(Bundle extra, C0LFF shareData) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        this.LIZ.LJIIJJI(extra, shareData);
    }

    @Override // X.C0LDA
    public final Single<ShareDataWrapService> LJIIL(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        return this.LIZ.LJIIL(wrap);
    }

    @Override // X.C0LDA
    public final void LJIILJJIL(int i, Creation creation, ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(creation, "creation");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        this.LIZ.LJIILJJIL(i, creation, wrap);
    }

    @Override // X.C0LDA
    public final C0LG1 LJIILLIIL(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        return this.LIZ.LJIILLIIL(shareData);
    }

    @Override // X.C0LDA
    public final Single<ShareDataWrapService> LJIIZILJ(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        return this.LIZ.LJIIZILJ(wrap);
    }

    public C0LDQ(ShareHandlerImpl delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = delegate;
        this.LIZIZ = "ShareAwemeHandler";
    }

    @Override // X.C0LDA
    public final boolean LJII(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        return StringUtilsKt.isNonNullOrEmpty(shareData.LJJJJZI);
    }

    @Override // X.C0LDA
    public final Single<ShareDataWrapService> LJ(final ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Single<ShareDataWrapService> singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0LDm
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<ShareDataWrapService> it) {
                int i;
                Intrinsics.checkNotNullParameter(it, "it");
                try {
                    Aweme awemeLIZLLL = DetailFeedManager.LIZLLL(wrap.LIZIZ.LJJJJZI, "");
                    if (!C1093580eSH.LIZIZ.getCommonService().LJFF(awemeLIZLLL)) {
                        C0LFF c0lff = wrap.LIZIZ;
                        c0lff.LJJIL = 20035;
                        c0lff.LJJIZ = "当前视频无法转发";
                        ShareException shareException = new ShareException(23, wrap.LIZIZ);
                        SingleEmitter singleEmitterLIZIZ = C0LF4.LIZIZ(it);
                        if (singleEmitterLIZIZ != null) {
                            singleEmitterLIZIZ.onError(shareException);
                            return;
                        }
                        return;
                    }
                    C0LFF c0lff2 = wrap.LIZIZ;
                    c0lff2.LJJJLIIL = awemeLIZLLL;
                    C0LGG c0lgg = c0lff2.LJIL;
                    if (awemeLIZLLL.isMultiImage()) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                    c0lgg.LJIIIZ(i);
                    ShareContext shareContextLJII = wrap.LIZIZ.LJII();
                    if (shareContextLJII != null) {
                        shareContextLJII.openShareExtra = wrap.LIZIZ.LJIL.LJIJ();
                    }
                    SingleEmitter singleEmitterLIZIZ2 = C0LF4.LIZIZ(it);
                    if (singleEmitterLIZIZ2 != null) {
                        singleEmitterLIZIZ2.onSuccess(wrap);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.ha.med.ShareAwemeHandler$checkMediaSupport$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    C0LFF c0lff3 = wrap.LIZIZ;
                    c0lff3.LJJIL = 20002;
                    c0lff3.LJJIZ = "获取视频信息失败";
                    ShareException shareException2 = new ShareException(23, wrap.LIZIZ);
                    SingleEmitter singleEmitterLIZIZ3 = C0LF4.LIZIZ(it);
                    if (singleEmitterLIZIZ3 != null) {
                        singleEmitterLIZIZ3.onError(shareException2);
                    }
                    C535900KtF.LIZLLL(this.LIZIZ, e);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    @Override // X.C0LDA
    public final Single<Boolean> LJIILIIL(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Single<Boolean> singleJust = Single.just(Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(singleJust, "just(...)");
        return singleJust;
    }

    @Override // X.C0LDA
    public final boolean LJIILL(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        boolean zIsNonNullOrEmpty = StringUtilsKt.isNonNullOrEmpty(wrap.LIZIZ.LJJJJZI);
        if (!zIsNonNullOrEmpty) {
            wrap.LIZIZ.LJJIZ = "分享抖音视频数量不符合要求，分享失败";
        }
        return zIsNonNullOrEmpty;
    }

    @Override // X.C0LDA
    public final void LIZLLL(FragmentActivity activity, ShareDataWrapService wrap, ShareContext shareModel, String creationId, AsyncAVService service, InterfaceC544500LGz interfaceC544500LGz, Function1 next, Function1 failedCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Intrinsics.checkNotNullParameter(shareModel, "shareModel");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(failedCallback, "failedCallback");
        C0LFF c0lff = wrap.LIZIZ;
        c0lff.LJJIL = 20002;
        c0lff.LJJIZ = "不支持的媒体格式-Aweme";
        failedCallback.invoke(c0lff);
    }
}
