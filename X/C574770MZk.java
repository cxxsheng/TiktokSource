package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.abtest.IMShareMergeBulletOpenPathSetting;
import com.ss.android.ugc.aweme.im.business.sharemergepage.OpenPathItem;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeOpenPath;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeSession;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MZk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574770MZk {
    public static ShareMergeOpenPath LIZ(Message msg, SessionInfo sessionInfo) {
        ShareMergeSession shareMergeSession;
        ShareMergeOpenPath openPath;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (sessionInfo == null || !((Boolean) IMShareMergeBulletOpenPathSetting.LIZ.getValue()).booleanValue()) {
            return null;
        }
        try {
            if (sessionInfo.isShareMerge()) {
                if (!(sessionInfo instanceof ShareMergeSession) || (shareMergeSession = (ShareMergeSession) sessionInfo) == null || (openPath = shareMergeSession.getOpenPath()) == null) {
                    return null;
                }
                ShareMergeOpenPath shareMergeOpenPathCopy = openPath.copy(new ArrayList<>(openPath.getList()));
                shareMergeOpenPathCopy.getList().add(new OpenPathItem(String.valueOf(msg.getMsgId()), String.valueOf(msg.getConversationShortId()), msg.getConversationType()));
                return shareMergeOpenPathCopy;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(new OpenPathItem(String.valueOf(msg.getMsgId()), String.valueOf(msg.getConversationShortId()), msg.getConversationType()));
            return new ShareMergeOpenPath(arrayList);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.sharemergepage.ShareMergeOpenPath$Companion", "obt", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
