package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.property.ToolFixSCSaveInstanceAnr;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.large.transaction.KevaDiskCache;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0zOX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898500zOX {
    public static final KevaDiskCache LIZ = new KevaDiskCache();
    public static final CopyOnWriteArrayList<Runnable> LIZIZ = new CopyOnWriteArrayList<>();
    public static final ExecutorService LIZJ = ThreadPoolHelper.getIOExecutor();
    public static CountDownLatch LIZLLL = new CountDownLatch(1);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, byte[]] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, byte[]] */
    public static void LIZ(final String uuid, final String verifyId, final Bundle bundle) {
        final Runnable runnable = null;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(verifyId, "verifyId");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new byte[0];
        if (ToolFixSCSaveInstanceAnr.LIZ() != 2) {
            objectRef.element = C1898520zOZ.LIZIZ(bundle);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SceneLargeTransaction toBytes begin, ");
            sb.append(ToolFixSCSaveInstanceAnr.LIZ());
            ToolsLogUtil.LIZLLL(StringBuilderCache.release(sb));
            if (((byte[]) objectRef.element).length == 0) {
                return;
            }
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Runnable runnable2 = new Runnable() { // from class: X.0zOW
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r0v18, types: [T, byte[]] */
            @Override // java.lang.Runnable
            public final void run() {
                if (ToolFixSCSaveInstanceAnr.LIZ() == 2) {
                    objectRef.element = C1898520zOZ.LIZIZ(bundle);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SceneLargeTransaction toBytes begin, ");
                    sb2.append(ToolFixSCSaveInstanceAnr.LIZ());
                    ToolsLogUtil.LIZLLL(StringBuilderCache.release(sb2));
                    if (objectRef.element.length == 0) {
                        return;
                    }
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("SceneLargeTransaction write disk begin uuid: ");
                sb3.append(uuid);
                ToolsLogUtil.LIZLLL(StringBuilderCache.release(sb3));
                String str = verifyId;
                String str2 = uuid;
                Ref.ObjectRef<byte[]> objectRef2 = objectRef;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                KevaDiskCache kevaDiskCache = C1898500zOX.LIZ;
                kevaDiskCache.LJ(str, false);
                kevaDiskCache.LIZ(str2, true, objectRef2.element);
                kevaDiskCache.LJ(str, true);
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
                Runnable runnable3 = runnable;
                if (runnable3 != null) {
                    runnable3.run();
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("SceneLargeTransaction write disk finish uuid: ");
                sb4.append(uuid);
                sb4.append(", execute cost ");
                sb4.append(jCurrentTimeMillis4);
                sb4.append(" ms, actual execute cost ");
                sb4.append(jCurrentTimeMillis3);
                sb4.append(" ms");
                ToolsLogUtil.LIZLLL(StringBuilderCache.release(sb4));
                CopyOnWriteArrayList<Runnable> copyOnWriteArrayList = C1898500zOX.LIZIZ;
                copyOnWriteArrayList.remove(this);
                if (copyOnWriteArrayList.isEmpty()) {
                    C1898500zOX.LIZLLL.countDown();
                }
            }
        };
        if (LIZLLL.getCount() == 0) {
            LIZLLL = new CountDownLatch(1);
        }
        LIZIZ.add(runnable2);
        LIZJ.execute(runnable2);
        if (!AppMonitor.INSTANCE.isAppBackground()) {
            return;
        }
        try {
            LIZLLL.await(2000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.lar5.tra17.SceneLargeTransaction", "writeBundleToDiskAsync", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
