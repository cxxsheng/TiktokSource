package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06tB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1791406tB {
    public static void LIZ(String startInfo, List list) {
        Intrinsics.checkNotNullParameter(startInfo, "startInfo");
        Intrinsics.checkNotNullParameter(list, "list");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(startInfo);
        sb.append(" [");
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC1792606tN interfaceC1792606tN = (InterfaceC1792606tN) it.next();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(interfaceC1792606tN.debugName());
            sb3.append(' ');
            sb2.append(StringBuilderCache.release(sb3));
        }
        sb2.append("]");
        ALogger.i("MorePanelDataManager", sb2.toString());
    }
}
