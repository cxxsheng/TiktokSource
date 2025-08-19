package X;

import android.media.MediaPlayer;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1FGv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2308301FGv implements ByteXGenericLifecycleObserver {
    public MediaPlayer a;
    public int b;
    public final int c;
    public RunnableC2308311FGw d;
    public final TransmitHandler e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) throws IllegalStateException {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() throws IllegalStateException {
        QmiHandler.removeCallbacksAndMessages2(this.e, null);
        LIZIZ();
    }

    public final void LIZIZ() throws IllegalStateException {
        C1G59.LIZJ(C0GFS.LIZIZ, "stopMusic() called");
        MediaPlayer mediaPlayer = this.a;
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(this.a);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(this.a);
            this.a.release();
            this.a = null;
        }
        QmiHandler.removeCallbacksAndMessages2(this.e, null);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1FGw] */
    public final void LIZ(final int i) {
        this.b = i;
        MediaPlayer mediaPlayer = this.a;
        if (mediaPlayer == null) {
            return;
        }
        if (mediaPlayer.isPlaying()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(this.a);
        }
        RunnableC2308311FGw runnableC2308311FGw = this.d;
        if (runnableC2308311FGw != null) {
            QmiHandler.removeCallbacks2(this.e, runnableC2308311FGw);
        }
        this.d = new Runnable() { // from class: X.1FGw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IllegalStateException {
                MediaPlayer mediaPlayer2 = this.b.a;
                if (mediaPlayer2 == null) {
                    return;
                }
                if (mediaPlayer2.isPlaying()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(this.b.a);
                }
                this.b.LIZ(i);
            }
        };
        this.a.seekTo(i);
        this.e.postDelayed(this.d, this.c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(this.a);
    }

    public C2308301FGv(AppCompatActivity appCompatActivity, String str, int i) {
        int i2;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DraftRepeatMusicPlayer_<init>_mHandler");
        this.e = transmitHandler;
        this.c = i;
        appCompatActivity.getLifecycle().addObserver(this);
        final Uri uri = Uri.parse(str);
        MediaPlayer mediaPlayerCreate = MediaPlayer.create(appCompatActivity, uri);
        this.a = mediaPlayerCreate;
        if (mediaPlayerCreate != null) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        CreativeMonitorExperiment.LJIIIIZZ(i2 ^ 1, "aweme_edit_image_create_music_player_error_rate", new Function1() { // from class: X.01hZ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws JSONException {
                Uri uri2 = uri;
                JSONObject jSONObject = (JSONObject) obj;
                String string = "";
                if (uri2 != null) {
                    try {
                        string = uri2.toString();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra49.ut.dra50", "lam5cmedpla19", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }
                jSONObject.put("musicFileUri", string);
                return null;
            }
        });
        MediaPlayer mediaPlayer = this.a;
        if (mediaPlayer != null) {
            mediaPlayer.setAudioStreamType(3);
            this.a.setDisplay(null);
            this.a.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: X.1FGx
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    C2308301FGv c2308301FGv = this.a;
                    c2308301FGv.LIZ(c2308301FGv.b);
                }
            });
        }
    }
}
