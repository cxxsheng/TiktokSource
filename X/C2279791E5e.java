package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.GlobalProxyLancet;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;

/* renamed from: X.1E5e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2279791E5e {
    public static final ExecutorService LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
    public final WeakReference<Context> LIZ;
    public final C2279781E5d LIZIZ;
    public final Bitmap LIZJ;
    public final InterfaceC2268781DkP LIZLLL;

    public C2279791E5e(View view, C2279781E5d c2279781E5d, InterfaceC2268781DkP interfaceC2268781DkP) {
        this.LIZIZ = c2279781E5d;
        this.LIZLLL = interfaceC2268781DkP;
        this.LIZ = new WeakReference<>(view.getContext());
        view.setDrawingCacheEnabled(true);
        view.destroyDrawingCache();
        view.setDrawingCacheQuality(524288);
        Bitmap drawingCache = view.getDrawingCache();
        this.LIZJ = drawingCache.copy(Bitmap.Config.ARGB_8888, true);
        drawingCache.recycle();
    }
}
