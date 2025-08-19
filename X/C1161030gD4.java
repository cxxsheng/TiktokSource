package X;

import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gD4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1161030gD4 {
    public final List<AbstractC1161020gD3> LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public InterfaceC1161100gDB LJ;
    public final HandlerC1161040gD5 LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C1161030gD4(List<? extends AbstractC1161020gD3> loaderTasks) {
        Intrinsics.checkNotNullParameter(loaderTasks, "loaderTasks");
        this.LIZ = loaderTasks;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0gD5
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                C1161070gD8 c1161070gD8;
                Intrinsics.checkNotNullParameter(msg, "msg");
                Object obj = msg.obj;
                String str = null;
                if (obj instanceof C1161070gD8) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.ies.bullet.service.base.init.TaskStatus");
                    c1161070gD8 = (C1161070gD8) obj;
                } else {
                    c1161070gD8 = null;
                }
                int i = msg.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            BulletLogger.INSTANCE.printLog("onInitFailed, timeout", LogLevel.I, "");
                            C1161030gD4 c1161030gD4 = this.r;
                            int i2 = msg.what;
                            if (c1161070gD8 == null) {
                                c1161070gD8 = new C1161070gD8(-2, "");
                            }
                            c1161030gD4.LIZ(false, i2, c1161070gD8);
                            return;
                        }
                        return;
                    }
                    QmiHandler.removeMessages2(this, 3);
                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onInitFailed, task ");
                    if (c1161070gD8 != null) {
                        str = c1161070gD8.LIZIZ;
                    }
                    sb.append(str);
                    bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
                    this.r.LIZ(false, msg.what, c1161070gD8);
                    return;
                }
                this.r.LIZLLL++;
                BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sync call back onInitSuccess, taskSize:");
                sb2.append(this.r.LIZIZ);
                sb2.append(", currentIndex :");
                sb2.append(this.r.LIZLLL);
                bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "");
                C1161030gD4 c1161030gD42 = this.r;
                if (c1161030gD42.LIZIZ != c1161030gD42.LIZLLL) {
                    return;
                }
                QmiHandler.removeMessages2(this, 3);
                bulletLogger2.printLog("onInitSuccess", LogLevel.I, "");
                this.r.LIZ(true, msg.what, c1161070gD8);
            }
        };
        QmiHandler.setName2(transmitHandler, "WaitTaskQueue_<init>_mainHandler");
        this.LJFF = (HandlerC1161040gD5) transmitHandler;
    }

    public final void LIZ(boolean z, int i, C1161070gD8 c1161070gD8) {
        if (!this.LIZJ) {
            if (z) {
                InterfaceC1161100gDB interfaceC1161100gDB = this.LJ;
                if (interfaceC1161100gDB != null) {
                    interfaceC1161100gDB.onInitSuccess();
                }
            } else {
                InterfaceC1161100gDB interfaceC1161100gDB2 = this.LJ;
                if (interfaceC1161100gDB2 != null) {
                    interfaceC1161100gDB2.LIZ(i, c1161070gD8);
                }
            }
        }
        this.LIZJ = true;
    }
}
