package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FdO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public class C398670FdO {
    public final List<InterfaceC393770FPg> LIZ = CollectionsKt__CollectionsKt.arrayListOf(new C398690FdQ());

    public final void LIZ(String eventName, String str, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        HashMap<String, String> map2 = new HashMap<>(map);
        Iterator<InterfaceC393770FPg> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(str, map2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(eventName);
        sb.append(", conversationId = ");
        sb.append(str);
        sb.append(", uploadMap=");
        sb.append(map2);
        IMLog.i(StringBuilderCache.release(sb));
        C1866710yZG.LJFF(eventName, map2);
    }
}
