package X;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.component.nativeview.api.VideoModelWrap;
import com.minigame.merge.miniapp.component.nativeview.video.Events$OnVideoLogicEvent;
import com.minigame.merge.miniapp.manager.AudioBroadcastManager;
import com.minigame.merge.miniapp.video.view.CoreVideoView;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.TTVideoEngine;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.option.ext.WebEventCallback;
import java.lang.ref.WeakReference;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1CB7, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CB7 extends AbstractC495840JPv {
    public final String b;
    public C2230331CAy c;

    @Override // X.AbstractC495840JPv, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public final boolean onBackPressed() {
        C2230331CAy c2230331CAy = this.c;
        Intrinsics.checkNotNull(c2230331CAy);
        C1CBG videoController = c2230331CAy.getVideoController();
        if (videoController == null || !videoController.i.e) {
            return false;
        }
        videoController.LJIJJLI(false, Events$OnVideoLogicEvent.Action.EXIT_FULLSCREEN_BY_BACK_BUTTON);
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1CB7(C484670Iso miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
        this.b = "VideoComponent";
    }

    @Override // X.AbstractC495840JPv
    public final void onPageResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPageResume(owner);
        final C2230331CAy c2230331CAy = this.c;
        Intrinsics.checkNotNull(c2230331CAy);
        final C1CBG videoController = c2230331CAy.getVideoController();
        if (videoController != null) {
            if (c2230331CAy.f || (c2230331CAy.g && c2230331CAy.a.f4624t)) {
                Runnable runnable = new Runnable() { // from class: X.1CB9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        videoController.LJIJI(Events$OnVideoLogicEvent.Action.RESUME_BY_PAGE);
                        c2230331CAy.h = null;
                    }
                };
                c2230331CAy.h = runnable;
                TimonTransmit.android_view_View_postDelayed(c2230331CAy, runnable, 100L);
            }
            videoController.LJJI();
            videoController.LJJ();
        }
    }

    @Override // X.AbstractC495840JPv, com.tt.miniapp.component.nativeview.BaseNativeComponent
    public final void onDestroy(WebEventCallback webEventCallback) {
        C2230331CAy c2230331CAy = this.c;
        Intrinsics.checkNotNull(c2230331CAy);
        c2230331CAy.getClass();
        Events$OnVideoLogicEvent.Action action = Events$OnVideoLogicEvent.Action.EXIT_FULLSCREEN_BY_DESTROY;
        C1CBH c1cbh = c2230331CAy.a;
        if (c1cbh != null && c1cbh.i.e) {
            c1cbh.LJI(action);
        }
        c2230331CAy.getVideoController().LJIL();
        c2230331CAy.getVideoController().LJIILL();
        Context context = c2230331CAy.getContext();
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) == 0) {
                C496360JRv.LJIJI(1, activity, c2230331CAy.d.a);
            }
        }
        AudioBroadcastManager audioBroadcastManager = AudioBroadcastManager.LIZ;
        C2214981Bfp receiver = c2230331CAy.i;
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        synchronized (audioBroadcastManager) {
            AudioBroadcastManager.LIZ().remove(receiver);
            if (AudioBroadcastManager.LIZ().isEmpty()) {
                try {
                    GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(HostAppInfoUtil.getHostApplication(), (C437670GzC) AudioBroadcastManager.LIZJ.getValue());
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.man.aud61", "unr1", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                }
            }
        }
    }

    @Override // X.AbstractC495840JPv
    public final void onPagePause(LifecycleOwner owner) {
        boolean z;
        TTVideoEngine tTVideoEngine;
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPagePause(owner);
        C2230331CAy c2230331CAy = this.c;
        Intrinsics.checkNotNull(c2230331CAy);
        Runnable runnable = c2230331CAy.h;
        if (runnable != null) {
            TimonTransmit.android_view_View_removeCallbacks(c2230331CAy, runnable);
            c2230331CAy.h = null;
            return;
        }
        C1CBG videoController = c2230331CAy.getVideoController();
        if (videoController == null) {
            return;
        }
        TTVideoEngine tTVideoEngine2 = videoController.h;
        if (tTVideoEngine2 != null && tTVideoEngine2.isShouldPlay()) {
            z = true;
        } else {
            z = false;
        }
        c2230331CAy.g = z;
        boolean zLJII = videoController.LJII();
        c2230331CAy.f = zLJII;
        if (zLJII || ((tTVideoEngine = videoController.h) != null && tTVideoEngine.isShouldPlay())) {
            videoController.LJIILIIL(Events$OnVideoLogicEvent.Action.PAUSE_BY_PAGE);
        }
        videoController.LJJI();
        videoController.LJJ();
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public final void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
        VideoModelWrap videoModelWrap = new C1CBL(updateProperties.asJsonObj()).LIZ;
        videoModelWrap.videoPlayerId = getComponentId();
        if (!CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{-90, 0, 90}).contains(Integer.valueOf(videoModelWrap.direction))) {
            videoModelWrap.direction = -90;
        }
        C2230331CAy c2230331CAy = this.c;
        Intrinsics.checkNotNull(c2230331CAy);
        c2230331CAy.LIZLLL(videoModelWrap);
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public final View onCreateView(Context context, C1CCA c1cca, ParamsProvider properties, WebEventCallback webEventCallback) {
        C1CCA container = c1cca;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(properties, "properties");
        VideoModelWrap videoModelWrap = new C1CBL(properties.asJsonObj()).LIZ;
        if (!CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{-90, 0, 90}).contains(Integer.valueOf(videoModelWrap.direction))) {
            videoModelWrap.direction = -90;
        }
        videoModelWrap.videoPlayerId = getComponentId();
        C2230331CAy c2230331CAy = new C2230331CAy(container, this, videoModelWrap);
        this.c = c2230331CAy;
        Intrinsics.checkNotNull(c2230331CAy);
        c2230331CAy.a = c2230331CAy.LIZJ();
        c2230331CAy.LIZIZ();
        C1CBH c1cbh = c2230331CAy.a;
        Context context2 = c2230331CAy.getContext();
        c1cbh.getClass();
        c1cbh.H = new WeakReference<>(context2);
        if (c1cbh.I == null) {
            c1cbh.I = new C1462705hG(context2);
        }
        CoreVideoView videoView = c1cbh.I.getVideoView();
        c1cbh.i = videoView;
        if (videoView != null) {
            videoView.setVideoViewCallback(c1cbh);
        }
        c1cbh.i.setFullScreenCallback(c1cbh);
        c1cbh.LIZIZ(new C1CBA(CameraPositionSearchWaitTime.DEFAULT));
        c2230331CAy.addView(c1cbh.I, new ViewGroup.LayoutParams(-1, -1));
        C2230331CAy c2230331CAy2 = this.c;
        Intrinsics.checkNotNull(c2230331CAy2);
        C1CB1 c1cb1 = new C1CB1() { // from class: X.1CBI
            public Events$OnVideoLogicEvent LIZ;
            public Events$OnVideoLogicEvent LIZIZ;
            public Events$OnVideoLogicEvent LIZJ;
            public Events$OnVideoLogicEvent LIZLLL;

            /* JADX WARN: Removed duplicated region for block: B:33:0x0089  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x00e8  */
            /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
            @Override // X.C1CB1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onEvent(X.C1CBU r8) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 750
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1CBI.onEvent(X.1CBU):void");
            }
        };
        c2230331CAy2.getClass();
        C1CBH c1cbh2 = c2230331CAy2.a;
        c1cbh2.getClass();
        c1cbh2.b = c1cb1;
        C2230331CAy c2230331CAy3 = this.c;
        Intrinsics.checkNotNull(c2230331CAy3);
        c2230331CAy3.getClass();
        c2230331CAy3.c.addView(c2230331CAy3);
        c2230331CAy3.LIZLLL(videoModelWrap);
        AudioBroadcastManager audioBroadcastManager = AudioBroadcastManager.LIZ;
        C2214981Bfp receiver = c2230331CAy3.i;
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        synchronized (audioBroadcastManager) {
            if (AudioBroadcastManager.LIZ().isEmpty()) {
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(HostAppInfoUtil.getHostApplication(), (C437670GzC) AudioBroadcastManager.LIZJ.getValue(), new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            }
            if (!AudioBroadcastManager.LIZ().contains(receiver)) {
                AudioBroadcastManager.LIZ().add(receiver);
            }
        }
        C2230331CAy c2230331CAy4 = this.c;
        Intrinsics.checkNotNull(c2230331CAy4);
        return c2230331CAy4;
    }
}
