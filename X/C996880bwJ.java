package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedLiveOptExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedSlowMethodExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LiveCoverPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* renamed from: X.0bwJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C996880bwJ extends DummyImageDisplayListener {
    public long LIZIZ;
    public long LIZJ;
    public final /* synthetic */ NearbyC2LiveCoverPresenter LIZLLL;

    public C996880bwJ(NearbyC2LiveCoverPresenter nearbyC2LiveCoverPresenter) {
        this.LIZLLL = nearbyC2LiveCoverPresenter;
    }

    @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onStart(Uri uri, View view) {
        super.onStart(uri, view);
        this.LIZIZ = System.currentTimeMillis();
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onFailed(Uri uri, View view, Throwable th) {
        String message;
        NearbyC2CardData nearbyC2CardData;
        Aweme aweme;
        Boolean boolValueOf;
        SmartImageView smartImageView;
        this.LIZJ = System.currentTimeMillis() - this.LIZIZ;
        DuxImageView duxImageView = this.LIZLLL.p;
        int positionInModule$default = 0;
        if (duxImageView != null) {
            duxImageView.setVisibility(0);
        }
        if (NearbyC2FeedLiveOptExp.LIZ() && (smartImageView = this.LIZLLL.o) != null) {
            smartImageView.setVisibility(8);
        }
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.LIZLLL.LJIJJ());
        if (nearbyC2FmpManagerLIZIZ != null) {
            NearbyC2CardData nearbyC2CardData2 = this.LIZLLL.f;
            if (nearbyC2CardData2 != null) {
                boolValueOf = Boolean.valueOf(nearbyC2CardData2.isCache());
            } else {
                boolValueOf = null;
            }
            nearbyC2FmpManagerLIZIZ.LJJII(null, C547560LSt.LIZLLL(boolValueOf, false), false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load cover fail: ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        CrashlyticsWrapper.log("NearbyC2ActivityLive", StringBuilderCache.release(sb));
        NearbyC2CardData nearbyC2CardData3 = this.LIZLLL.f;
        if (nearbyC2CardData3 != null && !nearbyC2CardData3.isNearbyDisplayReport() && (nearbyC2CardData = this.LIZLLL.f) != null && (aweme = nearbyC2CardData.getAweme()) != null) {
            NearbyC2LiveCoverPresenter nearbyC2LiveCoverPresenter = this.LIZLLL;
            this.LIZJ = System.currentTimeMillis() - this.LIZIZ;
            Map mapLJ = NearbyC2CardMobUtils.LJ(nearbyC2LiveCoverPresenter.f, nearbyC2LiveCoverPresenter.j, aweme, nearbyC2LiveCoverPresenter.LJIJJ());
            NearbyC2CardData nearbyC2CardData4 = nearbyC2LiveCoverPresenter.f;
            if (nearbyC2CardData4 != null) {
                positionInModule$default = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData4, null, 1, null);
            }
            mapLJ.put("show_order", String.valueOf(positionInModule$default + 1));
            mapLJ.put("enter_from", C979750bUg.LJIIJ(nearbyC2LiveCoverPresenter.LJIJJ()));
            mapLJ.put("life_fresh_action_type", "fresh_dual_outer");
            mapLJ.put("duration", String.valueOf(this.LIZJ));
            mapLJ.put("is_success", "0");
            C1002310c54.LIZJ("fresh_image_showtime", mapLJ);
        }
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
        Boolean boolValueOf;
        this.LIZJ = System.currentTimeMillis() - this.LIZIZ;
        DuxImageView duxImageView = this.LIZLLL.p;
        if (duxImageView != null) {
            duxImageView.setVisibility(8);
        }
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.LIZLLL.LJIJJ());
        if (nearbyC2FmpManagerLIZIZ != null) {
            NearbyC2CardData nearbyC2CardData = this.LIZLLL.f;
            if (nearbyC2CardData != null) {
                boolValueOf = Boolean.valueOf(nearbyC2CardData.isCache());
            } else {
                boolValueOf = null;
            }
            nearbyC2FmpManagerLIZIZ.LJJII(null, C547560LSt.LIZLLL(boolValueOf, false), false);
        }
        CrashlyticsWrapper.log("NearbyC2ActivityLive", "load cover success");
        NearbyC2CardData nearbyC2CardData2 = this.LIZLLL.f;
        if (nearbyC2CardData2 != null && !nearbyC2CardData2.isNearbyDisplayReport()) {
            final NearbyC2LiveCoverPresenter nearbyC2LiveCoverPresenter = this.LIZLLL;
            Runnable runnable = new Runnable() { // from class: X.0bwN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Aweme aweme;
                    int positionInModule$default;
                    NearbyC2CardData nearbyC2CardData3 = nearbyC2LiveCoverPresenter.f;
                    if (nearbyC2CardData3 != null && (aweme = nearbyC2CardData3.getAweme()) != null) {
                        NearbyC2LiveCoverPresenter nearbyC2LiveCoverPresenter2 = nearbyC2LiveCoverPresenter;
                        C996880bwJ c996880bwJ = this;
                        Map mapLJ = NearbyC2CardMobUtils.LJ(nearbyC2LiveCoverPresenter2.f, nearbyC2LiveCoverPresenter2.j, aweme, nearbyC2LiveCoverPresenter2.LJIJJ());
                        NearbyC2CardData nearbyC2CardData4 = nearbyC2LiveCoverPresenter2.f;
                        if (nearbyC2CardData4 != null) {
                            positionInModule$default = NearbyC2CardData.getPositionInModule$default(nearbyC2CardData4, null, 1, null);
                        } else {
                            positionInModule$default = 0;
                        }
                        mapLJ.put("show_order", String.valueOf(positionInModule$default + 1));
                        mapLJ.put("enter_from", C979750bUg.LJIIJ(nearbyC2LiveCoverPresenter2.LJIJJ()));
                        mapLJ.put("life_fresh_action_type", "fresh_dual_outer");
                        mapLJ.put("duration", String.valueOf(c996880bwJ.LIZJ));
                        mapLJ.put("is_success", ProfileManager.VERSION);
                        C1002310c54.LIZJ("fresh_image_showtime", mapLJ);
                    }
                }
            };
            if (NearbyC2FeedSlowMethodExp.LIZ()) {
                ThreadPoolHelper.getIOExecutor().execute(runnable);
            } else {
                runnable.run();
            }
            NearbyC2CardData nearbyC2CardData3 = this.LIZLLL.f;
            if (nearbyC2CardData3 != null) {
                nearbyC2CardData3.setNearbyDisplayReport(true);
            }
        }
    }
}
