package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.logbook.tessa.RouterTessaManager;
import com.bytedance.squirtle.security.logbook.tessa.data.RouterTessa;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iJu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242150iJu {
    public static final C1242150iJu LIZIZ = new C1242150iJu();
    public static final ConcurrentLinkedQueue<C1242140iJt> LIZ = new ConcurrentLinkedQueue<>();

    public final synchronized void LIZ() {
        AtomicInteger atomicInteger = ThreadUtils.LIZ;
        ThreadUtils.LIZLLL(new Runnable() { // from class: X.0iJn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ConcurrentLinkedQueue<C1242140iJt> concurrentLinkedQueue = C1242150iJu.LIZ;
                ArrayList arrayList = new ArrayList();
                Iterator<C1242140iJt> it = concurrentLinkedQueue.iterator();
                while (it.hasNext()) {
                    C1242140iJt next = it.next();
                    if (next.LIZJ().LIZ == RouterTessa.TessaStatus.Dirty) {
                        arrayList.add(next);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C1242140iJt c1242140iJt = (C1242140iJt) it2.next();
                    String strLIZIZ = c1242140iJt.LIZIZ();
                    Map<String, RouterTessa> map = RouterTessaManager.LIZ;
                    String content = GsonProtectorUtils.toJson((Gson) RouterTessaManager.LJI.getValue(), c1242140iJt);
                    C1242180iJx c1242180iJx = C1242180iJx.LIZIZ;
                    Intrinsics.checkExpressionValueIsNotNull(content, "content");
                    ((InterfaceC1241000iI3) c1242180iJx.LIZ.getValue()).LIZJ(strLIZIZ, content);
                    c1242140iJt.LIZJ().LIZ = RouterTessa.TessaStatus.Clean;
                }
            }
        });
    }

    static {
        AtomicInteger atomicInteger = ThreadUtils.LIZ;
        ThreadUtils.LIZJ(new Runnable() { // from class: X.0iJm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                for (Map.Entry<String, String> entry : C1242180iJx.LIZIZ.LIZ().entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    try {
                        Map<String, RouterTessa> map = RouterTessaManager.LIZ;
                        C1242140iJt c1242140iJt = (C1242140iJt) ((Gson) RouterTessaManager.LJI.getValue()).fromJson(value, C1242140iJt.class);
                        c1242140iJt.LIZLLL(key);
                        ThreadUtils.LIZLLL(new RunnableC1242160iJv(c1242140iJt));
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.logbook.tessa.TessaSnapshotManager$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                ((InterfaceC1241000iI3) C1242180iJx.LIZIZ.LIZ.getValue()).clear();
            }
        });
    }
}
