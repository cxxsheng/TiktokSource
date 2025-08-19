package X;

import android.content.Context;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.path.PathUtil;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Iqp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483440Iqp {
    public final String LIZ;
    public final File LIZIZ;
    public final AtomicInteger LIZJ;

    public final boolean LIZIZ(Context context) {
        try {
            return this.LIZIZ.renameTo(new File(PathUtil.getUserDir(context), this.LIZ));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.tra.min147", "tra3mglustbdpus", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniGameUserDirTransferManager", "rename fail, catch exception", e);
            return false;
        }
    }

    public final synchronized void LIZ(Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this.LIZJ.compareAndSet(0, 1)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("task of appId:");
            sb.append(this.LIZ);
            sb.append(" has executed, return");
            BdpLogger.i("MiniGameUserDirTransferManager", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("execute task of appId:");
        sb2.append(this.LIZ);
        sb2.append(" begin");
        BdpLogger.i("MiniGameUserDirTransferManager", StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zLIZIZ = LIZIZ(context);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        AtomicInteger atomicInteger = this.LIZJ;
        if (zLIZIZ) {
            i = 2;
        } else {
            i = 3;
        }
        if (atomicInteger.compareAndSet(1, i)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("execute task of appId:");
            sb3.append(this.LIZ);
            sb3.append(" finish, result=");
            sb3.append(zLIZIZ);
            sb3.append(", cost=");
            sb3.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
            sb3.append("ms");
            BdpLogger.i("MiniGameUserDirTransferManager", StringBuilderCache.release(sb3));
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("set result of appId:");
        sb4.append(this.LIZ);
        sb4.append(" more than once!");
        throw new IllegalStateException(StringBuilderCache.release(sb4));
    }

    public C483440Iqp(String appId, File originDir) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(originDir, "originDir");
        this.LIZ = appId;
        this.LIZIZ = originDir;
        this.LIZJ = new AtomicInteger(0);
    }
}
