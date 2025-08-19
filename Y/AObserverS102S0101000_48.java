package Y;

import X.C1075890dzk;
import X.C1076240e0J;
import X.C1690690tzM;
import X.C21629519e6;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuideObserver;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenter;
import com.ss.android.ugc.aweme.im.feedguide.mob.MobTriggerMode;
import com.ss.android.ugc.aweme.im.feedguide.util.PlayEvent;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class AObserverS102S0101000_48 implements Observer {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
        }
    }

    public AObserverS102S0101000_48(FeedImShareGuideObserver feedImShareGuideObserver, int i) {
        this.$t = i;
        this.l0 = feedImShareGuideObserver;
        this.i1 = 16;
    }

    public static final void onChanged$0(AObserverS102S0101000_48 aObserverS102S0101000_48, Object obj) {
        Video video;
        String aid;
        Music music;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = ((FeedImShareGuidePresenter) aObserverS102S0101000_48.l0).videoItemParams.getAweme();
        int duration = 0;
        if (C21629519e6.LJJJJI(aweme)) {
            if (aweme != null && (music = aweme.getMusic()) != null) {
                duration = music.getDuration();
            }
            duration *= 1000;
        } else if (aweme != null && (video = aweme.getVideo()) != null) {
            duration = video.getDuration();
        }
        Object second = it.getSecond();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(second, aid) && duration > aObserverS102S0101000_48.i1 && (((Number) it.getFirst()).floatValue() / 100.0f) * duration > aObserverS102S0101000_48.i1) {
            FeedImShareGuidePresenter feedImShareGuidePresenter = (FeedImShareGuidePresenter) aObserverS102S0101000_48.l0;
            VideoItemParams videoItemParams = feedImShareGuidePresenter.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s882574825(...)");
            MobTriggerMode mobTriggerMode = MobTriggerMode.PLAYXS;
            if (feedImShareGuidePresenter.shouldShow(videoItemParams, mobTriggerMode.getValue())) {
                ((FeedImShareGuidePresenter) aObserverS102S0101000_48.l0).prepareShow("playXSecond", mobTriggerMode);
            }
        }
    }

    public static final void onChanged$1(AObserverS102S0101000_48 aObserverS102S0101000_48, Object obj) {
        C1076240e0J c1076240e0J;
        C1075890dzk it = (C1075890dzk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.LIZ, "on_progress_update")) {
            Aweme aweme = ((FeedImShareGuidePresenter) aObserverS102S0101000_48.l0).videoItemParams.getAweme();
            Object obj2 = it.LIZIZ;
            String aid = null;
            if ((obj2 instanceof C1076240e0J) && (c1076240e0J = (C1076240e0J) obj2) != null) {
                FeedImShareGuidePresenter feedImShareGuidePresenter = (FeedImShareGuidePresenter) aObserverS102S0101000_48.l0;
                int i = aObserverS102S0101000_48.i1;
                String str = c1076240e0J.LIZJ;
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                if (Intrinsics.areEqual(str, aid)) {
                    VideoItemParams videoItemParams = feedImShareGuidePresenter.videoItemParams;
                    Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s882574825(...)");
                    MobTriggerMode mobTriggerMode = MobTriggerMode.PLAYXS;
                    if (feedImShareGuidePresenter.shouldShow(videoItemParams, mobTriggerMode.getValue()) && c1076240e0J.LIZIZ != 100.0f) {
                        if (TimeUnit.MILLISECONDS.toSeconds(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition()) > i) {
                            feedImShareGuidePresenter.prepareShow("playXSecond-story", mobTriggerMode);
                        }
                    }
                }
            }
        }
    }

    public static final void onChanged$2(AObserverS102S0101000_48 aObserverS102S0101000_48, Object obj) {
        Video video;
        Music music;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((FeedImShareGuideObserver) aObserverS102S0101000_48.l0).LIZ(PlayEvent.PLAYXS)) {
            Aweme aweme = ((FeedImShareGuideObserver) aObserverS102S0101000_48.l0).LIZIZ.getAweme();
            int duration = 0;
            if (C21629519e6.LJJJJI(aweme)) {
                if (aweme != null && (music = aweme.getMusic()) != null) {
                    duration = music.getDuration();
                }
                duration *= 1000;
            } else if (aweme != null && (video = aweme.getVideo()) != null) {
                duration = video.getDuration();
            }
            if (Intrinsics.areEqual(it.getSecond(), aweme.getAid()) && duration > aObserverS102S0101000_48.i1 && (((Number) it.getFirst()).floatValue() / 100.0f) * duration > aObserverS102S0101000_48.i1) {
                ((FeedImShareGuideObserver) aObserverS102S0101000_48.l0).LIZJ.invoke("playXSecond", MobTriggerMode.PLAYXS);
            }
        }
    }

    public static final void onChanged$3(AObserverS102S0101000_48 aObserverS102S0101000_48, Object obj) {
        C1076240e0J c1076240e0J;
        C1075890dzk it = (C1075890dzk) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((FeedImShareGuideObserver) aObserverS102S0101000_48.l0).LIZ(PlayEvent.PLAYXS) && Intrinsics.areEqual(it.LIZ, "on_progress_update")) {
            Aweme aweme = ((FeedImShareGuideObserver) aObserverS102S0101000_48.l0).LIZIZ.getAweme();
            Object obj2 = it.LIZIZ;
            if ((obj2 instanceof C1076240e0J) && (c1076240e0J = (C1076240e0J) obj2) != null) {
                int i = aObserverS102S0101000_48.i1;
                FeedImShareGuideObserver feedImShareGuideObserver = (FeedImShareGuideObserver) aObserverS102S0101000_48.l0;
                if (Intrinsics.areEqual(c1076240e0J.LIZJ, aweme.getAid()) && c1076240e0J.LIZIZ != 100.0f) {
                    if (TimeUnit.MILLISECONDS.toSeconds(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition()) > i) {
                        feedImShareGuideObserver.LIZJ.invoke("playXSecond-story", MobTriggerMode.PLAYXS);
                    }
                }
            }
        }
    }

    public AObserverS102S0101000_48(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
