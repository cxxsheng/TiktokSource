package Y;

import X.C1671470tUM;
import X.C1671500tUP;
import X.C20081113aw;
import X.C20207513vK;
import X.InterfaceC1659530tB6;
import android.app.Activity;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.seekbar.FeedPauseModeThumbPresenter;
import com.ss.android.ugc.aweme.seekbar.SeekBarThumbPreviewPresenter;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class AOSubscribeS28S0301000_33 implements ObservableOnSubscribe {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Bitmap> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS28S0301000_33 aOSubscribeS28S0301000_33, final ObservableEmitter emitter) {
        String eventType;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C1671470tUM c1671470tUM = (C1671470tUM) aOSubscribeS28S0301000_33.l0;
        FeedPauseModeThumbPresenter feedPauseModeThumbPresenter = (FeedPauseModeThumbPresenter) aOSubscribeS28S0301000_33.l1;
        float f = ((aOSubscribeS28S0301000_33.i3 - 1) * 100.0f) / feedPauseModeThumbPresenter.LJIILL;
        C20081113aw c20081113aw = (C20081113aw) aOSubscribeS28S0301000_33.l2;
        FragmentActivity fragmentActivityLJ = feedPauseModeThumbPresenter.LJ();
        VideoItemParams videoItemParams = ((FeedPauseModeThumbPresenter) aOSubscribeS28S0301000_33.l1).LIZIZ;
        Aweme aweme = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        VideoItemParams videoItemParams2 = ((FeedPauseModeThumbPresenter) aOSubscribeS28S0301000_33.l1).LIZIZ;
        if (videoItemParams2 != null) {
            aweme = videoItemParams2.getAweme();
        }
        c1671470tUM.b = C20207513vK.LIZ(f, c20081113aw, fragmentActivityLJ, eventType, aweme);
        final C1671470tUM c1671470tUM2 = (C1671470tUM) aOSubscribeS28S0301000_33.l0;
        DataSource<CloseableReference<CloseableImage>> dataSource = c1671470tUM2.b;
        if (dataSource != null) {
            final FeedPauseModeThumbPresenter feedPauseModeThumbPresenter2 = (FeedPauseModeThumbPresenter) aOSubscribeS28S0301000_33.l1;
            dataSource.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0tZ8
                @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                public final void onNewResultImpl(Bitmap bitmap) {
                    if (bitmap != null) {
                        emitter.onNext(bitmap);
                    } else {
                        emitter.onComplete();
                    }
                }

                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource2) {
                    List<JsonElement> videoThumbs;
                    Aweme aweme2;
                    Video video;
                    ObservableEmitter<Bitmap> observableEmitter = emitter;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("failure: ");
                    VideoItemParams videoItemParams3 = feedPauseModeThumbPresenter2.LIZIZ;
                    if (videoItemParams3 != null && (aweme2 = videoItemParams3.getAweme()) != null && (video = aweme2.getVideo()) != null) {
                        videoThumbs = video.getVideoThumbs();
                    } else {
                        videoThumbs = null;
                    }
                    sb.append(videoThumbs);
                    observableEmitter.onError(new Throwable(StringBuilderCache.release(sb)));
                }

                @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber, com.facebook.datasource.BaseDataSubscriber
                public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource2) {
                    CloseableImage closeableImage;
                    CloseableBitmap closeableBitmap;
                    if (dataSource2 != null && dataSource2.isFinished()) {
                        c1671470tUM2.c = dataSource2.getResult();
                        CloseableReference<CloseableImage> closeableReference = c1671470tUM2.c;
                        Bitmap underlyingBitmap = null;
                        if (closeableReference != null) {
                            closeableImage = closeableReference.get();
                        } else {
                            closeableImage = null;
                        }
                        if ((closeableImage instanceof CloseableBitmap) && (closeableBitmap = (CloseableBitmap) closeableImage) != null) {
                            underlyingBitmap = closeableBitmap.getUnderlyingBitmap();
                        }
                        onNewResultImpl(underlyingBitmap);
                    }
                }
            }, CallerThreadExecutor.getInstance());
        }
    }

    public static final void subscribe$1(AOSubscribeS28S0301000_33 aOSubscribeS28S0301000_33, final ObservableEmitter emitter) {
        Activity activityP;
        FragmentActivity fragmentActivity;
        FeedParam feedParamP;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C1671500tUP c1671500tUP = (C1671500tUP) aOSubscribeS28S0301000_33.l0;
        SeekBarThumbPreviewPresenter seekBarThumbPreviewPresenter = (SeekBarThumbPreviewPresenter) aOSubscribeS28S0301000_33.l1;
        float f = ((aOSubscribeS28S0301000_33.i3 - 1) * 100.0f) / seekBarThumbPreviewPresenter.LJJ;
        C20081113aw c20081113aw = (C20081113aw) aOSubscribeS28S0301000_33.l2;
        InterfaceC1659530tB6 interfaceC1659530tB6 = seekBarThumbPreviewPresenter.LJFF;
        String eventType = null;
        if (interfaceC1659530tB6 != null) {
            activityP = interfaceC1659530tB6.getActivityP();
        } else {
            activityP = null;
        }
        if (activityP instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activityP;
        } else {
            fragmentActivity = null;
        }
        InterfaceC1659530tB6 interfaceC1659530tB62 = ((SeekBarThumbPreviewPresenter) aOSubscribeS28S0301000_33.l1).LJFF;
        if (interfaceC1659530tB62 != null && (feedParamP = interfaceC1659530tB62.getFeedParamP()) != null) {
            eventType = feedParamP.getEventType();
        }
        c1671500tUP.d = C20207513vK.LIZ(f, c20081113aw, fragmentActivity, eventType, ((SeekBarThumbPreviewPresenter) aOSubscribeS28S0301000_33.l1).LJIIJJI);
        final C1671500tUP c1671500tUP2 = (C1671500tUP) aOSubscribeS28S0301000_33.l0;
        DataSource<CloseableReference<CloseableImage>> dataSource = c1671500tUP2.d;
        if (dataSource != null) {
            final SeekBarThumbPreviewPresenter seekBarThumbPreviewPresenter2 = (SeekBarThumbPreviewPresenter) aOSubscribeS28S0301000_33.l1;
            dataSource.subscribe(new BaseBitmapDataSubscriber() { // from class: X.0tZ9
                @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                public final void onNewResultImpl(Bitmap bitmap) {
                    if (bitmap != null) {
                        emitter.onNext(bitmap);
                    } else {
                        emitter.onComplete();
                    }
                }

                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource2) {
                    List<JsonElement> videoThumbs;
                    Video video;
                    ObservableEmitter<Bitmap> observableEmitter = emitter;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("failure: ");
                    Aweme aweme = seekBarThumbPreviewPresenter2.LJIIJJI;
                    if (aweme != null && (video = aweme.getVideo()) != null) {
                        videoThumbs = video.getVideoThumbs();
                    } else {
                        videoThumbs = null;
                    }
                    sb.append(videoThumbs);
                    observableEmitter.onError(new Throwable(StringBuilderCache.release(sb)));
                }

                @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber, com.facebook.datasource.BaseDataSubscriber
                public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource2) {
                    CloseableImage closeableImage;
                    CloseableBitmap closeableBitmap;
                    if (dataSource2 != null && dataSource2.isFinished()) {
                        c1671500tUP2.e = dataSource2.getResult();
                        CloseableReference<CloseableImage> closeableReference = c1671500tUP2.e;
                        Bitmap underlyingBitmap = null;
                        if (closeableReference != null) {
                            closeableImage = closeableReference.get();
                        } else {
                            closeableImage = null;
                        }
                        if ((closeableImage instanceof CloseableBitmap) && (closeableBitmap = (CloseableBitmap) closeableImage) != null) {
                            underlyingBitmap = closeableBitmap.getUnderlyingBitmap();
                        }
                        onNewResultImpl(underlyingBitmap);
                    }
                }
            }, CallerThreadExecutor.getInstance());
        }
    }

    public AOSubscribeS28S0301000_33(Object obj, int i, Object obj2, Object obj3, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i3 = i;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
