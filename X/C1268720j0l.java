package X;

import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.jato.threads.ThreadCore;
import com.bytedance.common.jato.threads.ThreadInfo;
import com.ss.android.ugc.aweme.ab.BaseThreadConfig;
import com.ss.android.ugc.aweme.legoImp.task.JatoOptTask;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0j0l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268720j0l {
    public static int LIZIZ() {
        return JatoOptTask.b.getValue().intValue();
    }

    public static int LIZJ() {
        if (JatoOptTask.a != -1) {
            return JatoOptTask.a;
        }
        ThreadInfo[] allThreadInfo = ThreadCore.getAllThreadInfo(false);
        if (allThreadInfo != null && allThreadInfo.length != 0) {
            Iterator it = ArrayIteratorKt.iterator(allThreadInfo);
            while (it.hasNext()) {
                ThreadInfo threadInfo = (ThreadInfo) it.next();
                if (StringsKt__StringsJVMKt.equals("RenderThread", threadInfo.getThreadName(), true)) {
                    JatoOptTask.a = threadInfo.getTid();
                    return threadInfo.getTid();
                }
            }
            return JatoOptTask.a;
        }
        return JatoOptTask.a;
    }

    public static void LIZ(final int i, final BaseThreadConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (i < 0) {
            return;
        }
        if (config.LJI()) {
            JatoXL.bindBigCore(i);
        }
        if (config.LJFF()) {
            JatoXL.setPriority(i, config.LJ());
        }
        if (((Boolean) config.LJII.getValue()).booleanValue()) {
            Task.delay(12000L).continueWith(new Continuation() { // from class: X.0f4j
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    if (config.LJFF() && config.LIZLLL()) {
                        JatoXL.resetPriority(i);
                    }
                    if (config.LJI() && config.LIZJ()) {
                        JatoXL.resetCoreBind(i);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
