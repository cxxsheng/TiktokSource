package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.GoldenHouse;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert.OfflineModeFeedInsertManager;
import com.ss.android.ugc.aweme.feed.controller.refactor.base.MaxSizeAndSafeGetNullMap;
import com.ss.android.ugc.aweme.feed.controller.refactor.exp.PrePrepareComponentLeakAb;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet.SwitchNetTask;
import com.ss.android.ugc.aweme.player.PlayerHelper;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.simpreloader.VideoCoverPreloader;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12lK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19890712lK {
    public final C19891112lO LIZ;
    public final WeakReference<IBaseListFragmentPanel> LIZIZ;
    public final IBaseListFragmentPanel LIZJ;
    public final MaxSizeAndSafeGetNullMap LIZLLL;
    public final MaxSizeAndSafeGetNullMap LJ;
    public final MaxSizeAndSafeGetNullMap LJFF;
    public final MaxSizeAndSafeGetNullMap LJI;
    public final MaxSizeAndSafeGetNullMap LJII;
    public final MaxSizeAndSafeGetNullMap LJIIIIZZ;
    public final MaxSizeAndSafeGetNullMap LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public int LJIILLIIL;
    public long LJIIZILJ;
    public boolean LJIJ;
    public int LJIJI;
    public long LJIJJ;
    public long LJIJJLI;
    public long LJIL;
    public long LJJ;
    public AbstractC1630430sQA LJJI;

    public final IBaseListFragmentPanel LJ() {
        if (PrePrepareComponentLeakAb.LIZ()) {
            return this.LIZIZ.get();
        }
        return this.LIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!this.LIZLLL.containsKey(str)) {
            return this.LJIIJ;
        }
        return ((Boolean) this.LIZLLL.get(str)).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!this.LJFF.containsKey(str)) {
            return this.LJIIL;
        }
        return ((Boolean) this.LJFF.get(str)).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZLLL(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!this.LJ.containsKey(str)) {
            return this.LJIIJJI;
        }
        return ((Boolean) this.LJ.get(str)).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long LJFF(String str) {
        if (!TextUtils.isEmpty(str) && this.LJIIIZ.containsKey(str)) {
            return ((Long) this.LJIIIZ.get(str)).longValue();
        }
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long LJI(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        Long l = (Long) this.LJI.get(str);
        if (l == null) {
            return this.LJIILIIL;
        }
        return l.longValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        if (!this.LJII.containsKey(str)) {
            return this.LJIILJJIL;
        }
        return ((Long) this.LJII.get(str)).longValue();
    }

    public final void LJIIJJI(String str, boolean z) {
        this.LJIIJ = z;
        if (!TextUtils.isEmpty(str)) {
            this.LIZLLL.put(str, Boolean.valueOf(z));
        }
    }

    public final void LJIIL(String str, boolean z) {
        this.LJIIL = z;
        if (!TextUtils.isEmpty(str)) {
            this.LJFF.put(str, Boolean.valueOf(z));
        }
    }

    public final void LJIILIIL(String str, boolean z) {
        this.LJIIJJI = z;
        if (!TextUtils.isEmpty(str)) {
            this.LJ.put(str, Boolean.valueOf(z));
        }
    }

    public final void LJIILJJIL(long j, String str) {
        this.LJIILL = j;
        if (!TextUtils.isEmpty(str)) {
            this.LJIIIIZZ.put(str, Long.valueOf(j));
        }
    }

    public final void LJIILL(long j, String str) {
        this.LJIILIIL = j;
        if (!TextUtils.isEmpty(str)) {
            this.LJI.put(str, Long.valueOf(j));
        }
    }

    public C19890712lK(C19891112lO c19891112lO, IBaseListFragmentPanel iBaseListFragmentPanel) {
        Boolean bool = Boolean.FALSE;
        this.LIZLLL = new MaxSizeAndSafeGetNullMap(100, bool);
        this.LJ = new MaxSizeAndSafeGetNullMap(100, bool);
        this.LJFF = new MaxSizeAndSafeGetNullMap(100, bool);
        this.LJI = new MaxSizeAndSafeGetNullMap(100, -1L);
        this.LJII = new MaxSizeAndSafeGetNullMap(100, -1L);
        this.LJIIIIZZ = new MaxSizeAndSafeGetNullMap(100, -1L);
        this.LJIIIZ = new MaxSizeAndSafeGetNullMap(100, 0L);
        this.LJIILIIL = -1L;
        this.LJIILJJIL = -1L;
        this.LJIILL = 0L;
        this.LJIILLIIL = 0;
        this.LJIIZILJ = 0L;
        this.LJIJI = 0;
        this.LJIJJ = -1L;
        this.LJIJJLI = 0L;
        this.LJJ = 0L;
        this.LIZ = c19891112lO;
        if (PrePrepareComponentLeakAb.LIZ()) {
            this.LIZIZ = new WeakReference<>(iBaseListFragmentPanel);
        } else {
            this.LIZJ = iBaseListFragmentPanel;
        }
    }

    public final void LJIIIIZZ(boolean z, boolean z2) {
        IBaseListFragmentPanel iBaseListFragmentPanelLJ;
        String aid;
        if (!this.LJIIJJI || (iBaseListFragmentPanelLJ = LJ()) == null) {
            return;
        }
        IFeedViewHolder leafFeedViewHolder = iBaseListFragmentPanelLJ.getLeafFeedViewHolder();
        if (!C21621719cq.LJJIII(leafFeedViewHolder)) {
            return;
        }
        this.LJIJ = z;
        if (z) {
            this.LJIJI++;
            if (this.LJIJJ == -1) {
                this.LJIJJ = SystemClock.elapsedRealtime();
                return;
            }
            return;
        }
        if (this.LJIJJ == -1) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LJIJJ;
        this.LJIJJLI += jElapsedRealtime;
        this.LJIJJ = -1L;
        if (z2 || jElapsedRealtime < ABManager.getInstance().getIntValue(true, "video_buffering_threshold", 31744, 80)) {
            return;
        }
        Aweme originalAweme = leafFeedViewHolder.getOriginalAweme();
        if (originalAweme != null) {
            aid = originalAweme.getAid();
        } else {
            aid = "";
        }
        leafFeedViewHolder.getAweme();
        LJIIIZ(jElapsedRealtime, aid, false);
    }

    public final void LJIIIZ(long j, String str, boolean z) {
        LIZJ(str);
        LJIIJ(str, j, z);
    }

    public final void LJIIJ(String str, long j, boolean z) {
        if (TextUtils.equals(this.LIZ.LIZ, "homepage_hot")) {
            GoldenHouse.LIZ().LJJIIZ().LIZJ(j, str, z);
            Lazy<InterfaceC19892912lg> lazy = SwitchNetTask.c;
            C19873212iV.LIZ().LIZJ(j, str, z);
            OfflineModeFeedInsertManager.LIZIZ().LIZJ(j, str, z);
        }
        C19891112lO c19891112lO = this.LIZ;
        c19891112lO.LJIIIIZZ(c19891112lO.LJI);
        this.LIZ.LJIJ.getClass();
    }

    public final void LJII(String str, boolean z, boolean z2) {
        String str2;
        int intValue;
        HandlerC19924412ql handlerC19924412ql;
        Message messageObtainMessage;
        Activity activityP;
        Intent intent;
        IFeedViewHolder leafFeedViewHolder;
        Aweme aweme;
        if (TextUtils.equals(this.LIZ.LIZ, "homepage_hot")) {
            GoldenHouse.LIZ().LJJIIZ().LJII(str, z, z2);
            Lazy<InterfaceC19892912lg> lazy = SwitchNetTask.c;
            C19873212iV.LIZ().LJII(str, z, z2);
            OfflineModeFeedInsertManager.LIZIZ().LJII(str, z, z2);
        }
        if (str != null) {
            str2 = str;
        } else {
            str2 = "";
        }
        EventBusWrapper.post(new C1107030eny(str2, z, z2));
        if (z && LIZLLL(str)) {
            EventBusWrapper.post(new C1107050eo0(false));
        }
        if (z) {
            if (!LIZLLL(str)) {
                LJIIL(str, true);
            } else {
                LJIIL(str, false);
            }
        }
        if (!LIZLLL(str)) {
            return;
        }
        if (!z && LIZJ(str)) {
            PlayerHelper.LIZ.getClass();
            if (((Boolean) PlayerHelper.LJIILJJIL.getValue()).booleanValue()) {
                LJIILL(LIZ(str), str);
            }
        }
        final IBaseListFragmentPanel iBaseListFragmentPanelLJ = LJ();
        if (iBaseListFragmentPanelLJ == null) {
            return;
        }
        IFeedViewHolder leafFeedViewHolder2 = iBaseListFragmentPanelLJ.getLeafFeedViewHolder();
        if (!C21621719cq.LJJIII(leafFeedViewHolder2)) {
            return;
        }
        int intValue2 = ABManager.getInstance().getIntValue(true, "video_buffering_threshold", 31744, 80);
        PlayerHelper.LIZ.getClass();
        if (((Boolean) PlayerHelper.LJIILJJIL.getValue()).booleanValue()) {
            intValue = ABManager.getInstance().getIntValue(true, "video_buffering_show_threshold", 31744, 320);
        } else {
            intValue = 0;
        }
        if (z) {
            String label = this.LIZ.LIZ;
            Intrinsics.checkNotNullParameter(label, "label");
            String strLIZLLL = C19893212lj.LIZLLL(label);
            if (strLIZLLL != null) {
                C19893212lj.LJ = true;
                C19893212lj.LJFF = strLIZLLL;
                C1289380jY5.LJIIL("video_play", "loading");
            }
            LJIILJJIL(SystemClock.elapsedRealtime(), str);
            this.LJIILLIIL++;
            if (LJI(str) == -1) {
                LJIILL(SystemClock.elapsedRealtime(), str);
            }
            AbstractC1630430sQA abstractC1630430sQA = this.LJJI;
            if (abstractC1630430sQA != null) {
                abstractC1630430sQA.dispose();
                this.LJJI = null;
            }
            Observable<Long> observableObserveOn = Observable.timer(intValue, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread());
            AbstractC1630430sQA<Long> abstractC1630430sQA2 = new AbstractC1630430sQA<Long>() { // from class: X.12lL
                @Override // io.reactivex.Observer
                public final void onError(Throwable th) {
                }

                @Override // io.reactivex.Observer
                public final void onComplete() {
                    IBaseListFragmentPanel iBaseListFragmentPanel = iBaseListFragmentPanelLJ;
                    if (iBaseListFragmentPanel != null) {
                        iBaseListFragmentPanel.startLineProgressBarAnimation();
                    }
                }

                @Override // io.reactivex.Observer
                public final /* bridge */ /* synthetic */ void onNext(Object obj) {
                }
            };
            observableObserveOn.subscribeWith(abstractC1630430sQA2);
            this.LJJI = abstractC1630430sQA2;
            if (leafFeedViewHolder2.getFeedPlayerView().getInfoHudViewHolder() != null) {
                leafFeedViewHolder2.getFeedPlayerView().getInfoHudViewHolder().LIZ();
            }
        } else {
            if (LJI(str) != -1) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - LJI(str);
                this.LJIIZILJ += jElapsedRealtime;
                if (!z2 && jElapsedRealtime >= intValue2 && leafFeedViewHolder2 != null) {
                    leafFeedViewHolder2.getAweme();
                    LIZJ(str);
                    LJIIJ(str, jElapsedRealtime, true);
                    LJIILL(-1L, str);
                }
                if (leafFeedViewHolder2.getFeedPlayerView().getInfoHudViewHolder() != null) {
                    leafFeedViewHolder2.getFeedPlayerView().getInfoHudViewHolder().LIZIZ();
                }
            }
            if (!z2) {
                LJIILJJIL(0L, str);
                Intrinsics.checkNotNullParameter(this.LIZ.LIZ, "label");
                if (C19893212lj.LJ) {
                    C19893212lj.LJ = false;
                    String str3 = C19893212lj.LJFF;
                    if (str3 == null) {
                        str3 = "unknown";
                    }
                    C1289380jY5.LJI("video_play", "loading", C19893212lj.LIZIZ(str3));
                }
                LJIIJJI(str, false);
                LJIIL(str, false);
            }
            AbstractC1630430sQA abstractC1630430sQA3 = this.LJJI;
            if (abstractC1630430sQA3 != null) {
                abstractC1630430sQA3.dispose();
                this.LJJI = null;
            }
            iBaseListFragmentPanelLJ.stopLineProgressBarAnimation();
        }
        if (PlayerLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onBuffering() called with: start = [");
            sb.append(z);
            sb.append("]");
            PlayerLog.LIZ(StringBuilderCache.release(sb));
        }
        C871930Y2i c871930Y2i = new C871930Y2i(z);
        IBaseListFragmentPanel iBaseListFragmentPanelLJ2 = LJ();
        if (iBaseListFragmentPanelLJ2 != null) {
            iBaseListFragmentPanelLJ2.isDetail();
        }
        IBaseListFragmentPanel iBaseListFragmentPanelLJ3 = LJ();
        if (iBaseListFragmentPanelLJ3 != null && (leafFeedViewHolder = iBaseListFragmentPanelLJ3.getLeafFeedViewHolder()) != null && (aweme = leafFeedViewHolder.getAweme()) != null && TextUtils.isEmpty(c871930Y2i.LJFF)) {
            c871930Y2i.LJFF = aweme.getAid();
        }
        c871930Y2i.LJ = this.LIZ.LIZ;
        if (iBaseListFragmentPanelLJ2 != null && (activityP = iBaseListFragmentPanelLJ2.getFeedContext().getActivityP()) != null && (intent = activityP.getIntent()) != null) {
            c871930Y2i.LJII = intent.getExtras();
        }
        EventBusWrapper.post(c871930Y2i);
        VideoCoverPreloader videoCoverPreloaderLIZJ = VideoCoverPreloader.LIZJ();
        videoCoverPreloaderLIZJ.getClass();
        if (VideoCoverPreloader.LJIIIIZZ.LIZ() && str != null && str.length() != 0 && (handlerC19924412ql = videoCoverPreloaderLIZJ.LJFF) != null && (messageObtainMessage = handlerC19924412ql.obtainMessage(4, str)) != null) {
            messageObtainMessage.sendToTarget();
        }
    }
}
