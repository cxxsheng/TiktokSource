package X;

import com.bytedance.lynx.hybrid.settings.SettingsConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F8y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class RunnableC2306251F8y implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2306241F8x a;
    public final /* synthetic */ boolean b;

    public RunnableC2306251F8y(C2306241F8x c2306241F8x, boolean z) {
        this.a = c2306241F8x;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strBuildUrl;
        SettingsConfig settingsConfig = this.a.LIZJ;
        if (settingsConfig != null && (strBuildUrl = settingsConfig.buildUrl()) != null && this.a.LJIIIZ) {
            if (!this.a.LIZLLL.compareAndSet(false, true)) {
                return;
            }
            C1F97 c1f97 = this.a.LIZIZ;
            if (c1f97 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsFetcher");
            }
            c1f97.LIZ(strBuildUrl, this.a.LJIIJ);
            return;
        }
        if (this.b) {
            C2306241F8x.LJIILIIL.LIZIZ(60000L, new Runnable() { // from class: X.1F94
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2306241F8x.LIZIZ(this.a.a, true, 2);
                }
            });
        }
    }
}
