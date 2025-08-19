package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fbp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C397700Fbp {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(List secUidList, final Function0 finishCallback) {
        Intrinsics.checkNotNullParameter(secUidList, "secUidList");
        Intrinsics.checkNotNullParameter(finishCallback, "finishCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getGroupMemberActiveStatus secUidList: ");
        sb.append(((ArrayList) secUidList).size());
        IMLog.LIZIZ("CallingInviteFriendCommon", StringBuilderCache.release(sb));
        if (!UserActiveStatusManager.LJIL()) {
            CrashlyticsWrapper.log("CallingInviteFriendCommon", "getGroupMemberActiveStatus() config disabled");
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = secUidList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str != null) {
                linkedHashSet.add(C1724860usT.LIZIZ(str));
            }
        }
        UserActiveStatusManager.LJII(UserActiveFetchScene.VOIP, linkedHashSet, new InterfaceC1854380yFN() { // from class: X.0FZ4
            @Override // X.InterfaceC1854380yFN
            public final void ML(Throwable th) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("GroupMemberVideoChatViewModel onUserActiveStatusFetchError: ");
                sb2.append(th.getMessage());
                CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
                finishCallback.invoke();
            }

            @Override // X.InterfaceC1854380yFN
            public final void bF(C1733480v6N fetchedResult) {
                Intrinsics.checkNotNullParameter(fetchedResult, "fetchedResult");
                GroupMemberManager.LJ.clear();
                for (Map.Entry<String, Long> entry : fetchedResult.LIZ.entrySet()) {
                    if (UserActiveStatusManager.LJJIFFI(entry.getValue().longValue()).getFirst().booleanValue()) {
                        GroupMemberManager.LJ.add(entry.getKey());
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onUserActiveStatusFetched: [");
                sb2.append(fetchedResult.LIZ.size());
                sb2.append("], activeMember: ");
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                sb2.append(GroupMemberManager.LJ.size());
                IMLog.LIZIZ("CallingInviteFriendCommon", StringBuilderCache.release(sb2));
                ConcurrentHashMap<String, Long> concurrentHashMap = fetchedResult.LIZ;
                Intrinsics.checkNotNullParameter(concurrentHashMap, "<set-?>");
                GroupMemberManager.LJFF = concurrentHashMap;
                finishCallback.invoke();
            }
        }, false);
    }
}
