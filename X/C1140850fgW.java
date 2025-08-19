package X;

import O.O;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiHelper;
import com.bytedance.android.livesdk.player.Event;
import com.bytedance.android.livesdk.player.LivePlayerBuilder;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerStateMachine;
import com.bytedance.android.livesdk.player.LivePlayerStateMachine$applicationBackgroundObserver$2;
import com.bytedance.android.livesdk.player.LivePlayerStateMachine$onResetPrepare$1;
import com.bytedance.android.livesdk.player.LivePlayerStateMachine$onStopOrRelease$1;
import com.bytedance.android.livesdk.player.LivePlayerStateMachine$onStopOrRelease$2;
import com.bytedance.android.livesdk.player.LivePlayerStateMachine$stateBackground$1;
import com.bytedance.android.livesdk.player.LivePlayerStateMachine$stateMachine$1;
import com.bytedance.android.livesdk.player.LivePlayerStateMachine$statePaused$1;
import com.bytedance.android.livesdk.player.LivePlayerStateMachine$statePlaying$1;
import com.bytedance.android.livesdk.player.LivePlayerStateMachine$statePrepare$1;
import com.bytedance.android.livesdk.player.LivePlayerStateMachine$stateStopped$1;
import com.bytedance.android.livesdk.player.LivePlayerStateMachine$transition$transition$1;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdk.player.TTLivePlayer;
import com.bytedance.android.livesdk.player.TTLivePlayer$imageScaleMap$2;
import com.bytedance.android.livesdk.player.statehandler.BackgroundStateHandler;
import com.bytedance.android.livesdk.player.statehandler.PlayingStateHandler;
import com.bytedance.android.livesdk.player.statehandler.PreparingStateHandler;
import com.bytedance.android.livesdk.player.statehandler.PreparingStateHandler$handle$1;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.android.livesdkapi.view.TextureRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.follow.presenter.RoomStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.class_preloader_api.IClassPreloadContainer;
import com.ss.videoarch.liveplayer.ILiveListener;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.0fgW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1140850fgW {
    public static boolean LIZ;

    public static synchronized void LIZ() {
        long longValue;
        if (LIZ) {
            return;
        }
        if (C2319031FjG.LIZLLL()) {
            longValue = 5000;
        } else {
            longValue = ABManager.getInstance().getLongValue(true, "Live_class_and_settings_delay_time", 31744, 0L);
        }
        Task.delay(longValue).continueWith(new Continuation() { // from class: X.0I7o
            @Override // bolts.Continuation
            public final Object then(Task task) {
                try {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.livesdk.config.LiveConfigSettingKeys");
                    Field field = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("PLAYER_SPM_LOGGER");
                    field.setAccessible(true);
                    Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.live.core.setting.SettingKey").getDeclaredMethod("getValue", new Class[0]);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, field.get(null), new Object[0]);
                    Field field2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("LIVE_PLAYER_MONITOR_LOG");
                    field2.setAccessible(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, field2.get(null), new Object[0]);
                    Field field3 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("PLAYER_CONFIG");
                    field3.setAccessible(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, field3.get(null), new Object[0]);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.op.l.liv267", "presetk", "java/lang/Throwable", ProfileManager.VERSION);
                }
                try {
                    new IClassPreloadContainer() { // from class: X.0Zac
                        @Override // com.ss.android.ugc.bytex.class_preloader_api.IClassPreloadContainer
                        public final Class<?>[] doPreloadClasses() {
                            return new Class[]{C903600ZQd.class, SurfaceRenderView.class, C906600Zah.class, C906580Zaf.class, C0ZR7.class, TextureRenderView.class, C0ZR8.class, LivePlayerClient.class, ILivePlayerClient.class, ILiveListener.class, IPlayerLogger.class, LivePlayerBuilder.class, C905480ZXj.class, C905520ZXn.class, LivePlayerStateMachine.class, PreparingStateHandler.class, C0ZXY.class, PlayingStateHandler.class, BackgroundStateHandler.class, C0ZYW.class, C0ZXW.class, C0ZYX.class, LivePlayerStateMachine$applicationBackgroundObserver$2.class, LivePlayerStateMachine$stateMachine$1.class, State.Preparing.class, State.class, LivePlayerStateMachine$statePrepare$1.class, LivePlayerStateMachine$statePrepare$1.AnonymousClass1.class, Event.Prepare.Reset.class, Event.Prepare.class, Event.class, LivePlayerStateMachine$statePrepare$1.AnonymousClass2.class, Event.Prepare.PreCreateSurface.class, LivePlayerStateMachine$statePrepare$1.AnonymousClass3.class, Event.Prepare.RenderViewBound.class, LivePlayerStateMachine$statePrepare$1.AnonymousClass4.class, Event.Prepare.SurfaceReady.class, LivePlayerStateMachine$statePrepare$1.AnonymousClass5.class, Event.Prepare.PlayerPrepared.class, Event.Prepare.FirstFrame.class, LivePlayerStateMachine$statePrepare$1.AnonymousClass6.class, LivePlayerStateMachine$statePrepare$1.AnonymousClass7.class, Event.Start.class, LivePlayerStateMachine$onStopOrRelease$1.class, Event.Stop.class, LivePlayerStateMachine$onStopOrRelease$2.class, Event.Release.class, LivePlayerStateMachine$statePlaying$1.class, State.Playing.class, LivePlayerStateMachine$statePlaying$1.AnonymousClass1.class, LivePlayerStateMachine$statePlaying$1.AnonymousClass2.class, Event.Pause.class, LivePlayerStateMachine$statePlaying$1.AnonymousClass3.class, Event.Mute.class, LivePlayerStateMachine$statePlaying$1.AnonymousClass4.class, Event.UnMute.class, LivePlayerStateMachine$statePlaying$1.AnonymousClass5.class, Event.Background.class, LivePlayerStateMachine$onResetPrepare$1.class, LivePlayerStateMachine$stateBackground$1.class, State.Background.class, LivePlayerStateMachine$stateBackground$1.AnonymousClass1.class, Event.Foreground.class, LivePlayerStateMachine$stateBackground$1.AnonymousClass2.class, LivePlayerStateMachine$stateBackground$1.AnonymousClass3.class, LivePlayerStateMachine$stateBackground$1.AnonymousClass4.class, LivePlayerStateMachine$statePaused$1.class, State.Paused.class, LivePlayerStateMachine$statePaused$1.AnonymousClass1.class, LivePlayerStateMachine$stateStopped$1.class, State.Stopped.class, LivePlayerStateMachine$stateStopped$1.AnonymousClass1.class, LivePlayerStateMachine$stateStopped$1.AnonymousClass2.class, LivePlayerStateMachine$stateMachine$1.AnonymousClass1.class, State.Released.class, LivePlayerStateMachine$stateMachine$1.AnonymousClass2.class, IRoomEventHub.class, InterfaceC906570Zae.class, LivePlayerStateMachine$transition$transition$1.class, C0ZXV.class, C0ZYG.class, LiveRequest.Builder.class, RoomStruct.class, LiveRequest.class, C906610Zai.class, C780010Uc0.class, C907420Zc1.class, C0UWN.class, C0UWO.class, PreparingStateHandler$handle$1.class, TTLivePlayer.class, TTLivePlayer$imageScaleMap$2.class, C906590Zag.class, C906190Za2.class, C906240Za7.class, C912940Zkv.class, LiveSeiHelper.class, InterfaceC908850ZeK.class};
                        }
                    }.doPreloadClasses();
                    return null;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.op.l.liv267", "precla", "java/lang/Throwable", ProfileManager.VERSION);
                    CrashlyticsWrapper.log("LiveClassAndSettingsPre", O.C("preloadClass: ", th2.getMessage()));
                    return null;
                }
            }
        }, Task.BACKGROUND_EXECUTOR);
        LIZ = true;
    }
}
