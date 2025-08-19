package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I0R, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I0R extends TransmitHandlerThread implements InterfaceC20110413ff {
    public CallbackRunnable _d_p;
    public final Function0<Unit> b;
    public C1I0V c;
    public boolean d;
    public int e;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, com.ss.android.ugc.bytex.pthread.base.convergence.hook.HandlerThreadProxyWrapper, java.lang.Thread
    public final void start() {
    }

    @Override // android.os.HandlerThread
    public final boolean quit() {
        exit();
        return true;
    }

    @Override // android.os.HandlerThread
    public final boolean quitSafely() {
        exit();
        return true;
    }

    @Override // X.InterfaceC20110413ff
    public final void LIZ() {
        if (this.d) {
            if (this.e != 0) {
                this.e = 0;
            }
        } else {
            int i = this.e;
            int i2 = i + 1;
            if (i2 == i) {
                return;
            }
            this.e = i2;
        }
    }

    @Override // X.InterfaceC20110413ff
    public final void LIZJ() {
        if (this.d) {
            if (this.e != 0) {
                this.e = 0;
            }
        } else {
            int i = this.e;
            int i2 = i - 1;
            if (i2 == i) {
                return;
            }
            this.e = i2;
        }
    }

    @Override // X.InterfaceC20110413ff
    public final Looper LIZIZ() {
        Looper looper = getLooper();
        if (looper != null) {
            Long playThreadBlockingThreshold = PlayerSettingCenter.getPlayThreadBlockingThreshold();
            if (playThreadBlockingThreshold.longValue() > 0 && this.c == null) {
                Intrinsics.checkNotNull(playThreadBlockingThreshold);
                this.c = new C1I0V(this, looper, playThreadBlockingThreshold.longValue(), this.b);
            }
            return looper;
        }
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        this.b.invoke();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "also(...)");
        return looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper;
    }

    @Override // X.InterfaceC20110413ff
    public final void exit() {
        if (Intrinsics.areEqual(LIZIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            return;
        }
        if (this.e > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Thread(");
            sb.append(getName());
            sb.append("#{");
            sb.append(getThreadId());
            sb.append("}) exit error.");
            SimRadar.keyScan("PlayHandler", StringBuilderCache.release(sb), new Object[0]);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(new Throwable("PlayerHandlerThread.exit"));
            return;
        }
        if (!this.d) {
            this.d = true;
        }
        super.quitSafely();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1I0R(String desc, Function0<Unit> onBlocking) {
        super(desc, 0);
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(onBlocking, "onBlocking");
        this.b = onBlocking;
        super.start();
    }
}
