package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.sharemergepage.CopyInlineRequestShareMergeDataManager;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Miz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580500Miz {
    public static final ShareMergeDataManager LIZ(Message originMsg) {
        Intrinsics.checkNotNullParameter(originMsg, "originMsg");
        if (C580520Mj1.LIZIZ) {
            Object contentObj = originMsg.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(originMsg, true);
            }
            if (!(contentObj instanceof ShareMergeContent)) {
                contentObj = null;
            }
            ShareMergeContent shareMergeContent = (ShareMergeContent) contentObj;
            if (shareMergeContent != null && shareMergeContent.isCopy()) {
                return new CopyInlineRequestShareMergeDataManager(originMsg);
            }
            return new ShareMergeDataManager(originMsg);
        }
        return new ShareMergeDataManager(originMsg);
    }
}
