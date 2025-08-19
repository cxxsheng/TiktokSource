package X;

import android.util.SparseArray;
import com.bytedance.im.core.model.IMessageFilter;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yZL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1866760yZL implements IMessageFilter {
    public static final C1866760yZL LIZ = new C1866760yZL();

    @Override // com.bytedance.im.core.model.IMessageFilter
    public final boolean filter(Message message) {
        int type;
        IMessageFilter iMessageFilter;
        boolean z;
        IMessageFilter iMessageFilter2;
        IMessageFilter iMessageFilter3;
        if (message == null || message.getContent() == null) {
            return true;
        }
        int msgType = message.getMsgType();
        BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
        if (baseContentLJLIL != null) {
            type = baseContentLJLIL.getType();
        } else {
            type = -1;
        }
        SparseArray<SparseArray<IMessageFilter>> sparseArray = C1866740yZJ.LIZIZ;
        SparseArray<IMessageFilter> sparseArray2 = sparseArray.get(msgType);
        IMessageFilter iMessageFilter4 = null;
        if (sparseArray2 != null) {
            iMessageFilter = sparseArray2.get(type);
        } else {
            iMessageFilter = null;
        }
        boolean z2 = false;
        if (iMessageFilter != null) {
            z = true;
            SparseArray<IMessageFilter> sparseArray3 = sparseArray.get(msgType);
            if (sparseArray3 != null) {
                iMessageFilter3 = sparseArray3.get(type);
            } else {
                iMessageFilter3 = null;
            }
            if (iMessageFilter3 instanceof C1866820yZR) {
                SparseArray<IMessageFilter> sparseArray4 = sparseArray.get(msgType);
                if (sparseArray4 != null) {
                    iMessageFilter4 = sparseArray4.get(type);
                }
                Intrinsics.checkNotNull(iMessageFilter4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.messagefilter.GroupOwnerLiveNotfloatCustomFilter");
                return ((C1866820yZR) iMessageFilter4).filter(message);
            }
        } else {
            z = false;
        }
        HashSet<Integer> hashSet = C1866740yZJ.LIZ.get(msgType);
        if (hashSet != null && hashSet.contains(Integer.valueOf(type))) {
            z2 = true;
        }
        boolean z3 = !z2;
        if (!z3 && z) {
            SparseArray<IMessageFilter> sparseArray5 = sparseArray.get(msgType);
            if (sparseArray5 == null || (iMessageFilter2 = sparseArray5.get(type)) == null) {
                return true;
            }
            return iMessageFilter2.filter(message);
        }
        return z3;
    }
}
