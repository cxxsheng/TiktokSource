package X;

import android.animation.ValueAnimator;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.interaction.game.api.container.IGameContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qGy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1547850qGy {
    public final IGameContainer LIZ;
    public boolean LIZIZ;
    public final View LIZJ;
    public long LIZLLL;
    public final TransmitHandler LJ;
    public boolean LJFF;

    public C1547850qGy(IGameContainer gameContainer) {
        Intrinsics.checkNotNullParameter(gameContainer, "gameContainer");
        this.LIZ = gameContainer;
        this.LIZJ = gameContainer.getLoadingView();
        ValueAnimator.ofInt(0, 99);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "InteractiveViewManager_<init>_mainHandler");
        this.LJ = transmitHandler;
    }

    public final void LIZ(final BulletContainerView viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        C1501000p3P.LJ("interactive_page", "hideLoading", MapsKt__MapsKt.mapOf(TuplesKt.to("isShowLoading", Boolean.valueOf(this.LIZIZ)), TuplesKt.to("duration", 0L)));
        if (this.LIZIZ) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZLLL;
            if (jCurrentTimeMillis < 0) {
                this.LJ.postDelayed(new Runnable() { // from class: X.0qH2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZ.updateLoadingState(100);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.a.LIZJ);
                    }
                }, 0 - jCurrentTimeMillis);
            } else {
                this.LIZ.updateLoadingState(100);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LIZJ);
            }
            this.LIZIZ = false;
            this.LIZLLL = 0L;
        }
        C1501000p3P.LJ("interactive_page", "reportLoadingFinish", null);
        this.LIZ.removeLoadingView();
    }
}
