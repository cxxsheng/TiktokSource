package X;

import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0z09, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class RunnableC1883380z09 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ HSImageView a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ C1891890zDs c;

    public RunnableC1883380z09(FrameLayout frameLayout, HSImageView hSImageView, C1891890zDs c1891890zDs) {
        this.a = hSImageView;
        this.b = frameLayout;
        this.c = c1891890zDs;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HSImageView hSImageView = this.a;
        FrameLayout frameLayout = this.b;
        C1891890zDs c1891890zDs = this.c;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, hSImageView);
        c1891890zDs.LJ.LIZIZ(hSImageView);
    }
}
