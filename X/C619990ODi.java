package X;

import Y.ATListenerS621S0100000_14;
import android.view.View;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ODi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C619990ODi {
    public final View LIZ;
    public final View.OnLongClickListener LIZIZ;
    public final Map<String, Object> LIZJ;
    public final TransmitHandler LIZLLL;
    public final RunnableC620000ODj LJ;
    public boolean LJFF;
    public final ViewConfiguration LJI;
    public float LJII;
    public float LJIIIIZZ;

    public final void LIZ() {
        Boolean bool;
        Object obj = this.LIZJ.get("long_click_optimize");
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null && bool.booleanValue()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.LIZ, null);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.LIZ, new ATListenerS621S0100000_14(this, 4));
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0ODj] */
    public C619990ODi(View targetView, View.OnLongClickListener listener, Map<String, ? extends Object> config) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = targetView;
        this.LIZIZ = listener;
        this.LIZJ = config;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LongClickOptimize_<init>_mainHandler");
        this.LIZLLL = transmitHandler;
        this.LJ = new Runnable() { // from class: X.0ODj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C619990ODi c619990ODi = this.a;
                c619990ODi.LJFF = c619990ODi.LIZIZ.onLongClick(c619990ODi.LIZ);
            }
        };
        this.LJI = ViewConfiguration.get(targetView.getContext());
    }
}
