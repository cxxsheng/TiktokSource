package X;

import android.content.Context;
import android.os.Debug;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.im.sdk.monitor.IMMemoryMonitorAB;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0yYk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1866390yYk {
    public static final HashSet<String> LIZ = new HashSet<>();
    public static PthreadTimer LIZIZ;
    public static String LIZJ;

    static {
        new HashMap();
    }

    public static void LIZ(final Context context, final String pageTag, final String str) {
        PthreadTimer pthreadTimer;
        Intrinsics.checkNotNullParameter(pageTag, "pageTag");
        if (Intrinsics.areEqual(LIZJ, pageTag) && LIZIZ != null) {
            return;
        }
        PthreadTimer pthreadTimer2 = LIZIZ;
        if (pthreadTimer2 != null) {
            pthreadTimer2.cancel();
        }
        LIZJ = pageTag;
        final C1866420yYn c1866420yYn = (C1866420yYn) IMMemoryMonitorAB.LIZIZ.getValue();
        if (c1866420yYn != null && c1866420yYn.LIZ() && new Random().nextFloat() <= c1866420yYn.LJ()) {
            final Ref.IntRef intRef = new Ref.IntRef();
            final PthreadTimer pthreadTimer3 = new PthreadTimer("ImPageMemoryMonitor");
            final HashSet hashSet = new HashSet();
            hashSet.addAll(LIZ);
            long j = 1000;
            pthreadTimer = pthreadTimer3;
            pthreadTimer.schedule(new TransmitTimerTask() { // from class: X.0yYo
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        LIZ();
                    } finally {
                        StackCarrier.restore(this);
                    }
                }

                public final void LIZ() {
                    if (intRef.element >= c1866420yYn.LIZLLL()) {
                        pthreadTimer3.cancel();
                        Intrinsics.areEqual(PlatformAbility.LIZIZ.getApplication().getChannel(), "local_test");
                        return;
                    }
                    HashSet<String> hashSet2 = C1866390yYk.LIZ;
                    if (!hashSet2.contains(pageTag)) {
                        hashSet2.add(pageTag);
                    }
                    Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
                    Debug.getMemoryInfo(memoryInfo);
                    C1289540jYL c1289540jYL = new C1289540jYL();
                    c1289540jYL.LIZIZ("is_background", String.valueOf(!ActivityLifeObserver.getInstance().isForeground()));
                    c1289540jYL.LIZIZ("collect_time_point", String.valueOf((c1866420yYn.LJFF() + (intRef.element * c1866420yYn.LIZIZ())) * 1000));
                    c1289540jYL.LIZIZ("memory_info", ActivityLifeObserver.getInstance().getTopActivityClassName());
                    c1289540jYL.LIZIZ("gc_collect_time", Debug.getRuntimeStat("art.gc.gc-time"));
                    c1289540jYL.LIZIZ("process_name", ToolUtils.getCurProcessName(context));
                    c1289540jYL.LIZIZ("scene_tag", pageTag);
                    c1289540jYL.LIZ(Boolean.valueOf(!hashSet.contains(pageTag)), "is_first");
                    int iLIZJ = c1866420yYn.LIZJ();
                    if (iLIZJ >= 0) {
                        int i = 0;
                        while (true) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("memory_type_");
                            sb.append(i);
                            c1289540jYL.LIZ(Long.valueOf(PlatformAbility.LIZIZ.getPerfOpt().LJJIIJZLJL(i, memoryInfo)), StringBuilderCache.release(sb));
                            if (i == iLIZJ) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
                    if (conversationLJII != null) {
                        for (Map.Entry entry : C1717280ugF.LJ(conversationLJII).entrySet()) {
                            c1289540jYL.LIZIZ((String) entry.getKey(), (String) entry.getValue());
                        }
                    }
                    C1866710yZG.LJI("im_page_memory_info", c1289540jYL.LIZJ());
                    Intrinsics.areEqual(PlatformAbility.LIZIZ.getApplication().getChannel(), "local_test");
                    intRef.element++;
                }
            }, c1866420yYn.LJFF() * j, c1866420yYn.LIZIZ() * j);
        } else {
            pthreadTimer = null;
        }
        LIZIZ = pthreadTimer;
    }
}
