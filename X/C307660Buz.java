package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItemKt;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Buz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307660Buz {
    public static final String LIZJ() {
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        return currentUserIdStr;
    }

    public static final boolean LIZLLL() {
        Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
        if (boolIsAnchor != null) {
            return boolIsAnchor.booleanValue();
        }
        return false;
    }

    public static final boolean LJ(List<? extends LinkmicPositionItem> list, List<? extends LinkmicPositionItem> list2) {
        int size;
        int size2;
        int size3;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (list2 != null) {
            size2 = list2.size();
        } else {
            size2 = 0;
        }
        if (size != size2) {
            return false;
        }
        if (list != null) {
            size3 = list.size();
        } else {
            size3 = 0;
        }
        if (size3 != 0 && list != null && list2 != null) {
            int size4 = list.size();
            for (int i = 0; i < size4; i++) {
                if (LinkmicPositionItemKt.isChange(list.get(i), list2.get(i))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final boolean LJFF(List<ILinkPlayerInfoBridge> list, List<ILinkPlayerInfoBridge> list2) {
        int size;
        int size2;
        int size3;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (list2 != null) {
            size2 = list2.size();
        } else {
            size2 = 0;
        }
        if (size != size2) {
            return false;
        }
        if (list != null) {
            size3 = list.size();
        } else {
            size3 = 0;
        }
        if (size3 == 0) {
            return true;
        }
        if (list == null) {
            if (list2 == null) {
                return true;
            }
        } else if (list2 != null) {
            int size4 = list.size();
            for (int i = 0; i < size4; i++) {
                if (!list.get(i).isEqual(list2.get(i))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final void LIZ(String str, String content, boolean z) {
        String strRelease;
        Intrinsics.checkNotNullParameter(content, "content");
        if (str == null) {
            strRelease = "LinkDataMerge";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LinkDataMerge#");
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        }
        if (z) {
            ALogger.d(strRelease, content);
        } else {
            ALogger.i(strRelease, content);
        }
    }
}
