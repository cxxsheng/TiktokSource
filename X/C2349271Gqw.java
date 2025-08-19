package X;

import android.app.Activity;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1Gqw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2349271Gqw extends EmptyLifecycleCallback {
    public static final ConcurrentHashMap<String, Pair<MediaPlayer, C2349281Gqx>> a = new ConcurrentHashMap<>();

    public C2349271Gqw() {
        LifecycleSDK.registerAppLifecycleCallback(this);
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterBackground(Activity activity) {
        super.onEnterBackground(activity);
        LuckyDogLogger.i("LuckyDogAudioManager", "onEnterForeground() on call;");
        Iterator<String> it = a.keySet().iterator();
        while (it.hasNext()) {
            LJIJ(it.next());
        }
    }

    public static void LJIJ(String str) {
        AudioManager audioManager;
        C2349291Gqy c2349291Gqy;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("releaseAudio url: ");
        sb.append(str);
        LuckyDogLogger.i("LuckyDogAudioManager", StringBuilderCache.release(sb));
        ConcurrentHashMap<String, Pair<MediaPlayer, C2349281Gqx>> concurrentHashMap = a;
        if (concurrentHashMap.containsKey(str)) {
            Pair<MediaPlayer, C2349281Gqx> pair = concurrentHashMap.get(str);
            if (pair != null) {
                MediaPlayer mediaPlayer = (MediaPlayer) pair.first;
                if (mediaPlayer != null) {
                    mediaPlayer.release();
                }
                C2349281Gqx c2349281Gqx = (C2349281Gqx) pair.second;
                if (c2349281Gqx != null && (audioManager = c2349281Gqx.LIZ) != null && (c2349291Gqy = c2349281Gqx.LIZIZ) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager, c2349291Gqy);
                }
            }
            concurrentHashMap.remove(str);
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.1Gqy] */
    public static void LJIJI(Context context, C2349281Gqx c2349281Gqx, MediaPlayer mediaPlayer) {
        final C2349301Gqz c2349301Gqz = new C2349301Gqz(mediaPlayer);
        if (c2349281Gqx.LIZ == null) {
            c2349281Gqx.LIZ = (AudioManager) context.getSystemService("audio");
        }
        if (c2349281Gqx.LIZIZ == null) {
            c2349281Gqx.LIZIZ = new AudioManager.OnAudioFocusChangeListener() { // from class: X.1Gqy
                public AsyncContext _async_context;

                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        if (i != -3 && i != -2 && i != -1) {
                            if (i == 1 || i == 2 || i == 3) {
                                InterfaceC2349321Gr1 interfaceC2349321Gr1 = c2349301Gqz;
                                if (interfaceC2349321Gr1 != null) {
                                    C2349301Gqz c2349301Gqz2 = (C2349301Gqz) interfaceC2349321Gr1;
                                    if (!c2349301Gqz2.LIZ.isPlaying()) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(c2349301Gqz2.LIZ);
                                    }
                                }
                            }
                        }
                        InterfaceC2349321Gr1 interfaceC2349321Gr12 = c2349301Gqz;
                        if (interfaceC2349321Gr12 != null) {
                            C2349301Gqz c2349301Gqz3 = (C2349301Gqz) interfaceC2349321Gr12;
                            if (c2349301Gqz3.LIZ.isPlaying()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(c2349301Gqz3.LIZ);
                            }
                        }
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }
            };
        }
        if (Build.VERSION.SDK_INT >= 26) {
            AudioFocusRequest.Builder audioAttributes = new AudioFocusRequest.Builder(2).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build());
            C2349291Gqy c2349291Gqy = c2349281Gqx.LIZIZ;
            if (c2349291Gqy != null) {
                CallbackContextCarrier.captureAndSet(c2349291Gqy);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(c2349281Gqx.LIZ, audioAttributes.setOnAudioFocusChangeListener(c2349291Gqy).build());
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(c2349281Gqx.LIZ, c2349281Gqx.LIZIZ, 3, 2);
    }
}
