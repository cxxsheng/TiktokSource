package X;

import android.os.Handler;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13g7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20113213g7 extends C20112813g3 {
    public final C20112813g3 LIZLLL;
    public final Handler LJ;

    @Override // X.C20112813g3, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IConfigSetter
    public final void mute() {
        this.LJ.post(new Runnable() { // from class: X.13gF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.13g3*/.mute();
            }
        });
    }

    @Override // X.C20112813g3, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IConfigSetter
    public final void unmute() {
        this.LJ.post(new Runnable() { // from class: X.13gG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.13g3*/.unmute();
            }
        });
    }

    @Override // X.C20112813g3, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IConfigSetter
    public final void clearSdkReporterListener(final InterfaceC1689710txm interfaceC1689710txm) {
        this.LJ.post(new Runnable() { // from class: X.13g8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.13g3*/.clearSdkReporterListener(interfaceC1689710txm);
                this.a.LIZLLL.clearSdkReporterListener(interfaceC1689710txm);
            }
        });
    }

    @Override // X.C20112813g3, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IConfigSetter
    public final void configManualResolution(final ManualResolution manualResolution) {
        this.LJ.post(new Runnable() { // from class: X.13gB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.13g3*/.configManualResolution(manualResolution);
            }
        });
    }

    @Override // X.C20112813g3, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IConfigSetter
    public final void configResolution(final IResolution iResolution) {
        this.LJ.post(new Runnable() { // from class: X.13gC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.13g3*/.configResolution(iResolution);
            }
        });
    }

    @Override // X.C20112813g3, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IConfigSetter
    public final void setExternalLog(final String str) {
        this.LJ.post(new Runnable() { // from class: X.13gA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.13g3*/.setExternalLog(str);
                this.a.LIZLLL.setExternalLog(str);
            }
        });
    }

    @Override // X.C20112813g3, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IConfigSetter
    public final void setSdkReporterInfoFetcher(final C13Z9 c13z9) {
        this.LJ.post(new Runnable() { // from class: X.13g6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C20113213g7 c20113213g7 = this.a;
                C13Z9 c13z92 = c13z9;
                c20113213g7.LIZJ = c13z92;
                c20113213g7.LIZLLL.setSdkReporterInfoFetcher(c13z92);
            }
        });
    }

    @Override // X.C20112813g3, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IConfigSetter
    public final void setSdkReporterListener(final InterfaceC1689710txm interfaceC1689710txm) {
        this.LJ.post(new Runnable() { // from class: X.13g9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C20113213g7 c20113213g7 = this.a;
                InterfaceC1689710txm interfaceC1689710txm2 = interfaceC1689710txm;
                c20113213g7.LIZIZ = interfaceC1689710txm2;
                c20113213g7.LIZLLL.setSdkReporterListener(interfaceC1689710txm2);
            }
        });
    }

    @Override // X.C20112813g3, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IConfigSetter
    public final void setVolume(final float f, final float f2) {
        this.LJ.post(new Runnable() { // from class: X.13gD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*X.13g3*/.setVolume(f, f2);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20113213g7(ISimplifyPlayer player, C20112813g3 configSetter, TransmitHandler workHandler) {
        super(player);
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(configSetter, "configSetter");
        Intrinsics.checkNotNullParameter(workHandler, "workHandler");
        this.LIZLLL = configSetter;
        this.LJ = workHandler;
    }
}
