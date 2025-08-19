package X;

import android.content.Context;
import android.media.AudioManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.runtime.VERuntime;

/* renamed from: X.0w4F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770600w4F extends C1770570w4C {
    public final AudioManager LIZLLL;
    public boolean LJ;

    @Override // X.InterfaceC1770560w4B
    public final int destroy() {
        this.LIZLLL.setParameters("audio_karaoke_ktvmode=disable");
        return 0;
    }

    @Override // X.InterfaceC1770560w4B
    public final int init() {
        if (!this.LIZJ) {
            return -1;
        }
        this.LIZLLL.setParameters("audio_karaoke_ktvmode=enable");
        return 0;
    }

    @Override // X.C1770570w4C, X.InterfaceC1770560w4B
    public final int stop() {
        this.LJ = false;
        LIZIZ(false);
        super.stop();
        return 0;
    }

    public C1770600w4F() {
        boolean z;
        Context context = VERuntime.getInstance().getContext();
        this.LIZ = context;
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        this.LIZLLL = audioManager;
        String parameters = audioManager.getParameters("audio_karaoke_support");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("karaoke_app_support:");
        sb.append(this.LIZ.getPackageName());
        String parameters2 = audioManager.getParameters(StringBuilderCache.release(sb));
        if (parameters.contains("true") && parameters2.contains("true")) {
            z = true;
        } else {
            z = false;
        }
        this.LIZJ = z;
    }

    @Override // X.C1770570w4C, X.InterfaceC1770560w4B
    public final boolean isFeatureSupported(int i) {
        if (i == 0) {
            return this.LIZJ;
        }
        return false;
    }

    @Override // X.C1770570w4C, X.InterfaceC1770560w4B
    public final int LIZ(TransmitHandler transmitHandler) {
        super.LIZ(transmitHandler);
        this.LJ = true;
        if (transmitHandler != null) {
            transmitHandler.postDelayed(new Runnable() { // from class: X.0w4H
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1770600w4F c1770600w4F = this.a;
                    if (c1770600w4F.LJ) {
                        c1770600w4F.LIZIZ(true);
                    }
                }
            }, 125L);
            return 0;
        }
        return 0;
    }

    public final void LIZIZ(boolean z) {
        AudioManager audioManager = this.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("audio_karaoke_enable=");
        sb.append(z ? 1 : 0);
        audioManager.setParameters(StringBuilderCache.release(sb));
        if (z) {
            this.LIZLLL.setParameters("audio_karaoke_volume=15");
            this.LIZLLL.setParameters("audio_karaoke_EQ=0");
            this.LIZLLL.setParameters("audio_karaoke_Reverb=0");
        }
    }
}
