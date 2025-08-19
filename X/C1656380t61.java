package X;

import Y.AObserverS238S0100000_4;
import android.text.TextUtils;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.service.VideoSpeedService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import kotlin.Triple;

/* renamed from: X.0t61, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1656380t61 extends AbstractC1656950t6w<InterfaceC861103Hy, InterfaceC1656340t5x> {
    public final IPlayerManager l;

    /* renamed from: m, reason: collision with root package name */
    public C2055107uc f3559m;

    @Override // X.AbstractC1656950t6w
    public final long Z() {
        return 81791L;
    }

    @Override // X.AbstractC1656950t6w, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.AbstractC1656950t6w, com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter
    public final Class<InterfaceC1656340t5x> W() {
        return InterfaceC1656340t5x.class;
    }

    @Override // X.AbstractC1656950t6w
    public final void d0() {
        super.d0();
        ((C1656390t62) ViewModelProviders.of(this.qContext.activity()).get(C1656390t62.class)).a.observe(this.qContext.activity(), new AObserverS238S0100000_4(this, 101));
    }

    public C1656380t61(Fragment fragment) {
        super(fragment);
        this.l = C1690670tzK.LJII();
    }

    public final void B0(float f) {
        ActivityResultCaller activityResultCaller;
        VideoItemParams videoItemParams = this.videoItemParams;
        if (videoItemParams != null) {
            activityResultCaller = videoItemParams.fragment;
        } else {
            activityResultCaller = null;
        }
        if (activityResultCaller instanceof InterfaceC202564147r) {
            ((InterfaceC202564147r) activityResultCaller).t8(Float.valueOf(f));
        } else {
            this.l.setSpeed(f);
        }
    }

    @Override // X.AbstractC1656950t6w, X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        if (videoItemParams != null && videoItemParams.getAweme() != null) {
            this.f3559m = new C2055107uc(videoItemParams.getEventType(), videoItemParams.getAweme());
        }
    }

    @Override // X.AbstractC1656950t6w
    public final void x0(VideoItemParams videoItemParams, FeedResumeParam feedResumeParam) {
        C0(videoItemParams, true);
    }

    @Override // X.AbstractC1656950t6w
    public final void i0(VideoItemParams videoItemParams, FeedPausePlayParam feedPausePlayParam) {
        C2055107uc c2055107uc = this.f3559m;
        if (c2055107uc != null) {
            c2055107uc.LIZ();
            c2055107uc.LIZLLL = -1L;
        }
    }

    @Override // X.AbstractC1656950t6w
    public final void w0(VideoItemParams videoItemParams, FeedResumePlayParam feedResumePlayParam) {
        if (videoItemParams.getAweme() != null) {
            C0(videoItemParams, true);
        }
        C2055107uc c2055107uc = this.f3559m;
        if (c2055107uc != null) {
            c2055107uc.LIZLLL = System.currentTimeMillis();
        }
    }

    public final boolean z0(VideoItemParams videoItemParams, Triple<String, String, Float> triple) {
        boolean z;
        String second;
        String eventType = videoItemParams.getEventType();
        C781220Udx c781220UdxLIZLLL = VideoSpeedService.LJIIL().LIZLLL();
        if (c781220UdxLIZLLL.LIZ == null && System.currentTimeMillis() - c781220UdxLIZLLL.LIZIZ < 2000) {
            z = true;
        } else {
            z = false;
        }
        if (triple != null) {
            second = triple.getSecond();
        } else {
            second = c781220UdxLIZLLL.LIZ;
        }
        if (eventType == null || !eventType.equals(second)) {
            return false;
        }
        if (!eventType.equals(c781220UdxLIZLLL.LIZ) && !z) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1656950t6w
    public final void u0(VideoItemParams videoItemParams, FeedFirstFrameParam feedFirstFrameParam) {
        String previousPage;
        String from;
        String tabName;
        float fFloatValue;
        super.u0(videoItemParams, feedFirstFrameParam);
        if (C21621719cq.LJJII(videoItemParams.LJIILJJIL())) {
            if (videoItemParams.getAweme() != null && videoItemParams.getAweme().getFromAweme() != null && (TextUtils.equals(videoItemParams.getEventType(), "homepage_hot") || TextUtils.equals(videoItemParams.getEventType(), "homepage_fresh") || TextUtils.equals(videoItemParams.getEventType(), "homepage_follow") || TextUtils.equals(videoItemParams.getEventType(), "homepage_familiar"))) {
                if (videoItemParams.LJJ() != null) {
                    previousPage = videoItemParams.LJJ().getPreviousPage();
                    from = videoItemParams.LJJ().getFrom();
                    tabName = videoItemParams.LJJ().getTabName();
                } else {
                    previousPage = "";
                    from = "";
                    tabName = "";
                }
                Triple<String, String, Float> value = ((C1656390t62) ViewModelProviders.of(this.qContext.activity()).get(C1656390t62.class)).a.getValue();
                if (value != null) {
                    fFloatValue = value.getThird().floatValue();
                } else {
                    fFloatValue = 1.0f;
                }
                if (VideoSpeedService.LJIIL().LJII(videoItemParams.getAweme())) {
                    B0(fFloatValue);
                } else {
                    B0(1.0f);
                }
                if (videoItemParams.LJJ() != null) {
                    VideoSpeedService.LJIIL().LIZIZ(this.qContext.activity(), videoItemParams.getAweme(), videoItemParams.getEventType(), previousPage, from, tabName, fFloatValue);
                }
                if (fFloatValue == 1.0f) {
                    ((C1656390t62) ViewModelProviders.of(this.qContext.activity()).get(C1656390t62.class)).a.postValue(null);
                }
            } else {
                C0(videoItemParams, false);
            }
        }
        C2055107uc c2055107uc = this.f3559m;
        if (c2055107uc != null) {
            c2055107uc.LIZLLL = System.currentTimeMillis();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0201  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void C0(com.ss.android.ugc.aweme.feed.model.VideoItemParams r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1656380t61.C0(com.ss.android.ugc.aweme.feed.model.VideoItemParams, boolean):void");
    }
}
