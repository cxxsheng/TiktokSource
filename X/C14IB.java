package X;

import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.InsertBizType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.14IB, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14IB {
    public static final ConcurrentHashMap<InsertBizType, C14ID> LIZ = new ConcurrentHashMap<>();
    public static final List<C14IF> LIZIZ = new ArrayList();

    public static void LIZ(C14IC task) {
        Intrinsics.checkNotNullParameter(task, "task");
        LIZ.put(task.LIZ, task);
        Iterator it = ((ArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            ((C14IF) it.next()).LJ();
        }
    }

    public static void LIZIZ(C14IC task, String str) {
        Intrinsics.checkNotNullParameter(task, "task");
        ConcurrentHashMap<InsertBizType, C14ID> concurrentHashMap = LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<InsertBizType, C14ID> entry : concurrentHashMap.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue(), task)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            C14ID c14idRemove = LIZ.remove(it.next());
            if (str == null || !(!StringsKt__StringsKt.isBlank(str)) || (c14idRemove instanceof C14IC)) {
            }
        }
    }
}
