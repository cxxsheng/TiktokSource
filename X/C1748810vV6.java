package X;

import com.bd.im.model.group.tag.UserTag;
import com.bd.im.model.group.tag.UserTagLevel;
import com.bd.im.model.group.tag.UserTagModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vV6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748810vV6 {
    public static void LIZ(String enterFrom, Map map, Map userTagMap) {
        Set<String> setKeySet;
        UserTagLevel userTagLevel;
        Intrinsics.checkNotNullParameter(userTagMap, "userTagMap");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupMemberTagScanChain processResponse enterFrom:");
        sb.append(enterFrom);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Map<String, UserTagLevel> users = ((UserTag) entry.getValue()).getUsers();
                if (users != null && (setKeySet = users.keySet()) != null) {
                    for (Object obj : setKeySet) {
                        Map<String, UserTagLevel> users2 = ((UserTag) entry.getValue()).getUsers();
                        if (users2 != null) {
                            userTagLevel = users2.get(obj);
                        } else {
                            userTagLevel = null;
                        }
                        UserTagModel userTagModel = new UserTagModel();
                        userTagModel.setTagKey(str);
                        userTagModel.setUserTagLevel(userTagLevel);
                        Map linkedHashMap = (Map) userTagMap.get(obj);
                        if (linkedHashMap == null) {
                            linkedHashMap = new LinkedHashMap();
                            userTagMap.put(obj, linkedHashMap);
                        }
                        linkedHashMap.put(str, userTagModel);
                    }
                }
            }
        }
    }
}
