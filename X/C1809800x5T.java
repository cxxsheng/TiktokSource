package X;

import Y.ARunnableS371S0100000_35;
import android.app.Application;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.videoarch.liveplayer.ILiveListener;

/* renamed from: X.0x5T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1809800x5T extends ILiveListener.Stub {
    public final /* synthetic */ AppbrandLiveWindow LIZ;

    @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
    public final void onCacheFileCompletion() {
    }

    @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
    public final void onCompletion() {
    }

    @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
    public final void onSeiUpdate(String str) {
    }

    @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
    public final void onPrepared() {
        C0J9U.LIZLLL(new Runnable() { // from class: X.0x5P
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpLogger.i("AppbrandLiveWindow", "onPrepared");
                this.a.LIZ.LJIILIIL.setVisibility(0);
                this.a.LIZ.LJIJJ.setVisibility(0);
                if (C1363110lT0.LIZIZ()) {
                    this.a.LIZ.LJIILJJIL.show();
                } else {
                    AppbrandLiveWindow appbrandLiveWindow = this.a.LIZ;
                    if (!appbrandLiveWindow.LJJII) {
                        appbrandLiveWindow.LJJII = true;
                        C0J9U.LIZLLL(new ARunnableS371S0100000_35(appbrandLiveWindow, 16), true);
                    }
                }
                this.a.LIZ.LIZJ();
            }
        }, true);
    }

    public C1809800x5T(AppbrandLiveWindow appbrandLiveWindow) {
        this.LIZ = appbrandLiveWindow;
    }

    @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
    public final void onFirstFrame(boolean z) {
        BdpPool.runOnMainQuickly(new Runnable() { // from class: X.0x5U
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!"voice_live".equals(this.a.LIZ.LJIJJLI)) {
                    this.a.LIZ.LJIIIZ.setVisibility(8);
                }
            }
        });
    }

    @Override // com.ss.videoarch.liveplayer.ILiveListener.Stub, com.ss.videoarch.liveplayer.ILiveListener
    public final void onVideoSizeChanged(final int i, final int i2) {
        C0J9U.LIZLLL(new Runnable() { // from class: X.0x5Q
            @Override // java.lang.Runnable
            public final void run() {
                C1809800x5T c1809800x5T = this.a;
                int i3 = i;
                int i4 = i2;
                AppbrandLiveWindow appbrandLiveWindow = c1809800x5T.LIZ;
                if (appbrandLiveWindow.LIZIZ != null) {
                    Application applicationContext = appbrandLiveWindow.LJFF.getApplicationContext();
                    if ("voice_live".equals(appbrandLiveWindow.LJIJJLI)) {
                        if (C1363110lT0.LIZIZ()) {
                            appbrandLiveWindow.LJIILJJIL.LIZIZ(false);
                            AppbrandLiveWindow.LJIIIZ(C492840JEh.LIZ(applicationContext, 134.0f), C492840JEh.LIZ(applicationContext, 110.0f), appbrandLiveWindow.LJIIIIZZ);
                            return;
                        } else {
                            int iLIZ = C492840JEh.LIZ(applicationContext, 110.0f);
                            AppbrandLiveWindow.LJIIIZ(iLIZ, iLIZ, appbrandLiveWindow.LJIIIIZZ);
                            return;
                        }
                    }
                    if (i3 > i4) {
                        if (C1363110lT0.LIZIZ()) {
                            appbrandLiveWindow.LJIILJJIL.LIZIZ(true);
                            AppbrandLiveWindow.LJIIIZ(C492840JEh.LIZ(applicationContext, 202.0f), C492840JEh.LIZ(applicationContext, 100.0f), appbrandLiveWindow.LJIIIIZZ);
                            return;
                        } else {
                            AppbrandLiveWindow.LJIIIZ(C492840JEh.LIZ(applicationContext, 178.0f), C492840JEh.LIZ(applicationContext, 100.0f), appbrandLiveWindow.LJIIIIZZ);
                            return;
                        }
                    }
                    if (C1363110lT0.LIZIZ()) {
                        appbrandLiveWindow.LJIILJJIL.LIZIZ(false);
                        AppbrandLiveWindow.LJIIIZ(C492840JEh.LIZ(applicationContext, 124.0f), C492840JEh.LIZ(applicationContext, 178.0f), appbrandLiveWindow.LJIIIIZZ);
                    } else {
                        AppbrandLiveWindow.LJIIIZ(C492840JEh.LIZ(applicationContext, 100.0f), C492840JEh.LIZ(applicationContext, 178.0f), appbrandLiveWindow.LJIIIIZZ);
                    }
                }
            }
        }, true);
    }
}
