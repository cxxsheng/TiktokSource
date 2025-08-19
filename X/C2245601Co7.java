package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.ColdLaunchFriendsOnlinePushContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Co7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2245601Co7 {
    public static ColdLaunchFriendsOnlinePushContent LIZ(InnerPushMessage message) {
        List listSplit$default;
        List<String> mutableList;
        List<String> mutableList2;
        List listSplit$default2;
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent = (ColdLaunchFriendsOnlinePushContent) GsonUtil.LJ(ColdLaunchFriendsOnlinePushContent.class, message.getExtraStr());
            if (coldLaunchFriendsOnlinePushContent != null) {
                coldLaunchFriendsOnlinePushContent.setInnerPushMessage(message);
                String secUidListStr = coldLaunchFriendsOnlinePushContent.getSecUidListStr();
                if (secUidListStr == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) secUidListStr, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null) {
                    mutableList = null;
                } else {
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listSplit$default);
                }
                coldLaunchFriendsOnlinePushContent.setSecUidList(mutableList);
                String avatarUrlListStr = coldLaunchFriendsOnlinePushContent.getAvatarUrlListStr();
                if (avatarUrlListStr != null && (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) avatarUrlListStr, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                    mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) listSplit$default2);
                } else {
                    mutableList2 = null;
                }
                coldLaunchFriendsOnlinePushContent.setAvatarUrlList(mutableList2);
                coldLaunchFriendsOnlinePushContent.setTitle(message.getTitle());
                coldLaunchFriendsOnlinePushContent.setText(message.getText());
                return coldLaunchFriendsOnlinePushContent;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.fri1.col70", "obtcon2", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ColdLaunchFriendsOnlinePushContent error ");
            sb.append(e);
            IMLog.i("notify_online_friends", StringBuilderCache.release(sb));
        }
        return null;
    }
}
