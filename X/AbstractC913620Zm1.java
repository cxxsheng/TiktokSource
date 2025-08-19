package X;

import android.graphics.Bitmap;
import com.bytedance.android.live.ai.api.engine.AlgorithmPackageInfo;
import com.bytedance.android.live.ai.impl.recognition.vision.task.DetectTaskException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Zm1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC913620Zm1 {
    public C436820Gxp a;
    public final AtomicInteger b = new AtomicInteger(1);
    public final boolean c = true;

    public abstract C913610Zm0 LIZIZ();

    public abstract InterfaceRunnableC436830Gxq LJFF(int i, Bitmap bitmap, C913630Zm2 c913630Zm2, byte[] bArr);

    public boolean LJ() {
        return this.c;
    }

    public void LJI() {
        C436820Gxp c436820Gxp = this.a;
        if (c436820Gxp != null) {
            c436820Gxp.LIZJ.shutdown();
            synchronized (c436820Gxp) {
                ((LinkedBlockingQueue) c436820Gxp.LIZIZ).clear();
            }
        }
    }

    public final void LIZLLL(byte[] data, InterfaceC913700Zm9 detectCallback) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(detectCallback, "detectCallback");
        if (LJ() && !C912500ZkD.LIZ().isReady()) {
            return;
        }
        LIZ(null, data, detectCallback);
    }

    public final void LIZJ(Bitmap bitmap, InterfaceC913700Zm9 detectCallback) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(detectCallback, "detectCallback");
        if ((LJ() && !C912500ZkD.LIZ().isReady()) || bitmap.isRecycled()) {
            return;
        }
        LIZ(bitmap, null, detectCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0Zm2] */
    public final boolean LIZ(Bitmap bitmap, byte[] bArr, final InterfaceC913700Zm9 interfaceC913700Zm9) {
        Integer numValueOf;
        ?? r3 = new InterfaceC913690Zm8() { // from class: X.0Zm2
            @Override // X.InterfaceC913690Zm8
            public final void LIZJ(AbstractC913640Zm3 task) {
                InterfaceC913700Zm9 interfaceC913700Zm92;
                Intrinsics.checkNotNullParameter(task, "task");
                Bitmap bitmap2 = task.c;
                if (bitmap2 != null && (interfaceC913700Zm92 = interfaceC913700Zm9) != null) {
                    interfaceC913700Zm92.LJII(task.a, bitmap2);
                }
            }

            @Override // X.InterfaceC913690Zm8
            public final void LIZ(AbstractC913640Zm3 task, DetectTaskException error, AlgorithmPackageInfo packageInfo) {
                Intrinsics.checkNotNullParameter(task, "task");
                Intrinsics.checkNotNullParameter(error, "error");
                Intrinsics.checkNotNullParameter(packageInfo, "packageInfo");
                Bitmap bitmap2 = task.c;
                if (bitmap2 != null) {
                    InterfaceC913700Zm9 interfaceC913700Zm92 = interfaceC913700Zm9;
                    C913570Zlw c913570Zlw = new C913570Zlw(new JSONObject(), packageInfo, task.e);
                    if (interfaceC913700Zm92 != null) {
                        interfaceC913700Zm92.LJIILL(task.a, bitmap2, c913570Zlw, error);
                    }
                }
                C436820Gxp c436820Gxp = this.a;
                if (c436820Gxp != null) {
                    c436820Gxp.LIZIZ();
                }
            }

            @Override // X.InterfaceC913690Zm8
            public final void LIZIZ(AbstractC913640Zm3 task, JSONObject result, AlgorithmPackageInfo packageInfo) {
                Intrinsics.checkNotNullParameter(task, "task");
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(packageInfo, "packageInfo");
                Bitmap bitmap2 = task.c;
                if (bitmap2 != null) {
                    InterfaceC913700Zm9 interfaceC913700Zm92 = interfaceC913700Zm9;
                    C913570Zlw c913570Zlw = new C913570Zlw(result, packageInfo, task.e);
                    if (interfaceC913700Zm92 != null) {
                        interfaceC913700Zm92.LJIIIIZZ(task.a, bitmap2, c913570Zlw);
                    }
                }
                C436820Gxp c436820Gxp = this.a;
                if (c436820Gxp != null) {
                    c436820Gxp.LIZIZ();
                }
            }
        };
        if (this.a == null) {
            this.a = new C436820Gxp(LIZIZ().LIZ, LIZIZ().LIZIZ);
        }
        InterfaceRunnableC436830Gxq interfaceRunnableC436830GxqLJFF = LJFF(this.b.getAndIncrement(), bitmap, r3, bArr);
        Integer numValueOf2 = null;
        try {
            C436820Gxp c436820Gxp = this.a;
            if (c436820Gxp != null) {
                c436820Gxp.LIZ(interfaceRunnableC436830GxqLJFF);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("id= ");
            sb.append(interfaceRunnableC436830GxqLJFF.ao());
            sb.append(", task add success, queue len = ");
            C436820Gxp c436820Gxp2 = this.a;
            if (c436820Gxp2 != null) {
                numValueOf = Integer.valueOf(((LinkedBlockingQueue) c436820Gxp2.LIZIZ).size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            StringBuilderCache.release(sb);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.vis.con91", "det1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("id= ");
            sb2.append(interfaceRunnableC436830GxqLJFF.ao());
            sb2.append(", task add failed, queue len= ");
            C436820Gxp c436820Gxp3 = this.a;
            if (c436820Gxp3 != null) {
                numValueOf2 = Integer.valueOf(((LinkedBlockingQueue) c436820Gxp3.LIZIZ).size());
            }
            sb2.append(numValueOf2);
            StringBuilderCache.release(sb2);
            return false;
        }
    }
}
