package com.bytedance.android.live.broadcast.utils;

import X.C04PA;
import Y.AConsumerS90S0100000_2;
import android.media.AudioManager;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_BROADCAST_SILENT_INTERVAL;
import com.bytedance.android.livesdk.config.LIVE_BROADCAST_SILENT_TOAST_INTERVAL;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;

/* loaded from: classes23.dex */
public final class LiveBroadcastSilentHelper {
    public static final List<Long> LJIIIZ = CollectionsKt__CollectionsKt.mutableListOf(5L, 10L, 30L, 60L);
    public long LIZ;
    public long LIZIZ;
    public LiveMode LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public AudioManager LJII;
    public Disposable LJIIIIZZ;

    public final void LIZJ() {
        Disposable disposable;
        Disposable disposable2 = this.LJIIIIZZ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJIIIIZZ) != null) {
            disposable.dispose();
        }
    }

    public static String LIZIZ() {
        String string;
        ILiveRoomService iLiveRoomService = (ILiveRoomService) ServiceManager.getService(IRoomService.class);
        if (iLiveRoomService != null) {
            Room streamerRoom = iLiveRoomService.getStreamerRoom();
            if ((streamerRoom != null || (streamerRoom = iLiveRoomService.getCurrentRoomFromRoomContext()) != null || (streamerRoom = iLiveRoomService.getCurrentRoom()) != null) && (string = Long.valueOf(streamerRoom.getId()).toString()) != null) {
                return string;
            }
            return "";
        }
        return "";
    }

    public final String LIZ() {
        LiveMode liveMode = this.LIZJ;
        if (liveMode == null) {
            return "";
        }
        switch (C04PA.LIZ[liveMode.ordinal()]) {
            case 1:
                return "video_live";
            case 2:
                return "voice_live";
            case 3:
                return "media";
            case 4:
                return "game";
            case 5:
                return "third_party";
            case 6:
                return "offical";
            default:
                return "";
        }
    }

    public final void LIZLLL(boolean z) {
        Disposable disposable;
        Disposable disposable2;
        if (!new SSettingKey<Boolean>() { // from class: X.04Zo
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() || System.currentTimeMillis() - this.LIZ < LIVE_BROADCAST_SILENT_TOAST_INTERVAL.INSTANCE.getValue().intValue()) {
            return;
        }
        if (z) {
            Disposable disposable3 = this.LJIIIIZZ;
            if (disposable3 != null && !disposable3.isDisposed() && (disposable2 = this.LJIIIIZZ) != null) {
                disposable2.dispose();
            }
            this.LJIIIIZZ = Observable.timer(LIVE_BROADCAST_SILENT_INTERVAL.INSTANCE.getValue().intValue(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 27), 7));
            return;
        }
        Disposable disposable4 = this.LJIIIIZZ;
        if (disposable4 == null || disposable4.isDisposed() || (disposable = this.LJIIIIZZ) == null) {
            return;
        }
        disposable.dispose();
    }
}
