package X;

import Y.ACallableS407S0100000_20;
import android.media.AudioManager;
import android.os.Looper;
import android.os.Message;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.AudioControlView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* renamed from: X.0HF3, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HF3 extends TransmitHandler {
    public final WeakReference<AudioControlView> r;
    public final AudioManager s;

    /* renamed from: t, reason: collision with root package name */
    public int f1588t;
    public int u;
    public int v;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJI(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final void LJIIIIZZ() {
        try {
            this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(this.s, 3);
            CrashlyticsWrapper.log(4, "VoiceAdjust", "currentVolume(syncCurrentVolume) = " + this.v);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.aud36", "sycuvo", "java/lang/NullPointerException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }

    public final void LJII() {
        boolean z;
        AudioControlView audioControlView = this.r.get();
        try {
            CrashlyticsWrapper.log(4, "VoiceAdjust", "currentVolume(setVolume) = " + this.v);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_setStreamVolume(this.s, 3, this.v, 8);
        } catch (SecurityException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.aud36", "sevo", "java/lang/SecurityException", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVolumeAndUpdateView audioControlView is null ");
        if (audioControlView == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        CrashlyticsWrapper.log(4, "VoiceAdjust", StringBuilderCache.release(sb));
        Task.call(new ACallableS407S0100000_20(this, 2), Task.UI_THREAD_EXECUTOR);
    }

    public final void LJI(Message message) {
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    CrashlyticsWrapper.log(4, "VoiceAdjust", "execCutVolume");
                    LJIIIIZZ();
                    int i2 = this.v - this.u;
                    this.v = i2;
                    if (i2 < 0) {
                        this.v = 0;
                    }
                    LJII();
                    return;
                }
                return;
            }
            CrashlyticsWrapper.log(4, "VoiceAdjust", "execAddVolume");
            LJIIIIZZ();
            int i3 = this.v + this.u;
            this.v = i3;
            int i4 = this.f1588t;
            if (i3 > i4) {
                this.v = i4;
            }
            LJII();
            return;
        }
        CrashlyticsWrapper.log(4, "VoiceAdjust", "initVolume");
        int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(this.s, 3);
        this.f1588t = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume;
        int i5 = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume / 15;
        this.u = i5;
        if (i5 == 0) {
            this.u = 1;
        }
        LJIIIIZZ();
    }

    public C0HF3(Looper looper, AudioControlView audioControlView) {
        super(looper);
        this.r = new WeakReference<>(audioControlView);
        this.s = (AudioManager) audioControlView.getContext().getSystemService("audio");
        sendEmptyMessage(1);
    }
}
