package com.bytedance.android.live.broadcast.bgbroadcast.game.audioplayback;

import X.C02U6;
import X.C02UB;
import X.C0CF8;
import X.C2359291HGy;
import X.C438610H1s;
import X.InterfaceC438620H1t;
import X.InterfaceC637980OtV;
import X.InterfaceC637990OtW;
import X.InterfaceC639450Ovs;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import com.bytedance.android.live.broadcast.api.monitor.game.CoreLinkTrace;
import com.bytedance.android.live.broadcast.bgbroadcast.game.audioplayback.AudioPlayBackCaptureManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.ToolUtils;
import com.ss.avframework.capture.audio.AudioRecordThread;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class AudioPlayBackCaptureManager implements InterfaceC637990OtW {
    public static final AudioPlayBackCaptureManager LIZ = new AudioPlayBackCaptureManager();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final AtomicInteger LIZJ = new AtomicInteger(0);
    public static final AtomicInteger LIZLLL = new AtomicInteger();
    public static Disposable LJ;
    public static Disposable LJFF;
    public static Disposable LJI;
    public static Function0<Unit> LJII;
    public static InterfaceC639450Ovs LJIIIIZZ;
    public static Room LJIIIZ;

    public static void LIZ() {
        LIZJ.set(0);
        LIZLLL.set(0);
        Disposable disposable = LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        LJI = null;
    }

    public static void LIZLLL(InterfaceC639450Ovs liveStreamer) {
        Intrinsics.checkNotNullParameter(liveStreamer, "liveStreamer");
        ALogger.i("AudioPlayBackManager", "AudioPlayBackCaptureManager onStopStream");
        LIZIZ.set(false);
        LIZ();
        liveStreamer.unregisterScreenAudioPlayBack();
        LJIIIIZZ = null;
        Disposable disposable = LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        LJ = null;
        Disposable disposable2 = LJFF;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        LJFF = null;
    }

    public static void LJ(String actionName) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        HashMap map = new HashMap();
        map.put("action_name", actionName);
        map.put("time_stamp", String.valueOf(SystemClock.elapsedRealtime()));
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screenshot_events", map, new Object[0]);
    }

    public static boolean LIZIZ(Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC637980OtV interfaceC637980OtVLIZ = C02U6.LIZ();
        boolean zLIZ = interfaceC637980OtVLIZ.LIZ(context);
        boolean zLIZIZ = interfaceC637980OtVLIZ.LIZIZ();
        if (Build.VERSION.SDK_INT > 28 && zLIZIZ && zLIZ) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioPlayBackCaptureManager checker = ");
        sb.append(interfaceC637980OtVLIZ);
        sb.append(", isLocalSupport = ");
        sb.append(zLIZ);
        sb.append(", isSettingOn = ");
        sb.append(zLIZIZ);
        ALogger.i("AudioPlayBackManager", StringBuilderCache.release(sb));
        return z;
    }

    public static void LJI(int i) {
        ALogger.i("AudioPlayBackManager", "AudioPlayBackCaptureManager startDetect");
        AtomicInteger atomicInteger = LIZJ;
        if (atomicInteger.get() != 0) {
            LIZ();
        }
        atomicInteger.set(i);
        LJI = Observable.timer(33L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(11), 6), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(12), 6));
    }

    public static void LJFF(String str, HashMap map) {
        String ownerUserIdString;
        String idStr;
        HashMap map2 = new HashMap();
        Room room = LJIIIZ;
        if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
            ownerUserIdString = "0";
        }
        map2.put("anchor_id", ownerUserIdString);
        Room room2 = LJIIIZ;
        if (room2 != null) {
            idStr = room2.getIdStr();
        } else {
            idStr = null;
        }
        map2.put("room_id", String.valueOf(idStr));
        map2.putAll(map);
        C2359291HGy.LIZLLL().sendLog(str, map2, new Object[0]);
        C0CF8.LJJIFFI(str, map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v38, types: [X.0OjR] */
    public static void LIZJ(Context context, final InterfaceC639450Ovs liveStreamer) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter(liveStreamer, "liveStreamer");
        Intrinsics.checkNotNullParameter(context, "context");
        AtomicBoolean atomicBoolean = LIZIZ;
        if (atomicBoolean.get() && LJIIIIZZ != null) {
            ALogger.i("AudioPlayBackManager", "AudioPlayBackCaptureManager is start ,return ");
            return;
        }
        LJIIIIZZ = liveStreamer;
        InterfaceC637980OtV interfaceC637980OtVLIZ = C02U6.LIZ();
        boolean zLIZ = interfaceC637980OtVLIZ.LIZ(context);
        boolean zLIZIZ = interfaceC637980OtVLIZ.LIZIZ();
        if (LIZIZ(context)) {
            atomicBoolean.set(true);
            LIZ();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            LJ = Observable.timer(600L, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(7), 6), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(8), 6));
            LJFF = Observable.timer(1800L, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(9), 6), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(10), 6));
            ALogger.i("AudioPlayBackManager", "AudioPlayBackCaptureManager startScreenAudioPlayBack");
            if (!new SSettingKey<Boolean>() { // from class: X.0OmD
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue()) {
                liveStreamer.i0();
            }
            liveStreamer.S(new AudioRecordThread.IAudioRecordThreadObserver() { // from class: X.0OjR
                @Override // com.ss.avframework.capture.audio.AudioRecordThread.IAudioRecordThreadObserver
                public final void onAudioDataIsSilence() {
                    if (AudioPlayBackCaptureManager.LIZJ.get() != 0) {
                        int andIncrement = AudioPlayBackCaptureManager.LIZLLL.getAndIncrement();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("detect silence times + ");
                        sb.append(andIncrement);
                        sb.append(' ');
                        ALogger.i("AudioPlayBackManager", StringBuilderCache.release(sb));
                    }
                    ALogger.i("AudioPlayBackManager", "AudioPlayBackCaptureManager onAudioDataIsSilence");
                }

                @Override // com.ss.avframework.capture.audio.AudioRecordThread.IAudioRecordThreadObserver
                public final void onError(int i, Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    AudioPlayBackCaptureManager.LIZIZ.set(false);
                    ALogger.i("AudioPlayBackManager", "AudioPlayBackCaptureManager onError");
                }

                @Override // com.ss.avframework.capture.audio.AudioRecordThread.IAudioRecordThreadObserver
                public final void onData(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
                    ALogger.i("AudioPlayBackManager", "AudioPlayBackCaptureManager onData");
                }
            });
            ALogger.i("AudioPlayBackManager", "AudioPlayBackCaptureManager setScreenAudioVolume");
            CoreLinkTrace.LJIIIIZZ(LiveMode.SCREEN_RECORD, "game_broadcast_core_trace_on_record_audio_launch");
            LJ("record_audio_launch");
            liveStreamer.z(1.0f);
            liveStreamer.s();
            C438610H1s.LIZIZ(new InterfaceC438620H1t() { // from class: X.0OtT
                @Override // X.InterfaceC438620H1t
                public final void LIZ() {
                    if (AudioPlayBackCaptureManager.LIZJ.get() == 1) {
                        AudioPlayBackCaptureManager.LIZ();
                    }
                    ALogger.i("AudioPlayBackManager", "AudioPlayBackCaptureManager onHeadsetUnPlug");
                    C637970OtU c637970OtU = C637970OtU.LIZ;
                    if (c637970OtU.getValue().LIZ()) {
                        liveStreamer.z(c637970OtU.getValue().LIZLLL());
                    }
                }

                @Override // X.InterfaceC438620H1t
                public final void LIZIZ() {
                    AudioPlayBackCaptureManager.LJI(1);
                    ALogger.i("AudioPlayBackManager", "AudioPlayBackCaptureManager onHeadsetPlug");
                    C637970OtU c637970OtU = C637970OtU.LIZ;
                    if (c637970OtU.getValue().LIZ()) {
                        liveStreamer.z(c637970OtU.getValue().LIZIZ());
                    }
                }
            });
        } else {
            CoreLinkTrace.LJIIIIZZ(LiveMode.SCREEN_RECORD, "game_broadcast_core_trace_on_record_audio_not_support");
            LJ("record_audio_not_support");
        }
        HashMap map = new HashMap();
        int i = Build.VERSION.SDK_INT;
        String str = ProfileManager.VERSION;
        if (i <= 28 || !zLIZIZ || !zLIZ) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("switch", obj);
        if (!zLIZIZ) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("switch_setting", obj2);
        if (!zLIZ) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        map.put("switch_local", obj3);
        String BRAND = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        String lowerCase = BRAND.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map.put(Constants.PHONE_BRAND, lowerCase);
        String emuiInfo = ToolUtils.getEmuiInfo();
        if (emuiInfo == null) {
            emuiInfo = "";
        }
        map.put("emui_info", emuiInfo);
        if (!C02UB.LIZ()) {
            str = "0";
        }
        map.put("is_harmony_os", str);
        LJFF("livesdk_bg_broadcast_screen_audio_capture_switch", map);
    }
}
