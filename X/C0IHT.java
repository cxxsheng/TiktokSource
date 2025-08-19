package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0IHT, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IHT {
    public static final C0IHT LIZIZ = new C0IHT();
    public final List<C0IHU> LIZ = new ArrayList();

    public final void LIZ(Thread thread, Throwable th, C0IHW c0ihw, final boolean z) {
        try {
            List<C0IHU> list = this.LIZ;
            final String simpleName = c0ihw.getClass().getSimpleName();
            final String name = thread.getName();
            final String simpleName2 = th.getClass().getSimpleName();
            ((ArrayList) list).add(new Object(simpleName, name, z, simpleName2) { // from class: X.0IHU
                public final String LIZ;
                public final String LIZIZ;
                public final boolean LIZJ;
                public final String LIZLLL;

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Data{mPluginName='");
                    sb.append(this.LIZ);
                    sb.append('\'');
                    sb.append(", mThreadName='");
                    sb.append(this.LIZIZ);
                    sb.append('\'');
                    sb.append(", mResult=");
                    sb.append(this.LIZJ);
                    sb.append(", mException='");
                    sb.append(this.LIZLLL);
                    sb.append('\'');
                    sb.append('}');
                    return StringBuilderCache.release(sb);
                }

                {
                    this.LIZ = simpleName;
                    this.LIZIZ = name;
                    this.LIZJ = z;
                    this.LIZLLL = simpleName2;
                }
            });
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.pla.god.com.ConsumerResultFollower", "addAnalysisResult", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
