package X;

import android.util.SparseArray;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.IMessageFilter;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.IMExtFilterHintEnable;
import com.ss.android.ugc.aweme.im.sdk.abtest.HintMessageFilterSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vdf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754120vdf implements IMessageFilter {
    public static final C1754120vdf LIZ = new C1754120vdf();

    @Override // com.bytedance.im.core.model.IMessageFilter
    public final boolean filter(Message message) {
        int type;
        boolean z;
        IMessageFilter iMessageFilter;
        Map<String, String> ext;
        Map<String, String> ext2;
        String str = null;
        boolean z2 = false;
        if (((Boolean) IMExtFilterHintEnable.LIZ.getValue()).booleanValue() && message != null && (ext = message.getExt()) != null && ext.get("a:msg_not_hint") != null) {
            if (message != null && (ext2 = message.getExt()) != null) {
                str = ext2.get("a:msg_not_hint");
            }
            if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                return false;
            }
        }
        if (((Boolean) HintMessageFilterSettings.LIZ.getValue()).booleanValue()) {
            if (message == null || message.isDeleted() || message.getSvrStatus() != 0) {
                return false;
            }
        } else {
            if (message != null) {
            }
            return true;
        }
        if (message.getContent() != null) {
            int msgType = message.getMsgType();
            BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
            if (baseContentLJLIL != null) {
                type = baseContentLJLIL.getType();
            } else {
                type = -1;
            }
            SparseArray<SparseArray<IMessageFilter>> sparseArray = C1754110vde.LIZIZ;
            SparseArray<IMessageFilter> sparseArray2 = sparseArray.get(msgType);
            if (sparseArray2 != null && sparseArray2.get(type) != null) {
                z = true;
            } else {
                z = false;
            }
            HashSet<Integer> hashSet = C1754110vde.LIZ.get(msgType);
            if (hashSet != null && hashSet.contains(Integer.valueOf(type))) {
                z2 = true;
            }
            boolean z3 = !z2;
            if (!z3 && z) {
                SparseArray<IMessageFilter> sparseArray3 = sparseArray.get(msgType);
                if (sparseArray3 == null || (iMessageFilter = sparseArray3.get(type)) == null) {
                    return true;
                }
                return iMessageFilter.filter(message);
            }
            return z3;
        }
        return true;
    }
}
