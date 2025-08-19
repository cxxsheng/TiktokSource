package X;

import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.model.RangeList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ei1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C376060Ei1 extends AbstractC376080Ei3 {
    public static final C376060Ei1 LIZIZ = new C376060Ei1();

    public final C376070Ei2 LIZ(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) C20433614qh.LJIJJLI().getConversationAllMessage(cid));
        RangeList rangeList = SDKManager.o.getIIMUtilService().getLeakMsgRepairedRangeStore().get(cid);
        Intrinsics.checkNotNull(rangeList);
        return new C376070Ei2(mutableList, rangeList);
    }
}
