package X;

import android.os.Build;
import android.util.LruCache;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Collections;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I0w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2380591I0w implements InterfaceC1213420hZZ<C1213490hZg> {
    public static final TransmitHandler e;
    public final String a;
    public final Window b;
    public C2380601I0x c;
    public final LruCache<C0URQ, Boolean> d;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchFpsMonitor_<clinit>_mainHandler");
        e = transmitHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1213420hZZ
    public final C0Z8Q EZ() {
        float f;
        Window window;
        C2380601I0x c2380601I0x = this.c;
        if (c2380601I0x == 0) {
            return null;
        }
        this.c = null;
        if (Build.VERSION.SDK_INT >= 26 && (c2380601I0x instanceof Window.OnFrameMetricsAvailableListener) && (window = this.b) != null) {
            window.removeOnFrameMetricsAvailableListener((Window.OnFrameMetricsAvailableListener) c2380601I0x);
        }
        synchronized (c2380601I0x) {
            if (!c2380601I0x.LJIJJ) {
                return null;
            }
            c2380601I0x.LJIJJ = false;
            c2380601I0x.LJFF();
            int i = c2380601I0x.LJJI;
            if (i > 0) {
                f = (c2380601I0x.LJJIII * c2380601I0x.LJIJJLI) / i;
            } else {
                f = 0.0f;
            }
            int i2 = c2380601I0x.LJJIIJZLJL;
            int i3 = c2380601I0x.LJJIIZ;
            int i4 = c2380601I0x.LJJIIZI;
            int i5 = c2380601I0x.LJJIJ;
            float f2 = c2380601I0x.LJIL;
            return new C1213490hZg(c2380601I0x.LJIJJLI, i, i - c2380601I0x.LJJIII, c2380601I0x.LJJII, c2380601I0x.LJJIIJ, i2, i3, i4, i5, i2 + i3 + i4 + i5, c2380601I0x.LJJIJIIJI, f, i * f2, c2380601I0x.LJJIFFI * f2, Collections.unmodifiableList(c2380601I0x.LJJIJIIJIL));
        }
    }

    @Override // X.InterfaceC1213420hZZ
    public final void VM() {
        C2380601I0x c2380601I0x;
        if (this.c != null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26 && C886140Yin.LIZ) {
            WindowOnFrameMetricsAvailableListenerC2380581I0v windowOnFrameMetricsAvailableListenerC2380581I0v = new WindowOnFrameMetricsAvailableListenerC2380581I0v(this.a, this.d);
            windowOnFrameMetricsAvailableListenerC2380581I0v.LJI();
            Window window = this.b;
            c2380601I0x = windowOnFrameMetricsAvailableListenerC2380581I0v;
            if (window != null) {
                window.addOnFrameMetricsAvailableListener(windowOnFrameMetricsAvailableListenerC2380581I0v, e);
                c2380601I0x = windowOnFrameMetricsAvailableListenerC2380581I0v;
            }
        } else {
            C2380601I0x c2380601I0x2 = new C2380601I0x(this.a, this.d);
            synchronized (c2380601I0x2) {
                boolean z = c2380601I0x2.LJIJJ;
                c2380601I0x = c2380601I0x2;
                if (!z) {
                    c2380601I0x2.LJIJJ = true;
                    c2380601I0x2.LJ();
                    c2380601I0x = c2380601I0x2;
                }
            }
        }
        this.c = c2380601I0x;
    }

    public C2380591I0w(Window window, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = scene;
        this.b = window;
        this.d = new LruCache<>(10);
    }
}
