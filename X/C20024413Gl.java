package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ad.AdExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livehostapi.business.depend.rerank.ILiveReRankCommonDelegate;
import com.bytedance.android.livehostapi.business.depend.rerank.IReRankWebcastRoomFragmentPanel;
import com.bytedance.android.livehostapi.business.depend.rerank.IWebcastReRankDelegate;
import com.bytedance.android.livehostapi.business.depend.rerank.WebcastReRankRoomConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.feed.AdReRankFeedMode;
import com.ss.android.ugc.aweme.commercialize.feed.IAdGapInfoLogService;
import com.ss.android.ugc.aweme.commercialize.util.AdGapInfoLogUtils;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.ClientAdsStrategy;
import com.ss.android.ugc.aweme.feed.model.StrategyType;
import com.ss.android.ugc.aweme.rank.api.ab.LiveWebcastFeedReRankAb;
import com.ss.android.ugc.aweme.rank.api.service.IUniversalFeedRankService;
import com.ss.android.ugc.aweme.rank.impl.service.UniversalFeedRankService;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13Gl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20024413Gl implements IWebcastReRankDelegate {
    public static final C20024413Gl LIZ = new C20024413Gl();
    public static WeakReference<IReRankWebcastRoomFragmentPanel> LIZIZ;
    public static final TransmitHandler LIZJ;
    public static final IUniversalFeedRankService LIZLLL;
    public static final C0LNU LJ;
    public static final IAdGapInfoLogService LJFF;
    public static int LJI;
    public static WebcastReRankRoomConfig LJII;
    public static final C20023913Gg LJIIIIZZ;

    @Override // com.bytedance.android.livehostapi.business.depend.rerank.IWebcastReRankDelegate
    public final void onResume() {
    }

    @Override // com.bytedance.android.livehostapi.business.depend.rerank.IWebcastReRankDelegate
    public final void onPause() {
        LIZ();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.rerank.IWebcastReRankDelegate
    public final double[] getVisibleStatus() {
        return LJ.LIZ;
    }

    public static void LIZ() {
        QmiHandler.removeCallbacksAndMessages2(LIZJ, null);
        LIZLLL.LIZLLL("webcast_inner_feed");
    }

    @Override // com.bytedance.android.livehostapi.business.depend.rerank.IWebcastReRankDelegate
    public final ILiveReRankCommonDelegate getLiveReRankCommonDelegate() {
        WebcastReRankRoomConfig webcastReRankRoomConfig = LJII;
        if (webcastReRankRoomConfig != null) {
            return webcastReRankRoomConfig.LIZIZ;
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.rerank.IWebcastReRankDelegate
    public final IReRankWebcastRoomFragmentPanel getPanelRef() {
        WeakReference<IReRankWebcastRoomFragmentPanel> weakReference = LIZIZ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.rerank.IWebcastReRankDelegate
    public final void onLoadMore() {
        LIZ();
        LIZIZ(3, null);
        LIZJ();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.rerank.IWebcastReRankDelegate
    public final void onPullToRefresh() {
        LJ.LIZ = new double[16];
        LJFF.h0(LJI);
    }

    public static void LIZJ() {
        TransmitHandler transmitHandler = LIZJ;
        QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        transmitHandler.postDelayed(new Runnable() { // from class: X.13Gn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C20024413Gl c20024413Gl = C20024413Gl.LIZ;
                C20024413Gl.LIZIZ(2, null);
                C20024413Gl.LIZJ();
            }
        }, LiveWebcastFeedReRankAb.LIZ().LJFF() * 1000);
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WebcastReRankDelegate_<clinit>_uiHandler");
        LIZJ = transmitHandler;
        LIZLLL = UniversalFeedRankService.LJI();
        LJ = new C0LNU();
        LJFF = AdGapInfoLogUtils.LIZJ();
        LJI = -1;
        LJIIIIZZ = new C20023913Gg();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.rerank.IWebcastReRankDelegate
    public final void onDestroy() {
        LIZ();
        LJ.LIZ = new double[16];
        LJFF.h0(LJI);
        LJI = -1;
        WebcastReRankRoomConfig webcastReRankRoomConfig = LJII;
        if (webcastReRankRoomConfig != null && webcastReRankRoomConfig.LIZ) {
            LIZLLL.LIZIZ(LJIIIIZZ);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.rerank.IWebcastReRankDelegate
    public final void onShouldLogAdGapInfo() {
        int curIndex;
        IReRankWebcastRoomFragmentPanel iReRankWebcastRoomFragmentPanel;
        List<FeedItem> listB2;
        FeedItem feedItem;
        AdExtra adExtra;
        String str;
        int i;
        Integer originalItemGap;
        IReRankWebcastRoomFragmentPanel iReRankWebcastRoomFragmentPanel2;
        WeakReference<IReRankWebcastRoomFragmentPanel> weakReference = LIZIZ;
        int iIntValue = 0;
        if (weakReference != null && (iReRankWebcastRoomFragmentPanel2 = weakReference.get()) != null) {
            curIndex = iReRankWebcastRoomFragmentPanel2.getCurIndex();
        } else {
            curIndex = 0;
        }
        WeakReference<IReRankWebcastRoomFragmentPanel> weakReference2 = LIZIZ;
        if (weakReference2 != null && (iReRankWebcastRoomFragmentPanel = weakReference2.get()) != null && (listB2 = iReRankWebcastRoomFragmentPanel.B2()) != null && (feedItem = listB2.get(curIndex)) != null && (adExtra = feedItem.adExtra) != null && (str = adExtra.rawData) != null) {
            try {
                AwemeRawAd awemeRawAd = (AwemeRawAd) GsonProvider.CC.get().getGson().fromJson(str, AwemeRawAd.class);
                LJI = awemeRawAd.getRit();
                IAdGapInfoLogService iAdGapInfoLogService = LJFF;
                String idStr = feedItem.getRoom().getIdStr();
                String strValueOf = String.valueOf(awemeRawAd.getAdId());
                String creativeIdStr = awemeRawAd.getCreativeIdStr();
                String logExtra = awemeRawAd.getLogExtra();
                if (awemeRawAd.isHardAd()) {
                    i = 1;
                } else {
                    i = 0;
                }
                ClientAdsStrategy clientAdsStrategy = awemeRawAd.clientAdsStrategy;
                if (clientAdsStrategy != null && (originalItemGap = clientAdsStrategy.getOriginalItemGap()) != null) {
                    iIntValue = originalItemGap.intValue();
                }
                iAdGapInfoLogService.LIZIZ(new C13HE(idStr, strValueOf, creativeIdStr, logExtra, i, 101, iIntValue, feedItem.pullType, feedItem.requestId(), StrategyType.NORMAL.getType(), curIndex, System.currentTimeMillis(), ""), LJI, Integer.valueOf(AdReRankFeedMode.WEBCAST_FEED.getMode()));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ra.im.web30.web47", "osholadgapi", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.rerank.IWebcastReRankDelegate
    public final void onRecordAttachedViewHolder(int i) {
        LJ.LIZ(i);
    }

    @Override // com.bytedance.android.livehostapi.business.depend.rerank.IWebcastReRankDelegate
    public final void onLiveHolderUnSelected(int i) {
        C0LNU c0lnu = LJ;
        c0lnu.getClass();
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) || i < 0) {
            return;
        }
        while (true) {
            double[] dArr = c0lnu.LIZ;
            if (i >= dArr.length) {
                double[] dArr2 = new double[dArr.length * 2];
                System.arraycopy(dArr, 0, dArr2, 0, dArr.length);
                c0lnu.LIZ = dArr2;
            } else {
                double[] dArr3 = c0lnu.LIZ;
                dArr3[i] = Math.abs(dArr3[i]) * (-1);
                return;
            }
        }
    }

    public static void LIZIZ(int i, JSONObject jSONObject) {
        LIZLLL.LJFF(i, LIZIZ, LJ, jSONObject);
    }

    @Override // com.bytedance.android.livehostapi.business.depend.rerank.IWebcastReRankDelegate
    public final void initPanel(IReRankWebcastRoomFragmentPanel panel, WebcastReRankRoomConfig webcastReRankRoomConfig) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        LIZIZ = new WeakReference<>(panel);
        LJII = webcastReRankRoomConfig;
        if (webcastReRankRoomConfig != null && webcastReRankRoomConfig.LIZ) {
            LIZLLL.LIZ(LJIIIIZZ);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.rerank.IWebcastReRankDelegate
    public final void onLiveHolderSelected(int i, boolean z) {
        if (!z) {
            LJ.LIZ(i);
        }
        LIZ();
        LIZIZ(0, null);
        LIZJ();
    }
}
