package X;

import android.app.Activity;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaViewFactory;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.experiment.NPreCreateV2AB;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tVr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1672400tVr {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.0eZU
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message msg) {
                Runnable runnable;
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Object obj = msg.obj;
                    if ((obj instanceof Runnable) && (runnable = (Runnable) obj) != null) {
                        runnable.run();
                    }
                    StackCarrier.restore();
                    return true;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "MainInflateCommitter_<clinit>_handler");
        LIZ = transmitHandler;
    }

    public static boolean LIZ(String nitaTag) {
        Intrinsics.checkNotNullParameter(nitaTag, "nitaTag");
        if (!NPreCreateV2AB.LJI() || !Nita.INSTANCE.hasNitaView(nitaTag)) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(final Activity activity, final String nitaTag, final int i, final int i2, final long j) {
        Intrinsics.checkNotNullParameter(nitaTag, "nitaTag");
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            Nita.INSTANCE.getClass();
            final int iLIZIZ = Nita.LIZIZ(nitaTag, i, activity);
            if (iLIZIZ >= i2) {
                return;
            }
            Runnable runnable = new Runnable() { // from class: X.0tVq
                public CallbackRunnable _d_p;
                public final /* synthetic */ boolean f = true;

                @Override // java.lang.Runnable
                public final void run() {
                    NitaViewFactory nitaViewFactory;
                    NitaSchdulerType nitaSchdulerType;
                    if (j > 0) {
                        Activity activity2 = activity;
                        if (activity2 != null) {
                            TransmitHandler transmitHandler = C1672400tVr.LIZ;
                            if (activity2.isFinishing() || activity2.isDestroyed() || iLIZIZ >= i2) {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    Nita nita = Nita.INSTANCE;
                    String str = nitaTag;
                    if (this.f) {
                        nitaViewFactory = C934170aJA.LIZ;
                    } else {
                        nitaViewFactory = C1300930jqi.LIZ;
                    }
                    if (j > 0) {
                        nitaSchdulerType = NitaSchdulerType.IDEL;
                    } else {
                        nitaSchdulerType = NitaSchdulerType.AT_ONCE;
                    }
                    nita.getClass();
                    C1672450tVw c1672450tVw = new C1672450tVw(str, nitaViewFactory, nitaSchdulerType);
                    c1672450tVw.b = activity;
                    c1672450tVw.c = i2;
                    c1672450tVw.LIZIZ(i);
                    c1672450tVw.LIZ();
                }
            };
            if (j <= 0) {
                runnable.run();
                return;
            }
            int iHashCode = activity.hashCode() + i;
            TransmitHandler transmitHandler = LIZ;
            QmiHandler.removeMessages2(transmitHandler, iHashCode);
            transmitHandler.sendMessageDelayed(transmitHandler.obtainMessage(iHashCode, runnable), j);
        }
    }
}
