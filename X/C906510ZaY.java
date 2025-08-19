package X;

import android.content.Context;
import android.media.AudioManager;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdk.player.setting.SettingKeyUtils;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.mute.api.AudioFocusManageBugfixSwitchSettings;
import com.ss.android.ugc.aweme.mute.api.IAudioFocusManageService;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.AudioFocusManageServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZaY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C906510ZaY implements C0ZYS {
    public final LivePlayerClient LIZ;
    public boolean LIZIZ;
    public WeakReference<Context> LIZJ;
    public long LIZLLL;
    public final AudioManager LJ;
    public boolean LJFF;
    public boolean LJI;
    public final C906500ZaX LJII;

    @Override // X.C0ZYS
    public final long LIZLLL() {
        return this.LIZLLL;
    }

    @Override // X.C0ZYS
    public final void LIZJ() {
        if (!C0ZZF.LIZIZ) {
            LJII("abandonAudioFocus disable audio focus listener");
            return;
        }
        if (((Boolean) SettingKeyUtils.LJI.getValue()).booleanValue()) {
            try {
                LJIIIIZZ();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.pla45", "rea1abaaufocne", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        LJIIIIZZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ() {
        /*
            r2 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "unregisterAudioFocusListener@"
            r1.append(r0)
            X.0ZaX r0 = r2.LJII
            int r0 = r0.hashCode()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LJII(r0)
            android.media.AudioManager r1 = r2.LJ
            if (r1 == 0) goto L33
            X.0ZaX r0 = r2.LJII
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(r1, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L33
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L33
        L30:
            r2.LIZIZ = r1
            return
        L33:
            r1 = 0
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C906510ZaY.LJIIIIZZ():void");
    }

    @Override // X.C0ZYS
    public final void LIZ(boolean z) {
        this.LJI = z;
    }

    @Override // X.C0ZYS
    public final void LJ(boolean z) {
        this.LJFF = z;
    }

    public final void LJII(String str) {
        IPlayerLogger iPlayerLoggerLogger = this.LIZ.logger();
        if (iPlayerLoggerLogger != null) {
            iPlayerLoggerLogger.logAudio(str);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0ZaX] */
    public C906510ZaY(LivePlayerClient playerClient) {
        Object systemService;
        Context context;
        Intrinsics.checkNotNullParameter(playerClient, "playerClient");
        this.LIZ = playerClient;
        this.LIZLLL = -1L;
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
        if (iLivePlayerHostServiceHostService != null && (context = iLivePlayerHostServiceHostService.context()) != null) {
            systemService = context.getSystemService("audio");
        } else {
            systemService = null;
        }
        this.LJ = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        this.LJII = new AudioManager.OnAudioFocusChangeListener() { // from class: X.0ZaX
            public AsyncContext _async_context;

            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(i);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(int i) {
                String str;
                ComponentActivity componentActivity;
                Lifecycle lifecycle;
                Lifecycle.State currentState;
                Context context2;
                Lifecycle.State currentState2;
                ComponentActivity componentActivity2;
                Lifecycle lifecycle2;
                C906510ZaY c906510ZaY = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAudioFocusChange : ");
                this.a.getClass();
                if (i != -3) {
                    if (i != -2) {
                        if (i != -1) {
                            if (i != 0) {
                                if (i != 1) {
                                    str = "unknow";
                                } else {
                                    str = "focus_gain";
                                }
                            } else {
                                str = "focus_none";
                            }
                        } else {
                            str = "focus_loss";
                        }
                    } else {
                        str = "focus_loss_transient";
                    }
                } else {
                    str = "focus_transient_can_duck";
                }
                sb.append(str);
                c906510ZaY.LJII(StringBuilderCache.release(sb));
                C906510ZaY c906510ZaY2 = this.a;
                c906510ZaY2.getClass();
                LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
                Context context3 = null;
                if (((PlayerConfig) livePlayerService.getConfig(PlayerConfig.class)).getFgNotResponseAudioFocus()) {
                    C0ZP4 c0zp4 = c906510ZaY2.LIZ.context().LIZJ;
                    LivePlayerScene.LIZ.getClass();
                    if (Intrinsics.areEqual(c0zp4, LivePlayerScene.LIZIZ)) {
                        WeakReference<Context> weakReference = c906510ZaY2.LIZJ;
                        if (weakReference != null) {
                            context2 = weakReference.get();
                        } else {
                            context2 = null;
                        }
                        if ((context2 instanceof FragmentActivity) && (componentActivity2 = (ComponentActivity) context2) != null && (lifecycle2 = componentActivity2.getLifecycle()) != null) {
                            currentState2 = lifecycle2.getCurrentState();
                        } else {
                            currentState2 = null;
                        }
                        State currentState3 = c906510ZaY2.LIZ.getCurrentState();
                        if (currentState2 != null && currentState2.isAtLeast(Lifecycle.State.RESUMED) && (currentState3 instanceof State.Playing)) {
                            if (((C0ZZ9) livePlayerService.getConfig(C0ZZ9.class)).LJIIJ()) {
                                this.a.LIZIZ = false;
                            }
                            this.a.LJII("noNeedResponseFocus");
                            return;
                        }
                    }
                }
                C906510ZaY c906510ZaY3 = this.a;
                Integer numValueOf = Integer.valueOf(i);
                Object[] objArr = {-1};
                c906510ZaY3.getClass();
                if (Intrinsics.areEqual(objArr[0], numValueOf)) {
                    C906510ZaY c906510ZaY4 = this.a;
                    c906510ZaY4.LIZIZ = false;
                    if (c906510ZaY4.LJI) {
                        return;
                    }
                    c906510ZaY4.LJI(i);
                    return;
                }
                C906510ZaY c906510ZaY5 = this.a;
                Integer numValueOf2 = Integer.valueOf(i);
                Object[] objArr2 = {-2, -3};
                c906510ZaY5.getClass();
                int i2 = 0;
                while (!Intrinsics.areEqual(objArr2[i2], numValueOf2)) {
                    i2++;
                    if (i2 >= 2) {
                        if (i == 1) {
                            C906510ZaY c906510ZaY6 = this.a;
                            c906510ZaY6.LIZIZ = true;
                            WeakReference<Context> weakReference2 = c906510ZaY6.LIZJ;
                            if (weakReference2 != null) {
                                context3 = weakReference2.get();
                            }
                            if ((context3 instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context3) != null && (lifecycle = componentActivity.getLifecycle()) != null && (currentState = lifecycle.getCurrentState()) != null && !currentState.isAtLeast(Lifecycle.State.RESUMED)) {
                                this.a.LJII("gain focus failed! lifecycle.currentState not is resumed");
                                return;
                            }
                            C906510ZaY c906510ZaY7 = this.a;
                            c906510ZaY7.LIZLLL = -1L;
                            c906510ZaY7.LIZ.unmute("PlayerAudioFocusController.onAudioFocusChange");
                            ILivePlayerHostService iLivePlayerHostServiceHostService2 = LivePlayer.playerService().hostService();
                            if (iLivePlayerHostServiceHostService2 != null) {
                                iLivePlayerHostServiceHostService2.postRxBusEvent(new C906530Zaa(true));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                C906510ZaY c906510ZaY8 = this.a;
                c906510ZaY8.LIZIZ = false;
                if (!c906510ZaY8.LJFF) {
                    return;
                }
                c906510ZaY8.LJI(i);
            }
        };
    }

    public final boolean LJFF(Context context) {
        boolean zLJIIIZ = false;
        if (!C0ZZF.LIZIZ) {
            LJII("requestAudioFocus , disable audio focus listener");
            return false;
        }
        if (((Boolean) SettingKeyUtils.LJI.getValue()).booleanValue()) {
            try {
                zLJIIIZ = LJIIIZ(context);
                return zLJIIIZ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.pla45", "rea1reaufocne", "java/lang/Exception", ProfileManager.VERSION);
                return zLJIIIZ;
            }
        }
        return LJIIIZ(context);
    }

    public final void LJI(int i) {
        if (!this.LIZ.isPlaying()) {
            return;
        }
        LJII("loss audio focus, mute player");
        this.LIZLLL = System.currentTimeMillis();
        LivePlayerClient livePlayerClient = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerAudioFocusController.doLossAudioFocus");
        sb.append(i);
        livePlayerClient.mute(StringBuilderCache.release(sb));
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayer.playerService().hostService();
        if (iLivePlayerHostServiceHostService != null) {
            iLivePlayerHostServiceHostService.postRxBusEvent(new C906530Zaa(false));
        }
    }

    public final boolean LJIIIZ(Context context) {
        long jCurrentTimeMillis;
        String str;
        Integer numValueOf;
        AudioManager audioManager = this.LJ;
        boolean z = true;
        if (audioManager == null || (numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(audioManager, this.LJII, 3, 1))) == null || numValueOf.intValue() != 1) {
            z = false;
        }
        this.LIZIZ = z;
        if (z) {
            jCurrentTimeMillis = -1;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        this.LIZLLL = jCurrentTimeMillis;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gain audio focus ");
        if (this.LIZIZ) {
            str = "success";
        } else {
            str = "failed";
        }
        sb.append(str);
        sb.append(", cur context : ");
        sb.append(context);
        sb.append(", onFocusChangeListener@");
        sb.append(hashCode());
        LJII(StringBuilderCache.release(sb));
        this.LIZJ = new WeakReference<>(context);
        return this.LIZIZ;
    }

    @Override // X.C0ZYS
    public final boolean LIZIZ(Context context, boolean z) {
        List listLIZ = AudioFocusManageBugfixSwitchSettings.LIZ();
        if (listLIZ != null && listLIZ.contains("live")) {
            return LJFF(context);
        }
        IAudioFocusManageService iAudioFocusManageServiceLIZLLL = AudioFocusManageServiceImpl.LIZLLL();
        if (MuteModeService.LIZIZ.LJIJJLI() && !iAudioFocusManageServiceLIZLLL.LIZIZ(null)) {
            iAudioFocusManageServiceLIZLLL.LIZJ(null);
            iAudioFocusManageServiceLIZLLL.LIZ("PlayerAudioFocusController cannot request audio focus called by one business", new String[]{"a_log"});
            return true;
        }
        return LJFF(context);
    }
}
