package X;

import Y.AObjectS64S0200000_2;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.activity.result.ActivityResultCaller;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget;
import com.ss.android.ugc.aweme.feedliveshare.api.model.ScreenChangedEvent;
import com.ss.android.ugc.aweme.feedliveshare.player.FeedShareVideoPlayerManager$getLiveAudioProcessor$1;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.hostbusiness.SmoothEnterCache;
import com.ss.android.ugc.aweme.live.utils.LiveScreenUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.reflect.InvocationTargetException;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* renamed from: X.0ZUS, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZUS extends LivePlayerWidget {
    public ImageView v2;
    public Bitmap x2;
    public C0ZYR y2;

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget, com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final boolean nj() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget, com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final boolean oj() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget, com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget, com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget, com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        ILivePlayerClient iLivePlayerClient;
        super.Zh();
        C0ZYR c0zyr = this.y2;
        if (c0zyr != null && (iLivePlayerClient = this.u) != null) {
            iLivePlayerClient.unbindAudioProcessor(c0zyr, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget, com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        super.gi();
        ui("onViewHolderSelect");
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget, com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final void hj() {
        ILivePlayerClient iLivePlayerClient;
        ActivityResultCaller activityResultCaller = Eh().z;
        if (activityResultCaller instanceof InterfaceC202564147r) {
            FeedShareVideoPlayerManager$getLiveAudioProcessor$1 feedShareVideoPlayerManager$getLiveAudioProcessor$1Hb = ((InterfaceC202564147r) activityResultCaller).hb();
            this.y2 = feedShareVideoPlayerManager$getLiveAudioProcessor$1Hb;
            if (feedShareVideoPlayerManager$getLiveAudioProcessor$1Hb != null && (iLivePlayerClient = this.u) != null) {
                iLivePlayerClient.setAudioProcessor(feedShareVideoPlayerManager$getLiveAudioProcessor$1Hb, true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget
    public final int Rj() {
        C928110a9O c928110a9OLLLLII;
        Context context = this.context;
        if (context instanceof Activity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            int rotation = ((Activity) context).getWindowManager().getDefaultDisplay().getRotation();
            if (C0ZUU.LIZ() || ((c928110a9OLLLLII = LiveOuterService.LLLLLLIL().LLLLII()) != null && c928110a9OLLLLII.LIZIZ())) {
                return super.Rj();
            }
            if (rotation != 1 && rotation != 3) {
                return super.Rj();
            }
            Lazy lazy = LiveScreenUtils.LIZ;
            return LiveScreenUtils.LIZLLL(this.context);
        }
        return super.Rj();
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget
    public final int Sj() {
        C928110a9O c928110a9OLLLLII;
        Context context = this.context;
        if (context instanceof Activity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            int rotation = ((Activity) context).getWindowManager().getDefaultDisplay().getRotation();
            if (C0ZUU.LIZ() || ((c928110a9OLLLLII = LiveOuterService.LLLLLLIL().LLLLII()) != null && c928110a9OLLLLII.LIZIZ())) {
                return super.Sj();
            }
            if (rotation != 1 && rotation != 3) {
                return super.Sj();
            }
            Lazy lazy = LiveScreenUtils.LIZ;
            return LiveScreenUtils.LIZIZ(this.context);
        }
        return super.Sj();
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final void xj() {
        C903530ZPw c903530ZPwContext;
        ILivePlayerClient iLivePlayerClient;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        IRoomEventHub eventHub2;
        MutableLiveData<Boolean> surfaceReadyFirstFrameRender;
        LivePlayerView livePlayerView;
        Bitmap preSceneRenderBitmap;
        IRenderView renderView;
        super.xj();
        ILivePlayerClient iLivePlayerClient2 = this.u;
        if (iLivePlayerClient2 != null && (c903530ZPwContext = iLivePlayerClient2.context()) != null && c903530ZPwContext.LIZ() && (iLivePlayerClient = this.u) != null && (eventHub = iLivePlayerClient.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null && Intrinsics.areEqual(firstFrame.getValue(), Boolean.TRUE)) {
            ui("onStream");
            LivePlayerView livePlayerView2 = this.f7909t;
            View selfView = null;
            if (livePlayerView2 != null && (renderView = livePlayerView2.getRenderView()) != null) {
                selfView = renderView.getSelfView();
            }
            if ((!(selfView instanceof C0ZR7)) && (livePlayerView = this.f7909t) != null && (preSceneRenderBitmap = livePlayerView.getPreSceneRenderBitmap()) != null) {
                this.x2 = preSceneRenderBitmap;
                this.v2 = new ImageView(this.context);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 48;
                ImageView imageView = this.v2;
                if (imageView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                }
                ImageView imageView2 = this.v2;
                if (imageView2 != null) {
                    imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                }
                ImageView imageView3 = this.v2;
                if (imageView3 != null) {
                    imageView3.setImageBitmap(this.x2);
                }
                LivePlayerView livePlayerView3 = this.f7909t;
                if (livePlayerView3 != null) {
                    livePlayerView3.addView(this.v2);
                }
            }
            ILivePlayerClient iLivePlayerClient3 = this.u;
            if (iLivePlayerClient3 != null) {
                iLivePlayerClient3.disableShare();
            }
            ILivePlayerClient iLivePlayerClient4 = this.u;
            if (iLivePlayerClient4 != null && (eventHub2 = iLivePlayerClient4.getEventHub()) != null && (surfaceReadyFirstFrameRender = eventHub2.getSurfaceReadyFirstFrameRender()) != null) {
                surfaceReadyFirstFrameRender.observe(iLivePlayerClient4.getLifecycleOwner(), new AObjectS64S0200000_2(this, iLivePlayerClient4, 3));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget, com.bytedance.livesdk.preview.widgets.AbsPlayerWidget, com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) throws IllegalAccessException, JSONException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.Qh(room);
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onScreenSizeChanged(ScreenChangedEvent screenChangedEvent) {
        ui("feed_share_switch_screen_orientation");
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget, com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final void ui(String source) throws JSONException {
        InterfaceC1616790s4A<C0ZO6> interfaceC1616790s4ABl1;
        Intrinsics.checkNotNullParameter(source, "source");
        super.ui(source);
        C0ZVG c0zvg = this.M;
        if (c0zvg != null && (interfaceC1616790s4ABl1 = c0zvg.bl1()) != null) {
            interfaceC1616790s4ABl1.LIZ(new C0ZO6() { // from class: X.0ZO7
            });
        }
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final void Ai(LiveRequest.Builder request) {
        Intrinsics.checkNotNullParameter(request, "request");
        ActivityResultCaller activityResultCaller = Eh().z;
        if ((activityResultCaller instanceof InterfaceC202564147r) && !((InterfaceC202564147r) activityResultCaller).Id()) {
            request.LJIIL = true;
            request.LJIILIIL = ((C148R) activityResultCaller).db(VideoViewLocation.aweme, false);
        }
    }

    @Override // com.bytedance.livesdk.preview.widgets.AbsPlayerWidget
    public final C903750ZQs Vi(Room room) throws NoSuchMethodException, SecurityException {
        C903750ZQs c903750ZQsVi = super.Vi(room);
        LivePlayerScene.LIZ.getClass();
        C0ZP5 c0zp5 = LivePlayerScene.LJIJI;
        Intrinsics.checkNotNullParameter(c0zp5, "<set-?>");
        c903750ZQsVi.LIZ = c0zp5;
        c903750ZQsVi.LIZLLL = false;
        SmoothEnterCache.LIZ.getClass();
        c903750ZQsVi.LJFF = SmoothEnterCache.LIZ();
        c903750ZQsVi.LJI = SmoothEnterCache.LIZ();
        return c903750ZQsVi;
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.LivePlayerWidget
    public final boolean Tj(float f, int i, int i2) {
        Context context = this.context;
        if (context instanceof Activity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            int rotation = ((Activity) context).getWindowManager().getDefaultDisplay().getRotation();
            float f2 = i / i2;
            if (rotation != 1 && rotation != 3) {
                if (i <= i2) {
                    return false;
                }
            } else if (f2 <= f) {
                return false;
            }
        } else if (i <= i2) {
            return false;
        }
        return true;
    }
}
