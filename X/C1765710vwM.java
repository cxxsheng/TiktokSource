package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonLLog;
import com.lynx.canvas.PluginLoaderWrapper;
import java.lang.ref.WeakReference;

/* renamed from: X.0vwM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1765710vwM {
    public long LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ WeakReference LIZJ;
    public final /* synthetic */ AbstractC1765700vwL LIZLLL;

    public final void LIZ(boolean z, String str) {
        String str2 = str;
        long j = this.LIZ;
        if (j == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loading plugin ");
            sb.append(this.LIZIZ);
            sb.append(" callback more than once. ");
            KryptonLLog.e("PluginLoaderWrapper", StringBuilderCache.release(sb));
            return;
        }
        this.LIZ = 0L;
        KryptonApp kryptonApp = (KryptonApp) this.LIZJ.get();
        if (kryptonApp == null) {
            KryptonLLog.i("PluginLoaderWrapper", "app has been released");
            return;
        }
        if (z) {
            String strLIZIZ = this.LIZLLL.LIZIZ(this.LIZIZ);
            boolean zLIZ = PluginLoaderWrapper.LIZ(kryptonApp, this.LIZIZ, strLIZIZ);
            if (!zLIZ) {
                str2 = "post load plugin failed";
            }
            if (zLIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loading plugin ");
                sb2.append(this.LIZIZ);
                sb2.append(" success, path:");
                sb2.append(strLIZIZ);
                KryptonLLog.i("PluginLoaderWrapper", StringBuilderCache.release(sb2));
                PluginLoaderWrapper.nativeOnFinishCallback(j, this.LIZIZ, true, "success", strLIZIZ);
                return;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("loading plugin ");
        sb3.append(this.LIZIZ);
        sb3.append(" error :");
        sb3.append(str2);
        KryptonLLog.e("PluginLoaderWrapper", StringBuilderCache.release(sb3));
        PluginLoaderWrapper.nativeOnFinishCallback(j, this.LIZIZ, false, str2, "");
    }

    public C1765710vwM(long j, String str, WeakReference weakReference, AbstractC1765700vwL abstractC1765700vwL) {
        this.LIZIZ = str;
        this.LIZJ = weakReference;
        this.LIZLLL = abstractC1765700vwL;
        this.LIZ = j;
    }
}
