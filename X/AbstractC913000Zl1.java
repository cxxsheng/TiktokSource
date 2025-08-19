package X;

import Y.AObjectS313S0100000_22;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.abtest.LiveClientABKeys;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.utils.ViewOutlineProviderUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_ADAPTIVE_GRADING_CONFIG;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.android.livesdk.performance.AddAdaptiveGradingParamKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler;
import com.bytedance.android.livesdkapi.resolution.IResolutionService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.TextureRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zl1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC913000Zl1 extends AbstractC286140B3h implements C1EO8, FloatFeedViewHandler.IFloatFeedContext {
    public final TextureRenderView F;
    public final FrameLayout G;
    public ILivePlayerClient H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public long f2683J;
    public FloatFeedViewHandler K;
    public final C913010Zl2 L;

    @Override // com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler.IFloatFeedContext
    public final MessageHub getMessageHub() {
        return null;
    }

    public boolean v2() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler.IFloatFeedContext
    public final ViewGroup getContainer() {
        return this.G;
    }

    @Override // com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler.IFloatFeedContext
    public final IRenderView getRenderView() {
        return this.F;
    }

    @Override // com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler.IFloatFeedContext
    public final Room getRoom() {
        return this.p;
    }

    @Override // X.C0BF6
    public final void onViewDetachedFromWindow() {
        this.a = false;
        reset();
    }

    @Override // X.C1EO8
    public final boolean fg() {
        return !C04SE.LIZ().isEmpty();
    }

    @Override // com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler.IFloatFeedContext
    public final long getShowDelay() {
        C913010Zl2 c913010Zl2 = this.L;
        if (c913010Zl2 != null) {
            return c913010Zl2.LIZ();
        }
        return 2000L;
    }

    @Override // com.bytedance.android.livesdkapi.feed.FloatFeedViewHandler.IFloatFeedContext
    public final boolean isFeedEnable() {
        C913010Zl2 c913010Zl2 = this.L;
        if ((c913010Zl2 != null && c913010Zl2.LIZIZ()) || ((Boolean) C0QEX.LIZ(LiveClientABKeys.LIVE_REV_LINK_FEED_MINI_ENABLE)).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // X.C1EO8
    public final void reset() {
        FloatFeedViewHandler floatFeedViewHandler;
        ILivePlayerClient iLivePlayerClient = this.H;
        if (iLivePlayerClient != null && this.F != null) {
            iLivePlayerClient.release();
            UIUtils.setViewVisibility(this.F, 8);
        }
        C913010Zl2 c913010Zl2 = this.L;
        if (c913010Zl2 != null && c913010Zl2.LIZLLL() && (floatFeedViewHandler = this.K) != null) {
            floatFeedViewHandler.hide();
            this.K.setFeedContext(null);
            this.K = null;
        }
        this.I = false;
    }

    @Override // X.C1EO8
    public final void play() {
        ILiveService liveService;
        ILivePlayerService iLivePlayerServiceLivePlayerService;
        Room room = this.p;
        if (room == null || this.I || this.F == null || room.getStreamType() == LiveMode.AUDIO || this.p.isPaidRoom() || (liveService = TTLiveService.getLiveService()) == null || (iLivePlayerServiceLivePlayerService = liveService.livePlayerService()) == null) {
            return;
        }
        LivePlayerScene.LIZ.getClass();
        C0ZP5 _scene = LivePlayerScene.LJFF;
        long roomId = this.p.getRoomId();
        Intrinsics.checkNotNullParameter(_scene, "_scene");
        ILivePlayerClient iLivePlayerClientCreateClient = iLivePlayerServiceLivePlayerService.createClient(C284040Axz.LIZ(_scene, String.valueOf(roomId)));
        this.H = iLivePlayerClientCreateClient;
        iLivePlayerClientCreateClient.bindRenderView(this.F);
        UIUtils.setViewVisibility(this.F, 0);
        try {
            String multiStreamDefaultQualitySdkKey = "";
            String str = GeckoXAdapter.INVALID_BUCKET_ID;
            if (ServiceManager.getService(IResolutionService.class) == null) {
                multiStreamDefaultQualitySdkKey = this.p.getMultiStreamDefaultQualitySdkKey();
                if (multiStreamDefaultQualitySdkKey == null) {
                    multiStreamDefaultQualitySdkKey = "origin";
                }
            } else {
                C0ZUV windowDefaultResolutionSdkKey = ((IResolutionService) ServiceManager.getService(IResolutionService.class)).getWindowDefaultResolutionSdkKey(this.p, "small_window_resolution");
                if (windowDefaultResolutionSdkKey != null) {
                    multiStreamDefaultQualitySdkKey = windowDefaultResolutionSdkKey.LIZ;
                    str = windowDefaultResolutionSdkKey.LIZIZ;
                }
            }
            HashMap<String, String> map = new HashMap<>();
            map.put("resolution_strategy", str);
            this.H.injectAppLoggerParams("live_player_play_start", map);
            LiveRequest.Builder builder = new LiveRequest.Builder();
            builder.streamData(this.p.getMultiStreamData());
            builder.LIZIZ(multiStreamDefaultQualitySdkKey);
            builder.LJI = true;
            builder.LIZJ(C0ZTC.LIZ(this.p.getStreamType()));
            builder.mute(true);
            AddAdaptiveGradingParamKt.addAdaptiveGradingParam(builder);
            builder.LJIJJ = LIVE_ADAPTIVE_GRADING_CONFIG.INSTANCE.getValue().LIZIZ();
            this.H.stream(builder.build(), new AObjectS313S0100000_22(this, 3));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.f.dra5.vie.dra55", "pl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.AbstractC286140B3h, X.C0B2H
    public void j2(FeedItem feedItem, Room room, int i) {
        super.j2(feedItem, room, i);
    }

    @Override // X.C0B2H
    public final boolean o2(FeedItem feedItem, boolean z, String str, Bundle bundle) {
        boolean zO2 = super.o2(feedItem, false, "small_picture", bundle);
        if (zO2) {
            reset();
            RxBus.LIZJ().LIZ(new C1EMA(0));
        }
        return zO2;
    }

    public AbstractC913000Zl1(View view, C0B2W c0b2w, InterfaceC2284511ENi interfaceC2284511ENi, FeedDataKey feedDataKey, InterfaceC2284741EOf interfaceC2284741EOf, InterfaceC275120Ajb interfaceC275120Ajb, PublishSubject publishSubject, PublishSubject publishSubject2, C0BEM c0bem) {
        super(view, c0b2w, interfaceC2284511ENi, feedDataKey, interfaceC2284741EOf, interfaceC275120Ajb, publishSubject, publishSubject2, c0bem);
        this.L = C913020Zl3.LIZ.getValue();
        this.k = true;
        TextureRenderView textureRenderView = (TextureRenderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0e__res_0x7f0aac39);
        this.F = textureRenderView;
        this.G = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i_q_res_0x7f0a3f9a);
        if (textureRenderView != null) {
            ViewOutlineProviderUtils.roundCorner(textureRenderView, C1621630sBy.LIZJ(2.0f));
        }
    }
}
