package X;

import android.util.LruCache;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCollectsContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MC4, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MC4 {
    public static boolean LIZ(Message message, BaseContent baseContent) {
        ShareCollectsContent shareCollectsContent;
        Long collectsId;
        Intrinsics.checkNotNullParameter(message, "message");
        if (baseContent instanceof ShareCollectsContent) {
            shareCollectsContent = (ShareCollectsContent) baseContent;
        } else {
            shareCollectsContent = null;
        }
        if (shareCollectsContent != null) {
            LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
            if (message.getMsgType() == 102 && ((collectsId = shareCollectsContent.getCollectsId()) == null || collectsId.longValue() != -1)) {
                if (C0MC5.LIZ.get(shareCollectsContent.getCollectsId()) == null) {
                    String strLJIIIZ = C1729600v07.LJIIIZ(message);
                    if (strLJIIIZ == null) {
                        strLJIIIZ = "0";
                    }
                    return Intrinsics.areEqual(strLJIIIZ, "0");
                }
                C0MC3.LIZ(null);
                throw null;
            }
        }
        return false;
    }
}
