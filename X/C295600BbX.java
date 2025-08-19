package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IListSearchUser;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BbX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295600BbX {
    public static final Map<String, LinkedList<IListSearchUser>> LIZ = new LinkedHashMap();

    public static void LIZ(IListSearchUser user) {
        String idString;
        String idString2;
        Intrinsics.checkNotNullParameter(user, "user");
        IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
        if (iMiddlewareUserCenterUser != null) {
            String currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
            boolean z = true;
            if (currentUserIdStr != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(currentUserIdStr)) {
                Map<String, LinkedList<IListSearchUser>> map = LIZ;
                LinkedList<IListSearchUser> linkedList = (LinkedList) ((LinkedHashMap) map).get(currentUserIdStr);
                if (linkedList == null) {
                    linkedList = new LinkedList<>();
                    ALogger.i("SearchUserHistoryStore", "anchorId add new");
                    map.put(currentUserIdStr, linkedList);
                }
                if (linkedList.size() == 50) {
                    linkedList.removeLast();
                }
                Iterator<IListSearchUser> it = linkedList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    IListSearchUser next = it.next();
                    IBaseUser user2 = next.getUser();
                    if (user2 != null) {
                        idString = user2.getIdString();
                    } else {
                        idString = null;
                    }
                    IBaseUser user3 = user.getUser();
                    if (user3 != null) {
                        idString2 = user3.getIdString();
                    } else {
                        idString2 = null;
                    }
                    if (Intrinsics.areEqual(idString, idString2)) {
                        if (next != null) {
                            z = false;
                        }
                    }
                }
                IListSearchUser iListSearchUser = (IListSearchUser) C21248617yr.LIZLLL(IListSearchUser.class);
                iListSearchUser.setSearchType(2);
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) C21248617yr.LIZLLL(ILinkPlayerInfoBridge.class);
                iLinkPlayerInfoBridge.setUser(user.getUser());
                iListSearchUser.setInviteInfo(iLinkPlayerInfoBridge);
                if (z) {
                    linkedList.add(0, iListSearchUser);
                }
            }
        }
    }
}
