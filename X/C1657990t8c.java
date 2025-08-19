package X;

import android.text.TextUtils;
import com.bytedance.ies.ugc.aweme.horizon.feed.presenter.SlidesProgressPresenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t8c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1657990t8c implements C09CC {
    public final /* synthetic */ SlidesProgressPresenter a;

    @Override // X.C09CC
    public final OISeekbarModel getSeekbarModel() {
        final SlidesProgressPresenter slidesProgressPresenter = this.a;
        return new OISeekbarModel() { // from class: X.0mPL
            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final C2327008xN LIZJ() {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final boolean LJFF() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final boolean LJI() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final Pair<Integer, Integer> LIZ() {
                return OISeekbarModel.DefaultImpls.videoThumbSize(this);
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final long duration() {
                List<ImageUrlStruct> list;
                ImageUrlStruct imageUrlStruct;
                Video video;
                SlidesProgressPresenter slidesProgressPresenter2 = slidesProgressPresenter;
                Aweme aweme = slidesProgressPresenter2.j;
                int iE0 = slidesProgressPresenter2.e0();
                slidesProgressPresenter2.getClass();
                if (aweme != null && (list = aweme.images) != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, iE0)) != null && (video = imageUrlStruct.video) != null) {
                    return video.getDuration();
                }
                return 1L;
            }

            @Override // com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel
            public final String getSourceId() {
                ImageUrlStruct imageUrlStruct;
                String uri;
                Video video;
                Video video2;
                VideoUrlModel playAddr;
                List<ImageUrlStruct> list;
                SlidesProgressPresenter slidesProgressPresenter2 = slidesProgressPresenter;
                Aweme aweme = slidesProgressPresenter2.j;
                Integer numValueOf = null;
                if (aweme != null && (list = aweme.images) != null) {
                    imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.getOrNull(list, slidesProgressPresenter2.e0());
                } else {
                    imageUrlStruct = null;
                }
                slidesProgressPresenter2.getClass();
                if (imageUrlStruct == null || (video2 = imageUrlStruct.video) == null || (playAddr = video2.getPlayAddr()) == null || (uri = playAddr.getUri()) == null) {
                    uri = "";
                }
                if (TextUtils.isEmpty(uri)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getVideoIdFromImageUrlStruct null video-");
                    if (imageUrlStruct != null && (video = imageUrlStruct.video) != null) {
                        numValueOf = Integer.valueOf(video.hashCode());
                    }
                    sb.append(numValueOf);
                    ALog.e("slides_clip", StringBuilderCache.release(sb));
                }
                return uri;
            }
        };
    }

    @Override // X.C09CC
    public final InterfaceC1399020mOv getSeekbarPlayerModel() {
        final SlidesProgressPresenter slidesProgressPresenter = this.a;
        return new InterfaceC1399020mOv() { // from class: X.0t8e
            @Override // X.InterfaceC1399020mOv
            public final void LIZ(InterfaceC1684690tpg listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // X.InterfaceC1399020mOv
            public final void LIZJ(InterfaceC1684690tpg listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // X.InterfaceC1399020mOv
            public final IPlayerManager getPlayer() {
                return null;
            }

            @Override // X.InterfaceC1399020mOv
            public final InterfaceC1399030mOw getPlayControl() {
                final SlidesProgressPresenter slidesProgressPresenter2 = slidesProgressPresenter;
                return new InterfaceC1399030mOw() { // from class: X.0t8f
                    @Override // X.InterfaceC1399030mOw
                    public final boolean isPlaying() {
                        InterfaceC1306230jzG playStateInfo;
                        ICommonHorizonView iCommonHorizonViewD0 = slidesProgressPresenter2.d0();
                        if (iCommonHorizonViewD0 == null || (playStateInfo = iCommonHorizonViewD0.getPlayStateInfo()) == null || !playStateInfo.isPlaying()) {
                            return false;
                        }
                        return true;
                    }

                    @Override // X.InterfaceC1399030mOw
                    public final void resumePlay() {
                        InterfaceC1306230jzG playStateInfo;
                        ICommonHorizonView iCommonHorizonViewD0 = slidesProgressPresenter2.d0();
                        if (iCommonHorizonViewD0 != null) {
                            playStateInfo = iCommonHorizonViewD0.getPlayStateInfo();
                        } else {
                            playStateInfo = null;
                        }
                        Intrinsics.checkNotNull(playStateInfo, "null cannot be cast to non-null type com.bytedance.android.horizon.base.player.IHorizonPlayerManager");
                        ((InterfaceC1662150tFK) playStateInfo).resume();
                    }

                    @Override // X.InterfaceC1399030mOw
                    public final void seek(float f) {
                        InterfaceC1306230jzG playStateInfo;
                        ICommonHorizonView iCommonHorizonViewD0 = slidesProgressPresenter2.d0();
                        if (iCommonHorizonViewD0 != null) {
                            playStateInfo = iCommonHorizonViewD0.getPlayStateInfo();
                        } else {
                            playStateInfo = null;
                        }
                        Intrinsics.checkNotNull(playStateInfo, "null cannot be cast to non-null type com.bytedance.android.horizon.base.player.IHorizonPlayerManager");
                        ((InterfaceC1662150tFK) playStateInfo).seek(f);
                    }
                };
            }

            @Override // X.InterfaceC1399020mOv
            public final ISimPlayer.IVideoInfoProvider LIZIZ() {
                InterfaceC1306230jzG playStateInfo;
                ICommonHorizonView iCommonHorizonViewD0 = slidesProgressPresenter.d0();
                if (iCommonHorizonViewD0 != null && (playStateInfo = iCommonHorizonViewD0.getPlayStateInfo()) != null) {
                    return playStateInfo.LJI();
                }
                return null;
            }
        };
    }

    public C1657990t8c(SlidesProgressPresenter slidesProgressPresenter) {
        this.a = slidesProgressPresenter;
    }
}
