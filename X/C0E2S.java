package X;

import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E2S, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E2S {
    public static final void LIZIZ(List<? extends C0E2U> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((C0E2U) obj).LIZ = (C0E2U) CollectionsKt___CollectionsKt.getOrNull(list, i2);
            i = i2;
        }
        C0E2U c0e2u = (C0E2U) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        if (c0e2u != null) {
            c0e2u.LIZ(null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0E2T] */
    public static final C0E2T LIZ(final String taskName, final Function2 action) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(action, "action");
        return new C0E2U() { // from class: X.0E2T
            @Override // X.C0E2U
            public final void LIZ(DownLinkDataResponse downLinkDataResponse) {
                Lazy lazy = OrderCommonLog.LIZ;
                OrderCommonLog.LIZ("OrderCommonBaseTask", new ALambdaS105S1000000_7(taskName, 68));
                action.invoke(this.LIZ, downLinkDataResponse);
            }
        };
    }
}
