package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.radar.SimRadar;

/* renamed from: X.13em, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class RunnableC20104913em implements Runnable {
    public CallbackRunnable _d_p;
    public final InterfaceC20076613aD a;
    public final /* synthetic */ C20105413er b;

    public final void LIZ() {
        float f;
        C13ZW c13zwLJ = this.a.LJ();
        ISimPlayer.IConfigSetter configSetter = this.b.LIZ.getConfigSetter();
        if (c13zwLJ != null && configSetter != null) {
            if (c13zwLJ.LJJIJL) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            configSetter.setVolume(f, f);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayCommand: setSurface:");
        sb.append(this.b.LIZIZ.getSurface());
        StringBuilderCache.release(sb);
        C20105413er c20105413er = this.b;
        c20105413er.LIZ.setSurface(c20105413er.LIZIZ.getSurface());
        boolean zBooleanValue = ((Boolean) this.b.LIZ.execCommand(new C20070313Yc(this.a.getKey()))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) this.b.LIZ.execCommand(new C20072213Yv(this.a.getKey()))).booleanValue();
        if (zBooleanValue2 && PlayerSettingCenter.isSamePlayRequestPrepareReturn().booleanValue()) {
            SimRadar.keyScan("PlayerImpl", "PlayCommand.exec: isSameAidPlaying, just return", new Object[0]);
            LIZ();
            return;
        }
        if (zBooleanValue && PlayerSettingCenter.isSamePlayRequestPrepareResume().booleanValue()) {
            SimRadar.keyScan("PlayerImpl", "PlayCommand.exec: isSameAid, just call resume", new Object[0]);
            this.b.LIZ.resume();
            LIZ();
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PlayCommand.exec: isAid=");
        sb2.append(zBooleanValue);
        sb2.append(", isAidPlaying=");
        sb2.append(zBooleanValue2);
        sb2.append(", just call play");
        SimRadar.keyScan("PlayerImpl", StringBuilderCache.release(sb2), new Object[0]);
        this.b.LIZ.prepare(C13ZU.LIZ(this.a, null));
    }

    public RunnableC20104913em(C20105413er c20105413er, InterfaceC20076613aD interfaceC20076613aD) {
        this.b = c20105413er;
        this.a = interfaceC20076613aD;
    }
}
