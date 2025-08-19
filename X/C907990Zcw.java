package X;

import Y.AConsumerS109S0100000_22;
import Y.AObserverS252S0100000_22;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.ILivePlayerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Pair;

/* renamed from: X.0Zcw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C907990Zcw implements ILivePlayerView, LifecycleOwner {
    public Context a;
    public LivePlayerView b;
    public ILivePlayerClient c;
    public String e;
    public String f;
    public String g;
    public String h;
    public LiveMode i;
    public ILivePlayerView.PlayerCallback k;
    public LifecycleRegistry l;
    public final CompositeDisposable d = new CompositeDisposable();
    public boolean j = false;

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public final void onBackground() {
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.l;
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public final boolean isMute() {
        ILivePlayerClient iLivePlayerClient = this.c;
        if (iLivePlayerClient == null) {
            return false;
        }
        return iLivePlayerClient.isMute();
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public final void onForeground() {
        ILivePlayerClient iLivePlayerClient = this.c;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.unmute("LegacyLivePlayerView.onForeground");
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public final void release() {
        this.d.clear();
        this.a = null;
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public final Pair<Integer, Integer> getViewSize() {
        ILivePlayerClient iLivePlayerClient = this.c;
        if (iLivePlayerClient != null) {
            return iLivePlayerClient.getVideoSize();
        }
        return new Pair<>(-1, -1);
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public final void detachParentView() {
        this.d.clear();
        LivePlayerView livePlayerView = this.b;
        if (livePlayerView != null) {
            livePlayerView.setVisibility(8);
            ViewGroup viewGroup = (ViewGroup) this.b.getParent();
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.b);
            }
        }
        if (this.l != null) {
            this.l.markState(Lifecycle.State.DESTROYED);
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public final boolean start() {
        if (this.c != null) {
            return true;
        }
        if (TextUtils.isEmpty(this.e) && TextUtils.isEmpty(this.g)) {
            return false;
        }
        this.c = this.b.getClient();
        try {
            LIZ();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.v.leg14", "st", "java/lang/Exception", ProfileManager.VERSION);
            if (this.k != null) {
                this.k.onError(e.toString());
            }
            return false;
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public final boolean tryResumePlay() {
        if (!TextUtils.isEmpty(this.e) || !TextUtils.isEmpty(this.g)) {
            try {
                LIZ();
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.v.leg14", "trres3pl", "java/lang/Exception", ProfileManager.VERSION);
                if (this.k != null) {
                    this.k.onError(e.toString());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }
        return false;
    }

    public final void LIZ() {
        LifecycleOwner lifecycleOwner = this.c.getLifecycleOwner();
        ILivePlayerClient iLivePlayerClient = this.c;
        if (iLivePlayerClient != null) {
            IRoomEventHub eventHub = iLivePlayerClient.getEventHub();
            eventHub.getFirstFrame().observe(lifecycleOwner, new AObserverS252S0100000_22(this, 27));
            eventHub.getPlaying().observe(lifecycleOwner, new AObserverS252S0100000_22(this, 28));
            eventHub.getSeiUpdate().observe(lifecycleOwner, new AObserverS252S0100000_22(this, 29));
            eventHub.getVideoSizeChanged().observe(lifecycleOwner, new AObserverS252S0100000_22(this, 30));
            eventHub.getPlayerMute().observe(lifecycleOwner, new AObserverS252S0100000_22(this, 31));
            eventHub.getPlayerMediaError().observe(lifecycleOwner, new AObserverS252S0100000_22(this, 32));
            eventHub.getPlayComplete().observe(lifecycleOwner, new AObserverS252S0100000_22(this, 33));
        }
        if (!TextUtils.isEmpty(this.e)) {
            LiveRequest.Builder builder = new LiveRequest.Builder();
            builder.streamData(this.e);
            builder.LIZIZ(this.f);
            builder.LIZJ(C0ZTC.LIZ(this.i));
            builder.LJIIIIZZ = true;
            builder.LJI = true;
            builder.mute(this.j);
            this.c.stream(builder.build(), null);
            return;
        }
        if (TextUtils.isEmpty(this.g)) {
            return;
        }
        LiveRequest.Builder builder2 = new LiveRequest.Builder();
        builder2.LIZJ(C0ZTC.LIZ(this.i));
        builder2.LJIIIIZZ = true;
        builder2.LJI = true;
        builder2.mute(this.j);
        LiveRequest liveRequestBuild = builder2.build();
        liveRequestBuild.LJIJJLI = this.g;
        liveRequestBuild.LJIL = this.h;
        this.c.stream(liveRequestBuild, null);
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public final void setPlayerCallback(ILivePlayerView.PlayerCallback playerCallback) {
        this.k = playerCallback;
    }

    public C907990Zcw(Context context) {
        this.a = context;
    }

    public void onEvent(LiveEvent liveEvent) {
        ILivePlayerView.PlayerCallback playerCallback;
        if (liveEvent.getAction() == 7 && (playerCallback = this.k) != null) {
            playerCallback.onRoomFinish();
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public final void setMute(boolean z) {
        ILivePlayerClient iLivePlayerClient = this.c;
        if (iLivePlayerClient != null) {
            this.j = z;
            if (z) {
                iLivePlayerClient.mute("LegacyLivePlayerView.setMute");
            } else {
                iLivePlayerClient.unmute("LegacyLivePlayerView.setMute");
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public final void stop(boolean z) {
        ILivePlayerClient iLivePlayerClient = this.c;
        if (iLivePlayerClient != null) {
            if (z) {
                iLivePlayerClient.stopAndRelease(this.a);
            } else {
                iLivePlayerClient.stop(this.a);
            }
            this.c = null;
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public final void attachParentView(ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        LivePlayerScene.LIZ.getClass();
        C0ZP5 c0zp5 = LivePlayerScene.LJIIIIZZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(0L);
        sb.append("");
        LivePlayerView livePlayerView = new LivePlayerView(context, C284040Axz.LIZIZ(c0zp5, StringBuilderCache.release(sb), true, true));
        this.b = livePlayerView;
        if (livePlayerView.getLayoutParams() == null || this.b.getLayoutParams().width != -1 || this.b.getLayoutParams().height != -1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, new ViewGroup.LayoutParams(-1, -1));
        }
        this.b.setVisibility(0);
        this.b.setScaleType(2);
        if (viewGroup.indexOfChild(this.b) < 0) {
            LivePlayerView livePlayerView2 = this.b;
            if (livePlayerView2 != null) {
                livePlayerView2.setVisibility(8);
                ViewGroup viewGroup2 = (ViewGroup) this.b.getParent();
                if (viewGroup2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.b);
                }
            }
            this.b.setVisibility(0);
            viewGroup.addView(this.b);
        }
        this.d.clear();
        this.d.add(RxBus.LIZJ().LIZIZ(LiveEvent.class).subscribe(new AConsumerS109S0100000_22(this, 261)));
        this.l = new LifecycleRegistry(this);
        this.l.markState(Lifecycle.State.STARTED);
        if (this.a == null) {
            viewGroup.getContext();
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public final void setDataSource(String str, String str2, LiveMode liveMode) {
        this.e = str;
        this.f = str2;
        this.i = liveMode;
    }

    @Override // com.bytedance.android.livesdkapi.view.ILivePlayerView
    public final void setDefaultDataSource(StreamUrl streamUrl, String str, LiveMode liveMode) {
        if (streamUrl == null) {
            return;
        }
        this.h = str;
        this.i = liveMode;
        if (!TextUtils.isEmpty(streamUrl.getMultiStreamData())) {
            this.e = streamUrl.getMultiStreamData();
            this.f = streamUrl.getMultiStreamDefaultQualitySdkKey();
        } else {
            if (TextUtils.isEmpty(streamUrl.getRtmpPullUrl())) {
                return;
            }
            this.g = streamUrl.getRtmpPullUrl();
        }
    }
}
