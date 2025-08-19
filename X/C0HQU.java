package X;

import android.util.Log;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;

/* renamed from: X.0HQU, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HQU {
    public final List<C0HQT> LIZ;
    public final int LIZIZ;
    public final C0HQR LIZJ;

    public final C0HO1 LIZ(C0HQR c0hqr) {
        try {
            if (this.LIZIZ < this.LIZ.size()) {
                return this.LIZ.get(this.LIZIZ).LIZ(new C0HQU(this.LIZ, this.LIZIZ + 1, c0hqr));
            }
            String str = c0hqr.LIZ;
            Pair<Integer, String> pair = C0HO2.LIZ;
            return new C0HO1(((Integer) pair.first).intValue(), str, (String) pair.second, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.n.im.ChainImpl", "pr", "java/lang/Exception", ProfileManager.VERSION);
            C0I5G.LIZ().LIZ.LJI = e;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("请求异常：");
            sb.append(Log.getStackTraceString(e));
            C0HQY.LIZ("[network] ", StringBuilderCache.release(sb));
            return C0HO1.LIZIZ(e);
        }
    }

    public C0HQU(List<C0HQT> list, int i, C0HQR c0hqr) {
        this.LIZ = list;
        this.LIZIZ = i;
        this.LIZJ = c0hqr;
    }
}
