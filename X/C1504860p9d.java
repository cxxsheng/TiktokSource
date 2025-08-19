package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p9d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1504860p9d {
    public static C1504730p9Q LIZ(XBridgeMethod bridgeMethod, XContextProviderFactory xBridgeContextProviderFactory, ContextProviderFactory bulletContextProviderFactory, List list, boolean z, int i) {
        boolean z2 = z;
        List processors = list;
        if ((i & 8) != 0) {
            processors = CollectionsKt__CollectionsKt.emptyList();
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(bridgeMethod, "bridgeMethod");
        Intrinsics.checkNotNullParameter(xBridgeContextProviderFactory, "xBridgeContextProviderFactory");
        Intrinsics.checkNotNullParameter(bulletContextProviderFactory, "bulletContextProviderFactory");
        Intrinsics.checkNotNullParameter(processors, "processors");
        return new C1504730p9Q(bulletContextProviderFactory, bridgeMethod, xBridgeContextProviderFactory, processors, z2);
    }
}
